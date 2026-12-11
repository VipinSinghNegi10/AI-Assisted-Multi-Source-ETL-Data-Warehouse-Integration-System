package com.etlproject.utils;

public class DatabaseComparison {

    public void compareDatabases() {

        System.out.println(
                "\n===== MYSQL vs MONGODB COMPARISON ====="
        );

        System.out.println(
                "\n1. STORAGE MODEL"
        );

        System.out.println(
                "MySQL -> Structured Tables"
        );

        System.out.println(
                "MongoDB -> Flexible Documents"
        );

        System.out.println(
                "\n2. QUERY STYLE"
        );

        System.out.println(
                "MySQL -> JOIN + GROUP BY"
        );

        System.out.println(
                "MongoDB -> Aggregation Pipeline"
        );

        System.out.println(
                "\n3. USE CASE"
        );

        System.out.println(
                "MySQL -> Transactional + Analytics"
        );

        System.out.println(
                "MongoDB -> Behavior Logs + Reviews"
        );

        System.out.println(
                "\n4. PERFORMANCE"
        );

        System.out.println(
                "MySQL performs better for " +
                        "structured BI queries."
        );

        System.out.println(
                "MongoDB performs better for " +
                        "nested semi-structured data."
        );

        System.out.println(
                "\n5. COMPLEXITY"
        );

        System.out.println(
                "MySQL requires JOIN operations."
        );

        System.out.println(
                "MongoDB avoids JOIN " +
                        "using embedded documents."
        );

        System.out.println(
                "\n======================================="
        );
    }
}