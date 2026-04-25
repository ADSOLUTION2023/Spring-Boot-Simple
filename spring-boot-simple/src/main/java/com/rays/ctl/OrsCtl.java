package com.rays.ctl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.ORSResponse;
import com.rays.dto.UserDTO;

@RestController
@RequestMapping(value = "ors")
public class OrsCtl {

	@GetMapping
	public ORSResponse display() {
		ORSResponse res = new ORSResponse();
		return res;
	}
	
	@GetMapping
	public ORSResponse display2() {
		ORSResponse res = new ORSResponse();
		UserDTO dto = new UserDTO();
		dto.setId(1L);
		dto.setFirstName("Amit");
		dto.setLastName("Sharma");
		dto.setLoginId("amit@gmail.com");
		dto.setPassword("12345");
		List list = new ArrayList();
		res.add(list);
		return res;
		System.out.println("Data Added Succesfully");
		
		
	}
}
