package isp.lab7.safehome;

public class TenantNotFoundException extends Exception{
    public TenantNotFoundException(String name){
        super(String.format("The tenant '%s' cannot be found!\n",name));
    }
}
