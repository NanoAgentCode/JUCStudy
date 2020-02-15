package com.mrliu.example.example.singleton;

import com.mrliu.annoations.ThreadSafe;

/**
 * 懒汉模式-->双层同步锁单例模式
 * 单例实例在第一次使用时创建
 * @author Mr.Liu
 */
@ThreadSafe
public class SingletonExample05 {
	//构造方法私有化
	private SingletonExample05(){}
	//实例化的过程
	//1.memory=allocate();分配对象的内存空间
	//2.ctorInstance(); 初始化对象
	//3.instance=memory 设置instance指向刚分配的内存
	
	//JVM和CPU优化，发生了指令重排
	//1.memory=allocate();分配对象的内存空间
	//3.instance=memory 设置instance指向刚分配的内存
	//2.ctorInstance(); 初始化对象
	
		
	//单例对象volatile+双重检测机制 限制指令重排
	private volatile static SingletonExample05 instance=null;
	//静态的工厂方法
	public static SingletonExample05 getInstance()
	{
		if (instance==null) {//双重检测机制
			synchronized (SingletonExample05.class) 
			{
				if (instance==null) {
					instance=new SingletonExample05();
				}
			}
			
		}
		return instance;
	}
}
