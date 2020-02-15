package com.mrliu.example.example.atomic;

import java.util.concurrent.atomic.AtomicReference;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mrliu.annoations.ThreadSafe;


@ThreadSafe
public class AtomicExample04{
	
	private static AtomicReference<Integer> count=new AtomicReference<Integer>(0);
	private static Logger logger=LoggerFactory.getLogger(AtomicExample04.class);
	public static void main(String[] args) {
		count.compareAndSet(0, 2);
		count.compareAndSet(0, 1);
		count.compareAndSet(1, 3);
		count.compareAndSet(2, 4);
		count.compareAndSet(3, 5);
		logger.info("count:{}",count.get());
	}
}
