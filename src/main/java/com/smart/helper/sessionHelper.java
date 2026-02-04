package com.smart.helper;

import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpSession;

//success ya failure messege remove karne ke baad

@Component
public class sessionHelper {

	public void removeMessegeFromSession() {
		
		try {
			
		HttpSession session= ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest().getSession();
			session.removeAttribute("messege");
		
		}catch(Exception e) {
			e.printStackTrace();
			
		}
	}
}
