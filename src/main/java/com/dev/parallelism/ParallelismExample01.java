package com.dev.parallelism;

import java.util.List;

public class ParallelismExample01 {

    public static void main(String[] args) {
        // concurrency vs parallelism

        // Concurrency is a concept where two or more tasks can run in simultaneously
        // Example: The kitchen  has one chef who can do 3 jobs at the same time: cook rice, braise meat and cook vegetable

        // Parallelism is a concept where two or more tasks are literally running in parallel
        // Example: The kitchen has 3 chef, 1 person cook rice, 1 person braise meat, 1 person cook vegetable

        // Concurrency can be implements single or multiple cores
        // Parallelism can only be implemented in a multiple cores machine.

        // Concurrency is about correctly and efficiently controlling access to shared resource
        // Parallelism is about using more resources to access the result faster


        List<String> names = List.of("A", "B", "C");

        System.out.println("names: " + names);

        List<String> newNames = names
                .parallelStream()
                .map(String::toLowerCase)
                .toList();

        System.out.println("newNames: " + newNames);
    }
}
