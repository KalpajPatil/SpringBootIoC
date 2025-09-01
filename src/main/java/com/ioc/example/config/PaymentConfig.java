package com.ioc.example.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import com.ioc.example.impl.PayPal;
import com.ioc.example.impl.RazorPay;

@Configuration
public class PaymentConfig {
	
	private final Environment env;
	
	public PaymentConfig(Environment env) {
		this.env = env;
	}
	
	@Bean("razorpay")
	@ConditionalOnProperty(name = "payment.gateway", havingValue = "prod")
	public RazorPay razorPay() {
		String apiKey = env.getProperty("razorpay-api-key");
		RazorPay instance = new RazorPay(apiKey);
		return instance;
	}

	@Bean("paypal")
	@ConditionalOnProperty(name = "payment.gateway", havingValue = "dev", matchIfMissing = true)
	public PayPal payPal() {
		return new PayPal();
	}

}


