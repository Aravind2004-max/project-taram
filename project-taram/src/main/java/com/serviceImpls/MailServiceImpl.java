package com.serviceImpls;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.dao.MailDao;
import com.dto.MailPojo;
import com.services.MailService;

@Service
public class MailServiceImpl implements MailService {

	// getting object of dao
	@Autowired
	private MailDao dao;
	
	@Autowired
	private JavaMailSender mail;
	
	@Override
	public String mailSender(MailPojo datas) {
		
		//mail setting part 
		SimpleMailMessage compose = new SimpleMailMessage();
		compose.setFrom(datas.getEmail());
		compose.setSubject("New Customer ");
		compose.setText("Name : "+datas.getName()+"\n"+"Email : "+datas.getEmail()+"\n"+
				"Phone : "+datas.getPhone()+"\n"+"Message : "+datas.getMsg()
				);
		compose.setTo("bgmiglacier1205@gmail.com");
		try {
		mail.send(compose);
		return dao.mailSender(datas);
		}catch(Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e.getMessage());
		}
		
	}

}
