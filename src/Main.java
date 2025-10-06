import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<Process> runprocesses = new ArrayList<>();
    private static List<String> procnames = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        for (int i = 0; i < 3; i++) {
            System.out.print("Введите имя процесса для запуска: ");
            String procname = scanner.nextLine();
            startProcess(procname);
        }

        System.out.println("\nЗапущенные процессы:");
        displayProcInfo();

        System.out.println("\nЗавершение процессов");
        for (int i = 0; i < runprocesses.size(); i++) {
            System.out.print("Завершить процесс " + procnames.get(i) + " (PID: " + getProcId(runprocesses.get(i)) + ") да или нет: ");
            try {
                String answer = reader.readLine().toLowerCase();
                if (answer.equals("да")) {
                    terminateProc(i);
                    i--;
                }
            } catch (IOException e) {
                System.out.println("Ошибка чтения ввода");
            }
        }
        scanner.close();
        System.out.println("Программа завершена");
    }

    private static void startProcess(String processName) {
        try {
            ProcessBuilder processBuilder = new ProcessBuilder(processName);
            Process proc = processBuilder.start();
            runprocesses.add(proc);
            procnames.add(processName);
            long pid = getProcId(proc);
            System.out.println("Процесс " + processName + " запущен (PID: " + pid + ")");

        } catch (IOException e) {
            System.out.println("Ошибка при запуске процесса '" + processName + "'");
        }
    }
    private static long getProcId(Process process) {
        try {
            return process.pid();
        } catch (Exception e) {
            return -1;
        }
    }
    private static void displayProcInfo() {
        if (runprocesses.isEmpty()) {
            System.out.println("Нет запущенных процессов.");
            return;
        }

        for (int i = 0; i < runprocesses.size(); i++) {
            Process process = runprocesses.get(i);
            String name = procnames.get(i);
            long pid = getProcId(process);

            String pidInfo = (pid != -1) ? "PID: " + pid : "PID: неизвестен";
            System.out.println((i + 1) + ". " + name + " (" + pidInfo + ", запущен: " + process.isAlive() + ")");
        }
    }
    private static void terminateProc(int index) {
        if (index < 0 || index >= runprocesses.size()) {
            return;
        }
        Process process = runprocesses.get(index);
        String name = procnames.get(index);
        long pid = getProcId(process);
        process.destroy();
        runprocesses.remove(index);
        procnames.remove(index);
        String pidInfo = (pid != -1) ? " (PID: " + pid + ")" : "";
        System.out.println("Процесс " + name + pidInfo + " закончен");

    }
}