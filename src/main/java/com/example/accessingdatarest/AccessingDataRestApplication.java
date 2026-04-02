package com.example.accessingdatarest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.SQLOutput;

@SpringBootApplication
public class AccessingDataRestApplication {

  public static void main(String[] args) {
    SpringApplication.run(AccessingDataRestApplication.class, args);

    Cache cache = Cache.getCache();
    Cache.setCacheValue("01", "Y");
    Cache.setCacheValue("02", "N");
      System.out.printf(Cache.getCacheValue("02"));
  }
}
