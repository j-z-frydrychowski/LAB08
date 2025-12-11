package com.techcorp.employee;

import com.techcorp.employee.model.ImportSummary;
import com.techcorp.employee.service.ApiService;
import com.techcorp.employee.service.EmployeeService;
import com.techcorp.employee.service.ImportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j // Lombokowy logger
@SpringBootApplication
@RequiredArgsConstructor
public class EmployeeManagementApplication implements CommandLineRunner {

    private final EmployeeService employeeService;
    private final ImportService importService;
    private final ApiService apiService;

    @Value("${app.import.file}")
    private String csvFile;

    public static void main(String[] args) {
        SpringApplication.run(EmployeeManagementApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("--- START APLIKACJI ---");

        // 1. Pracownicy z XML są już załadowani w EmployeeService (przez konstruktor)
        log.info("Pracownicy załadowani z XML: {}", employeeService.getEmployees().size());

        // 2. Import CSV
        try {
            log.info("Importowanie z CSV: {}", csvFile);
            // Tutaj w ImportService musisz obsłużyć wczytywanie pliku z resources lub ścieżki
            // ImportSummary summary = importService.importFromCsv(csvFile);
            // log.info(summary.toString());
        } catch (Exception e) {
            log.error("Błąd importu CSV", e);
        }

        // 3. API
        try {
            log.info("Pobieranie danych z API...");
            var apiEmployees = apiService.fetchEmployeesFromApi();
            apiEmployees.forEach(employeeService::addEmployee);
            log.info("Pobrano i dodano {} pracowników z API.", apiEmployees.size());
        } catch (Exception e) {
            log.error("Błąd API", e);
        }

        // 4. Wyświetlenie
        employeeService.getEmployees().forEach(e -> log.info("Pracownik: {} {} ({})", e.getName(), e.getSurname(), e.getJobTitle()));
    }
}