package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a list of City objects with tests inside it
 * @author tamzm
 * @version 1.1
 * @see City
 *
 */
public class CityList {
    private List<City> cities = new ArrayList<>();
    /**
     * * This adds a city to the list if the city does not exist
     * * @param city* This is a candidate city to add
     * @since 1.0
     * */
    public void add(City city) {
        if (cities.contains(city)){
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This deletes a city from the list
     * @since 1.1
     * @param city
     */
    public void delete(City city){
        if (!cities.contains(city)){
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }
    /**
     * This returns the length of the cities list
     * @return the length of the list
     * @since 1.1
     */
    public int countCities(){
        return cities.size();
    }
    /**
     * This returns a sorted list of cities
     * @return the sorted list
     * @since 1.0
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     *  check if list has the passed city
     * @param city
     * @return boolean
     * @since 1.1
     */
    public boolean hasCity(City city){
        List<City> list = cities;
        return cities.contains(city);

    }
}
