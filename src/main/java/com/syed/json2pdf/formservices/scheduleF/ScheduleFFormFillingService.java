package com.syed.json2pdf.formservices.scheduleF;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.syed.json2pdf.forms.scheduleF.ScheduleF;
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
public class ScheduleFFormFillingService {

    private final Gson gson;

    private final CommonUtils commonUtils;

    @Value("${schedule.f.input-path}")
    private String inputPdfPath;

    @Value("${schedule.f.output-path}")
    private String outputPdfPath;

    public ScheduleF jsonToScheduleF(List<Map<String, Object>> scheduleFMap) {
        log.debug("in jsonToScheduleF conversion");
        Map<String, String> req = new HashMap<>();
        Map<String, String> otherExpenses = new HashMap<>();
        Map<String, String> otherExpensesValues = new HashMap<>();
        for (Map<String, Object> map : scheduleFMap) {
            String propertyName = map.get("propertyName").toString();
            String parts[] = propertyName.split("-");
            req.put("name", parts[0]);
            if (parts.length > 1) req.put("crop", parts[1]);
            List<Map<String, Object>> subMaps = gson.fromJson(gson.toJson(map.get("data")), new TypeToken<List<Map<String, Object>>>() {
            });
            if (subMaps == null) continue;
            for (Map<String, Object> subMap : subMaps) {
                List<Map<String, Object>> subMapDataList = gson.fromJson(gson.toJson(subMap.get("data")), new TypeToken<List<Map<String, Object>>>() {
                });
                if (subMapDataList == null) continue;
                for (Map<String, Object> subMapData : subMapDataList) {
                    double value = 0;
                    if (subMapData.containsKey("data")) {
                        List<Map<String, Object>> data = (List<Map<String, Object>>) subMapData.get("data");
                        if (data == null) data = new ArrayList<>();
                        if (subMapData.get("key").toString().equalsIgnoreCase("OtherExpenses")) {
                            int i = 0;
                            for (Map<String, Object> dataMap : data) {
                                if (dataMap.get("label") != null)
                                    otherExpenses.put("OtherExpenses" + (char) ('A' + i), dataMap.get("label").toString());
                                if (dataMap.get("currentYearValue") != null && StringUtils.isNotBlank(dataMap.get("currentYearValue").toString()))
                                    otherExpensesValues.put("OtherExpenses" + (char) ('A' + i) + "Value", commonUtils.formatAmount(dataMap.get("currentYearValue")));
                                i++;
                            }
                        } else {
                            for (Map<String, Object> dataMap : data)
                                if (dataMap.get("currentYearValue") != null && StringUtils.isNotBlank(dataMap.get("currentYearValue").toString()))
                                    value += commonUtils.convertAmount(dataMap.get("currentYearValue").toString());
                            if (data.size() > 0)
                                req.put(subMapData.getOrDefault("key", "").toString(), commonUtils.formatAmount(value));
                        }
                    } else
                        req.put(subMapData.getOrDefault("key", "").toString(), commonUtils.formatAmount(subMapData.getOrDefault("currentYearValue", "")));
                }
            }
        }

        return ScheduleF.builder()
                .name(req.get("name"))
                .ssn(req.get("ssn"))
                .crop(req.get("crop"))
                .code(req.get("code"))
                .cashCheckBox(req.get("cashCheckBox"))
                .accrualCheckBox(req.get("accrualCheckBox"))
                .ein(req.get("ein"))
                .materiallyParticipateYes(req.get("materiallyParticipateYes"))
                .materiallyParticipateNo(req.get("materiallyParticipateNo"))
                .paymentsYes(req.get("paymentsYes"))
                .paymentsNo(req.get("paymentsNo"))
                .fileYes(req.get("fileYes"))
                .fileNo(req.get("fileNo"))
                .Income(req.get("Income"))
                .CostOrOtherBasisOfLivestock(req.get("CostOrOtherBasisOfLivestock"))
                .subCalPartI1c(req.get("subCalPartI1c"))
                .AccrualCostOfLivestock(req.get("AccrualCostOfLivestock"))
                .TotalCooperativeDistributions(req.get("TotalCooperativeDistributions"))
                .TaxableCooperativeDistributions(req.get("TaxableCooperativeDistributions"))
                .AgriculturalProgramPayments(req.get("AgriculturalProgramPayments"))
                .TaxableAgriculturalProgramPayments(req.get("TaxableAgriculturalProgramPayments"))
                .CommodityCreditLoans(req.get("CommodityCreditLoans"))
                .TotalCommodityCreditLoans(req.get("TotalCommodityCreditLoans"))
                .TaxableCommodityCreditLoans(req.get("TaxableCommodityCreditLoans"))
                .TotalCropInsuranceProceeds(req.get("TotalCropInsuranceProceeds"))
                .TaxableCropInsuranceProceeds(req.get("TaxableCropInsuranceProceeds"))
                .electionCheckBox(req.get("electionCheckBox"))
                .amountDeferred(req.get("amountDeferred"))
                .IncomeCustomHire(req.get("IncomeCustomHire"))
                .OtherIncome(req.get("OtherIncome"))
                .GrossIncome(req.get("GrossIncome"))
                .CarAndTruckExpenses(req.get("CarAndTruckExpenses"))
                .Chemicals(req.get("Chemicals"))
                .ConservationExpenses(req.get("ConservationExpenses"))
                .CustomHire(req.get("CustomHire"))
                .Depreciation(req.get("Depreciation"))
                .EmployeeBenefitPrograms(req.get("EmployeeBenefitPrograms"))
                .FeedPurchased(req.get("FeedPurchased"))
                .FertilizerAndLime(req.get("FertilizerAndLime"))
                .FreightAndTrucking(req.getOrDefault("FreightAndTrucking", req.get("FreightAndTrucking ")))
                .GasolineFuelAndOil(req.get("GasolineFuelAndOil"))
                .Insurance(req.get("Insurance"))
                .MortgageInterest(req.get("MortgageInterest"))
                .OtherInterest(req.get("OtherInterest"))
                .LaborHired(req.get("LaborHired"))
                .PensionAndProfitSharing(req.get("PensionAndProfitSharing"))
                .RentVehiclesMachineryAndEquipment(req.get("RentVehiclesMachineryAndEquipment"))
                .RentOther(req.get("RentOther"))
                .RepairsAndMaintenance(req.getOrDefault("RepairsAndMaintenance", req.get("RepairsAndMaintenance ")))
                .SeedAndPlantsPurchased(req.getOrDefault("SeedAndPlantsPurchased", req.get("SeedAndPlantsPurchased ")))
                .StorageAndWarehousing(req.getOrDefault("StorageAndWarehousing", req.get("StorageAndWarehousing ")))
                .SuppliesPurchased(req.get("SuppliesPurchased"))
                .Taxes(req.get("Taxes"))
                .Utilities(req.get("Utilities"))
                .VeterinaryBreedingAndMedicine(req.get("VeterinaryBreedingAndMedicine"))
                .OtherExpensesA(otherExpenses.get("OtherExpensesA"))
                .OtherExpensesAValue(otherExpensesValues.get("OtherExpensesAValue"))
                .OtherExpensesB(otherExpenses.get("OtherExpensesB"))
                .OtherExpensesBValue(otherExpensesValues.get("OtherExpensesBValue"))
                .OtherExpensesC(otherExpenses.get("OtherExpensesC"))
                .OtherExpensesCValue(otherExpensesValues.get("OtherExpensesCValue"))
                .OtherExpensesD(otherExpenses.get("OtherExpensesD"))
                .OtherExpensesDValue(otherExpensesValues.get("OtherExpensesDValue"))
                .OtherExpensesE(otherExpenses.get("OtherExpensesE"))
                .OtherExpensesEValue(otherExpensesValues.get("OtherExpensesEValue"))
                .OtherExpensesF(otherExpenses.get("OtherExpensesF"))
                .OtherExpensesFValue(otherExpensesValues.get("OtherExpensesFValue"))
                .TotalExpenses(req.get("TotalExpenses"))
                .Net(req.get("Net"))
                .AllInvestmentCheckBox(req.get("AllInvestmentCheckBox"))
                .SomeInvestmentCheckBox(req.get("SomeInvestmentCheckBox"))
                .build();
    }

    public void fillPdfs(List<Map<String, Object>> payload) throws IOException {
        log.debug("in fillPdfs conversion");
        ScheduleF scheduleF = jsonToScheduleF(payload);
        Map<String, Object> scheduleFMap = gson.fromJson(gson.toJson(scheduleF), new TypeToken<Map<String, Object>>() {
        });
        Map<String, Object> fieldValue = fieldValue(scheduleFMap);
        commonUtils.fillPdf(inputPdfPath, outputPdfPath, fieldValue);
    }

    public Map<String, Object> fieldValue(Map<String, Object> scheduleF) {
        log.debug("setting fieldValue");
        Map<String, Object> fieldValue = new HashMap<>();
        Map<String, Object> fieldLocationMap = ScheduleFFormFieldLocationService.getScheduleFFieldsLocationMap();
        for (Map.Entry<String, Object> entry : scheduleF.entrySet())
            if (fieldLocationMap.containsKey(entry.getKey()))
                fieldValue.put(fieldLocationMap.get(entry.getKey()).toString(), entry.getValue());
        ScheduleFFormFieldLocationService.setDynamicFields(fieldValue);
        return fieldValue;
    }

}