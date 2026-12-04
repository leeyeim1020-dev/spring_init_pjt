package example;

import org.springframework.context.support.GenericXmlApplicationContext;

public class MainClass {

	
	public static void main(String[] args) {
		
		/*
		TransportationWark transportationWark = 
				new TransportationWark();
		transportationWark.move();
		*/
		
		GenericXmlApplicationContext ctx = 
				new GenericXmlApplicationContext("classpath:applicationContext.xml");
		
		TransportationWark transportationWark = 
				ctx.getBean("transportationWark", TransportationWark.class);
		
		transportationWark.move();
		
		ctx.close();
	}
	
}
