# Shared Expense Tracker API

A Spring Boot REST API for managing shared expenses among friends, roommates, or trip groups.

This project helps users:
- create groups
- add members
- track expenses
- split costs equally
- calculate balances
- determine who owes whom


# Features

## Users
- Create users
- View users

## Groups
- Create groups
- Add members to groups
- View group details

## Expenses
- Create shared expenses
- Split expenses equally among participants

## Balances
- Calculate balances dynamically
- Show who owes whom

---

# Tech Stack

- Java 17+
- Spring Boot 3
- Spring Web
- Spring Data JPA
- MySql
- Lombok
- Maven

---

# Project Structure

```text
src/main/java/com/shared_exp

├── controllers
├── services
├── repositories
├── entities
├── DTO
│   ├── request
│   └── response
├── exceptions
└── SharedExpApplication.java