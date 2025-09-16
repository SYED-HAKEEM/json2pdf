package com.syed.json2pdf.controller;

import com.syed.json2pdf.formservices.schedules.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class Json2PdfController {

    private final ScheduleService scheduleService;

    @PostMapping("/fill-pdf/type/{type}")
    ResponseEntity<?> fillPdf(@RequestBody List<Map<String, Object>> payload, @PathVariable String type) {
        try {
            scheduleService.fillPdf(payload, type);
            return ResponseEntity.ok().body(Map.of("status", "success"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("status", "error"));
        }
    }

}