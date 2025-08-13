package com.sayem.message.function;

import java.util.function.Function;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sayem.message.dto.AccountsMsgDto;


@Configuration
public class MessageFunctions {

	
	@Bean
	public Function<AccountsMsgDto, AccountsMsgDto> email(){
		return msgDto -> {
			System.out.println("Sending sms with the details : " + msgDto.toString());
			return msgDto;
		};
	}
	
	@Bean
	public Function<AccountsMsgDto, Long> sms(){
		return msgDto -> {
			System.out.println("Sending sms with the details : " + msgDto.toString());
			return msgDto.accountNumber();
		};
	}
	
	
	
}
