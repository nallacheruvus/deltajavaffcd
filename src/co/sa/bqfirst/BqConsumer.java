package co.sa.bqfirst;

import java.util.concurrent.BlockingQueue;

public class BqConsumer implements Runnable {
	protected BlockingQueue<String> bQueuecons;

	public BqConsumer(BlockingQueue<String> b) {
		this.bQueuecons=b;
	}
	
	@Override
	public void run() {
		for (int i = 0; i < 5; i++) {
			try {
				System.out.println(bQueuecons.take());
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
