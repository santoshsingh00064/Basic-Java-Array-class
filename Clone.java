class AmazonClone
{
public static void main(String input[])
{
String orderId = input[0];
String orderDate = input[1];
String productId = input[2];
String productName = input[3];
String customerName = input[4];

AmazonClone.printOrderDetails(orderId, orderDate, productId, productName, customerName);
}
public static void printOrderDetails(String orderId,String orderDate,String productId,String productName,String customerName)
{
System.out.println("Order Details --------------------:" + orderId);
System.out.println("Order Date: " + orderDate);
System.out.println("Product Id: " +productId);
System.out.println("Product Name: " +productName);
System.out.println("Customer Name: " +customerName);

}
}