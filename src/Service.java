public class Service {

    private int serviceId;
    private int providerId;
    private String serviceName;
    private String providerName;
    private String category;
    private String description;
    private double price;
    private boolean available;

    public Service(int serviceId, int providerId,
                   String serviceName, String providerName,
                   String category, String description,
                   double price, boolean available) {

        this.serviceId = serviceId;
        this.providerId = providerId;
        this.serviceName = serviceName;
        this.providerName = providerName;
        this.category = category;
        this.description = description;
        this.price = price;
        this.available = available;
    }

    public int getServiceId() {
        return serviceId;
    }

    public int getProviderId() {
        return providerId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getProviderName() {
        return providerName;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void displayDetails() {
        System.out.println("Service: " + serviceName);
        System.out.println("Provider: " + providerName);
        System.out.println("Category: " + category);
        System.out.println("Description: " + description);
        System.out.printf("Price: KSh %.2f%n", price);
        System.out.println("Availability: " +
                (available ? "Available" : "Unavailable"));
    }
}