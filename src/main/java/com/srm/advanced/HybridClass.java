package com.srm.advanced;

import org.testng.annotations.Test;

public class HybridClass {
   public static void main(String[] args) {
	System.out.println("Hii i am From Java Environment");
}
   
   @Test
   public void main1()
   {
	System.out.println("Hii i am from TestNG Environment ");   
   }
}
