import java.util.Arrays;
class email{
public static void main(String[] args)
{
String email="test@gmail.com";
String domain=email.substring(email.indexOf("@")+1);
System.out.println("domain:"+domain);
}
}