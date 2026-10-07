package com.vinod.interview.utility;

public class OutputFormatter {

    public static void printProblemHeader(int problemNumber, String problemName) {

        System.out.println();
        System.out.println("==========================================================");
        System.out.println("Problem " + String.format("%03d", problemNumber) + " : " + problemName);
        System.out.println("==========================================================");
    }

    public static void printFooter() {

        System.out.println("==========================================================");
        System.out.println();
    }
}