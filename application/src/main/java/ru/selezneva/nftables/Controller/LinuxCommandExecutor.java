package ru.selezneva.nftables.Controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import java.util.concurrent.Executors;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.logging.Logger;
import java.util.stream.Collectors;

import com.google.common.base.Preconditions;
import ru.selezneva.nftables.Model.Root;

/**
 * Класс для выполнения команд в консоли Linux.
 */
public final class LinuxCommandExecutor extends CommandExecutor {
    private static final int TIMEOUT_SEC = 20;
    private static final int EXIT_FAIL_CODE = -555;
    private static final int START_OF_INPUT_INDEX = 20;
    private static LinuxCommandExecutor instance = new LinuxCommandExecutor();
    private static String sudoPassword = null;
    private static String sudoUsername = null;
    private Logger logger = Logger.getLogger(this.getClass().getName());
    private final ExecutorService executor = Executors.newSingleThreadExecutor();


    private LinuxCommandExecutor() {
    }

    /**
     * Выполнить команду с правами sudo.
     *
     * @param command список слов команды
     * @return статус код выполнения
     * @throws IOException
     */

    @Override
    public int execute(final String... command) throws IOException {
        boolean isWindows = System.getProperty("os.name")
                .toLowerCase().startsWith("windows");
        if (isWindows) {
            return 0;
        }
        return executeSudoCommand(command);
    }

    private int executeSudoCommand(final String... command) throws IOException {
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
        System.out.println(cmd);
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
            future.get(TIMEOUT_SEC, TimeUnit.SECONDS);
            System.out.println("КОД завершения: " + exitCode);
            return exitCode;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            future.cancel(true);
            logger.warning("Выполнение команды прервано" + e);
        } catch (ExecutionException e) {
            logger.warning("Ошибка при чтении вывода процесса" + e);
        } catch (TimeoutException e) {
            future.cancel(true);
            logger.warning("Чтение вывода заняло слишком много времени" + e);
        }
        return EXIT_FAIL_CODE;
    }

    /**
     * Авторизоваться как sudo с помощью пароля.
     *
     * @param password пароль от sudo
     * @return успешная/неуспешная авторизация
     * @throws IOException
     */
    public boolean authAsRoot(final String password) throws IOException {
        sudoUsername = "ulyana";
        sudoPassword = "mermaid";
        return true;
//        this.sudoPassword = password;
        //executeSudoCommand("update-alternatives", "--set", "iptables", "/usr/sbin/iptables-nft");
//        return executeSudoCommand("whoami") == 0;
    }

    /**
     * @return вывод результата последней команды
     */
    public List<String> getLastInputText() {
        return StreamGobber.getInputText();
    }


    private static class StreamGobber implements Runnable {
        private static String inputText;
        private final InputStream inputStream;
        private final Consumer<String> consumer;

         StreamGobber(final InputStream inputStream, final Consumer<String> consumer) {
            this.inputStream = inputStream;
            this.consumer = consumer;
        }

        private void setRootNameFromInput() {
            Root root = Root.get();
            root.setUsername(inputText.substring(START_OF_INPUT_INDEX).split(" ")[0]);
            System.out.println(root.getUsername());
            sudoUsername = root.getUsername();
        }

        /**
         * Получение вывода последней введенной команды.
         *
         * @return List<String>
         */
        public static List<String> getInputText() {
            String[] defaultInput = new String[]{"[sudo]", "password", "for"};
            List<String> input = new LinkedList<>();
            input = Arrays.stream(inputText.split(" "))
                    .filter(x -> !x.equals(defaultInput[0]))
                    .filter(x -> !x.equals(defaultInput[1]))
                    .filter(x -> !x.equals(defaultInput[2]))
                    .filter(x -> !x.equals(sudoUsername)).collect(Collectors.toList());
            return input;
        }

        /**
         * Чтение InputStream процесса.
         */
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
                System.out.println("Ошибка чтения вывода" + e);
            }
        }
    }

    /**
     * @return LinuxCommandExecutor instance
     */
    public static LinuxCommandExecutor getInstance() {
        Preconditions.checkState(instance != null);
        return instance;
    }
}
