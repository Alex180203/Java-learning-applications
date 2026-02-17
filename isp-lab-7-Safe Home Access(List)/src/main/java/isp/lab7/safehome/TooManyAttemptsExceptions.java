package isp.lab7.safehome;

public class TooManyAttemptsExceptions extends Exception{
    public TooManyAttemptsExceptions(String pass){
        super(String.format("The number of tries of password '%s' exceeds the limits!\n",pass));

    }
}
