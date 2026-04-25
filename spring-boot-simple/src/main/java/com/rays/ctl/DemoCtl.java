package com.rays.ctl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.ORSResponse;
import com.rays.dto.TestDTO;

@RestController
@RequestMapping(value = "Demo")
public class DemoCtl {

	@GetMapping("test")
	public ORSResponse testORSResponse() {

		ORSResponse res = new ORSResponse();
		
//		TestDTO dto = new TestDTO();
//		dto.setId(1L);
//		dto.setFirstName("abc");
//		dto.setLastName("xyz");
//		dto.setLoginId("abc@gmail.com");
//		dto.setPassword("1234");
//		dto.setDob("01-01-2025");
//		
//		List list = new ArrayList();
//		
//		list.add(dto);
//		list.add(dto);
//		
//		res.addMessage("user addedd successfully");
//		res.addData(list);
//		res.addResult("token", "sbjvxhsjvchjbbchdjcbhdjbch");

		return res;
	}
}
