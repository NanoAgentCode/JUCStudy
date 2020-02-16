package com.mrliu.example.example.syncContainer;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.common.collect.Maps;
import com.mrliu.annoations.ThreadSafe;
@ThreadSafe
public class CollectionsExample03 {
	private static Logger logger=LoggerFactory.getLogger(CollectionsExample03.class);
	
	public static int clientTotal=5000;
	public static int threadTotal=200;
	public static Map<Integer,Integer>map=Collections.synchronizedMap(Maps.newHashMap());
	
	public static void main(String[] args) throws InterruptedException {
		//1.定义线程池
		ExecutorService executorService=Executors.newCachedThreadPool();
		//2.定义信号量
		final Semaphore semaphore=new Semaphore(threadTotal);
		//3.定义计数器
		final CountDownLatch countDownLatch=new CountDownLatch(clientTotal);
		//4.放入请求
		for (int i = 0; i < clientTotal; i++) {
			final int count=i;
			executorService.execute(()->{
				try {
					semaphore.acquire();
					update(count);
					semaphore.release();
					
				} catch (Exception e) {				
					logger.error("message",e);
				}
				countDownLatch.countDown();	
			});
			
		}
		countDownLatch.await();
		executorService.shutdown();
		logger.info("size:{}",map.size());
	}


	private static void update(int i ) {
		// TODO Auto-generated method stub
		map.put(i, i);
	}
}
