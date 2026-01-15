package ru.selezneva.nftables.Controller;


import com.google.common.base.Preconditions;

import java.io.*;
import java.util.Arrays;
import java.util.InvalidPropertiesFormatException;
import java.util.concurrent.*;
import java.util.function.Consumer;

public class LinuxCommandExecutor {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private String sudoPassword = null;

    private static LinuxCommandExecutor instance = new LinuxCommandExecutor();

    private LinuxCommandExecutor() {

    }

    public void executeCommand(String... command) throws IOException {
        if (sudoPassword != null) {
            authAsRoot(sudoPassword);
        }
        ProcessBuilder builder = new ProcessBuilder(command);
        builder.redirectErrorStream(true);
        Process process = builder.start();

        StreamGobber streamGobber = new StreamGobber(process.getInputStream(), System.out::println);
        Future<?> future = executor.submit(streamGobber);

        try {
            int exitCode = process.waitFor();
            future.get(10, TimeUnit.SECONDS);
            System.out.println("Код завершения: " + exitCode);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            future.cancel(true);
            throw new RuntimeException("Выполнение команды прервано", e);
        } catch (ExecutionException e) {
            throw new RuntimeException("Ошибка при чтении вывода процесса", e);
        } catch (TimeoutException e) {
            future.cancel(true);
            throw new RuntimeException(
                    "Чтение вывода заняло слишком много времени", e);
        }
    }

    public int executeSudoCommand(String... command) throws IOException {
        if (sudoPassword == null) {
            throw new InvalidPropertiesFormatException("не было авторизации!");
        }
        ProcessBuilder builder = new ProcessBuilder();
        builder.command("sudo", "-K");
        builder.start();

        StringBuilder cmd = new StringBuilder("sudo -S");
        Arrays.stream(command).forEach(x-> cmd.append(" ").append(x));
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
            future.get(10, TimeUnit.SECONDS);
            System.out.println("КОД завершения: " + exitCode);
            return exitCode;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            future.cancel(true);
            throw new RuntimeException("Выполнение команды прервано", e);
        } catch (ExecutionException e) {
            throw new RuntimeException("Ошибка при чтении вывода процесса", e);
        } catch (TimeoutException e) {
            future.cancel(true);
            throw new RuntimeException(
                    "Чтение вывода заняло слишком много времени", e);
        }
    }


    public boolean authAsRoot(String password) throws IOException {
        boolean isWindows = System.getProperty("os.name")
                .toLowerCase().startsWith("windows");
        if (isWindows) {
            return true;
        }
        this.sudoPassword = password;
        return executeSudoCommand("whoami") == 0;
    }

    public String getLastInputText() {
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

        public static String getInputText() {
            return inputText.substring(20);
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
            } catch (IOException e) {
                throw new RuntimeException("Ошибка чтения вывода", e);
            }
        }
    }

    public static LinuxCommandExecutor getInstance() {
        Preconditions.checkState(instance != null);
        return instance;
    }
}
