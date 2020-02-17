package com.mrliu.example.example.lock;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mrliu.annoations.NotThreadSafe;


@NotThreadSafe
public class LockExample02 {
	private static Logger logger=LoggerFactory.getLogger(LockExample02.class);
	
	public static int clientTotal=5000;
	public static int threadTotal=50;
	public static int count=0;
	
	private final static Lock lock=new ReentrantLock();
	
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
					add();
					semaphore.release();
					
				} catch (Exception e) {				
					logger.error("message",e);
				}
				countDownLatch.countDown();	
			});
			
		}
		countDownLatch.await();
		executorService.shutdown();
		logger.info("count:{}",count);
	}


	private  static void add() {
		// TODO Auto-generated method stub
		lock.lock();
		try {
			count++;
		} finally {
			lock.unlock();
		}
	}
}
