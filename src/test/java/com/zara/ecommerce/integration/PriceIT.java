package com.zara.ecommerce.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PriceIT {

  @LocalServerPort int port;
  @Autowired TestRestTemplate rt;

  private Map get(String date) {
    var url = "http://localhost:" + port + "/api/v1/prices?brandId=1&productId=35455&date=" + date;
    ResponseEntity<Map> resp = rt.getForEntity(url, Map.class);
    assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.OK);
    return resp.getBody();
  }

  @Test void T1_2020_06_14_10_00() {
    var b = get("2020-06-14T10:00:00");
    assertThat(b.get("priceList")).isEqualTo(1);
    assertThat(new BigDecimal(b.get("price").toString())).isEqualByComparingTo("35.50");
  }

  @Test void T2_2020_06_14_16_00() {
    var b = get("2020-06-14T16:00:00");
    assertThat(b.get("priceList")).isEqualTo(2);
    assertThat(new BigDecimal(b.get("price").toString())).isEqualByComparingTo("25.45");
  }

  @Test void T3_2020_06_14_21_00() {
    var b = get("2020-06-14T21:00:00");
    assertThat(b.get("priceList")).isEqualTo(1);
    assertThat(new BigDecimal(b.get("price").toString())).isEqualByComparingTo("35.50");
  }

  @Test void T4_2020_06_15_10_00() {
    var b = get("2020-06-15T10:00:00");
    assertThat(b.get("priceList")).isEqualTo(3);
    assertThat(new BigDecimal(b.get("price").toString())).isEqualByComparingTo("30.50");
  }

  @Test void T5_2020_06_16_21_00() {
    var b = get("2020-06-16T21:00:00");
    assertThat(b.get("priceList")).isEqualTo(4);
    assertThat(new BigDecimal(b.get("price").toString())).isEqualByComparingTo("38.95");
  }

  @Test void bad_request_when_missing_date() {
    var url = "http://localhost:" + port + "/api/v1/prices?brandId=1&productId=35455";
    var resp = rt.getForEntity(url, Map.class);
    assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
  }

  @Test void not_found_when_no_price() {
    var url = "http://localhost:" + port + "/api/v1/prices?brandId=1&productId=35455&date=1999-01-01T00:00:00";
    var resp = rt.getForEntity(url, Map.class);
    assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }
}
