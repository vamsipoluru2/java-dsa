package com.java.learning;

public class ReverseString {

	public String reverseString(String str) {
		        // Convert String into character array
		        char[] charArray = str.toCharArray();

		        int left = 0;
		        int right = charArray.length - 1;

		        // Swap characters until both pointers meet
		        while (left < right) {
		            char temp = charArray[left];
		            charArray[left] = charArray[right];
		            charArray[right] = temp;
		            left++;
		            right--;
		        }

		        // Convert character array back into String
		        return new String(charArray);
		    }

	}
