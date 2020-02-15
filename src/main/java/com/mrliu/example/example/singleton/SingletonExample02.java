package com.mrliu.example.example.singleton;

import com.mrliu.annoations.ThreadSafe;

/**
 * 饿汉模式：单例实例在类装载时创建
 * 可能会有性能的问题
 * @author Mr.Liu
 */
@ThreadSafe
public class SingletonExample02 {
	//构造方法私有化
	private SingletonExample02(){}
	//单例对象
	private static SingletonExample02 instance=new SingletonExample02();
	//静态的工厂方法
	public static SingletonExample02 getInstance()
	{
		return instance;
	}
}
