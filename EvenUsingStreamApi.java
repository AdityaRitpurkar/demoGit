package SteamApi;

import java.util.List;
import java.util.stream.Stream;

public class EvenUsingStreamApi {
	
	public static void main(String []args) {
		
		List<Integer> nums =List.of(45,12,34,11,46,89,87,14);
		Stream<Integer> stream = nums.stream();
		stream.filter(n -> n%2==0).forEach(System.out::println);
		
		System.out.println("___________________assigment2_________________________________");
		
		List<String> string =List.of("aditya","aman","tejas","meet");
		Stream<String> stm = string.stream();
		stm.map(String::toUpperCase).forEach(System.out::println);
		
		System.out.println("___________________assigment3_________________________________");
		
		List<Integer> n =List.of(3,4,5,6,7,8,9,10);
		Stream<Integer> st = n.stream();
		System.out.println(st.filter(a-> a>5).findFirst().get());  
		System.out.println("___________________assigment4_________________________________");
		
		List<Integer> n2 =List.of(3,14,45,6,71,8,99,10);
		Stream<Integer> intStr = n2.stream();
		intStr.sorted().forEach(System.out::println);
		
		System.out.println("___________________assigment5_________________________________");
		List<Integer> n3 =List.of(3,14,45,6,71,8,99,10);
		Stream<Integer> strm = n3.stream();
		System.out.println(strm.reduce((a,b) ->a+b).get());
		
		System.out.println("___________________assigment6_________________________________");
		
		List<String> string2 =List.of("aditya","aman","tejas","meet","ajay");
		Stream<String> strm2 = string2.stream();
		long result = strm2.filter(s -> s.startsWith("a")).count();
		System.out.println("coutn of letter with  a :"+result);
		System.out.println("___________________assigment7_________________________________");
		
		List<Integer> n4 =List.of(3,14,45,6,71,8,99,10);
		Stream<Integer> intStr3 = n4.stream();
		intStr3.sorted((a,b) -> b-a).forEach(System.out::println);
		
		
		System.out.println("___________________assigment8_________________________________");
		List<Integer> n5 =List.of(3,14,45,6,71,8,99,10);
		Stream<Integer> intStr4 = n5.stream();
		System.out.println(intStr4.sorted((a,b) -> b-a).skip(1).findFirst().get());
	
	}
}
