package com.java21.features.example;

import com.java21.features.records.Person;

public class RecordTest {
    public static void TestRecord() {
        System.out.println("testing recorda...");
        Person p = new Person(1, "test-1", 25);

        System.out.println("First Name: " + p.fName());
        System.out.println("Age: " + p.age());
    }
}
