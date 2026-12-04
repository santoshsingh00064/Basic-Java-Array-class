class OrderDetails
{
public static void main(String arr[])
{
if(arr.length >=5)
{
System.out.println("You Order ID: " + arr[0]);
System.out.println("You Name: " + arr[1]);
System.out.println("Address: " + arr[2]);
System.out.println("Mobile Number: " + arr[3]);
System.out.println("Payment Method: " + arr[4]);
} else {
System.out.println("Please fill Details like");
System.out.println("Your Order Id");
System.out.println("Your name");
System.out.println("Your Address");
System.out.println("Your Mobile Number");
System.out.println("Payment Method");

}
}
}