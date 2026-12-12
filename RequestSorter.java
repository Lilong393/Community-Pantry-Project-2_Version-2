package communitypantry;

import java.util.ArrayList;
import java.util.List;

public class RequestSorter {
	
   public static List<Request> sortByPriority(List<Request> requests) {
       if (requests == null || requests.size() <= 1) {
           return requests;
       }
       
       
       List<Request> result = new ArrayList<>(requests);
       mergeSort(result, 0, result.size() - 1);
       return result;
   }
   
   
   private static void mergeSort(List<Request> requests, int left, int right) {
       if (left >= right) {
           return;
       }
       
       int middle = (left + right) / 2;
       
       mergeSort(requests, left, middle);
       mergeSort(requests, middle + 1, right);
       
       merge(requests, left, middle, right);
   }
   
   private static void merge(List<Request> requests, int left, int middle, int right) {
       List<Request> temp = new ArrayList<>();
       
       int i = left;
       int j = middle + 1;
       
       while (i <= middle && j <= right) {
           Request first = requests.get(i);
           Request second = requests.get(j);
           
           if (first.getPriority() < second.getPriority()
                   || (first.getPriority() == second.getPriority()
&& first.getArrivalNumber() <= second.getArrivalNumber())) {
               temp.add(first);
               i++;
           } else {
               temp.add(second);
               j++;
           }
       }
       
       
       while (i <= middle) {
           temp.add(requests.get(i));
           i++;
       }
       
       while (j <= right) {
           temp.add(requests.get(j));
           j++;
       }
       
       for (int k = 0; k < temp.size(); k++) {
           requests.set(left + k, temp.get(k));
       }
   }
}