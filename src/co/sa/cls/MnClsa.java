package co.sa.cls;

import java.util.HashMap;

public class MnClsa {
	public static void main(String[] args) {
		HashMap<Integer, String> hm=new HashMap<Integer, String>();
		hm.put(21, "Sangeeta");
		hm.put(22, "Geeta");
		var itr=hm.entrySet().iterator();
		while(itr.hasNext()) {
			hm.put(24, "Jayesh");
			System.out.println(itr.next());
		}
	}
}
