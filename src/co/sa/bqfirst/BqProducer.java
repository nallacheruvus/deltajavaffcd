package co.sa.bqfirst;

import java.util.concurrent.BlockingQueue;

public class BqProducer implements Runnable {
	protected BlockingQueue<String> bQueue;

	public BqProducer(BlockingQueue<String> b) {
		this.bQueue=b;
	}
	
	@Override
	public void run() {
		try {
			Thread.sleep(5000);
			bQueue.put("This is a message from producer");
			Thread.sleep(4000);
			bQueue.put("James Watt invented the steam engine");
			Thread.sleep(3000);
			bQueue.put("Aryabhatta was famous Indian Astronomer");
			Thread.sleep(2000);
			bQueue.put("Varahimihira invented the square root methods");
			Thread.sleep(1000);
			bQueue.put("Mahavira was a great philosopher");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

}
