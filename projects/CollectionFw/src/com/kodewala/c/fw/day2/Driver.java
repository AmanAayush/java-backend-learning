package com.kodewala.c.fw.day2;
import java.util.*;
public class Driver {
	public static void main(String[] args) {
		ArrayList<String> state =new ArrayList<String>();
		state.add("Tmail Nadu");
		state.add("West Bengal");
		state.add("Karnataka");
		state.add("CH");
		state.add("HR");
		state.add("Punajb");
		state.add("Maharastra");
		state.add("UP");
		state.add("Goa");
		state.add("Himachal Pradesh");
			System.out.println(state);
			
			state.add(3,"Assam");
			state.add(11,"BR");
			System.out.println(state);
		System.out.println(state.get(11));
		
		
	}

}
