package com.abstractclass.doingsomething;

public abstract class Task1 {
	
	Task1(){
		System.out.println("Hii constraction");
	}
	static int num=10;
	static String name="lavanya";
	abstract void sendName();

}
class Task2 extends Task1{

	@Override
	void sendName() {
		System.out.println("Task2.sendName(Lavanya)");
		
		
	}
	
}
