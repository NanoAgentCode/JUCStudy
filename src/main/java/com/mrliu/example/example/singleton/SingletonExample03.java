package com.mrliu.example.example.singleton;

/**
 * 懒汉模式：单例实例在第一次使用时创建
 * @author Mr.Liu
 */
public class SingletonExample03 {
	//构造方法私有化
	private SingletonExample03(){}
	//单例对象
	private static SingletonExample03 instance=null;
	//静态的工厂方法
	//性能开销提高
	public synchronized static SingletonExample03 getInstance()
	{
		if (instance==null) {
			instance=new SingletonExample03();
		}
		return instance;
	}
}
