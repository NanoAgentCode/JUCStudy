package com.mrliu.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
public class CountExample {
	private  final static Logger logger = LoggerFactory.getLogger(CountExample.class);
	private static int threadTotal=200;
	private static int clientTotal=5000;
	private static long count=0;
	
	public static void main(String[] args) {
		ExecutorService exec = Executors.newCachedThreadPool();
		final Semaphore semaphore=new Semaphore(threadTotal);
		for (int i = 0; i < clientTotal; i++) {
			exec.execute(()->{
				try {
					semaphore.acquire();
					add();
					semaphore.release();
				} catch (Exception e) {
					// TODO: handle exception
					logger.error("message", e);

				}
			});
		}
		exec.shutdown();
		logger.info("count:{}",count);
	}

	private static void add() {
		// TODO Auto-generated method stub
		count++;
	}
}
