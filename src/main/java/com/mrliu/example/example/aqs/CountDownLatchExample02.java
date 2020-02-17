package com.mrliu.example.example.aqs;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class CountDownLatchExample02 {

	private static final int threadCount=200;
	
	public static void main(String[] args) throws InterruptedException {
		
		ExecutorService executorService=Executors.newCachedThreadPool();
		
		final CountDownLatch countDownLatch=new CountDownLatch(threadCount);
		
		for (int i = 0; i < threadCount; i++) {
			
			final int threadNum=i;
			
			executorService.execute(()->{
				
				try {
					test(threadNum);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}finally {
					countDownLatch.countDown();
				}
			});
		
		}
		countDownLatch.await(10,TimeUnit.MILLISECONDS);
		System.out.println("finish");
		executorService.shutdown();
	}
	private static void test(int threadNum) throws InterruptedException
	{
		Thread.sleep(1);
		//Thread.sleep(100);
		System.out.println(threadNum);
		//Thread.sleep(100);
	}
}
