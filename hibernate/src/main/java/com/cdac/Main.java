package com.cdac;

public class Main 
{
    static void banner(String text) {
        System.out.println();
        System.out.println("=== " + text + " ===");
    }

    public static void main(String[] args) {
        try {
            CrudDemo.run();
            // HqlDemo.run(); // uncomment for the HQL examples
            // RelationshipDemo.run(); // uncomment for the Associations           
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
