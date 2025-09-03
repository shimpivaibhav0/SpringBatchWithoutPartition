package com.spring.SpringBatch.test;

import java.io.Serializable;

public class MySingletonClass extends MyClone implements Serializable {
    private static MySingletonClass instance;

    private MySingletonClass(){
        if(instance != null){
            throw new IllegalStateException("Reflection is not supported");
        }
    }

    public static MySingletonClass getInstance(){
        if(instance == null){
            synchronized(MySingletonClass.class){
                if(instance == null)
                    instance = new MySingletonClass();
            }
        }
        return instance;
    }

    public Object readResolve(){
        return instance;
    }

    @Override
    public MySingletonClass clone() throws CloneNotSupportedException {
            throw new CloneNotSupportedException();
    }
}
