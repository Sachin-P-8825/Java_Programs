package mypackage;

public class PracticeLoop2 {
	public static void main(String[] args) {

		// 1. Print numbers from 1 to 50 but stop when number becomes 25
		System.out.println("Question 1");
		for(int i=1; i<=50; i++) {
			if(i==25) {
				break;
			}
			System.out.println(i);
		}

		
		// 2. Print even numbers from 1 to 100 but stop when you get first odd number
		System.out.println("Question 2");
		for(int i=2; i<=100; i+=2) {
			if(i%2!=0) {
				break;
			}
			System.out.println(i);
		}

		
		// 3. Print table of 9 but stop when product becomes more than 50
		System.out.println("Question 3");
		for(int i=1; i<=10; i++) {
			int product = 9 * i;

			if(product > 50) {
				break;
			}

			System.out.println("9 x " + i + " = " + product);
		}

		
		// 4. Print numbers from 1 to 50 but skip numbers divisible by 7
		System.out.println("Question 4");
		for(int i=1; i<=50; i++) {

			if(i%7==0) {
				continue;
			}

			System.out.println(i);
		}

		
		// 5. Print numbers from 1 to 100 but skip numbers ending with digit 5
		System.out.println("Question 5");
		for(int i=1; i<=100; i++) {

			if(i%10==5) {
				continue;
			}

			System.out.println(i);
		}

		
		// 6. Print characters from 'A' to 'Z' but skip vowels
		System.out.println("Question 6");
		for(char ch='A'; ch<='Z'; ch++) {

			if(ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') {
				continue;
			}

			System.out.println(ch);
		}
	}
}