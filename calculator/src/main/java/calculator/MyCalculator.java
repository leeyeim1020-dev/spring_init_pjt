package calculator;

public class MyCalculator {

	public void calculate(int firstNum, int secondNum, ICalculator iCalculator) {
		
		int result = iCalculator.doOperation(firstNum, secondNum);
		System.out.println("result" + result);
		
	}
}
