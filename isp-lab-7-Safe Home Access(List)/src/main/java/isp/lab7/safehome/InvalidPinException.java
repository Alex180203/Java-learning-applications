package isp.lab7.safehome;

public class InvalidPinException extends Exception{
    public InvalidPinException(String pass){
        super(String.format("The password '%s' is invalid!\n",pass));
    }
}
