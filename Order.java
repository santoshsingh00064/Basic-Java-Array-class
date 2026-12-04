class Order
{
public static void main(String input[])
{
String customName = input[0];
String orderId = input[1];
String item = input[2];
String edd = input[3];
String paymentMode = input[4];

System.out.println(customName);
System.out.println(orderId);
System.out.println(item);
System.out.println(edd);
System.out.println(paymentMode);
System.out.println("Your order has been placed Successfully");
Order.thankyou();
}
public static void thankyou(){
System.out.println("Thankyou for everything with us");
}
}