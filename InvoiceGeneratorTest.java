package com.bridge2;

import org.junit.Assert;
import org.junit.Test;

public class InvoiceGeneratorTest
{
    @Test
    public void givenDistanceAndTime_ShouldReturnFare()
    {
        InvoiceGenerator generator = new InvoiceGenerator();

        double fare = generator.calculateFare(2, 5);

        Assert.assertEquals(25, fare, 0.0);
    }

    @Test
    public void givenMultipleRides_ShouldReturnTotalFare()
    {
        Ride[] rides = {
                new Ride(2, 5),
                new Ride(3, 4)
        };

        InvoiceGenerator generator = new InvoiceGenerator();

        double fare = generator.calculateFare(rides);

        Assert.assertEquals(59, fare, 0.0);
    }

    @Test
    public void givenMultipleRides_ShouldReturnInvoiceSummary()
    {
        Ride[] rides = {
                new Ride(2, 5),
                new Ride(3, 4)
        };

        InvoiceGenerator generator = new InvoiceGenerator();

        InvoiceSummary summary = generator.calculateFareSummary(rides);

        Assert.assertEquals(2, summary.numberOfRides);
        Assert.assertEquals(59, summary.totalFare, 0.0);
        Assert.assertEquals(29.5, summary.averageFare, 0.0);
    }

    @Test
    public void givenUserId_ShouldReturnInvoiceSummary()
    {
        Ride[] rides = {
                new Ride(2, 5),
                new Ride(3, 4)
        };

        RideRepository repository = new RideRepository();
        repository.addRides("U101", rides);

        InvoiceService service = new InvoiceService(repository);

        InvoiceSummary summary = service.getInvoiceSummary("U101");

        Assert.assertEquals(2, summary.numberOfRides);
        Assert.assertEquals(59, summary.totalFare, 0.0);
        Assert.assertEquals(29.5, summary.averageFare, 0.0);
    }

    @Test
    public void givenPremiumRide_ShouldReturnFare()
    {
        Ride ride = new Ride(2, 5, RideType.PREMIUM);

        InvoiceGenerator generator = new InvoiceGenerator();

        double fare = generator.calculateFare(ride);

        Assert.assertEquals(40, fare, 0.0);
    }

    @Test
    public void givenNormalRide_ShouldReturnFare()
    {
        Ride ride = new Ride(2, 5, RideType.NORMAL);

        InvoiceGenerator generator = new InvoiceGenerator();

        double fare = generator.calculateFare(ride);

        Assert.assertEquals(25, fare, 0.0);
    }
}