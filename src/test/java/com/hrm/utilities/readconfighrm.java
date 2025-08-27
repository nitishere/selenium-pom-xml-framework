package com.hrm.utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class readconfighrm {
             Properties properties;
             String path="C:\\Users\\Expert\\Desktop\\Practice\\Configuration\\config.properties";
             
             public readconfighrm() {
            	 try {
            		 properties=new Properties();
            		 FileInputStream fis=new FileInputStream(path);
            		 properties.load(fis);
               }
            	 catch(Exception e) {
            		 e.printStackTrace();
            	 }
             }
             
             
             public String getbaseurl() {
            	 String value=properties.getProperty("baseUrl");
            	 if(value!=null) 
            		 return value;
            	 
            	 else
            		 throw new RuntimeException("not found");
             }
             
             
             public String getbrowser() {
            	 String value=properties.getProperty("browser");
            	 if(value!=null) 
            		 return value;
            	 else 
            		 throw new RuntimeException("Not Found ");
            	 
             }
}
