package com.bridge2;

public class InvoiceService
{
    private RideRepository repository;

    public InvoiceService(RideRepository repository)
    {
        this.repository = repository;
    }

    public InvoiceSummary getInvoiceSummary(String userId)
    {
        Ride[] rides = repository.getRides(userId);

        InvoiceGenerator generator = new InvoiceGenerator();

        return generator.calculateFareSummary(rides);
    }
}