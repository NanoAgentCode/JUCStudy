package com.mrliu.example.example.singleton;

import com.mrliu.annoations.NotThreadSafe;

/**
 * 懒汉模式：单例实例在第一次使用时创建
 * @author Mr.Liu
 */
@NotThreadSafe
public class SingletonExample01 {
	//构造方法私有化
	private SingletonExample01(){}
	//单例对象
	private static SingletonExample01 instance=null;
	//静态的工厂方法
	public static SingletonExample01 getInstance()
	{
		if (instance==null) {
			instance=new SingletonExample01();
		}
		return instance;
	}
}
