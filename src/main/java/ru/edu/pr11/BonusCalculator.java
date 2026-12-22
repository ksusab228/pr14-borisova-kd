package ru.edu.pr11;

public class BonusCalculator {
    public double calculate(EmployeePerformance p) {
        if (!Double.isFinite(p.salary()) || p.salary() < 0)
            throw new IllegalArgumentException("R2: salary");
        if (!Double.isFinite(p.kpiPercent()) || p.kpiPercent() < 0 || p.kpiPercent() > 100)
            throw new IllegalArgumentException("R2: KPI");
        if (p.rating() < 1 || p.rating() > 5)
            throw new IllegalArgumentException("R2: rating");
        if (p.years() < 0) throw new IllegalArgumentException("R2: years");
        double rate = p.kpiPercent() >= 80 ? 0.15 : 0.05;
        if (p.rating() == 5) rate += 0.05;
        if (p.years() > 5) rate += 0.02;
        if (p.years() > 15) rate += 0.03;
        return p.salary() * rate;
    }
}
