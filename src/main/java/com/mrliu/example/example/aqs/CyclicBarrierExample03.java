package com.mrliu.example.example.aqs;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CyclicBarrierExample03 {

	private static CyclicBarrier cyclicBarrier=new CyclicBarrier(5,()->{
		System.out.println("hello");
	});
	
	public static void main(String[] args) throws InterruptedException {
		
		ExecutorService executorService=Executors.newCachedThreadPool();
				
		for (int i = 0; i < 10; i++) {
			final int threadNum=i;
			Thread.sleep(1000);
			executorService.execute(()->{
				try {
					race(threadNum);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					System.out.println(e);
				}
				
			});
		}
		executorService.shutdown();
	}
	private static void race(int i ) throws InterruptedException, BrokenBarrierException
	{
		Thread.sleep(1000);
		System.out.println("ready:"+i);
		cyclicBarrier.await();
		System.out.println("continue:"+i);
	}
}
