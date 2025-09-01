package com.ioc.example.service;
import java.util.Map;

import org.springframework.stereotype.Service;
import com.ioc.example.config.PaymentGateway;
import com.ioc.example.dto.PaymentRequestDto;

@Service
public class PaymentService {
	
	private Map<String, PaymentGateway> paymentGateways;
	
	public PaymentService(Map<String, PaymentGateway> paymentGateways) {
		this.paymentGateways = paymentGateways;
	}
	
	public String processPayment(PaymentRequestDto paymentRequestDto) {
		String paymentMethod = paymentRequestDto.getPaymentMethod();
		double amount = paymentRequestDto.getAmount();
		PaymentGateway paymentGateway = null;
		if(paymentGateways.get(paymentMethod) != null) {
			paymentGateway = paymentGateways.get(paymentMethod);
			return paymentGateway.processPayment(amount);
		}else {
			return new String("payment processor not available"); 
		}
	}
}


