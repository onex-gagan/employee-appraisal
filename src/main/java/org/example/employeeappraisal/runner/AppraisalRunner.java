package org.example.employeeappraisal.runner;

import org.example.employeeappraisal.model.Employee;
import org.example.employeeappraisal.service.AppraisalService;
import org.example.employeeappraisal.util.CsvUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class AppraisalRunner implements CommandLineRunner {

    @Autowired
    private AppraisalService appraisalService;

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // ✅ Read static employee data
        List<Employee> employees = CsvUtil.readEmployeesStatic("employee_static.csv");

        // ✅ Prepare CSV result with full headers
        List<String[]> results = new ArrayList<>();
        results.add(new String[]{
                "EmpID", "Name", "Age", "Designation",
                "Tickets Resolved", "Tickets Overdue", "Annual Package",
                "Months Since Last Appraisal", "Self Rating", "Manager Rating",
                "Disciplinary Action", "Extra Activities", "Appraisal (%)"
        });

        for (Employee emp : employees) {
            try {
                System.out.println("\nEnter data for: " + emp.getName() + " (" + emp.getEmpId() + ")");

                System.out.print("Tickets Resolved: ");
                emp.setTicketsResolved(scanner.nextInt());
                scanner.nextLine();

                System.out.print("Tickets Overdue: ");
                emp.setTicketsOverdue(scanner.nextInt());
                scanner.nextLine();

                System.out.print("Annual Package (CTC in ₹): ");
                emp.setAnnualPackage(scanner.nextDouble());
                scanner.nextLine();

                System.out.print("Months Since Last Appraisal: ");
                emp.setMonthsSinceLastAppraisal(scanner.nextInt());
                scanner.nextLine();

                System.out.print("Self Rating (1 to 5): ");
                emp.setSelfRating(scanner.nextDouble());
                scanner.nextLine();

                System.out.print("Manager Rating (1 to 5): ");
                emp.setManagerRating(scanner.nextDouble());
                scanner.nextLine();

                System.out.print("Was there any disciplinary action? (yes/no): ");
                String discInput = scanner.nextLine().trim().toLowerCase();
                emp.setHadDisciplinaryAction(discInput.equals("yes"));

                System.out.print("Participated in extra office activities? (yes/no): ");
                String extraInput = scanner.nextLine().trim().toLowerCase();
                emp.setParticipatedInExtraActivities(extraInput.equals("yes"));

                double score = appraisalService.calculateAppraisal(emp);

                System.out.printf("✅ Appraisal for %s: %.2f%%\n", emp.getName(), score);

                // Add to results
                results.add(new String[]{
                        emp.getEmpId(),
                        emp.getName(),
                        String.valueOf(emp.getAge()),
                        emp.getDesignation(),
                        String.valueOf(emp.getTicketsResolved()),
                        String.valueOf(emp.getTicketsOverdue()),
                        String.format("%.2f", emp.getAnnualPackage()),
                        String.valueOf(emp.getMonthsSinceLastAppraisal()),
                        String.format("%.1f", emp.getSelfRating()),
                        String.format("%.1f", emp.getManagerRating()),
                        emp.isHadDisciplinaryAction() ? "Yes" : "No",
                        emp.isParticipatedInExtraActivities() ? "Yes" : "No",
                        String.format("%.2f", score)
                });

            } catch (Exception e) {
                System.err.println("❌ Error while reading input: " + e.getClass().getSimpleName());
                e.printStackTrace();
            }
        }

        // Write final results to CSV

        CsvUtil.writeAppraisalsToCSV("./final_appraisals.csv", results);
        System.out.println("\n📁 All appraisals saved to final_appraisals.csv");
    }
}
