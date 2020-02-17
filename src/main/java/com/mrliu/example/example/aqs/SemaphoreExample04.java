package com.mrliu.example.example.aqs;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class SemaphoreExample04 {

	private static final int threadCount=200;
	
	public static void main(String[] args) throws InterruptedException {
		
		ExecutorService executorService=Executors.newCachedThreadPool();
		
		final Semaphore semaphore=new Semaphore(3);
		for (int i = 0; i < threadCount; i++) {
			
			final int threadNum=i;
			executorService.execute(()->{
				
				try {
					if (semaphore.tryAcquire(5000,TimeUnit.MILLISECONDS)) {
						test(threadNum);
						semaphore.release();
					}
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
		
		}
		executorService.shutdown();
	}
	private static void test(int threadNum) throws InterruptedException
	{
		System.out.println(threadNum);
		Thread.sleep(1000);
	}
}
