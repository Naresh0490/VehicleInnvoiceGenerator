package com.bridge2;

public class InvoiceSummary 
{
	int numberOfRides;
	double totalFare;
	double averageFare;
	public InvoiceSummary(int numberOfRides,double totalFare,double averageFare)
	{
		this.numberOfRides=numberOfRides;
		this.totalFare=totalFare;
		this.averageFare=averageFare;
	}
	@Override
	public String toString()
	{
		return "Rides "+numberOfRides+" Total Fare"+" Average Fare "+averageFare;
	}
}
