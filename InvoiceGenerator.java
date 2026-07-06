package com.bridge2;

class InvoiceGenerator 
{
	private static final double COST_PER_KM=10;
	private static final double COST_PER_MIN=1;
	private static final double MINIMUM_FARE=5;
	public double calculateFare(double distance,int time)
	{
		double fare=(distance*COST_PER_KM)+(time*COST_PER_MIN);
		return Math.max(fare,MINIMUM_FARE);
	}
	public double calculateFare(Ride[] rides)
	{
		double totalFare=0;
		for(Ride ride:rides)
		{
			totalFare+=calculateFare(ride.distance,ride.time);
		}
		return totalFare;
	}
	public InvoiceSummary calculateFareSummary(Ride[] rides)
	{
	    double totalFare = 0;

	    for(Ride ride : rides)
	    {
	        totalFare += calculateFare(ride.distance, ride.time);
	    }

	    return new InvoiceSummary(0,rides.length, totalFare);
	}
	
}
