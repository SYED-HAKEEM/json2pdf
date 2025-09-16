package com.syed.json2pdf.formservices.scheduleA;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.syed.json2pdf.forms.scheduleA.ScheduleA;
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
public class ScheduleAFormFillingService {

    private final Gson gson;

    private final CommonUtils commonUtils;

    @Value("${schedule.a.input-path}")
    private String inputPdfPath;

    @Value("${schedule.a.output-path}")
    private String outputPdfPath;

    public ScheduleA jsonToScheduleA(List<Map<String, Object>> scheduleAMap) {
        log.debug("in jsonToScheduleA conversion");
        Map<String, String> req = new HashMap<>();
        for (Map<String, Object> map : scheduleAMap) {
            if (!map.containsKey("group")) req.put(map.get("key").toString(), map.get("currentYearValue").toString());
            else {
                List<Map<String, Object>> subMaps = (List<Map<String, Object>>) map.get("data");
                for (Map<String, Object> subMap : subMaps)
                    req.put(subMap.get("key").toString(), commonUtils.formatAmount(subMap.get("currentYearValue")));
            }
        }
        return ScheduleA.builder()
                .medicalExpenses(req.get("MedicalAndDentalExpenses"))
                .stateAndLocalIncomeTax(req.get("GeneralSalesTaxes"))
                .stateAndLocalRealEstateTax(req.get("RealEstateTaxes"))
                .stateAndLocalPersonalPropertyTaxes(req.get("PersonalPropertyTaxes"))
                .mortgageReported(req.get("ReportedHomeMortageInterest"))
                .mortgageNotReported(req.get("UnReportedHomeMortageInterest"))
                .pointsNotReported(req.get("UnreportedPointsOfHomeMortageInterest"))
                .investmentInterest(req.get("InvestmentInterest"))
                .giftsByCash(req.get("GiftsByCashOrCheck"))
                .otherThanByCash(req.get("OtherThanByCashOrCheck"))
                .carryOver(req.get("CarryoverFromPriorYear"))
                .casualtyLosses(req.get("CasualtyAndTheftLosses"))
                .otherDeductionAmount(req.get("OtherItemizedDeductions"))
                .finalCal(req.get("TotalItemizedDeductions"))
                .build();
    }

    public void fillPdfs(List<Map<String, Object>> json) throws IOException {
        log.debug("in fillPdfs conversion");
        ScheduleA scheduleA = jsonToScheduleA(json);
        Map<String, Object> scheduleAMap = gson.fromJson(gson.toJson(scheduleA), new TypeToken<Map<String, Object>>() {
        });
        Map<String, Object> fieldValue = fieldValue(scheduleAMap);
        commonUtils.fillPdf(inputPdfPath, outputPdfPath, fieldValue);
    }

    public Map<String, Object> fieldValue(Map<String, Object> scheduleA) throws IOException {
        log.debug("setting fieldValue");
        Map<String, Object> fieldValue = new HashMap<>();
        Map<String, Object> fieldLocationMap = ScheduleAFormFieldLocationService.getScheduleAFieldsLocationMap();
        for (Map.Entry<String, Object> entry : scheduleA.entrySet()) {
            if (fieldLocationMap.containsKey(entry.getKey()))
                fieldValue.put(fieldLocationMap.get(entry.getKey()).toString(), entry.getValue());
        }
        ScheduleAFormFieldLocationService.setDynamicFields(fieldValue);
        commonUtils.fillPdf(inputPdfPath, outputPdfPath, fieldValue);
        return fieldValue;
    }

}