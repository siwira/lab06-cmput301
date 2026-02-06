package com.example.listycity;
import org.junit.Test;
import static org.junit.Assert.*;

public class CityListTest {
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }
    @Test
    public void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }
    @Test
    public void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }
    @Test
    public void testGetCities() {
        CityList cityList = mockCityList();
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        // Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }
    @Test
    public void testCountCities() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.countCities());
        City city = new City("Calgary", "Alberta");
        cityList.add(city);
        assertEquals(2, cityList.countCities());
    }
    @Test
    public void testHasCities(){
        CityList cityList = mockCityList();
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        City city1 = new City("Toronto", "Ontario");
        cityList.add(city1);
        assertTrue(cityList.hasCity(city1)); // city1 should be in the list!
        City city2 = new City("Montreal", "Quebec");
        assertFalse(cityList.hasCity(city2)); // city2 should not be in the list
    }
    @Test
    public void testDelete() {
        CityList cityList = mockCityList();
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        City city1 = new City("Regina", "Saskatchewan");
        cityList.add(city1);
        assertTrue(cityList.hasCity(city1)); // hopefully has city works
        cityList.delete(city1);
        assertFalse(cityList.hasCity(city1)); // hopefully has city works
        City city2 = new City("Edson", "Alberta");
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city2);
        });

    }
}