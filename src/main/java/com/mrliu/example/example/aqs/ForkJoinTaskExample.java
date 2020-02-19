package com.mrliu.example.example.aqs;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;
import java.util.concurrent.RecursiveTask;

public class ForkJoinTaskExample extends RecursiveTask<Integer>{

	public static final int threshold=2;
	private int start;
	private int end;
	
	public ForkJoinTaskExample(int start, int end) {
		this.start = start;
		this.end = end;
	}

	@Override
	protected Integer compute() {
		// TODO Auto-generated method stub
		int sum=0;
		boolean canCompute=(end-start)<=threshold;
		if (canCompute) {
			for (int i = start; i <=end; i++) {
				sum+=i;
			}
		}else {
			int middle=(start+end)/2;
			ForkJoinTaskExample leftTask=new ForkJoinTaskExample(start,middle);
			ForkJoinTaskExample rightTask=new ForkJoinTaskExample(middle+1,end);
			
			leftTask.fork();
			rightTask.fork();
			
			Integer leftResult = null;
		
			Integer RightResult = null;
			try {
				leftResult = leftTask.get();
				RightResult = rightTask.get();
			} catch (InterruptedException | ExecutionException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			sum=leftResult+RightResult;
		}
		
		return sum;
	}
	public static void main(String[] args) {
		ForkJoinPool forkJoinPool=new ForkJoinPool();
		
		ForkJoinTaskExample task=new ForkJoinTaskExample(1, 100);
		
		ForkJoinTask<Integer> submit = forkJoinPool.submit(task);
		
		try {
			System.out.println(submit.get());
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
