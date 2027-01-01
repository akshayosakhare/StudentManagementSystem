package com.sms.setup;

import java.io.Console;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;


import com.sms.util.DBUtil;
import com.sms.util.PasswordUtil;

public final class UserSetup {

    private UserSetup() {
    }

    public static void main(String[] args) {

        Console console = System.console();

        if (console == null) {

            System.err.println(
                "Run this utility in a terminal "
                + "that supports secure password input."
            );

            return;
        }

        String username = console.readLine("Username: ");

        if (username == null) {
            return;
        }

        username = username.trim();

        if (username.isEmpty()
                || username.length() > 50) {

            System.out.println("Invalid username.");
            return;
        }

        String role = console.readLine(
                "Role (ADMIN/TEACHER): "
        );

        if (role == null) {
            return;
        }

        role = role.trim().toUpperCase(
                java.util.Locale.ROOT
        );

        if (!role.equals("ADMIN")
                && !role.equals("TEACHER")) {

            System.out.println("Invalid role.");
            return;
        }

        char[] password = console.readPassword(
                "Password: "
        );

        if (password == null) {
            return;
        }

        try {

            if (password.length < 12
                    || password.length > 128) {

                System.out.println(
                    "Password must contain "
                    + "12 to 128 characters."
                );

                return;
            }

            String passwordHash =
                    PasswordUtil.hashPassword(password);

            String sql =
                    "INSERT INTO users "
                    + "(username, password, role) "
                    + "VALUES (?, ?, ?)";

            try (
                Connection con = DBUtil.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
            ) {

                ps.setString(1, username);
                ps.setString(2, passwordHash);
                ps.setString(3, role);

                int rows = ps.executeUpdate();

                if (rows == 1) {

                    System.out.println(
                        "User created successfully."
                    );

                } else {

                    System.out.println(
                        "User creation unsuccessful."
                    );
                }

            } catch (SQLException e) {

                if ("23000".equals(e.getSQLState())
                        && e.getErrorCode() == 1062) {

                    System.out.println(
                        "Username already exists."
                    );

                } else {

                    System.err.println(
                        "Unable to create user."
                    );
                }

            }

        } finally {

            Arrays.fill(password, '\0');
        }
    }
}