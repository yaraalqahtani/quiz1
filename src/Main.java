//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
////    Write a Java program that accept three numbers from the user and print the largest number .
    Scanner input=new Scanner(System.in);
    System.out.println("enter num1");
    int num1= input.nextInt();
    System.out.println("enter num 2");
    int num2= input.nextInt();
    System.out.println("enter num 3");
    int num3= input.nextInt();
    int greter=0;
    if(num1>=num2&&num1>=num3){
        greter=num1;
        System.out.println("largest num  "+greter);
    }else if(num2>=num3){
        greter=num2;
        System.out.println("largest num  "+greter);
    }else {
        greter=num3;
        System.out.println("largest num  "+greter);
    }

input.nextLine();

//    Write a Java program that accept a String and a number from the user, then print the character at the given index( the number) .
    System.out.println("enter String");
    String x=input.nextLine();

    System.out.println("enter number");
    int numb= input.nextInt();
    char t;
    int ii;
    for( ii=0;ii<x.length();ii++) {

        t= x.charAt(numb);
        System.out.println(t);
  }System.out.println(x.charAt(numb));











//  Write a Java program that allows the user to enter numbers repeatedly until they choose to stop, then displays the total sum of all entered numbers.

    System.out.println("enter numbers  or -1 to stop");
    int en=input.nextInt();
    int sum=0;
    for (int in=0;in!=-1;in++) {
  System.out.println("enter ur number or -1 to exit");
    int num = input.nextInt();
   sum = sum + num;
    System.out.println("total is "+sum);








//    Write a Java program to determine whether each number in a given array is positive or negative.
//            -  Original Array:
//      [10, -21 , 30, 31, -25]
//    -  Expected Output:
//    10  is a positive number
//    -21 is a negative number
//    30 is a positive number
//    31 is a positive number
//    -25 is a negative number

    int[]arr1 ={10, -21 , 30, 31, -25};
    for(int j=0;j<arr1.length;j++){
        if(arr1[j]>0){
        System.out.

println(arr1[j]+"  is a positive number");

        }else if(arr1[j]<0){
        System.out.

println(arr1[j]+"  is a negative number");

        }else{

            System.out.println(arr1[j]+"  is a zero number");
        }}



//
//
//    Write a Java program to find the shortest word in a given array of strings
//            - Original Array:
//    [“Tuwaiq”, “Bootcamp” , “Student”,”JAVA”]
//    - Expected Output:
//    JAVA
    String [] shortestWord ={"Tuwaiq","Bootcamp","Student","JAVA"};
    String shortest;
    for (int i=0;i<shortestWord.length;i++){
shortest =shortestWord[0];
        if(shortest.

length()<shortestWord[i++].

length()){
shortest =shortestWord[i];
        System.out.

println(shortest);
        }
                }



}}
