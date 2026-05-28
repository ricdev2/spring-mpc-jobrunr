package ric.jobrun.example;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;
import ric.jobrun.example.controllers.JobController;
import ric.jobrun.example.services.JobService;


@WebMvcTest(JobController.class)
@AutoConfigureRestTestClient
class JobrunrApplicationTests {

    @Autowired
    private RestTestClient restTestClient;

    @MockitoBean
    private JobService yourService;

    @Test
    void givenAValidMessage_WhenCalled_thenReturnIdJob() {

        Mockito.when(yourService.toSchedule(Mockito.anyString())).thenReturn("mocked-id");

        restTestClient.post().uri("/jobs")
                .body("{\"message\": \"test\"}")
                .header("Content-Type", "application/json")
                .exchange()
                .expectStatus().isAccepted()
                .expectBody()
                .jsonPath("$.idJob").isEqualTo("mocked-id");

    }

}
