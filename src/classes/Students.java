package classes;
import java.util.ArrayList;

import error.ProcessError;

public class Students {
    private String name;
    private int age;
    private ArrayList<Double> grades;
    private boolean isPassing;
    private double average;

    //Constructor method
    public Students (String name, int age, ArrayList<Double> grades){
        this.name = name;
        this.age = age;
        this.grades = grades;
    }

    //method to calculate the average of the strudent
    public double calculateAverage(){
        average = (grades.get(0) + grades.get(1) + grades.get(2) + grades.get(3) + grades.get(4)) / 5;
        return average;
    }

    //method to fint the highest grade
    public double findHighestGrade(){
        double highest = 0;
        for (double x : grades){
            if (x > highest){
                highest = x;
            }
        }
        return highest;
    }

    //method to find the lowest grade
    public double findLowestGrade(){
        double lowest = 100;
        for (double x : grades){
            if (x < lowest){
                lowest = x;
            }
        }
        return lowest;
    }

    //method to check if the student pass
    public void checkPassingStatus() throws ProcessError {
        if (average > 60){
            isPassing = true;
            System.out.println("Is passing: "+ isPassing);
        } else {
            throw new ProcessError("No se pudo validar el estado de aprobacion del estudiante");
        }
    }

    public char getStatusLetter(){
        if (average < 61){
            return 'F';
        }
        else if (average < 71){
            return 'D';
        }
        else if (average < 81){
            return 'C';
        }
        else if (average < 91){
            return 'B';
        } else {
            return 'A';
        }
    }

    //method to show the report
    public void displayReport(double highestGrade, double lowestGrade, char letterGrade){
        System.out.println("===== STUDENT REPORT =====");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grades);
        System.out.println("Average: " + average);
        System.out.println("Highest Grade: " + highestGrade);
        System.out.println("Lowest Grade: " + lowestGrade);
        System.out.println("Letter Grade : " + letterGrade);

        if (isPassing){
            System.out.println("Status: PASSING");
        }

        if (!isPassing){
            System.out.println("Status: FAILING");
        }
        System.out.println("========================");
    }
}       