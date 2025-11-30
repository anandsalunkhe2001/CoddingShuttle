package com.coddingshuttle.homework.homeWork1;


import org.springframework.stereotype.Component;


@Component
public class CakeBaker {

    final Frosting frosting;
    final Syrup syrup;

    CakeBaker(Frosting frosting,Syrup syrup)
    {
        this.frosting = frosting;
        this.syrup = syrup;
    }

    void bakeCake()
    {
        System.out.println("The Cake has been baked using "+frosting.getFrostingType()+" Frosting and "+syrup.getSyrupType()+" Syrup.");
    }
}
