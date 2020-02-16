package com.mrliu.example.example.syncContainer;

import java.util.Iterator;
import java.util.Vector;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mrliu.annoations.ThreadSafe;
@ThreadSafe
public class VectorExample03 {
	private static Logger logger=LoggerFactory.getLogger(VectorExample03.class);
	
	private static void test1(Vector<Integer>v1)
	{
		for (Integer i : v1) {
			if (i.equals(3)) {
				v1.remove(i);
			}
		}
	}
	private static void test2(Vector<Integer>v1)
	{
		Iterator<Integer>iterator=v1.iterator();
		while (iterator.hasNext()) {
			Integer i = iterator.next();
			if (i.equals(3)) {
				v1.remove(i);
			}
		}
	}
	private static void test3(Vector<Integer>v1)
	{
		for (int i = 0; i < v1.size(); i++) {
			if (v1.get(i).equals(3)) {
				v1.remove(i);
			}
			
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		Vector<Integer>vector=new Vector<Integer>();
		vector.add(1);
		vector.add(2);
		vector.add(3);
		test3(vector);
	}

}
