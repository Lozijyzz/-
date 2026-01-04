package com.example.demo.stadard;

import com.alibaba.fastjson.JSON;
import com.example.demo.Handler.MyWebSocketHandler;
import com.example.demo.util.DatabaseUtils;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: lozijy
 * @Date: 2024/06/16/17:58
 * @Description:
 */
public class stadard {
    String[] message={"土壤温度异常","土壤湿度异常","空气温度异常","空气湿度异常"};
    String[] name={"东升村农场","河湾家庭农场","四季青农场","丰收岭农场"};
    String[] zuowu={"小麦","水稻","玉米","大豆"};
    double[] sta_min1={0,0.669,0,0};
    double[] sta_max1={100,0.67,100,1};
    double[] sta_min2={0,0.668,0,0};
    double[] sta_max2={100,0.67,100,1};
    double[] sta_min3={0,0.7599,0,0};
    double[] sta_max3={100,0.76,100,1};
    double[] sta_min4={0,0.6998,0,0};
    double[] sta_max4={100,0.7,100,1};

    boolean bi(double num,double min,double max){
        if(num<min || num>max){
            return false;
        }
        return true;
    }
    boolean check1(double num,int type){
        if(type==0){
            return bi(num,sta_min1[0],sta_max1[0]);
        }
        else if(type==1){
            return bi(num,sta_min1[1],sta_max1[1]);
        }
        else if(type==2){
            return bi(num,sta_min1[2],sta_max1[2]);
        }
        else if(type==3){
            return bi(num,sta_min1[3],sta_max1[3]);
        }
        return true;
    }
    boolean check2(double num,int type){
        if(type==0){
            return bi(num,sta_min2[0],sta_max2[0]);
        }
        else if(type==1){
            return bi(num,sta_min2[1],sta_max2[1]);
        }
        else if(type==2){
            return bi(num,sta_min2[2],sta_max2[2]);
        }
        else if(type==3){
            return bi(num,sta_min2[3],sta_max2[3]);
        }
        return true;
    }
    boolean check3(double num,int type){

        if(type==0){
            return bi(num,sta_min3[0],sta_max3[0]);
        }
        else if(type==1){
            return bi(num,sta_min3[1],sta_max3[1]);
        }
        else if(type==2){
            return bi(num,sta_min3[2],sta_max3[2]);
        }
        else if(type==3){
            return bi(num,sta_min3[3],sta_max3[3]);
        }
        return true;
    }
    //第四块农田
    boolean check4(double num,int type){
        if(type==0){
            return bi(num,sta_min4[0],sta_max4[0]);
        }
        else if(type==1){
            return bi(num,sta_min4[1],sta_max4[1]);
        }
        else if(type==2){
            return bi(num,sta_min4[2],sta_max4[2]);
        }
        else if(type==3){
            return bi(num,sta_min4[3],sta_max4[3]);
        }
        return true;
    }
    boolean []check(double num,int type){
        //四种农田是否达标
        boolean []ans={false,false,false,false};
        ans[0]=check1(num,type);
        ans[1]=check2(num,type);
        ans[2]=check3(num,type);
        ans[3]=check4(num,type);
        return ans;
    }
    public void do_something(double num,int type){
        boolean[] ans = check(num, type);
        for (int i = 0; i <ans.length ; i++) {
            if(!ans[i]){
                System.out.println("error");
                ma m = new ma(message[type], name[i],zuowu[i]);
                //MyWebSocketHandler.sendToAll(JSON.toJSONString(m));
                DatabaseUtils.storeMessage(m);
            }
        }
    }


}
