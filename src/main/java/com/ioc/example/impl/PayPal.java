package com.ioc.example.impl;

import org.springframework.stereotype.Component;

import com.ioc.example.config.PaymentGateway;

//@Component("paypal")
public class PayPal implements PaymentGateway {
	
	@Override
	public String processPayment(double amount) {
		return "payment of value " + amount + " processed by PayPal";
	}
	
}
