package org.testNGFramework;

import java.time.LocalDateTime;

public class Demo {

	public static void main(String[] args) {
		
		 String ldt = LocalDateTime.now().toString();
		System.out.println(ldt);
		String dateTime = ldt.replaceAll(":", "-");
		System.out.println(dateTime);

	}

}
