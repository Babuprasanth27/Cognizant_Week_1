package org.example;

public class MyService2 {
    private ExternalApi externalApi;
    public MyService2(ExternalApi externalApi) {
        this.externalApi = externalApi;
    }
    public String fetchData() {
        return externalApi.getDataById("12345");
    }
}
