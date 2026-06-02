package co.sa.bqsec;

import java.util.List;
import java.util.concurrent.BlockingQueue;

import com.sa.db.DbCls;
import com.sa.db.Dishes;

public class BqProducerDishes implements Runnable {
	protected BlockingQueue<Dishes> bQueueprod;
	protected DbCls cls=new DbCls();
	public BqProducerDishes(BlockingQueue<Dishes> bq) {
		this.bQueueprod=bq;
	}
	
	@Override
	public void run() {
		List<Dishes> li=cls.retDish();
		int i=0;
		int[] arr1= {5000,4000,3000,2000,1000,5000,4000,3000,2000,1000};
		for(Dishes d:li) {
			try {
				Thread.sleep(arr1[i]);
				bQueueprod.put(d);
				i++;
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
