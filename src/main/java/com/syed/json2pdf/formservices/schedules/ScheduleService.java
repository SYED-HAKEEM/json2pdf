package com.syed.json2pdf.formservices.schedules;

import com.syed.json2pdf.formservices.scheduleA.ScheduleAFormFillingService;
import com.syed.json2pdf.formservices.scheduleB.ScheduleBFormFillingService;
import com.syed.json2pdf.formservices.scheduleC.ScheduleCFormFillingService;
import com.syed.json2pdf.formservices.scheduleD.ScheduleDFormFillingService;
import com.syed.json2pdf.formservices.scheduleE.ScheduleEFormFillingService;
import com.syed.json2pdf.formservices.scheduleF.ScheduleFFormFillingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class ScheduleService {

    private final ScheduleAFormFillingService scheduleAFormFillingService;

    private final ScheduleBFormFillingService scheduleBFormFillingService;

    private final ScheduleCFormFillingService scheduleCFormFillingService;

    private final ScheduleDFormFillingService scheduleDFormFillingService;

    private final ScheduleEFormFillingService scheduleEFormFillingService;

    private final ScheduleFFormFillingService scheduleFFormFillingService;

    private List<String> supportedScheduleTypes = List.of("schA", "schB", "schC", "schD", "schE", "schF");

    public void fillPdf(List<Map<String, Object>> payload, String type) throws IOException {
        log.info("Filling schedule pdf of schedule type {}", type);
        log.debug("payload: {}", payload);
        if (StringUtils.isBlank(type) && !supportedScheduleTypes.contains(type))
            throw new RuntimeException("Type not supported");
        switch (type) {
            case "schA":
                scheduleAFormFillingService.fillPdfs(payload);
                break;
            case "schB":
                scheduleBFormFillingService.fillPdfs(payload);
                break;
            case "schC":
                scheduleCFormFillingService.fillPdfs(payload);
                break;
            case "schD":
                scheduleDFormFillingService.fillPdfs(payload);
                break;
            case "schE":
                scheduleEFormFillingService.fillPdfs(payload);
                break;
            case "schF":
                scheduleFFormFillingService.fillPdfs(payload);
                break;
        }

    }

}