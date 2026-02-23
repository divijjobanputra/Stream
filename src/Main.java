import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(3, 7, 2, 9, 10, 5);

        //Print only even numbers.
        nums.stream()
                .filter(n->n%2==0)
                .forEach(System.out::println);

        //Create a new List containing the square of each number. Not just print. Store into a new List<Integer>.
        List<Integer> square = nums.stream()
                .map(n->n*n)
                .collect(Collectors.toList());

        //Count how many numbers are greater than 5. Return type should be long.
        long count = nums.stream()
                .filter(n->n>5)
                .count();
        System.out.println(count);

        //Find the maximum number using Stream. Return type should be int.
        int max = nums.stream()
                .max(Integer::compare)
                .orElseThrow();
        System.out.println(max);

        //Find the second highest number using Stream. //Hint: Sort descending, Skip one, Take first
        int secondMax = nums.stream()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow();
        System.out.println(secondMax);

        List<Integer> nums1 = Arrays.asList(10, 15, 20, 25, 30);

        //Partition numbers into even and odd using Stream. Key: true → even, false → odd
        Map<Boolean, List<Integer>> map = nums1.stream().collect(Collectors.partitioningBy(n->n%2==0));
        System.out.println(map);

        List<String> words = Arrays.asList("apple", "banana", "apple", "orange", "banana");

        //Count frequency of each word. Think: You need grouping. You need counting. {apple=2, banana=2, orange=1}

        Map<String, Long> freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
        System.out.println(freq);

    }

}
