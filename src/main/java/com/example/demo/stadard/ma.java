package com.example.demo.stadard;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: lozijy
 * @Date: 2024/06/16/18:39
 * @Description:
 */
public class ma {
    String message;
    String name;
    String zuowu;
    public ma(String message,String name,String zuowu){
        this.message=message;
        this.name=name;
        this.zuowu=zuowu;
    }

    public String getMessage() {
        return message;
    }

    public String getName() {
        return name;
    }
    public String getZuowu(){
        return zuowu;
    }
}
