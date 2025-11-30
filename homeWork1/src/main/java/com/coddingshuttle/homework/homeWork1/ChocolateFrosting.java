package com.coddingshuttle.homework.homeWork1;

import org.springframework.stereotype.Component;

@Component
public class ChocolateFrosting implements Frosting{


    @Override
    public String getFrostingType() {
        return "Chocolate";
    }
}
