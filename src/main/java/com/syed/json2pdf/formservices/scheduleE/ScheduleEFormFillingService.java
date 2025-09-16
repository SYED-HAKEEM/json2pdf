package com.syed.json2pdf.formservices.scheduleE;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.syed.json2pdf.forms.scheduleE.Property;
import com.syed.json2pdf.forms.scheduleE.ScheduleE;
import com.syed.json2pdf.forms.scheduleE.json.ScheduleEData;
import com.syed.json2pdf.forms.scheduleE.json.ScheduleEProperty;
import com.syed.json2pdf.forms.scheduleE.json.ScheduleEPropertyData;
import com.syed.json2pdf.forms.scheduleE.json.ScheduleEPropertyGroupData;
import com.syed.json2pdf.utils.CommonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class ScheduleEFormFillingService {

    private final Gson gson;

    private final CommonUtils commonUtils;

    @Value("${schedule.e.input-path}")
    private String inputPdfPath;

    @Value("${schedule.e.output-path}")
    private String outputPdfPath;

    public Map<String, String> fieldValue(List<Map<String, String>> payload) {
        log.debug("setting fieldValue from payload");
        Map<String, String> fieldValue = new HashMap<>();
        List<Map<String, String>> fieldsLocation = ScheduleEFormFieldLocationService.scheduleE();
        for (int i = 0; i < payload.size(); i++) {
            Map<String, String> fieldLocation = fieldsLocation.get(i);
            Map<String, String> mapPayload = payload.get(i);
            for (Map.Entry<String, String> entry : mapPayload.entrySet()) {
                if (fieldLocation.containsKey(entry.getKey()))
                    fieldValue.put(fieldLocation.get(entry.getKey()), entry.getValue());
            }
        }
        return fieldValue;
    }

    public Map<String, Object> fieldValue(Map<String, Object> scheduleE) {
        log.debug("setting fieldValue from pascheduleEyload");
        Map<String, Object> fieldValue = new HashMap<>();
        List<Map<String, Object>> properties = gson.fromJson(gson.toJson(scheduleE.get("properties")), new TypeToken<List<Map<String, Object>>>() {
        });
        scheduleE.remove("properties");
        Map<String, Object> fieldLocationMap = ScheduleEFormFieldLocationService.getScheduleEFieldsLocationMap();
        List<Map<String, String>> propertiesFieldsLocations = gson.fromJson(gson.toJson(fieldLocationMap.get("properties")), new TypeToken<List<Map<String, String>>>() {
        });
        for (Map.Entry<String, Object> entry : scheduleE.entrySet()) {
            if (fieldLocationMap.containsKey(entry.getKey()))
                fieldValue.put(fieldLocationMap.get(entry.getKey()).toString(), entry.getValue());
            else if (entry.getKey().equalsIgnoreCase("payments")) {
                if ((Boolean) entry.getValue()) fieldValue.put(fieldLocationMap.get("paymentsYes").toString(), true);
                else fieldValue.put(fieldLocationMap.get("paymentsNo").toString(), false);
            } else if (entry.getKey().equalsIgnoreCase("filed")) {
                if ((Boolean) entry.getValue()) fieldValue.put(fieldLocationMap.get("filedYes").toString(), true);
                else fieldValue.put(fieldLocationMap.get("filedNo").toString(), false);
            }
        }
        for (int i = 0; i < properties.size(); i++) {
            Map<String, String> map = propertiesFieldsLocations.get(i);
            for (Map.Entry<String, Object> entry : properties.get(i).entrySet()) {
                if (map.containsKey(entry.getKey())) fieldValue.put(map.get(entry.getKey()), entry.getValue());
            }
        }
        ScheduleEFormFieldLocationService.setDynamicFields(fieldValue);
        return fieldValue;
    }

    public ScheduleE jsonToScheduleE(List<ScheduleEProperty> json) {
        log.debug("in jsonToScheduleE conversion");
        List<Map<String, String>> maps = new ArrayList<>();
        if (json != null && json.size() > 0) {
            for (ScheduleEProperty scheduleEProperty : json) {
                Map<String, String> map = new HashMap<>();
                if (StringUtils.isNotBlank(scheduleEProperty.getPropertyName()))
                    map.put("propertyName", scheduleEProperty.getPropertyName());
                if (scheduleEProperty.getData() != null && scheduleEProperty.getData().size() > 0) {
                    for (ScheduleEPropertyData data : scheduleEProperty.getData()) {
                        if (data.getData() != null && data.getData().size() > 0) {
                            for (ScheduleEPropertyGroupData groupData : data.getData()) {
                                if (StringUtils.isNotBlank(groupData.getCurrentYearValue()))
                                    map.put(groupData.getKey(), groupData.getCurrentYearValue());
                                else if (StringUtils.isNotBlank(groupData.getGroup()) && groupData.getData() != null && groupData.getData().size() > 0) {
                                    double value = 0;
                                    for (ScheduleEData eData : groupData.getData())
                                        if (StringUtils.isNotBlank(eData.getCurrentYearValue()))
                                            value += commonUtils.convertAmount(eData.getCurrentYearValue());
                                    map.put(groupData.getKey(), commonUtils.formatAmount(value));
                                }
                            }
                        }
                    }
                }
                maps.add(map);
            }
        }
        List<Property> properties = new ArrayList<>();
        for (Map<String, String> map : maps) {
            properties.add(Property.builder()
                    .propertyAddress(map.get("propertyName"))
                    .rents(map.get("RentsReceived"))
                    .royalties(map.get("RoyaltiesReceived"))
                    .advertising(map.get("Advertising"))
                    .travel(map.get("AutoAndTravel"))
                    .maintenance(map.get("CleaningAndMaintenance"))
                    .commissions(map.get("Commissions"))
                    .insurance(map.get("Insurance"))
                    .legalFee(map.get("ProfessionalFees"))
                    .managementFee(map.get("ManagementFees"))
                    .mortgageInterest(map.get("MortgageInterest"))
                    .otherInterest(map.get("OtherInterest"))
                    .repairs(map.get("Repairs"))
                    .supplies(map.get("Supplies"))
                    .taxes(map.get("Taxes"))
                    .utilities(map.get("Utilities"))
                    .depreciationExpense(map.get("DepreciationExpense"))
                    .other(map.get("Other"))
                    .totalExpenses(map.get("TotalExpenses"))
                    .build());
        }
        return ScheduleE.builder().properties(properties).build();
    }

    public void fillPdfs(List<Map<String, Object>> json) throws IOException {
        log.debug("in fillPdfs conversion");
        List<ScheduleEProperty> properties = gson.fromJson(gson.toJson(json), new TypeToken<List<ScheduleEProperty>>() {});
        ScheduleE scheduleE = jsonToScheduleE(properties);
        int pdfs = (scheduleE.getProperties().size() + 2) / 3;
        Map<String, Object> scheduleEMap = gson.fromJson(gson.toJson(scheduleE), new TypeToken<Map<String, Object>>() {
        });
        int startIndex = 0;
        for (int i = 0; i < pdfs; i++) {
            scheduleEMap.remove("properties");
            int endIndex = Math.min(startIndex + 3, scheduleE.getProperties().size());
            scheduleEMap.put("properties", scheduleE.getProperties().subList(startIndex, endIndex));
            startIndex = endIndex;
            Map<String, Object> fieldValue = fieldValue(scheduleEMap);
            commonUtils.fillPdf(inputPdfPath, outputPdfPath, fieldValue);
        }
    }

}