package com.rakesh.selfstudy.SelfStudy.java8.stream;

class Employee {
    @Override
	public String toString() {
		return "Employee [name=" + name + ", dept=" + dept + ", salary=" + salary + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	String name;
    String dept;
    String location;
    public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	int salary;

    Employee(String name, String dept, int salary) {
        this.name = name; this.dept = dept; this.salary = salary;
    }
    Employee(String name, String dept,String location ,int salary) {
        this.name = name; this.dept = dept; this.salary = salary;this.location=location;
    }
    
    String getDept() { return dept; }
    int getSalary() { return salary; 
    }
    }