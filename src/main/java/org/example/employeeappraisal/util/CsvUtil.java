package org.example.employeeappraisal.util;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import org.example.employeeappraisal.model.Employee;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class CsvUtil {

    // Read static employee info
    public static List<Employee> readEmployeesStatic(String resourceName) throws Exception {
        List<Employee> employees = new ArrayList<>();

        InputStream inputStream = CsvUtil.class.getClassLoader().getResourceAsStream(resourceName);
        if (inputStream == null) {
            throw new FileNotFoundException(resourceName + " not found in classpath");
        }

        try (InputStreamReader reader = new InputStreamReader(inputStream);
             CSVReader csvReader = new CSVReader(reader)) {

            String[] line;
            csvReader.readNext(); // skip header

            while ((line = csvReader.readNext()) != null) {
                employees.add(new Employee(
                        line[0],                   // empId
                        line[1],                   // name
                        Integer.parseInt(line[2]), // age
                        line[3],                   // designation
                        0, 0, 0.0, 0, 0.0, 0.0,    // appraisal defaults
                        false, false               // default flags
                ));
            }
        }

        return employees;
    }

    // ✅ Write appraisals to a disk file (user path or project-relative)
    public static void writeAppraisalsToCSV(String outputPath, List<String[]> data) throws Exception {
        try (CSVWriter writer = new CSVWriter(new FileWriter(outputPath))) {
            writer.writeAll(data);
        }
    }
}
