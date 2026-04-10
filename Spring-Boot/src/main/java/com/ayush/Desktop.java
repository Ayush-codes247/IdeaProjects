package com.ayush;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component

public class Desktop implements Computer{
    public void compile(){
        System.out.println("Compiled with 404 bugs, but faster!");
    }
}
