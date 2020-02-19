package com.mrliu.example.example.aqs;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class FutureTaskExample {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		FutureTask<String>futureTask=new FutureTask<String>(new Callable<String>() {

			@Override
			public String call() throws Exception {
				System.out.println("do Something in call");
				Thread.sleep(5000);
				return "hello world";
			}
		});
		new Thread(futureTask).start();
		System.out.println("do something in main");
		Thread.sleep(1000);
		String string = futureTask.get();
		System.out.println(string);
	}
}
