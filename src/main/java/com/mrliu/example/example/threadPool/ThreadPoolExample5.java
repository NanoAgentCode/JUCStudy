package com.mrliu.example.example.threadPool;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ThreadPoolExample5 {
	
	public static void main(String[] args) {
		ScheduledExecutorService executorService=Executors.newScheduledThreadPool(3);
		
		executorService.scheduleAtFixedRate(new Runnable() {
			
			@Override
			public void run() {
				System.out.println("scheduleAtFixedRate");
			}
		}, 1, 3, TimeUnit.SECONDS);
	}
}
