package com.abstractclass;

public abstract class PaymentSystem {
	
	public abstract void sendPayment() ;
	
	public void sendSMS() {
		
	}

}
abstract class UPIPayment extends PaymentSystem{
	
	public void doTxn() {
		
	}
	
	public void suspendTxn() {
		
	}
	
}
