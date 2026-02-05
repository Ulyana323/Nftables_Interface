package ru.selezneva.nftables.Controller;


import com.google.common.base.Preconditions;
import ru.selezneva.nftables.Model.Root;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.*;
import java.util.function.Consumer;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class LinuxCommandExecutor implements CommandExecutor{
    Logger logger= Logger.getLogger(this.getClass().getName());
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private static String sudoPassword = null;
    private static String sudoUsername = null;

    private static LinuxCommandExecutor instance = new LinuxCommandExecutor();

    private LinuxCommandExecutor() {

    }
    @Override
    public int execute(String... command) throws IOException {
        boolean isWindows = System.getProperty("os.name")
                .toLowerCase().startsWith("windows");
        if (isWindows) {
            return 0;
        }
        return executeSudoCommand(command);
    }

//    public void executeCommand(String... command) throws IOException {
//        if (sudoPassword != null) {
//            authAsRoot(sudoPassword);
//        }
//        ProcessBuilder builder = new ProcessBuilder(command);
//        builder.redirectErrorStream(true);
//        Process process = builder.start();
//
//        StreamGobber streamGobber = new StreamGobber(process.getInputStream(), System.out::println);
//        Future<?> future = executor.submit(streamGobber);
//
//        try {
//            int exitCode = process.waitFor();
//            future.get(10, TimeUnit.SECONDS);
//            System.out.println("Код завершения: " + exitCode);
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//            future.cancel(true);
//            throw new RuntimeException("Выполнение команды прервано", e);
//        } catch (ExecutionException e) {
//            throw new RuntimeException("Ошибка при чтении вывода процесса", e);
//        } catch (TimeoutException e) {
//            future.cancel(true);
//            throw new RuntimeException(
//                    "Чтение вывода заняло слишком много времени", e);
//        }
//    }

    private int executeSudoCommand(String... command) throws IOException {
        boolean isWindows = System.getProperty("os.name")
                .toLowerCase().startsWith("windows");
        if (isWindows) {
            return 0;
        }
        if (sudoPassword == null) {
            logger.info("не было авторизации!");
        }
        ProcessBuilder builder = new ProcessBuilder();
        builder.command("sudo", "-K");
        builder.start();

        StringBuilder cmd = new StringBuilder("sudo -S");
        Arrays.stream(command).forEach(x -> cmd.append(" ").append(x));
        System.out.println(cmd.toString());
        builder.command(cmd.toString().split(" "));
        builder.redirectErrorStream(true);
        Process process = builder.start();
        process.getOutputStream().write((sudoPassword + "\n").getBytes());
        process.getOutputStream().flush();
        process.getOutputStream().close();

        StreamGobber streamGobber = new StreamGobber(process.getInputStream(), System.out::println);
        Future<?> future = executor.submit(streamGobber);

        try {
            int exitCode = process.waitFor();
            future.get(20, TimeUnit.SECONDS);
            System.out.println("КОД завершения: " + exitCode);
            return exitCode;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            future.cancel(true);
            logger.warning("Выполнение команды прервано"+ e);
        } catch (ExecutionException e) {
            logger.warning("Ошибка при чтении вывода процесса"+ e);
        } catch (TimeoutException e) {
            future.cancel(true);
           logger.warning("Чтение вывода заняло слишком много времени"+ e);
        }
        return -5;
    }


    public boolean authAsRoot(String password) throws IOException {
//        sudoUsername="ulyana";
//        sudoPassword = "mermaid";
//        return true;
        this.sudoPassword = password;
        return executeSudoCommand("whoami") == 0;
    }

    public List<String> getLastInputText() {
        return StreamGobber.getInputText();
    }



    private static class StreamGobber implements Runnable {
        private final InputStream inputStream;
        private final Consumer<String> consumer;
        private static String inputText;

        public StreamGobber(InputStream inputStream, Consumer<String> consumer) {
            this.inputStream = inputStream;
            this.consumer = consumer;
        }
        private void setRootNameFromInput() {
            Root root = Root.get();
            root.setUsername(inputText.substring(20).split(" ")[0]);
            System.out.println(root.getUsername());
            sudoUsername = root.getUsername();
        }

        public static List<String> getInputText() {
            String[] defaultInput= new String[]{"[sudo]","password","for"};
            List<String> input = new LinkedList<>();
            input = Arrays.stream(inputText.split(" "))
                    .filter(x->!x.equals(defaultInput[0]))
                    .filter(x->!x.equals(defaultInput[1]))
                    .filter(x->!x.equals(defaultInput[2]))
                    .filter(x->!x.equals(sudoUsername)).collect(Collectors.toList());
            return input;
        }

        @Override
        public void run() {
            try (BufferedReader buffer = new BufferedReader(new InputStreamReader(inputStream))) {
                String str;
                StringBuilder sb = new StringBuilder();
                while ((str = buffer.readLine()) != null) {
                    sb.append(str).append("\n");
                    consumer.accept(str);
                }
                inputText = sb.toString();
                setRootNameFromInput();
            } catch (IOException e) {
                System.out.println("Ошибка чтения вывода"+ e);
            }
        }
    }

    public static LinuxCommandExecutor getInstance() {
        Preconditions.checkState(instance != null);
        return instance;
    }
}
