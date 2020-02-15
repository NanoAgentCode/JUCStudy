package com.mrliu.example.example.commonUnsafe;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mrliu.annoations.NotThreadSafe;
@NotThreadSafe
public class StringExample01 {
	private static Logger logger=LoggerFactory.getLogger(StringExample01.class);
	
	public static int clientTotal=5000;
	public static int threadTotal=200;
	public static StringBuilder stringBuilder=new StringBuilder();
	
	
	public static void main(String[] args) throws InterruptedException {
		//1.定义线程池
		ExecutorService executorService=Executors.newCachedThreadPool();
		//2.定义信号量
		final Semaphore semaphore=new Semaphore(threadTotal);
		//3.定义计数器
		final CountDownLatch countDownLatch=new CountDownLatch(clientTotal);
		//4.放入请求
		for (int i = 0; i < clientTotal; i++) {
			executorService.execute(()->{
				try {
					semaphore.acquire();
					update();
					semaphore.release();
					
				} catch (Exception e) {				
					logger.error("message",e);
				}
				countDownLatch.countDown();	
			});
			
		}
		countDownLatch.await();
		executorService.shutdown();
		logger.info("size:{}",stringBuilder.length());
	}


	private static void update() {
		// TODO Auto-generated method stub
		stringBuilder.append("1");
	}
}
