package com.crm.VeCare.practice;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class GeneratingRandomNo {
	
	public static void main(String[] args) {
		Calendar cal = Calendar.getInstance();
		Date d = cal.getTime();
		System.out.println(d);
		SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy hh-mm-ss");
		String data = sdf.format(d);
		System.out.println(data);
	}

}
