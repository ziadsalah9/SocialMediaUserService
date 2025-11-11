package com.socialMedia.users.Config;

import jakarta.annotation.PostConstruct;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class SqlServerConfguration {

    @PostConstruct
    public void init() {
        try (Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;encrypt=true;trustServerCertificate=true", "sa", "ziad123");
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'socialMediaUser') CREATE DATABASE socialMediaUser");
            System.out.println("✅ Database 'socialMediaUser' is ready!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
