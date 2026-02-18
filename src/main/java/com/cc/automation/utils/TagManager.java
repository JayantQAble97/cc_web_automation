package com.cc.automation.utils;

import java.lang.annotation.Annotation;

public class TagManager {

    public static String getTags() {
        try {
            Class<?> runner = Class.forName("runner.TestRunner");

            for (Annotation a : runner.getAnnotations()) {
                Class<?> atype = a.annotationType();
                if ("CucumberOptions".equals(atype.getSimpleName()) || "io.cucumber.junit.CucumberOptions".equals(atype.getName())) {
                    try {
                        Object tagsValue = atype.getMethod("tags").invoke(a);
                        if (tagsValue != null) {
                            String tags = tagsValue.toString().trim();
                            if (!tags.isEmpty()) {
                                return tags;
                            }
                        }
                    } catch (NoSuchMethodException name) {
                    }
                }
            }

        } catch (ClassNotFoundException cnfe) {
            // TestRunner not found on classpath — ignore and fall back
            System.err.println("runner.TestRunner not found: " + cnfe.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // fallback default
        return "@flights or @Hotel";
    }
}
