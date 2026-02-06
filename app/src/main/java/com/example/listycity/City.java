package com.example.listycity;

/**
 * This is a class that defines a "City" object
 * @author tamzm
 * @version 1.0
 */
public class City implements Comparable{
    private String city;
    private String province;

    /**
     * Constructor for the City obj
     * @param city
     * @param province
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * get city name
     * @return String of city name
     */
    String getCityName(){return this.city;}

    /**
     * get city's province
     * @return string of the city province
     */
    String getProvinceName(){return this.province;}

    /**
     * Used to sort the collection of cities
     * @see CityList Test file
     * @param o; an object
     * @return
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    } // this.city refers to the city name
}
