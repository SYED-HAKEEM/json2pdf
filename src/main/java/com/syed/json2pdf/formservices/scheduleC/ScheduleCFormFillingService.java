package com.syed.json2pdf.formservices.scheduleC;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.syed.json2pdf.forms.scheduleC.ScheduleC;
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
@RequiredArgsConstructor
@Slf4j
public class ScheduleCFormFillingService {

    private final Gson gson;

    private final CommonUtils commonUtils;

    @Value("${schedule.c.input-path}")
    private String inputPdfPath;

    @Value("${schedule.c.output-path}")
    private String outputPdfPath;

    public ScheduleC jsonToScheduleC(List<Map<String, Object>> scheduleCMap) {
        log.debug("in jsonToScheduleC conversion");
        Map<String, String> req = new HashMap<>();
        for (Map<String, Object> map : scheduleCMap) {
            List<Map<String, Object>> subMaps = gson.fromJson(gson.toJson(map.get("data")), new TypeToken<List<Map<String, Object>>>() {
            });
            if (subMaps == null) continue;
            for (Map<String, Object> subMap : subMaps) {
                double value = 0;
                if (subMap.containsKey("data")) {
                    List<Map<String, Object>> data = (List<Map<String, Object>>) subMap.get("data");
                    if (data == null) data = new ArrayList<>();
                    for (Map<String, Object> dataMap : data)
                        if (dataMap.get("currentYearValue") != null && StringUtils.isNotBlank(dataMap.get("currentYearValue").toString()))
                            value += commonUtils.convertAmount(dataMap.get("currentYearValue").toString());
                    if (data.size() > 0)
                        req.put(subMap.getOrDefault("key", "").toString(), commonUtils.formatAmount(value));
                } else
                    req.put(subMap.getOrDefault("key", "").toString(), commonUtils.formatAmount(subMap.getOrDefault("currentYearValue", "")));
            }
        }
        return ScheduleC.builder()
                .grossReceiptsAmount(req.get("GrossReceiptsOrSales"))
                .returnsAndAllowances(req.get("ReturnsAndAllowances"))
                .goodsSoldCost(req.get("CostOfGoodsSold"))
                .otherIncome(req.get("OtherIncome"))
                .advertising(req.get("advertising"))
                .carAndTruckExpenses(req.get("CarAndTruckExpenses"))
                .commissionAndFees(req.get("CommissionsAndFees"))
                .contractLabour(req.get("ContractLabor"))
                .depletion(req.get("Depletion"))
                .depreciation(req.get("Depreciation"))
                .employeeBenefitPrograms(req.get("EmployeeBenefit"))
                .insurance(req.get("Insurance"))
                .mortgageInterest(req.get("InterestOnMortgage"))
                .otherInterest(req.get("InterestOnOther"))
                .legalServices(req.get("LegalProfessionalServices"))
                .officeExpense(req.get("OfficeExpense"))
                .pensionPlan(req.get("PensionProfitSharingPlans"))
                .machineryRents(req.get("RentOrLease"))
                .otherBusinessProperty(req.get("RentOrLeaseOnOtherBusinessProperty"))
                .repairsAndMaintenance(req.get("RepairsAndMaintenance"))
                .supplies(req.get("Supplies"))
                .taxesAndLicenses(req.get("TaxesAndLicenses"))
                .travel(req.get("Travel"))
                .deductibleMeals(req.get("DeductibleMeals"))
                .utilities(req.get("Utilities"))
                .wages(req.get("Wages"))
                .otherExpenses(req.get("OtherExpenses"))
                .energy(req.get("CommercialDeduction"))
                .totalExpenses(req.get("TotalExpenses"))
                .tentativeProfit(req.get("TentativeProfitLoss"))
                .squareFootage(req.get("ExpensesForBusinessUseOfYourHome"))
                .netProfit(req.get("NetProfitLoss"))
                .beginningInventory(req.get("InitialInventory"))
                .purchases(req.get("Purchases"))
                .labourCost(req.get("CostOfLabor"))
                .materialsAndSupplies(req.get("MaterialsAndSupplies"))
                .otherCosts(req.get("OtherCosts"))
                .endingInventory(req.get("FinalInventory"))
                .goodsSoldCost(req.get("CostOfGoodsSold"))
                .otherCosts(req.get("OverallOtherExpenses"))
                .totalOtherExpenses(req.get("OverallTotalOtherExpenses"))
                .build();
    }

    public void fillPdfs(List<Map<String, Object>> json) throws IOException {
        log.debug("in fillPdfs conversion");
        ScheduleC scheduleC = jsonToScheduleC(json);
        Map<String, Object> scheduleCMap = gson.fromJson(gson.toJson(scheduleC), new TypeToken<Map<String, Object>>() {
        });
        Map<String, Object> fieldValue = fieldValue(scheduleCMap);
        commonUtils.fillPdf(inputPdfPath, outputPdfPath, fieldValue);
    }

    public Map<String, Object> fieldValue(Map<String, Object> scheduleC) {
        log.debug("setting fieldValue");
        Map<String, Object> fieldValue = new HashMap<>();
        Map<String, Object> fieldLocationMap = ScheduleCFormFieldLocationService.getScheduleCFieldsLocationMap();
        for (Map.Entry<String, Object> entry : scheduleC.entrySet()) {
            if (fieldLocationMap.containsKey(entry.getKey()))
                fieldValue.put(fieldLocationMap.get(entry.getKey()).toString(), entry.getValue());
        }
        ScheduleCFormFieldLocationService.setDynamicFields(fieldValue);
        return fieldValue;
    }

}