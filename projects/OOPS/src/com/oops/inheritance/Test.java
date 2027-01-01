package com.oops.inheritance;

class School {
    public void work() {
        System.out.println("School remain closed today!!Due to heavy rain..");
    }
}

class Teacher extends School {
	@Override
    public void work() {
        System.out.println("Teacher is teaching...in the class room.");
    }
}

public class Test {
    public static void main(String[] args) {
        School sch = new Teacher();
        sch.work();
    }
}