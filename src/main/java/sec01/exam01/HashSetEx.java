package sec01.exam01;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetEx {

	public static void main(String[] args) {
		Set<String> list = new HashSet<String>();

		
		list.add("Java");             // String 객체를 저장
		list.add("JDBC");
		list.add("Servlet/JSP");
		list.add("Java");   
		list.add("iBATIS");
		
		int size = list.size();                  // 저장된 총 객체 수 얻기
		System.err.println("총 객체 수: " + size);
		System.out.println();
		
		Iterator<String> it = list.iterator();  // 반복자
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		for(String str : list) {
			System.out.println(str);
		}
	}

}
