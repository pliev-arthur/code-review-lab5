// FIXME:
// 1. ArrayList<Employee> следует объявлять как List<Employee>.
// 2. departmentAndEmpoyee содержит опечатку (Empoyee вместо Employee).

/*
package ru.pliev.departmentAndEmpoyee;

import java.util.ArrayList;

public class Department {
    String name;
    Employee boss;
    ArrayList<Employee> employees;

    public Department(String name) {
        this.name = name;
        this.boss = null;
        employees = new ArrayList<>();
    }
    public Department(String name, Employee boss) {
        this.name = name;
        this.boss = boss;
        employees = new ArrayList<>();
        employees.add(boss);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Employee getBoss() { return boss; }
    public void setBoss(Employee boss) {
        this.boss = boss;
        if (employees.contains(boss)) { return; }
        employees.add(boss);
    }

    public void addNewEmployee(Employee employee) {
        if (employees.contains(employee)) {
            throw new IllegalStateException ("Ошибка! Этот сотрудник уже существует!");
        }
        employees.add(employee);
    }
    public void printAllEmployees() {
        System.out.println("Все сотрудники отдела " + name + ":");
        for (Employee i : employees) {
            System.out.println(i.getName());
        }
    }
    @Override
    public String toString() {
        if (boss != null) {
            return "отдел " + name + ", начальник которого " + boss.getName();
        }
        return "отдел " + name;
    }
}
*/

// FIXTO:
package ru.pliev.departmentAndEmpoyee;

import java.util.ArrayList;
import java.util.List;

/**
 * Представляет отдел организации. Содержит название, начальника и список
 * сотрудников. Начальник автоматически добавляется в список сотрудников при
 * назначении.
 */
public class Department {

    String name;
    Employee boss;
    List<Employee> employees;

    public Department(String name) {
        this.name = name;
        this.boss = null;
        employees = new ArrayList<>();
    }

    public Department(String name, Employee boss) {
        this.name = name;
        this.boss = boss;
        employees = new ArrayList<>();
        employees.add(boss);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Employee getBoss() {
        return boss;
    }

    public void setBoss(Employee boss) {
        this.boss = boss;
        if (employees.contains(boss)) {
            return;
        }
        employees.add(boss);
    }

    public void addNewEmployee(Employee employee) {
        if (employees.contains(employee)) {
            throw new IllegalStateException("Ошибка! Этот сотрудник уже существует!");
        }
        employees.add(employee);
    }

    public void printAllEmployees() {
        System.out.println("Все сотрудники отдела " + name + ":");
        for (Employee emp : employees) {
            System.out.println(emp.getName());
        }
    }

    @Override
    public String toString() {
        if (boss != null) {
            return "отдел " + name + ", начальник которого " + boss.getName();
        }
        return "отдел " + name;
    }
}