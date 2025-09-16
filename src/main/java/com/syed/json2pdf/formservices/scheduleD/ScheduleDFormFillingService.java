package com.syed.json2pdf.formservices.scheduleD;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.syed.json2pdf.forms.scheduleD.ScheduleD;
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
public class ScheduleDFormFillingService {

    private final Gson gson;

    private final CommonUtils commonUtils;

    @Value("${schedule.d.input-path}")
    private String inputPdfPath;

    @Value("${schedule.d.output-path}")
    private String outputPdfPath;

    public ScheduleD jsonToScheduleD(List<Map<String, Object>> scheduleDMap) {
        log.debug("in jsonToScheduleD conversion");
        Map<String, String> req = new HashMap<>();
        for (Map<String, Object> map : scheduleDMap) {
            if (!map.containsKey("group")) req.put(map.get("key").toString(), map.get("currentYearValue").toString());
            else {
                List<Map<String, String>> subMaps = gson.fromJson(gson.toJson(map.get("data")), new TypeToken<List<Map<String, String>>>() {
                });
                for (Map<String, String> subMap : subMaps) req.put(subMap.get("key"), subMap.get("currentYearValue"));
            }
        }
        return ScheduleD.builder()
                .row1AColumnD(req.get("AllTotalShortTermTransactions"))
                .row1BColumnD(req.get("AllTotalsTransactionsOfBoxA"))
                .row2ColumnD(req.get("AllTotalsTransactionsOfBoxB"))
                .row3ColumnD(req.get("AllTotalsTransactionsOfBoxC"))
                .row4(req.get("ShortTermGain"))
                .row5(req.get("NetShortTermGainOrLoss"))
                .row6(req.get("ShortTermCapitalLossCarryover"))
                .row7(req.get("NetShortTermCapitalGainOrLoss"))
                .row8AColumnD(req.get("AllTotalLongTermTransactions"))
                .row8BColumnD(req.get("AllTotalsTransactionsOfBoxD"))
                .row9ColumnD(req.get("AllTotalsTransactionsOfBoxE"))
                .row10ColumnD(req.get("AllTotalsTransactionsOfBoxF"))
                .row11(req.get("LongTermGain"))
                .row12(req.get("NetLongTermGainOrLoss"))
                .row13(req.get("CapitalGainDistributions"))
                .row14(req.get("LongTermCapitalLossCarryover"))
                .row15(req.get("NetLongTermCapitalGainOrLoss"))
                .row16(req.get("EnterTheResult"))
                .row18(req.get("RateGainWorksheet"))
                .row19(req.get("UnrecapturedGainWorksheet"))
                .build();
    }

    public void fillPdfs(List<Map<String, Object>> json) throws IOException {
        log.debug("in fillPdfs conversion");
        ScheduleD scheduleD = jsonToScheduleD(json);
        Map<String, Object> scheduleDMap = gson.fromJson(gson.toJson(scheduleD), new TypeToken<Map<String, Object>>() {
        });
        Map<String, Object> fieldValue = fieldValue(scheduleDMap);
        commonUtils.fillPdf(inputPdfPath, outputPdfPath, fieldValue);
    }

    public Map<String, Object> fieldValue(Map<String, Object> scheduleD) {
        log.debug("setting fieldValue");
        Map<String, Object> fieldValue = new HashMap<>();
        Map<String, Object> fieldLocationMap = ScheduleDFormFieldLocationService.getScheduleDFieldsLocationMap();
        for (Map.Entry<String, Object> entry : scheduleD.entrySet()) {
            if (fieldLocationMap.containsKey(entry.getKey()))
                fieldValue.put(fieldLocationMap.get(entry.getKey()).toString(), entry.getValue());
        }
        ScheduleDFormFieldLocationService.setDynamicFields(fieldValue);
        return fieldValue;
    }

}