package com.mrliu.example.example.publish;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mrliu.annoations.NotThreadSafe;
@NotThreadSafe
public class Escape {
	private static Logger logger=LoggerFactory.getLogger(UnsafePublish.class);

	private static int thisCanBeEscape=0;
	public Escape()
	{
		new InnerClass();
	}
	private static class InnerClass{
		public InnerClass() {
			logger.info("{}",Escape.thisCanBeEscape);
		}
		public static void main(String[] args) {
			new Escape();
		}
	}
}
