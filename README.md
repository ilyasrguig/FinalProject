# Course Registration and Grade Calculator

Final project.

- **Name:** Ilyas Rguig
- **Student ID:** 2644791

## What It Does

This Java program handles course registration, random score generation, and grade calculation for a course. The demo sets up a Computer Science department, registers three students in Programming 1, generates scores for three assignments and two exams, and prints a table with student final grades and averages.

You can edit `src/main/java/school/Main.java` to change the sample data or test different weights.

## Grading

Weights need to add up to 100%. Each score is multiplied by its weight, added together, divided by 100, and rounded to get the final grade.

## Classes

Uses Lombok for boilerplate methods like getters and setters:

- `Address` – validates Canadian postal codes (`A1B2C3`) and stores them in uppercase
- `Department` – validates names and auto-generates IDs (`D01`, etc.)
- `Student` – handles registering and dropping courses without duplicates
- `Course` – manages students and assignments, checks weights, calculates final scores, and prints the score table
- `Assignment` – holds weights and scores, generates random scores, and calculates averages
- `Util` – formats names into title case