package com.mrliu.example.example.atomic;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mrliu.annoations.ThreadSafe;


@ThreadSafe
public class AtomicExample06{
	private static Logger logger=LoggerFactory.getLogger(AtomicExample06.class);
	
	private static AtomicBoolean isHappend=new AtomicBoolean();
	public static int clientTotal=5000;
	public static int threadTotal=50;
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
							test();
							semaphore.release();
							
						} catch (Exception e) {				
							logger.error("message",e);
						}
						countDownLatch.countDown();	
					});
					
				}
				countDownLatch.await();
				executorService.shutdown();
				logger.info("isHappend:{}",isHappend);
			}
	
	private static void test()
	{
		if (isHappend.compareAndSet(false, true)) {
			logger.info("execute ");
		}
	}
}
