package org.example.employeeappraisal.model;

public class Employee {
    private String empId;
    private String name;
    private int age;
    private String designation;

    private int ticketsResolved;
    private int ticketsOverdue;
    private double annualPackage;
    private int monthsSinceLastAppraisal;
    private double selfRating;
    private double managerRating;
    private boolean hadDisciplinaryAction;
    private boolean participatedInExtraActivities;
    
    public Employee() {}

    // All-arg constructor (for static data)
    public Employee(String empId, String name, int age, String designation,
                    int ticketsResolved, int ticketsOverdue, double annualPackage,
                    int monthsSinceLastAppraisal, double selfRating, double managerRating, boolean hadDisciplinaryAction, boolean participatedInExtraActivities) {
        this.empId = empId;
        this.name = name;
        this.age = age;
        this.designation = designation;
        this.ticketsResolved = ticketsResolved;
        this.ticketsOverdue = ticketsOverdue;
        this.annualPackage = annualPackage;
        this.monthsSinceLastAppraisal = monthsSinceLastAppraisal;
        this.selfRating = selfRating;
        this.managerRating = managerRating;
        this.hadDisciplinaryAction = hadDisciplinaryAction;
        this.participatedInExtraActivities = participatedInExtraActivities;
    }

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public int getTicketsResolved() { return ticketsResolved; }
    public void setTicketsResolved(int ticketsResolved) { this.ticketsResolved = ticketsResolved; }

    public int getTicketsOverdue() { return ticketsOverdue; }
    public void setTicketsOverdue(int ticketsOverdue) { this.ticketsOverdue = ticketsOverdue; }

    public double getAnnualPackage() { return annualPackage; }
    public void setAnnualPackage(double annualPackage) { this.annualPackage = annualPackage; }

    public int getMonthsSinceLastAppraisal() { return monthsSinceLastAppraisal; }
    public void setMonthsSinceLastAppraisal(int monthsSinceLastAppraisal) { this.monthsSinceLastAppraisal = monthsSinceLastAppraisal; }

    public double getSelfRating() { return selfRating; }
    public void setSelfRating(double selfRating) { this.selfRating = selfRating; }

    public double getManagerRating() { return managerRating; }
    public void setManagerRating(double managerRating) { this.managerRating = managerRating; }

    public boolean isHadDisciplinaryAction() { return hadDisciplinaryAction; }
    public void setHadDisciplinaryAction(boolean hadDisciplinaryAction) {
        this.hadDisciplinaryAction = hadDisciplinaryAction;
    }

    public boolean isParticipatedInExtraActivities() { return participatedInExtraActivities; }
    public void setParticipatedInExtraActivities(boolean participatedInExtraActivities) {
        this.participatedInExtraActivities = participatedInExtraActivities;
    }
}
