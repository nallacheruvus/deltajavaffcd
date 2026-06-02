package co.sa.bqsec;

import java.util.concurrent.BlockingQueue;

import com.sa.db.Dishes;

public class BqConsumerDishes implements Runnable {
	protected BlockingQueue<Dishes> bQueuecons;
	public BqConsumerDishes(BlockingQueue<Dishes> bq) {
		this.bQueuecons=bq;
	}
	@Override
	public void run() {
		try {
			int a=0;
			while(a<11) {
				System.out.println(bQueuecons.take());
				a++;
			}
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
}
