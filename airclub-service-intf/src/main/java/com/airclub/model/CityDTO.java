package com.airclub.model;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class CityDTO implements Serializable {
    private Long cityId;
    private String cityName;
    private Date queryStartDate;
    private Date queryEndDate;

    private Long cityGDP;

    public CityDTO(){

    }

    public CityDTO(String cityName){
        this.cityName = cityName;
    }

//    public String toString(){
//        return cityName + "欢迎您^_^";
//    }

}
