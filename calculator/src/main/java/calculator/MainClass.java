package calculator;

import org.springframework.context.support.GenericXmlApplicationContext;

public class MainClass {

	public static void main(String[] args) {
		
		GenericXmlApplicationContext ctx =
				new GenericXmlApplicationContext("classpath:appCtx.xml");

		CalAssembler assembler = ctx.getBean("calAssembler", CalAssembler.class);
		assembler.assemble();
		
		ctx.close();
	}
	
}
