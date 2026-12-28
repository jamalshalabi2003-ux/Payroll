import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PayrollSystem {
    public static void main(String[] args) {
        // 1) إنشاء القائمة وتغذيتها بالبيانات
        List<Employee> employees = new ArrayList<>();
        employees.add(new FullTimeEmployee("E01", "Ahmed", 3000, LocalDate.of(2020, 3, 15), 500));
        employees.add(new ContractorEmployee("E02", "Sara", LocalDate.of(2022, 7, 1), 30, 160));
        employees.add(new FullTimeEmployee("E03", "Omar", 4500, LocalDate.of(2018, 1, 10), 800));
        employees.add(new ContractorEmployee("E04", "Laila", LocalDate.of(2021, 11, 20), 20, 120));

        // درجات تقييم الأداء لكل موظف
        Map<String, Double> scores = new HashMap<>();
        scores.put("E01", 4.5);
        scores.put("E02", 4.2);
        scores.put("E03", 3.8);
        scores.put("E04", 3.5);

        // 2) الفرز الطبيعي باستخدام Comparable
        Collections.sort(employees);
        System.out.println("=== Sorted by Net Salary (Descending) ===");
        for (Employee e : employees) {
            System.out.println(e);
        }

        // 3) الفرز حسب الأقدمية باستخدام Comparator
        Comparator<Employee> bySeniority = Comparator.comparing(Employee::getJoinDate);
        Collections.sort(employees, bySeniority);
        System.out.println("\n=== Sorted by Seniority (Oldest First) ===");
        for (Employee e : employees) {
            System.out.println(e);
        }

        // 4) إجمالي الضرائب والمكافآت (Polymorphism بدون Downcasting)
        double totalTax = 0;
        double totalBonus = 0;
        System.out.println("\n=== Tax and Bonus ===");
        for (Employee e : employees) {
            double tax = e.calculateTax();
            double bonus = e.calculateBonus(scores.get(e.getId()));
            totalTax += tax;
            totalBonus += bonus;
            System.out.printf("%-6s | Tax: %.2f$ | Bonus: %.2f$%n", e.getName(), tax, bonus);
        }
        System.out.printf("%nTotal Tax   : %.2f$%n", totalTax);
        System.out.printf("Total Bonus : %.2f$%n", totalBonus);
    }
}
