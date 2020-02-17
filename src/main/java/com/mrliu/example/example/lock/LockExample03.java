package com.mrliu.example.example.lock;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class LockExample03 {
	private static Logger logger=LoggerFactory.getLogger(LockExample03.class);
	
	public  final  Map<String,Data>map=new TreeMap<>();
	
	private final ReentrantReadWriteLock lock=new ReentrantReadWriteLock();
	
	private final Lock readLock=lock.readLock();
	
	private final Lock writeLock=lock.writeLock();
	
	public Data get(String key) {
		readLock.lock();
		try {
			return map.get(key);
		}finally {
			readLock.unlock();
		}
	}
	public Set<String> getAllKeys() {
		readLock.lock();
		try {
			return map.keySet();
		}finally {
			readLock.unlock();
		}
	}
	public Data put(String key,Data value) {
		writeLock.lock();
		try {
			return map.put(key, value);
		}finally {
			readLock.unlock();
		}
	}
	class Data{
		
	}
}
