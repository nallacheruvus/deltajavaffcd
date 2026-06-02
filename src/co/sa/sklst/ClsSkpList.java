package co.sa.sklst;

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

public class ClsSkpList {

	public static void main(String[] args) {
		ConcurrentNavigableMap chm=new ConcurrentSkipListMap();
		chm.put(121, "Sankhya");
		chm.put(222, "Vaiseshika");
		chm.put(231, "Nyaya");
		chm.put(214, "Mimansa");
		System.out.println(chm.ceilingEntry(121));
		System.out.println("_".repeat(30));
		NavigableSet set=chm.descendingKeySet();
		Iterator itr=set.iterator();
		while(itr.hasNext()) {
			var aab=itr.next();
			System.out.println(aab+" "+chm.get(aab));
		}
		System.out.println("_".repeat(30));
		System.out.println(chm.firstEntry());
		System.out.println(chm.lastEntry());
		System.out.println("_".repeat(30));
		System.out.println(chm.pollFirstEntry());
		System.out.println("_".repeat(30));
		System.out.println(chm.firstEntry());
		System.out.println("_".repeat(30));
		System.out.println(chm.pollLastEntry());
		System.out.println("&&&&&");
		System.out.println(chm.lastEntry());
	}
}
