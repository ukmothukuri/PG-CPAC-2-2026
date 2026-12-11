package com.cdac.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_card")
public class StudentCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String cardNumber;

    public StudentCard() {}

    public StudentCard(String cardNumber) { this.cardNumber = cardNumber; }

    public int getId() { return id; }
    public String getCardNumber() { return cardNumber; }

    @Override
    public String toString() { return "StudentCard{" + cardNumber + "}"; }
}
