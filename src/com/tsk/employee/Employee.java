package com.tsk.employee;

public abstract class Employee {
	abstract void work();
	protected void login() {
		System.out.println("Employee Logged In");
	}
	static void companyRules() {
		System.out.println("Follow company rules");
	}

}
class Developer extends Employee{

	@Override
	void work() {
		System.out.println("Developer is writing code");
		
	}
	
}
