package com.mrliu.example.example.singleton;

import com.mrliu.annoations.NotThreadSafe;

/**
 * 懒汉模式-->双层同步锁单例模式
 * 单例实例在第一次使用时创建
 * @author Mr.Liu
 */
@NotThreadSafe
public class SingletonExample04 {
	//构造方法私有化
	private SingletonExample04(){}
	//实例化的过程
	//1.memory=allocate();分配对象的内存空间
	//2.ctorInstance(); 初始化对象
	//3.instance=memory 设置instance指向刚分配的内存
	
	//JVM和CPU优化，发生了指令重排
	//1.memory=allocate();分配对象的内存空间
	//3.instance=memory 设置instance指向刚分配的内存
	//2.ctorInstance(); 初始化对象
	
		
	//单例对象
	private static SingletonExample04 instance=null;
	//静态的工厂方法
	public static SingletonExample04 getInstance()
	{
		if (instance==null) {//双层检查机制
			synchronized (SingletonExample04.class) 
			{
				if (instance==null) {
					instance=new SingletonExample04();
				}
			}
			
		}
		return instance;
	}
}
