package com.mrliu.example.example.atomic;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mrliu.annoations.ThreadSafe;


@ThreadSafe
public class AtomicExample05{
	private static Logger logger=LoggerFactory.getLogger(AtomicExample05.class);
	private static AtomicIntegerFieldUpdater<AtomicExample05>updater=AtomicIntegerFieldUpdater.newUpdater(AtomicExample05.class, "count");
	public volatile int count=100;
	
	public int getCount() {
		return count;
	}
	
	public static void main(String[] args) {
		AtomicExample05 example05=new AtomicExample05();
		if (updater.compareAndSet(example05, 100, 120)) {
			logger.info("update success  1,{}",example05.getCount());
		}
		if (updater.compareAndSet(example05, 100, 120)) {
			logger.info("update success  2,{}",example05.getCount());
		}else {
			logger.info("update failed  3,{}",example05.getCount());
		}
	}
}
