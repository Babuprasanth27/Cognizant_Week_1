import org.example.ExternalApi;
import org.example.MyService2;
import org.junit.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class MyServiceTest2 {
    @Test
    public void testVerifyInteractionWithArgs() {
        ExternalApi mockApi = mock(ExternalApi.class);
        MyService2 service = new MyService2(mockApi);

        service.fetchData();
        verify(mockApi).getDataById("12345");
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("Verified: getDataById() was called.");
        System.out.println("Test Passed.");
    }
}
