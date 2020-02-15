package com.mrliu.example.example.immutable;

import java.util.Collections;
import java.util.Map;

import com.google.common.collect.Maps;
import com.mrliu.annoations.ThreadSafe;
@ThreadSafe
public class ImmutableExample02 {
	private static Map<Integer, Integer>map=Maps.newHashMap();
	
	static {
		map.put(1,2);
		map.put(3,4);
		map.put(5,6);
		map=Collections.unmodifiableMap(map);
	}
	public static void main(String[] args) {

		map.put(1, 3);
		System.out.println(map.toString());
	}
}
