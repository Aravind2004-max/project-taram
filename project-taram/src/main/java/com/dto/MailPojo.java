package com.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
public class MailPojo {

	//Plain old java object class for data flow
	@NotNull(message = "Name must be not null")
	@NotBlank(message = "field must not be blank")
	private String name;
	@NotBlank(message = "field must not be blank")
	@Email(message = "Fill correct email address")
	private String email;
	@NotBlank(message = "field must not be blank")
	@Pattern(regexp = "\\d{10}",message = "invalid phone number")
	private String phone;
	@NotBlank(message = "field must not be blank")
	private String msg;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	
}
