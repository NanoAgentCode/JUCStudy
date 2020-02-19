package com.mrliu.example.example.aqs;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureExample {

	static class MyCallable implements Callable<String>{

		@Override
		public String call() throws Exception {
			System.out.println("do Something in call");
			Thread.sleep(5000);
			return "hello world";
		}
		
	}
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		ExecutorService executorService = Executors.newCachedThreadPool();
		Future<String> future = executorService.submit(new MyCallable());
		System.out.println("do something in main");
		
		Thread.sleep(1000);
		String string = future.get();
		System.out.println(string);
	}
}
