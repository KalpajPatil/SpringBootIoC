package com.ioc.example.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ioc.example.dto.PaymentRequestDto;
import com.ioc.example.service.PaymentService;

@Controller
@RequestMapping("/v1")
public class PaymentController {

	private final PaymentService paymentService;

	public PaymentController(PaymentService paymentService) {
		this.paymentService = paymentService;
	}

	@PostMapping("/payment")
	public ResponseEntity<String> processPayment(@RequestBody PaymentRequestDto paymentRequestDto) {
		String response = paymentService.processPayment(paymentRequestDto);
		return new ResponseEntity<String>(response, HttpStatus.OK);
	}
}

