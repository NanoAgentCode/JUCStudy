package com.mrliu.example.example.publish;

import java.util.Arrays;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mrliu.annoations.NotThreadSafe;
@NotThreadSafe
public class UnsafePublish {
	private static Logger logger=LoggerFactory.getLogger(UnsafePublish.class);
	private String[] status= {"a","b","c"};
	public String[] getStatus()
	{
		return status;
	}
	public static void main(String[] args) {
		UnsafePublish unsafePublish=new UnsafePublish();
		logger.info("{}",Arrays.toString(unsafePublish.getStatus()));
		
		unsafePublish.getStatus()[0]="d";
		logger.info("{}",Arrays.toString(unsafePublish.getStatus()));

	}
}
