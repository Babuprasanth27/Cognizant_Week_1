package org.example;

public class MyService {
    private ExternalApi externalApi;

    public MyService(ExternalApi externalApi) {
        this.externalApi = externalApi;
    }

    public String fetchData() {
        System.out.println("Fetching data from mock API");
        return externalApi.getData();
    }
}
