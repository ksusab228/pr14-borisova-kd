package ru.edu.pr11;

import java.nio.file.*;
import java.time.*;
import java.util.*;

public class SelfCheck {
    private static int passed;

    private static void check(String name, boolean ok) {
        if (!ok) throw new AssertionError(name);
        System.out.println("PASS " + name);
        passed++;
    }

    private static void tests() {
        verify("belowKpi", "100000;79.99;4;2;5000");
        verify("exactKpi", "100000;80.00;4;2;15000");
        verify("combined", "100000;100;5;6;22000");
        verify("halfSalary", "50000;90;3;3;7500");
        verify("ratingFive", "100000;70;5;2;10000");
        verify("sixYears", "100000;70;3;6;7000");
        verify("negativeKpi", "100000;-1;4;2;FAIL");
        verify("negativeSalaryMustBeRejected", "-1;80;4;2;FAIL");
        verify("lowRating", "100000;80;0;2;FAIL");
        verify("highRating", "100000;80;6;2;FAIL");
        verify("negativeYears", "100000;80;4;-1;FAIL");
        verify("zeroSalary", "0;80;4;2;0");
        verify("fiveYears", "100000;80;4;5;15000");
        verify("sixYearsHigh", "100000;80;4;6;17000");
        verify("aboveKpi", "100000;80.01;4;2;15000");
        verify("minimum", "100000;0;1;0;5000");
        verify("tooHighKpi", "100000;101;4;2;FAIL");
        verify("oneYear", "100000;50;2;1;5000");
        verify("fifteenYears", "100000;80;4;15;17000");
        verify("sixteenYears", "100000;80;4;16;20000");
        verify("seniorLowKpi", "50000;70;3;20;5000");
        verify("addFullBonusTest", "100000;100;5;16;25000");
    }

    private static void verify(String name, String row) {
        String[] f = row.split(";");
        try {
            check(name, matches(calculate(f), f[4]));
        } catch (IllegalArgumentException e) {
            check(name, f[4].equals("FAIL"));
        }
    }

    private static double calculate(String[] f) {
        var p = new EmployeePerformance(Double.parseDouble(f[0]), Double.parseDouble(f[1]),
                Integer.parseInt(f[2]), Integer.parseInt(f[3]));
        return new BonusCalculator().calculate(p);
    }

    private static boolean matches(double value, String expected) {
        return !expected.equals("FAIL") && Math.abs(value - Double.parseDouble(expected)) <= 0.01;
    }

    public static void main(String[] args) throws Exception {
        tests();
        System.out.println("SelfCheck: " + passed + " PASS");
        String path = args.length == 0 ? "data/sample.csv" : args[0];
        if (path.equals("--interactive")) {
            System.out.print("CSV path: ");
            path = new Scanner(System.in).nextLine().strip();
        }
        Path file = Path.of(path);
        int line = 0, errors = 0, verified = 0;
        for (String raw : Files.readAllLines(file)) {
            if (++line == 1 || raw.stripLeading().startsWith("#")) continue;
            String[] f = raw.split("#", 2)[0].strip().split(";", -1);
            Arrays.setAll(f, i -> f[i].strip());
            int count = 4;
            if ((f.length != count && f.length != count + 1) || Arrays.asList(f).contains("")) {
                System.out.println(line + ": FAIL format");
                errors++;
                continue;
            }
            String expected = f.length > count ? f[count] : "";
            String result;
            boolean ok;
            try {
                double value = calculate(f);
                result = String.format(Locale.ROOT, "%.2f", value);
                ok = expected.isEmpty() || matches(value, expected);
            } catch (NumberFormatException | DateTimeException ex) {
                result = "FAIL format";
                ok = false;
                if (expected.isEmpty()) errors++;
            } catch (IllegalArgumentException ex) {
                result = "FAIL " + ex.getMessage();
                ok = expected.equals("FAIL");
            }
            System.out.println(line + ": " + result);
            if (!expected.isEmpty()) {
                if (ok) verified++;
                else errors++;
            }
        }
        System.out.println("CSV: " + verified + " verified, " + errors + " errors");
        if (errors > 0) System.exit(1);
    }
}
