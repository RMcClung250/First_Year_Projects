import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Q1b {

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

        testEfficiency();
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
        // Randomly select a pivot index between a low and high index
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

    public static void testEfficiency(){
        // List sizes for each day
        int[] sizes = {1000, 5000, 10000, 50000, 75000, 100000, 500000};
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

        // Number of iterations to be performed for each test
        int numTrials = 100;


        // Test for random, sorted, & reverse-sorted lists
        for (int i = 0; i < sizes.length; i++) {
            int size = sizes[i];
            System.out.println("\n" + days[i] + " - List size: " + size);

        // 1. Random List Test
        long totalTimeRandom = 0;
        for (int trial = 0; trial < numTrials; trial++) {
            ArrayList<Integer> randomList = generateRandomList(size);
            ArrayList<Integer> listCopy = new ArrayList<>(randomList);
            
            long startTime = System.currentTimeMillis();
            quickSort(listCopy, 0, listCopy.size() - 1);
            long endTime = System.currentTimeMillis();
            
            long duration = endTime - startTime;
            totalTimeRandom += duration;
            
            System.out.println("Random List - Trial " + (trial + 1) + ": " + duration + " ms");
        }
        double avgTimeRandom = (double) totalTimeRandom / numTrials;
        System.out.println("Random List - Average Time: " + avgTimeRandom + " ms");
        System.out.println("");
        
        // 2. Sorted List Test
        ArrayList<Integer> sortedList = generateRandomList(size);
        Collections.sort(sortedList);
        
        long totalTimeSorted = 0;
        for (int trial = 0; trial < numTrials; trial++) {
            ArrayList<Integer> listCopy = new ArrayList<>(sortedList);
            
            long startTime = System.currentTimeMillis();
            quickSort(listCopy, 0, listCopy.size() - 1);
            long endTime = System.currentTimeMillis();
            
            long duration = endTime - startTime;
            totalTimeSorted += duration;
            
            System.out.println("Sorted List - Trial " + (trial + 1) + ": " + duration + " ms");
        }
        double avgTimeSorted = (double) totalTimeSorted / numTrials;
        System.out.println("Sorted List - Average Time: " + avgTimeSorted + " ms");
        System.out.println("");
        
        // 3. Reverse-Sorted List Test
        ArrayList<Integer> reverseSortedList = generateRandomList(size);
        Collections.sort(reverseSortedList, Collections.reverseOrder());
        
        long totalTimeReversed = 0;
        for (int trial = 0; trial < numTrials; trial++) {
            ArrayList<Integer> listCopy = new ArrayList<>(reverseSortedList);
            
            long startTime = System.currentTimeMillis();
            quickSort(listCopy, 0, listCopy.size() - 1);
            long endTime = System.currentTimeMillis();
            
            long duration = endTime - startTime;
            totalTimeReversed += duration;
            
            System.out.println("Reverse-Sorted List - Trial " + (trial + 1) + ": " + duration + " ms");
        }
        double avgTimeReversed = (double) totalTimeReversed / numTrials;
        System.out.println("Reverse-Sorted List - Average Time: " + avgTimeReversed + " ms");    
        }
    }
} 

// Not for report it kept crashing when trying to sort 500000 talk about this in report? / how to fix it
// Add in a new section just t disaply the averages for each list on the command line
// Add more comments
