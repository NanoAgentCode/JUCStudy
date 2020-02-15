package com.mrliu.example.example.singleton;

import com.mrliu.annoations.Recommend;
import com.mrliu.annoations.ThreadSafe;
/**
 *枚举模式：最安全、最推荐
 * @author Mr.Liu
 *
 */
@ThreadSafe
@Recommend
public class SingletonExample07 {

	private SingletonExample07() {}
	//JVM保证这个方法绝对只会调用一次
	public static SingletonExample07 getInstance()
	{
		return Singleton.INSTANCE.getInstance();
	}
	private enum Singleton{
		INSTANCE;
		private SingletonExample07 singleton;
		private Singleton() {
			// TODO Auto-generated constructor stub
			singleton=new SingletonExample07();
		}
		public SingletonExample07 getInstance()
		{
			return singleton;
		}
	}
}
