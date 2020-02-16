package com.mrliu.example.example.syncContainer;

import java.util.Vector;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mrliu.annoations.ThreadSafe;
@ThreadSafe
public class VectorExample02 {
	private static Logger logger=LoggerFactory.getLogger(VectorExample02.class);
	public static Vector<Integer>vector=new Vector<Integer>();
	
	public static void main(String[] args) throws InterruptedException {
		while (true) {
			for (int i = 0; i < 10; i++) {
				vector.add(i);
			}
			Thread thread1=new Thread() {
				@Override
				public void run() {
					// TODO Auto-generated method stub
					for (int i = 0; i < vector.size(); i++) {
						vector.remove(i);
					}
				}
			};
			Thread thread2=new Thread() {
				@Override
				public void run() {
					// TODO Auto-generated method stub
					for (int i = 0; i < vector.size(); i++) {
						vector.get(i);
					}
				}
			};
			thread1.start();
			thread2.start();
		}
		}
}
