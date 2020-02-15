package com.mrliu.example.example.immutable;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;

public class ImmutableExample03 {
	private static final ImmutableList list=ImmutableList.of(1,2,3,4);
	private static final ImmutableSet set=ImmutableSet.copyOf(list);
	private static final ImmutableMap<Integer,Integer> map=ImmutableMap.of(1,2,3,4,5,6);
	private static final ImmutableMap<Integer,Integer> map2=ImmutableMap.<Integer,Integer>builder()
			.put(1, 2).put(3, 4).put(5, 6).build();

	public static void main(String[] args) {

		//list.add(4);  抛出异常
		//set.add(4);  //抛出异常
		//map2.put(1, 4);//抛出异常
		System.out.println(map2.get(3));
	}
}
