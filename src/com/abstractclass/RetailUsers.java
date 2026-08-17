package com.abstractclass;

abstract public class RetailUsers extends OrderManagement {
public void placeOrder() {
	System.out.println("RetailUsers+PlaceOrder");
	
}
	
	public void editOrder() {
		System.out.println("RetailUser+editOrder");
		
		
	}
	
	public void comfirmOrder() {
		System.out.println("RetailUser+comfitmOrder");
		
	}
	
	@Override
	public void getOrderStatus() {
		System.out.println("This is Order + RetailUsers");
	}

}
