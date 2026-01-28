package com.example.demo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;

@Component
public class DatabaseTestRunner implements CommandLineRunner {

    private final DataSource dataSource;

    public DatabaseTestRunner(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) throws Exception {
        try (Connection connection = dataSource.getConnection()) {
            System.out.println("DataSource = " + connection.getMetaData().getURL());
            System.out.println("DB-Verbindung erfolgreich!");
            ResultSet tables = connection.getMetaData().getTables("backend_course", null, "%", new String[]{"TABLE"});
            while(tables.next()){
                String tableName = tables.getString("TABLE_NAME");
                System.out.println(tableName);
            }
        }
    }
}