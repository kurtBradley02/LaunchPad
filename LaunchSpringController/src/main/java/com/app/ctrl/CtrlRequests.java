package com.app.ctrl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@CrossOrigin(origins = {"http://localhost:5173", "https://symmetrical-space-sniffle-r9r6p67xpxgfpx75-5173.app.github.dev"})
public class CtrlRequests {

    //No SQL
    @GetMapping("/hello")
    public String hello() {
        RestTemplate restTemplate = new RestTemplate();
        String url = "https://launchbackend-default-rtdb.asia-southeast1.firebasedatabase.app/Test.json";

        // Firebase returns data wrapped in quotes (e.g., "Hello World"), so we strip them
        return restTemplate.getForObject(url, String.class).replace("\"", "");
    }

    //SQL
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/hello2")
    public String hello2() {
        // Absolute bare minimum: query a single string cell from a table named 'messages'
        String sql = "SELECT content FROM messages";

        try {
            return jdbcTemplate.queryForObject(sql, String.class);
        } catch (Exception e) {
            return "Database connection OK, but no data found or table missing.";
        }
    }

}