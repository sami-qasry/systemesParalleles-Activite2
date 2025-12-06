package com.example.banque;

import com.example.banque.dto.CompteDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CompteControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void crudFlow() {
        String base = "http://localhost:" + port + "/api/comptes";
        CompteDTO dto = new CompteDTO(null, "Bob", 500.0);
        ResponseEntity<CompteDTO> post = restTemplate.postForEntity(base, dto, CompteDTO.class);
        assertThat(post.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        CompteDTO created = post.getBody();
        assertThat(created).isNotNull();
        Long id = created.getId();

        ResponseEntity<CompteDTO> get = restTemplate.getForEntity(base + "/" + id, CompteDTO.class);
        assertThat(get.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(get.getBody().getTitulaire()).isEqualTo("Bob");

        created.setSolde(600.0);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<CompteDTO> putReq = new HttpEntity<>(created, headers);
        ResponseEntity<CompteDTO> put = restTemplate.exchange(base + "/" + id, HttpMethod.PUT, putReq, CompteDTO.class);
        assertThat(put.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(put.getBody().getSolde()).isEqualTo(600.0);

        restTemplate.delete(base + "/" + id);
        ResponseEntity<CompteDTO> afterDelete = restTemplate.getForEntity(base + "/" + id, CompteDTO.class);
        assertThat(afterDelete.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
