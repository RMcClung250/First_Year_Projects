import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Q1c {

    public static void main (String[] args){
        // Creating the array lists for each day of the week with specified sizes
        ArrayList<Integer> mondayItems = generateRandomList(1000);
        ArrayList<Integer> tuesdayItems = generateRandomList(5000);
        ArrayList<Integer> wednedayItems = generateRandomList(10000);
        ArrayList<Integer> thursdayItems = generateRandomList(50000);
        ArrayList<Integer> fridayItems = generateRandomList(75000);
        ArrayList<Integer> saturdayItems = generateRandomList(100000);
        ArrayList<Integer> sundayItems = generateRandomList(500000);

        //Create an array of all days for easier processing 
        ArrayList<ArrayList<Integer>> weekItems = new ArrayList<>();
        weekItems.add(mondayItems);
        weekItems.add(tuesdayItems);
        weekItems.add(wednedayItems);
        weekItems.add(thursdayItems);
        weekItems.add(fridayItems);
        weekItems.add(saturdayItems);
        weekItems.add(sundayItems);

        testHybridEfficiency();
    }

    // Generate a list of random integers within a specified range
    public static ArrayList<Integer> generateRandomList(int size){
        ArrayList<Integer> list = new ArrayList<>(size);
        Random random = new Random();

        for (int i = 0; i<size; i++){
            list.add(random.nextInt(1000000)); // Range of 0 - 999,999
        }
        return list;
    }

    // Quicksort implementation
    public static void quickSort(ArrayList<Integer> list, int low, int high){
        if (low < high){
            // Find the partition index
            int pivotIndex = partition(list, low, high);

            // Recursively sort the elements before and after the pivot
            quickSort(list, low, pivotIndex - 1);
            quickSort(list, pivotIndex + 1, high);
        }
    }

    // Partition the list and return the pivot index
    public static int partition(ArrayList<Integer> list, int low, int high) {
        // Randomly select a pivot index between low and high
        Random rand = new Random();
        int pivotIndex = rand.nextInt(high - low + 1) + low;

        // Swap the randomly chosen pivot with the rightmost element
        int temp = list.get(pivotIndex);
        list.set(pivotIndex, list.get(high));
        list.set(high, temp);

        // Use the rightmost element as the pivot after swapping
        int pivot = list.get(high);

        // Index of smaller element
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            // If current element is smaller than the pivot
            if (list.get(j) < pivot) {
                i++;

                // Swap list[i] and list[j]
                temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }

        // Swap list[i+1] and list[high] (or pivot)
        temp = list.get(i + 1);
        list.set(i + 1, list.get(high));
        list.set(high, temp);

        return i + 1;
    }

    // Chosen hybrid sorting approach which uses Quicksort until the list "gets small enough" and then Insertion sort to sort the small lists
    public static void hybridQuickSort(ArrayList<Integer> list, int low, int high, int threshold) {
        if (low < high) {
            if (high - low + 1 <= threshold) {
                // Use insertion sort for small arrays
                insertionSort(list, low, high);
            } else {
                // Use quicksort for larger arrays
                int pivotIndex = partition(list, low, high);
                hybridQuickSort(list, low, pivotIndex - 1, threshold);
                hybridQuickSort(list, pivotIndex + 1, high, threshold);
            }
        }
    }

    public static void insertionSort(ArrayList<Integer> list, int low, int high) {
        for (int i = low + 1; i <= high; i++) {
            int key = list.get(i);
            int j = i - 1;
        
            while (j >= low && list.get(j) > key) {
                list.set(j + 1, list.get(j));
                j--;
            }
        
            list.set(j + 1, key);
        }
    }

    public static void testHybridEfficiency() {
        // List sizes for each day
        int[] sizes = {1000, 5000, 10000, 50000, 75000, 100000, 500000};
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
    
        // Threshold values to test to determine which is most efficient
        int[] thresholds = {5, 10, 20, 50, 100};
    
        // Number of iterations to be performed for each test
        int numTrials = 100;
    
        // For easier display of the outcomes of the tests
        System.out.println("\n\nHYBRID ALGORITHM TESTING");
        System.out.println("=======================");
    
        for (int threshold : thresholds) {
            System.out.println("\nTesting with threshold: " + threshold);
        
            for (int i = 0; i < sizes.length; i++) {
                int size = sizes[i];
                System.out.println("\n" + days[i] + " - List size: " + size);
            
                // 1. Random List Test
                ArrayList<Integer> randomList = generateRandomList(size);
            
                long totalTimeRandom = 0;
                for (int trial = 0; trial < numTrials; trial++) {
                    ArrayList<Integer> listCopy = new ArrayList<>(randomList);
                
                    long startTime = System.currentTimeMillis();
                    hybridQuickSort(listCopy, 0, listCopy.size() - 1, threshold);
                    long endTime = System.currentTimeMillis();
                
                    long duration = endTime - startTime;
                    totalTimeRandom += duration;
                
                }
                double avgTimeRandom = (double) totalTimeRandom / numTrials;
                System.out.println("Random List - Average Time: " + avgTimeRandom + " ms");
                System.out.println("");

                // 2. Sorted List Test
                ArrayList<Integer> sortedList = generateRandomList(size);
                Collections.sort(sortedList);

                long totalTimeSorted = 0;
                for (int trial = 0; trial < numTrials; trial++){
                    ArrayList<Integer> listCopy = new ArrayList<>(sortedList);
                    
                    long startTime = System.currentTimeMillis();
                    hybridQuickSort(listCopy, 0, listCopy.size() - 1, threshold);
                    long endTime = System.currentTimeMillis();
                
                    long duration = endTime - startTime;
                    totalTimeSorted += duration;
                }

                double avgTimeSorted = (double) totalTimeSorted / numTrials;
                System.out.println("Sorted List - Average Time: " + avgTimeSorted + " ms");
                System.out.println("");

                // 3. Reverse-Sorted List Test
                ArrayList<Integer> reverseSortedList = generateRandomList(size);
                Collections.sort(reverseSortedList, Collections.reverseOrder());

                long totalTimeReverseSorted = 0;
                for (int trial = 0; trial < numTrials; trial++){
                    ArrayList<Integer> listCopy = new ArrayList<>(reverseSortedList);
                    
                    long startTime = System.currentTimeMillis();
                    hybridQuickSort(listCopy, 0, listCopy.size() - 1, threshold);
                    long endTime = System.currentTimeMillis();
                
                    long duration = endTime - startTime;
                    totalTimeReverseSorted += duration;
                }
                double avgTimeReverseSorted = (double) totalTimeReverseSorted / numTrials;
                System.out.println("Reverse-Sorted List - Average Time: " + avgTimeReverseSorted + " ms");
            }
        }
    }
} 

// Add more comments