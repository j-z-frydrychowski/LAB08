package com.techcorp.employee.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;

@Configuration
@ImportResource("classpath:employees-beans.xml") // Importuje definicje z XML
public class AppConfig {
    // Tutaj moglibyśmy definiować dodatkowe beany, np. Gson,
    // jeśli nie chcemy używać @Component na klasach zewnętrznych
}