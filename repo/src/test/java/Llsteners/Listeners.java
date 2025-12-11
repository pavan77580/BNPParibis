package Llsteners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
 String TestName=result.getTestContext().getName()+" "+result.getName();
 
 System.out.println(TestName+"Test Started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		 String TestName=result.getTestContext().getName()+" "+result.getName();
		 
		 System.out.println(TestName+"Test has Successed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		 String TestName=result.getTestContext().getName()+" "+result.getName();
		 
		 System.out.println(TestName+"Test Got Failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		 String TestName=result.getTestContext().getName()+" "+result.getName();
		 
		 System.out.println(TestName+"Test Got Skipped");
	}

	@Override
	public void onStart(ITestContext context) {
		 String TestName=context.getName();
		 
		 System.out.println("Test  On Start");
	}

	@Override
	public void onFinish(ITestContext context) {
		
		 String TestName=context.getName();
		 System.out.println(TestName+"Test Started");
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
