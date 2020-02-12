package com.mrliu.example;

import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.common.collect.Maps;

public class MapExample {
	private static Map<Integer,Integer>map=Maps.newHashMap();
	private  final static Logger logger = LoggerFactory.getLogger(CountExample.class);
	private static int threadTotal=200;
	private static int clientTotal=5000;
	public static void main(String[] args) {
		ExecutorService exec = Executors.newCachedThreadPool();
		final Semaphore semaphore=new Semaphore(threadTotal);
		for (int i = 0; i < clientTotal; i++) {
			final int threadNum=i;
			exec.execute(()->{
				
				try {
					semaphore.acquire();
					func(threadNum);
					semaphore.release();
				} catch (Exception e) {
					// TODO: handle exception
					logger.error(e.toString());
				}
			});
		}
		exec.shutdown();
		logger.info("count:{}",map.size());
	}
	private static void func(int num) {
		// TODO Auto-generated method stub
		map.put(num, num);
	}
}
