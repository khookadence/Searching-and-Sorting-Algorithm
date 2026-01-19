import java.util.Scanner;

public class SearchingAndSortingAlgorithm {
	
	//a package is white and when you put something in it, it will turn brown
	
	public static void populateSequentially(int[] manta) {
		for(int x = 0; x < 100; x ++) {
			manta[x] = x + 1;
		}
	}
	
	public static void populateRandomly(int[] manta) {
		for(int x = 0; x < 100; x ++) {
			int number = (int)(Math.random()*(100-1+1)+1);
			manta[x] = number;
		}
	}
	
	
	public static boolean sorted(int[]manta) {
		boolean sorted = true;
		
		for(int x = 0; x < 99; x ++) {
			if(manta[x] > manta[x + 1]) {
				sorted = false;
			}
		}
		return sorted;		
	}
	
	public static void display(int[] manta) {
		//either code works
		
//		for(int x = 0; x < 100; x ++) {
//			if((x+1) % 10 != 0){
//				if(manta[x] < 10)
//					System.out.print(manta[x] + "   ");
//				else if(manta[x] >= 10 && manta[x] < 100)
//					System.out.print(manta[x] + "  ");
//				else if(manta[x] >= 100)
//					System.out.print(manta[x] + " ");
//			}
//			
//			else
//				System.out.println(manta[x] + "  ");
//				
//		}

		
		for(int x = 0; x < 10; x ++) {
			for(int y = 0; y < 10; y ++) {
				if(manta[x*10 + y] < 10)
					System.out.print(manta[x * 10 + y] + "   ");
				else if(manta[x * 10 + y] >= 10 && manta[x * 10 + y] < 100)
					System.out.print(manta[x * 10 + y] + "  ");
				else if(manta[x * 10 + y] >= 100)
					System.out.print(manta[x * 10 + y] + " ");
			}
			
			System.out.println();
		}
		
		System.out.println();
	}
	
	public static void shuffle(int[] manta) {
		int temporary = 0;
		
		for(int x = 0; x < 100; x ++) {
			int number = (int)(Math.random()*99 + 0);
			temporary = manta[x];
			manta[x] = manta[number];
			manta[number] = temporary;
		}
	}
	
	public static void linearSearch(int[] manta, int number) {
		boolean presence = false;
		for(int x = 0; x < manta.length; x ++) {
			if(manta[x] == number) {
				System.out.println("The number " + number + " can be found at index: " + x);
				presence = true;
				break;
			}		
		}
		if(presence == false)
			System.out.println("The number isn't in the array.");
	}
	
	public static void binarySearch(int[] manta, int number) {
		int lowerBoundary = 0, upperBoundary = manta.length - 1;
		boolean presence = false, firstOccurrence = false;
		
		while((lowerBoundary + upperBoundary) / 2 > 1) {
			int middle = (lowerBoundary + upperBoundary) / 2;
			
			if(manta[lowerBoundary] == number) {
				System.out.println("The number " + number + " can be found at index: " + lowerBoundary);
				presence = true;
				break;
			}
			if(manta[upperBoundary] == number) {
				System.out.println("The number " + number + " can be found at index: " + upperBoundary);
				presence = true;
				break;
			}
			
			if(manta[middle] == number) {
				while(firstOccurrence == false) {
					if(manta[middle - 1] == number) {
						middle --;
						firstOccurrence = true;
					}						
				}
				presence = true;
				System.out.println("The number " + number + " can be found at index: " + middle);
				break;
			}
			
			else {
				if(number > manta[middle]) { //if the number is to the right of the middle, middle becomes new lower boundary
					lowerBoundary = middle;
				}
				
				else if(number < manta[middle]) { //if number is to the left of middle, middle becomes new upper boundary
					upperBoundary = middle;
				}				
			}
		}
		
		if(presence == false)
			System.out.println("The number isn't in the array. ");
		
	}
	
	public static void bubbleSort(int[] manta) {
		
		//UNSTABLE BUBBLE SORT
		
		/*
		int temp = 0;
		
		for(int x = 0; x < manta.length - 1; x ++) {
			for(int y = x + 1; y < manta.length; y ++) {
				if(manta[x] > manta[y]) {
					temp = manta[x];
					manta[x] = manta[y];
					manta[y] = temp;
				}
			}
		}
		*/
		
		//STABLE BUBBLE SORT
		int temp = 0;
		for(int y = manta.length - 1; y > 0; y --) {
			for(int x = 0; x < y; x ++) {
				if(manta[x] > manta[x + 1]) {
					temp = manta[x];
					manta[x] = manta[x+1];
					manta[x+1] = temp;
				}
			}
		}
		
		
	}
	
	public static void selectionSort(int[]manta) {
		//selection is based off of bubble sort
		//stable 
		
		int temp = 0, index = 0;
		
		for(int x = 0; x < manta.length - 1; x ++) {
			int min = manta[x];
			index = x;
			
			for(int y = x; y < manta.length; y ++) {
				if(manta[y] < min) {
					min = manta[y];
					index = y;
				}
			}
			
			temp = manta[x];
			manta[x] = min;
			manta[index] = temp;
		}
	}
	
	public static void insertionSort(int[] manta) {
		//stable
		
		for(int x = 1; x < manta.length; x++) {
			int min = manta[x];
			int y = x - 1;
			
			if(manta[y] > min) {
				while(y >= 0 && manta[y] > min) {
					manta[y+1] = manta[y];
					y--;
				}				
			}	
			manta[y + 1] = min;		
		}
	}
	
	public static int digitAt(int number, int place) {
		number = (int)(number/Math.pow(10, place));
		return number%10;
	}
	
	public static void radixSort(int[] manta) {
		int [] copy = new int[100];
		int y = 0;
		
		for(int placeValue = 0; placeValue < 3; placeValue++) {
			for(int digit = 0; digit < 10; digit++) {		
				for(int x = 0; x < manta.length; x ++) {
					if(digitAt(manta[x], placeValue) == digit) {						
						copy[y] = manta[x];
						y++;
					}
				}	
			}
			y = 0;
			manta = copy;
			copy = new int[100];
			display(manta);
		}
		manta = copy;
			
	}
	
	public static void quickSort(int[] manta, int start, int end) {
		// Quick Sort is the fastest of all the sorts, but it's unstable
		int LS = start;
		int RS = end;
		int pivot = LS;
		
		while(LS < RS) {
			while(manta[RS] >= manta[LS] && RS > LS) {
				RS--;
			}
			int temp = manta[RS];
			manta[RS] = manta[LS];
			manta[LS] = temp;
			
			while(manta[LS] <= manta[RS] && LS < RS) {
				LS++;
			}
			temp = manta[RS];
			manta[RS] = manta[LS];
			manta[LS] = temp;
		}
		if(LS - start > 1)
			quickSort(manta, start, LS-1);
		if(end - LS > 1)
			quickSort(manta, RS + 1, end);
		
	}
	
	public static void mergeSort(int[] manta) {
		int[]copy = new int[manta.length];
		mergeSort(manta, copy, 0, manta.length-1);
	}
	
	public static void mergeSort(int[] manta, int[] copy, int start, int end) {
		//2nd fastest sort (after quick sort) and it's stable
//		int middle = (start + end)/2;
//		int x = start;
//		int y = middle + 1;
//		int index = start;
//		
//		if((middle - start) >= 1)
//			mergeSort(manta, copy, start, middle);
//		if(end - (middle + 1) >= 1)
//			mergeSort(manta, copy, middle + 1, end);
//		
//		while(x < middle + 1 && y < end) {
//			if(manta[x] <= manta[y]) {
//				copy[index] = manta[x];
//				index++;
//				x++;
//			}
//			else {
//				copy[index] = manta[y];
//				index++;
//				y++;
//			}
//		}
//		
//		while(x < middle + 1) {
//			copy[index] = manta[x];
//			x ++;
//			index++;
//		}
//		
//		while(y < end) {
//			copy[index] = manta[y];
//			y ++;
//			index++;
//		}
//		
//		for(int n = start; n < end; n ++) {
//			manta[n] = copy[n];
//		}
		
		if(start < end) {
			int middle = (start + end)/2;				
			mergeSort(manta, copy, start, middle);
			mergeSort(manta, copy, middle + 1, end);
			
			int x = start, y = middle + 1, index = start;
				
			while(x <= middle && y <= end) {
				if(manta[x] <= manta[y]) {
					copy[index] = manta[x];
					x++;
				}
				else {
					copy[index] = manta[y];
					y++;
				}
				index++;
			}
			
			while(x <= middle) {
				copy[index] = manta[x];
				x ++;
				index++;
			}
			
			while(y <= end) {
				copy[index] = manta[y];
				y ++;
				index++;
			}
			
			for(int n = start; n <= end; n ++) {
				manta[n] = copy[n];
			}
		}	
		
	}

	public static void main(String[] args) {
		int menuChoice = 0;
		int[] numbers = new int[100]; 
		Scanner input = new Scanner(System.in);
		
		do {
			
			System.out.println("0. Exit");
			System.out.println("1. Populate Array");
			System.out.println("2. Populate Array Randomly");
			System.out.println("3. Check if array is sorted");
			System.out.println("4. Display Array");
			System.out.println("5. Shuffle Array");
			System.out.println("6. Linear Search");
			System.out.println("7. Binary Search");
			System.out.println("8. Bubble Sort");
			System.out.println("9. Selection Sort");
			System.out.println("10. Insertion Sort");
			System.out.println("11. Radix Sort");
			System.out.println("12. Quick Sort");
			System.out.println("13. Merge Sort");
			
			do {
				System.out.println("\nWhat would you like to do?");
				menuChoice = input.nextInt();
				
			}while(menuChoice < 0 || menuChoice > 30);
			
			
			if(menuChoice == 1) {
				populateSequentially(numbers);
				display(numbers);
			}
			
			if(menuChoice == 2) {
				populateRandomly(numbers);
				display(numbers);
			}
			
			if(menuChoice == 3) {
				System.out.println(sorted(numbers));			
			}
			
			if(menuChoice == 4) {
				display(numbers);
			}
			
			if(menuChoice == 5) {
				shuffle(numbers);
				display(numbers);
			}
			
			if(menuChoice == 6) {
				System.out.println("What number would you like to find? ");
				int number = input.nextInt();
				linearSearch(numbers, number);
			}
			
			if(menuChoice == 7) {
				System.out.println("What number would you like to find? ");
				int number = input.nextInt();
				binarySearch(numbers, number);
			}
			
			if(menuChoice == 8) {
				bubbleSort(numbers);
				display(numbers);
			}
			
			if(menuChoice == 9) {
				selectionSort(numbers);
				display(numbers);
			}
			
			if(menuChoice == 10) {
				insertionSort(numbers);
				display(numbers);
			}
			
			if(menuChoice == 11) {
				radixSort(numbers);
			}
			
			if(menuChoice == 12) {
				quickSort(numbers, 0, 99);
				display(numbers);
			}
			
			if(menuChoice == 13) {
				mergeSort(numbers);
				display(numbers);
			}
			
			
		}while(menuChoice != 0);
		
		System.out.println("You have exited the program.");
		

	}

}
