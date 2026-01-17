package com.interview.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

@Controller
//@ResponseBody
public class ViewController {

    @GetMapping("/html-file-view")
    public String htmlFileViewHandler() {
        return "Vaibhav";
    }

    @GetMapping("/json-file-view")
    @ResponseBody
    public String jsonFileViewHandler() throws IOException {
        return Files.readString(Paths.get("src/main/resources/static/JsonFile.json"));
    }

    @GetMapping("/json-view")
    @ResponseBody
    public Map<Integer, Object> jsonViewHandler() {
        Map<Integer, Object> jsonData = new HashMap<>();
        jsonData.put(1, "Vaibhav Borkar");
        jsonData.put(2, "Tanmay Zerbade");
        return jsonData;
    }


}
