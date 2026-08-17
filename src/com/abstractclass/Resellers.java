package com.abstractclass;

abstract public class Resellers extends OrderManagement{
	public void placeOrder() {
		System.out.println("Resellers+PlaceOrder");
		
	}
		
		public void editOrder() {
			System.out.println("Resellers+editOrder");
			
			
		}
		
		public void comfirmOrder() {
			System.out.println("Resellers+comfitmOrder");
			
		}
		
		@Override
		public void getOrderStatus() {
			System.out.println("This is Order + Resellers");
		}

}
