package com.inheritance;


import java.util.Scanner;

class Person{
    private String name;
    private int age;
    public Person(){
        this.name="Unknown Name";
        this.age=0;
    }
    public Person(String name,int age){
        setName(name);
        setAge(age);
    }

    public void setName(String name){
        if(!name.isEmpty()){
            this.name=name;
        }
        else{
            System.out.println("Invalid Name.");
            System.exit(0);
        }
    }
    public String getName(){
        return name;
    }
    public void setAge(int age){
        if(age>0){
            this.age=age;
        }
        else{
            System.out.println("Invalid Age.");
            System.exit(0);
        }
    }
    public int getAge(){
        return age;
    }
    public void displayPersonDetails(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
}

class EmployeeC extends Person{
    private String employeeId;
    private double salary;
    public EmployeeC(){
        this.employeeId="Unknown Id";
        this.salary=0.0;
    }
    public EmployeeC(String name, int age, String employeeId, double salary){
        super(name,age);
        setEmployeeId(employeeId);
        setSalary(salary);
    }
    public void setEmployeeId(String employeeId){
        if(!employeeId.isEmpty()){
            this.employeeId=employeeId;
        }
        else{
            System.out.println("Invalid Employee Id");
            System.exit(0);
        }
    }
    public String getEmployeeId(){
        return employeeId;
    }
    public void setSalary(double salary){
        if(salary>0.0){
            this.salary=salary;
        }
        else{
            System.out.println("Invalid salary.");
            System.exit(0);
        }
    }
    public double getSalary(){
        return salary;
    }
    public void displayPersonDetails(){
        System.out.println("Name: "+getName());
        System.out.println("Age: "+getAge());
        System.out.println("Employee ID: "+getEmployeeId());
        System.out.println("Salary: "+getSalary());
    }
}

class ManagerC extends EmployeeC{
    private String department;
    public ManagerC(String name, int age,String employeeId,double salary ,String department){
        super(name,age,employeeId,salary);
        setDepartment(department);
    }
    public void setDepartment(String department){
        if(!department.isEmpty()){
            this.department=department;
        }
        else{
            System.out.println("Invalid Department");
            System.exit(0);
        }
    }
    public String getDepartment(){
        return department;
    }
    public void displayPersonDetails(){
        System.out.println("Name: "+getName());
        System.out.println("Age: "+getAge());
        System.out.println("Employee ID: "+getEmployeeId());
        System.out.println("Salary: "+getSalary());
        System.out.println("Department: "+getDepartment());
    }
}
public class PersonEmployeeMaanagerTest {
	public static void main(String[] args){
	    Scanner sc=new Scanner(System.in);
	    System.out.println("Enter name: ");
	    String name=sc.nextLine();
	    System.out.println("Enter age: ");
	    int age=Integer.parseInt(sc.nextLine());
	    System.out.println("Enter employee id: ");
	    String employeeId =sc.nextLine();
	    System.out.println("Enter salary: ");
	    double salary=Double.parseDouble(sc.nextLine());
	    System.out.println("Enter department: ");
	    String department=sc.nextLine();

	    ManagerC m=new ManagerC(name,age,employeeId,salary,department);
	    m.displayPersonDetails();
	    sc.close();
	    }
}
