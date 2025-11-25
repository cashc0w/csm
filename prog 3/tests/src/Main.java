public class Main
{
    public static void main(String[] args)
    {
        SubClass3 myObject = new SubClass3();

        myObject.showValue(10);       // Pass an int.
        myObject.showValue(1.2);      // Pass a double.
        myObject.showValue("Hello");  // Pass a String.
        myObject.anotherMethod();
        System.out.println(myObject);
    }
}

 class SuperClass3 {
    public void showValue (int arg)
    {
        System.out.println("SUPERCLASS: The int argument was " + arg);
    }
    public void showValue (String arg)
    {
        System.out.println("SUPERCLASS: The String argument was " + arg);
    }
}

 class SubClass3 extends SuperClass3
{
    @Override
    public void showValue (int arg)
    {
        System.out.println("SUBCLASS: The int argument was " + arg);
    }

    public void showValue (double arg)
    {
        System.out.println("SUBCLASS: The double argument was " + arg);
    }

    public void anotherMethod()
    {
        System.out.println("SUBCLASS: This is another method in Subclass");
    }
}
