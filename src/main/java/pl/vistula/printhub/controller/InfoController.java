package pl.vistula.printhub.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class InfoController {

    @Value("${app.student-id}")
    private String studentId;

    @Value("${app.name}")
    private String applicationName;

    @Value("${app.version}")
    private String version;

    @GetMapping("/api/info")
    public Map<String, String> info() {
        Map<String, String> info = new LinkedHashMap<>();
        info.put("studentId", studentId);
        info.put("applicationName", applicationName);
        info.put("version", version);
        return info;
    }
}