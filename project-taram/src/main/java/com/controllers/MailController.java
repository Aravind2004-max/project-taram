package com.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.dto.*;
import com.services.MailService;

@RestController
@RequestMapping("/taram")
@CrossOrigin(origins = "*")
public class MailController {
	
	//Creating Objects for services
	@Autowired(required = true)
	private MailService mailService;
	
	//controllers declaration
	@PostMapping("/contactUs")
	public ResponseEntity<MailResponses> mailSender(@RequestBody MailPojo datas){
		ResponseEntity<MailResponses> sts = null;
		MailResponses res = null;
		try {
			res = new MailResponses(mailService.mailSender(datas));
			return sts = new ResponseEntity<MailResponses>(res,HttpStatus.OK);
		}catch(Exception e) {
			res = new MailResponses(e.getMessage());
			return sts = new ResponseEntity<MailResponses>(res,HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
