package co.sa.bqfirst;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class MainBQSamp {
	public static void main(String[] args) {
		BlockingQueue<String> mQseries=new ArrayBlockingQueue<String>(4);
		BqProducer prod=new BqProducer(mQseries);
		BqConsumer cons=new BqConsumer(mQseries);
		Thread t1=new Thread(prod);
		Thread t2=new Thread(cons);
		t1.start();
		t2.start();
	}
}
