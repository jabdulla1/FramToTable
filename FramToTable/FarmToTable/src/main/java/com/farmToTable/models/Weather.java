package com.farmToTable.models;

import java.time.LocalTime;

/*
 * 
 * create table if not exists Weather( 
weather_id long primary key auto_increment,
foreign key  (location_id) references Delivery(delivery_id) ON DELETE CASCADE,
temperature double,
humidity long,
weather_condition varchar(255),
forecast_time timestamp
);

 */


public class Weather {

	int weather_id;
	int location_id;
	double temperature;
	double humidity;
	String weather_condition;
	LocalTime forecast_time;
	
	
	public Weather() {
		super();
	}


	public Weather(int weather_id, int location_id, double temperature, double humidity, String weather_condition,
			LocalTime forecast_time) {
		super();
		this.weather_id = weather_id;
		this.location_id = location_id;
		this.temperature = temperature;
		this.humidity = humidity;
		this.weather_condition = weather_condition;
		this.forecast_time = forecast_time;
	}


	public int getWeather_id() {
		return weather_id;
	}


	public void setWeather_id(int weather_id) {
		this.weather_id = weather_id;
	}


	public int getLocation_id() {
		return location_id;
	}


	public void setLocation_id(int location_id) {
		this.location_id = location_id;
	}


	public double getTemperature() {
		return temperature;
	}


	public void setTemperature(double temperature) {
		this.temperature = temperature;
	}


	public double getHumidity() {
		return humidity;
	}


	public void setHumidity(double humidity) {
		this.humidity = humidity;
	}


	public String getWeather_condition() {
		return weather_condition;
	}


	public void setWeather_condition(String weather_condition) {
		this.weather_condition = weather_condition;
	}


	public LocalTime getForecast_time() {
		return forecast_time;
	}


	public void setForecast_time(LocalTime forecast_time) {
		this.forecast_time = forecast_time;
	}


	@Override
	public String toString() {
		return "Weather [weather_id=" + weather_id + ", location_id=" + location_id + ", temperature=" + temperature
				+ ", humidity=" + humidity + ", weather_condition=" + weather_condition + ", forecast_time="
				+ forecast_time + "]";
	}
	
	
	
	
}
