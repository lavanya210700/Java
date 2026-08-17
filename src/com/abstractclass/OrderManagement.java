package com.abstractclass;

public abstract class OrderManagement {
	
	public abstract void placeOrder();
	
	public abstract void editOrder();
	
	public abstract void comfirmOrder();
	
	public void getOrderStatus() {
		System.out.println("This is OrderManagement");
	}

}
 class Order1 extends OrderManagement{

	@Override
	public void placeOrder() {
		System.out.println("Order1.placeOrder()");
		
	}

	@Override
	public void editOrder() {
		System.out.println("Order1.editOrder()");
		
	}

	@Override
	public void comfirmOrder() {
		System.out.println("Order1.comfirmOrder()");
		
	}
	
	
	
}





