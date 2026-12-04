class Swiggy
{
public static void main(String input[])
{
String orderId = input[0];
String orderName = input[1];
String productName = input[2];
String price = input[3];

System.out.println("Swiggy order is a orderID:" + orderId);
System.out.println("Swiggy order is a orderName:" + orderName);
System.out.println("Swiggy order is a ProductName:" + productName);
System.out.println("Swiggy order is a price:" + price);
System.out.println("Thankyou Your Order is Successfully Received:");
Swiggy.thanks();
}
public static void thanks()
{
System.out.println("Thakyou Swiggy Team Your Order Successfully Received:");
}
}