package com.mrliu.example.example.threadPool;

import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

public class ThreadPoolExample6 {
	
	public static void main(String[] args) {
		//ScheduledExecutorService executorService=Executors.newScheduledThreadPool(3);
		
		Timer timer=new Timer();
		timer.schedule(new TimerTask() {
			
			@Override
			public void run() {
				// TODO Auto-generated method stub
				System.out.println("hello world");
			}
		},new Date(),3000);
	}
}
