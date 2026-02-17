package isp.lab11;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.Map;

public class FileUtils {
    private static final File MESSAGE_DIR=new File("messages");
    private FileUtils(){

    }
    public static void writeMessage(String aid,String messsage){
        File file=getAircraftFile(aid);
         try{
             if(file.exists()){
                 Files.writeString(file.toPath(),messsage + '\n', StandardOpenOption.APPEND);
             }
             else{
                 Files.writeString(file.toPath(),messsage +'\n',StandardOpenOption.CREATE);
             }
         }
         catch(Exception e){
             e.printStackTrace();
         }
    }
    public static File getAircraftFile(String aid){
        if(!MESSAGE_DIR.exists()){
            MESSAGE_DIR.mkdirs();
        }
        return new File(MESSAGE_DIR,aid+".txt");
    }
}
