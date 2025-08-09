public class Magic{
  public static void main(String[] args){
  int startingNumber = 9;
  int firstStep = startingNumber * startingNumber;
  int secondStep = firstStep + startingNumber;
  int thirdStep = secondStep / startingNumber;
  int fourthStep = thirdStep + 17;
  int fifthStep = fourthStep - startingNumber;
  int sixthStep = fifthStep / 6;
  System.out.println(sixthStep);
  }
}
