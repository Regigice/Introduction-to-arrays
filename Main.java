import java.util.Arrays;
public class Main {

// arrays = a collection of  values of the same data type
 //        think of it as a variable that can store more than 1 value*


    public static void main(String[] args){

  String[] fruits = {"Apple", "orange", "Banana", "Coconut"};

  //fruits[1] = "Pineapple";

  //int numOfFruits = fruits.length;


  //Arrays.sort(fruits);

  Arrays.fill(fruits, "Pineapples");

  for(String fruit: fruits){

      System.out.println(fruit);

  }



    }
}
