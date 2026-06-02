package co.sa.chm;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConHaMaCls {
	public static void main(String[] args) {
		ConcurrentHashMap<Integer, String> chm=new ConcurrentHashMap<>();
		chm.put(21, "Sankhya");
		chm.put(22, "Vaiseshika");
		chm.put(23, "Nyaya");
		chm.put(24, "Mimansa");
		for(Map.Entry<Integer, String> e:chm.entrySet()) {
			chm.put(25, "Shunyavada");
			System.out.println(e.getKey()+" "+e.getValue());
		}
	}
}
