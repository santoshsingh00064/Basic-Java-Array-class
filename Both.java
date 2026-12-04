class BothMethods
{
// Static Method
public static void show()
{
System.out.println("I am Static Method");
}

// Dyanamic Method
public void display()
{
System.out.println("I am Dynamic Method");
}
public static void main(String args[])
{
// calling Static Method
BothMethods.show();

// creating object
BothMethods obj = new BothMethods();

// calling Dynamic Method
obj.display();
}
}