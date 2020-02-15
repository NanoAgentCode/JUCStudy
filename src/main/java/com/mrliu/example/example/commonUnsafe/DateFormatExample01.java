package com.mrliu.example.example.commonUnsafe;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mrliu.annoations.NotThreadSafe;
@NotThreadSafe//线程不安全
public class DateFormatExample01 {
	private static Logger logger=LoggerFactory.getLogger(StringExample01.class);
	public static int clientTotal=5000;
	public static int threadTotal=200;
	private static SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyyMMdd");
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
		//logger.info("size:{}",stringBuffer.length());
	}
	private static void update()
	{
		try {
			simpleDateFormat.parse("20180208");
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			logger.info("size:{}",e);
		}
	}
}
