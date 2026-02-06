package com.optional;

import java.util.Optional;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class Test {
 
	public static void main(String[] args) {
		User user=new User(10, null);
		User user2=new User(20,null);
		
		
		Optional<String> result=user.getEmailById(10);
		result.ifPresentOrElse(e-> System.out.println(e),()->System.out.println("No Value"));
		
		//optional of
		Optional<String> of = Optional.of("FLM");
		System.out.println(of.get());
		
		//optional ofNullable
		    Optional<Object> ofNullable = Optional.ofNullable("Kalki");
		    ofNullable.ifPresent(s->System.out.println(s));
		    
		    Optional<String> optional=Optional.of("Fayaz");
		      Optional<Integer> length = optional.map(n-> n.length());
		      System.out.println(length.get());
		      
		      //With method reference
		      Optional<Integer> length2 = optional.map(String::length);
		      System.out.println(length2.get());
		
	}
}
