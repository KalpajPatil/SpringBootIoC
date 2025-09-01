package com.ioc.example.impl;

import org.springframework.stereotype.Component;

import com.ioc.example.config.PaymentGateway;

//@Component("razorpay")
public class RazorPay implements PaymentGateway {

	private String apiKey;

	public RazorPay() {
	}
	
	public RazorPay(String apiKey) {
		this.apiKey = apiKey;
	}

	@Override
	public String processPayment(double amount) {
		return "payment of value " + amount + " processed by Razorpay";
	}

}





