package ru.selezneva.nftables.Controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.*;
import java.util.function.Consumer;

public class CommandExecutor {
    private final ExecutorService executor;
    private String pass;

    public CommandExecutor() {
        this.executor = Executors.newCachedThreadPool();
    }
//    private String sudoPassword;
//
//    // Простая аутентификация
//    public boolean authAsRoot(String password) {
//        this.sudoPassword = password;
//
//        try {
//            // Простая проверка пароля
//            String result = executeSudoCommand("whoami");
//            return result.contains("root");
//        } catch (Exception e) {
//            System.err.println("Ошибка аутентификации: " + e.getMessage());
//            return false;
//        }
//    }
//
//    // Выполнить команду с sudo
//    public String executeSudoCommand(String command) throws IOException, InterruptedException {
//        if (sudoPassword == null) {
//            throw new IllegalStateException("Сначала вызовите authAsRoot()");
//        }
//
//        // Собираем полную команду
//        String fullCommand = String.format("echo '%s' | sudo -S %s", sudoPassword, command);
//
//        // Запускаем процесс
//        Process process = Runtime.getRuntime().exec(new String[]{"sh", "-c", fullCommand});
//
//        // Читаем вывод
//        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
//        BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
//
//        StringBuilder output = new StringBuilder();
//        String line;
//
//        // Читаем stdout
//        while ((line = reader.readLine()) != null) {
//            output.append(line).append("\n");
//            System.out.println(line);
//        }
//
//        // Читаем stderr
//        while ((line = errorReader.readLine()) != null) {
//            output.append(line).append("\n");
//            System.err.println("ERROR: " + line);
//        }
//
//        // Ждем завершения
//        int exitCode = process.waitFor();
//        System.out.println("Exit code: " + exitCode);
//
//        return output.toString();
//    }
//
//    // Просто выполнить команду (без sudo)
//    public String executeCommand(String command) throws IOException, InterruptedException {
//        Process process = Runtime.getRuntime().exec(new String[]{"sh", "-c", command});
//
//        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
//        StringBuilder output = new StringBuilder();
//        String line;
//
//        while ((line = reader.readLine()) != null) {
//            output.append(line).append("\n");
//        }
//
//        process.waitFor();
//        return output.toString();
//    }

    public void executeCommand(String... command) throws IOException {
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

    public void executeSudoCommand(String... command) throws IOException {
        String fullCommand = String.join(" ", command);

        String[] cmd = {
                "sh",
                "-c",
                "echo \"" + pass + "\" | sudo -S " + fullCommand
        };
        ProcessBuilder builder = new ProcessBuilder(cmd);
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
    public void authAsRoot(String password) throws IOException {
        pass=password;
        String[] cmd = {
                "sh",
                "-c",
                "echo \"" +password+ "\" | sudo -S whoami 2>&1"
        };
        ProcessBuilder builder = new ProcessBuilder(cmd);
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


    private static class StreamGobber implements Runnable {
        private final InputStream inputStream;
        private final Consumer<String> consumer;

        public StreamGobber(InputStream inputStream, Consumer<String> consumer) {
            this.inputStream = inputStream;
            this.consumer = consumer;
        }

        @Override
        public void run() {
            try (BufferedReader buffer = new BufferedReader(new InputStreamReader(inputStream))) {
                String str;
                while ((str = buffer.readLine()) != null) {
                    consumer.accept(str);
                }
            } catch (IOException e) {
                throw new RuntimeException("Ошибка чтения вывода", e);
            }
        }
    }
}
