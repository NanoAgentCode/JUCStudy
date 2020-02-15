package com.mrliu.example.example.singleton;

import com.mrliu.annoations.ThreadSafe;

/**
 * 饿汉模式：单例实例在类装载时创建
 * 可能会有性能的问题
 * @author Mr.Liu
 */
@ThreadSafe
public class SingletonExample06 {
	//构造方法私有化
	private SingletonExample06(){}
	
	
	
	//单例对象
	private static SingletonExample06 instance=null;
	
	static {
		instance=new SingletonExample06();
	}
	//静态的工厂方法
	public static SingletonExample06 getInstance()
	{
		return instance;
	}
	public static void main(String[] args) {
		System.out.println(getInstance());
	}
}
