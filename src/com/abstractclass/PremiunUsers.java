package com.abstractclass;

abstract public class PremiunUsers extends OrderManagement{
	public void placeOrder() {
		System.out.println("PremiunUsers+PlaceOrder");
		
	}
		
		public void editOrder() {
			System.out.println("PremiunUsers+editOrder");
			
			
		}
		
		public void comfirmOrder() {
			System.out.println("PremiunUsers+comfitmOrder");
			
		}
		
		@Override
		public void getOrderStatus() {
			System.out.println("This is Order + PremiunUsers");
		}

	}



