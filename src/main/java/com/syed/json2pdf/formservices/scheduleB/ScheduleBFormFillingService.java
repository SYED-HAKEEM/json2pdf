package com.syed.json2pdf.formservices.scheduleB;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.syed.json2pdf.forms.scheduleB.ScheduleB;
import com.syed.json2pdf.utils.CommonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class ScheduleBFormFillingService {

    private final Gson gson;

    private final CommonUtils commonUtils;

    @Value("${schedule.b.input-path}")
    private String inputPdfPath;

    @Value("${schedule.b.output-path}")
    private String outputPdfPath;

    public ScheduleB jsonToScheduleB(List<Map<String, Object>> scheduleBMap) {
        log.debug("in jsonToScheduleB conversion");
        Map<String, String> req = new HashMap<>();
        for (Map<String, Object> map : scheduleBMap) {
            if (!map.containsKey("group")) req.put(map.get("key").toString(), map.get("currentYearValue").toString());
            else {
                List<Map<String, String>> subMaps = gson.fromJson(gson.toJson(map.get("data")), new TypeToken<List<Map<String, String>>>() {
                });
                for (Map<String, String> subMap : subMaps) req.put(subMap.get("key"), subMap.get("currentYearValue"));
            }
        }
        return ScheduleB.builder()
                .interestAmount1(req.get("PayerInterest"))
                .excludableInterest(req.get("PayerExcludableInterest"))
                .ordinaryAmount1(req.get("OrdinaryDividendsPayer"))
                .build();
    }

    public void fillPdfs(List<Map<String, Object>> json) throws IOException {
        log.debug("in fillPdfs conversion");
        ScheduleB scheduleB = jsonToScheduleB(json);
        Map<String, Object> scheduleBMap = gson.fromJson(gson.toJson(scheduleB), new TypeToken<Map<String, Object>>() {
        });
        Map<String, Object> fieldValue = fieldValue(scheduleBMap);
        commonUtils.fillPdf(inputPdfPath, outputPdfPath, fieldValue);
    }

    public Map<String, Object> fieldValue(Map<String, Object> scheduleA) {
        log.debug("setting fieldValue");
        Map<String, Object> fieldValue = new HashMap<>();
        Map<String, Object> fieldLocationMap = ScheduleBFormFieldLocationService.getScheduleBFieldsLocationMap();
        for (Map.Entry<String, Object> entry : scheduleA.entrySet()) {
            if (fieldLocationMap.containsKey(entry.getKey()))
                fieldValue.put(fieldLocationMap.get(entry.getKey()).toString(), entry.getValue());
        }
        ScheduleBFormFieldLocationService.setDynamicFields(fieldValue);
        return fieldValue;
    }

}