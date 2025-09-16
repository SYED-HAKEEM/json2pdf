package com.syed.json2pdf.formservices.scheduleF;

import com.syed.json2pdf.utils.CommonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@Component
@Slf4j
public class ScheduleFFormFieldLocationService {

    public static Map<String, Object> getScheduleFFieldsLocationMap() {
        log.debug("in getScheduleFFieldsLocationMap");
        Map<String, Object> scheduleFFieldsLocations = new HashMap<>();
        scheduleFFieldsLocations.put("name", "topmostSubform[0].Page1[0].f1_01[0]");
        scheduleFFieldsLocations.put("ssn", "topmostSubform[0].Page1[0].f1_02[0]");
        scheduleFFieldsLocations.put("crop", "topmostSubform[0].Page1[0].f1_03[0]");
        scheduleFFieldsLocations.put("code", "topmostSubform[0].Page1[0].CombField_LineB[0].f1_04[0]");
        scheduleFFieldsLocations.put("cash", "topmostSubform[0].Page1[0].LineC_ReadOrder[0].c1_1[0]");
        scheduleFFieldsLocations.put("accrual", "topmostSubform[0].Page1[0].LineC_ReadOrder[0].c1_1[1]");
        scheduleFFieldsLocations.put("ein", "topmostSubform[0].Page1[0].CombField_LineD[0].f1_05[0]");
        scheduleFFieldsLocations.put("materiallyParticipateYes", "topmostSubform[0].Page1[0].c1_2[0]");
        scheduleFFieldsLocations.put("materiallyParticipateNo", "topmostSubform[0].Page1[0].c1_2[1]");
        scheduleFFieldsLocations.put("paymentsYes", "topmostSubform[0].Page1[0].c1_3[0]");
        scheduleFFieldsLocations.put("paymentsNo", "topmostSubform[0].Page1[0].c1_3[1]");
        scheduleFFieldsLocations.put("fileYes", "topmostSubform[0].Page1[0].c1_4[0]");
        scheduleFFieldsLocations.put("fileNo", "topmostSubform[0].Page1[0].c1_4[1]");
        scheduleFFieldsLocations.put("Income", "topmostSubform[0].Page1[0].f1_06[0]"); //key sync to default json
        scheduleFFieldsLocations.put("CostOrOtherBasisOfLivestock", "topmostSubform[0].Page1[0].f1_07[0]"); //key sync to default json
        scheduleFFieldsLocations.put("subCalPartI1c", "topmostSubform[0].Page1[0].f1_08[0]");
        scheduleFFieldsLocations.put("AccrualCostOfLivestock", "topmostSubform[0].Page1[0].f1_09[0]");
        scheduleFFieldsLocations.put("TotalCooperativeDistributions", "topmostSubform[0].Page1[0].f1_10[0]"); //key sync to default json
        scheduleFFieldsLocations.put("TaxableCooperativeDistributions", "topmostSubform[0].Page1[0].f1_11[0]"); //key sync to default json
        scheduleFFieldsLocations.put("AgriculturalProgramPayments", "topmostSubform[0].Page1[0].f1_12[0]"); //key sync to default json
        scheduleFFieldsLocations.put("TaxableAgriculturalProgramPayments", "topmostSubform[0].Page1[0].f1_13[0]");
        scheduleFFieldsLocations.put("CommodityCreditLoans", "topmostSubform[0].Page1[0].f1_14[0]"); //key sync to default json
        scheduleFFieldsLocations.put("TotalCommodityCreditLoans", "topmostSubform[0].Page1[0].f1_15[0]"); //key sync to default json
        scheduleFFieldsLocations.put("TaxableCommodityCreditLoans", "topmostSubform[0].Page1[0].f1_16[0]"); //key sync to default json
        scheduleFFieldsLocations.put("TotalCropInsuranceProceeds", "topmostSubform[0].Page1[0].f1_17[0]"); //key sync to default json
        scheduleFFieldsLocations.put("TaxableCropInsuranceProceeds", "topmostSubform[0].Page1[0].f1_18[0]");
        scheduleFFieldsLocations.put("electionCheckBox", "topmostSubform[0].Page1[0].c1_5[0]");
        scheduleFFieldsLocations.put("amountDeferred", "topmostSubform[0].Page1[0].f1_19[0]");
        scheduleFFieldsLocations.put("IncomeCustomHire", "topmostSubform[0].Page1[0].f1_20[0]");
        scheduleFFieldsLocations.put("OtherIncome", "topmostSubform[0].Page1[0].f1_21[0]");
        scheduleFFieldsLocations.put("GrossIncome", "topmostSubform[0].Page1[0].f1_22[0]");
        scheduleFFieldsLocations.put("CarAndTruckExpenses", "topmostSubform[0].Page1[0].Lines10-22[0].f1_23[0]"); //key sync to default json
        scheduleFFieldsLocations.put("Chemicals", "topmostSubform[0].Page1[0].Lines10-22[0].f1_24[0]"); //key sync to default json
        scheduleFFieldsLocations.put("ConservationExpenses", "topmostSubform[0].Page1[0].Lines10-22[0].f1_25[0]"); //key sync to default json
        scheduleFFieldsLocations.put("CustomHire", "topmostSubform[0].Page1[0].Lines10-22[0].f1_26[0]"); //key sync to default json
        scheduleFFieldsLocations.put("Depreciation", "topmostSubform[0].Page1[0].Lines10-22[0].f1_27[0]"); //key sync to default json
        scheduleFFieldsLocations.put("EmployeeBenefitPrograms", "topmostSubform[0].Page1[0].Lines10-22[0].f1_28[0]"); //key sync to default json
        scheduleFFieldsLocations.put("FeedPurchased", "topmostSubform[0].Page1[0].Lines10-22[0].f1_29[0]"); //key sync to default json
        scheduleFFieldsLocations.put("FertilizerAndLime", "topmostSubform[0].Page1[0].Lines10-22[0].f1_30[0]"); //key sync to default json
        scheduleFFieldsLocations.put("FreightAndTrucking", "topmostSubform[0].Page1[0].Lines10-22[0].f1_31[0]"); //key sync to default json
        scheduleFFieldsLocations.put("GasolineFuelAndOil", "topmostSubform[0].Page1[0].Lines10-22[0].f1_32[0]"); //key sync to default json
        scheduleFFieldsLocations.put("Insurance", "topmostSubform[0].Page1[0].Lines10-22[0].f1_33[0]"); //key sync to default json
        scheduleFFieldsLocations.put("MortgageInterest", "topmostSubform[0].Page1[0].Lines10-22[0].f1_34[0]"); //key sync to default json
        scheduleFFieldsLocations.put("OtherInterest", "topmostSubform[0].Page1[0].Lines10-22[0].f1_35[0]"); //key sync to default json
        scheduleFFieldsLocations.put("LaborHired", "topmostSubform[0].Page1[0].Lines10-22[0].f1_36[0]"); //key sync to default json
        scheduleFFieldsLocations.put("PensionAndProfitSharing", "topmostSubform[0].Page1[0].f1_37[0]"); //key sync to default json
        scheduleFFieldsLocations.put("RentVehiclesMachineryAndEquipment", "topmostSubform[0].Page1[0].f1_38[0]"); //key sync to default json
        scheduleFFieldsLocations.put("RentOther", "topmostSubform[0].Page1[0].f1_39[0]"); //key sync to default json
        scheduleFFieldsLocations.put("RepairsAndMaintenance", "topmostSubform[0].Page1[0].f1_40[0]"); //key sync to default json
        scheduleFFieldsLocations.put("SeedAndPlantsPurchased", "topmostSubform[0].Page1[0].f1_41[0]"); //key sync to default json
        scheduleFFieldsLocations.put("StorageAndWarehousing", "topmostSubform[0].Page1[0].f1_42[0]"); //key sync to default json
        scheduleFFieldsLocations.put("SuppliesPurchased", "topmostSubform[0].Page1[0].f1_43[0]"); //key sync to default json
        scheduleFFieldsLocations.put("Taxes", "topmostSubform[0].Page1[0].f1_44[0]"); //key sync to default json
        scheduleFFieldsLocations.put("Utilities", "topmostSubform[0].Page1[0].f1_45[0]"); //key sync to default json
        scheduleFFieldsLocations.put("VeterinaryBreedingAndMedicine", "topmostSubform[0].Page1[0].f1_46[0]"); //key sync to default json
        scheduleFFieldsLocations.put("OtherExpensesA", "topmostSubform[0].Page1[0].f1_47[0]");
        scheduleFFieldsLocations.put("OtherExpensesAValue", "topmostSubform[0].Page1[0].f1_48[0]");
        scheduleFFieldsLocations.put("OtherExpensesB", "topmostSubform[0].Page1[0].f1_49[0]");
        scheduleFFieldsLocations.put("OtherExpensesBValue", "topmostSubform[0].Page1[0].f1_50[0]");
        scheduleFFieldsLocations.put("OtherExpensesC", "topmostSubform[0].Page1[0].f1_51[0]");
        scheduleFFieldsLocations.put("OtherExpensesCValue", "topmostSubform[0].Page1[0].f1_52[0]");
        scheduleFFieldsLocations.put("OtherExpensesD", "topmostSubform[0].Page1[0].f1_53[0]");
        scheduleFFieldsLocations.put("OtherExpensesDValue", "topmostSubform[0].Page1[0].f1_54[0]");
        scheduleFFieldsLocations.put("OtherExpensesE", "topmostSubform[0].Page1[0].f1_55[0]");
        scheduleFFieldsLocations.put("OtherExpensesEValue", "topmostSubform[0].Page1[0].f1_56[0]");
        scheduleFFieldsLocations.put("OtherExpensesF", "topmostSubform[0].Page1[0].f1_57[0]");
        scheduleFFieldsLocations.put("OtherExpensesFValue", "topmostSubform[0].Page1[0].f1_58[0]");
        scheduleFFieldsLocations.put("TotalExpenses", "topmostSubform[0].Page1[0].f1_59[0]");
        scheduleFFieldsLocations.put("Net", "topmostSubform[0].Page1[0].f1_60[0]");
        scheduleFFieldsLocations.put("AllInvestmentCheckBox", "topmostSubform[0].Page1[0].c1_6[0]");
        scheduleFFieldsLocations.put("SomeInvestmentCheckBox", "topmostSubform[0].Page1[0].c1_6[1]");

        return scheduleFFieldsLocations;
    }

    public static void setDynamicFields(Map<String, Object> fieldValue) {
        log.debug("in setDynamicFields");
        double Income = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_06[0]"));
        double CostOrOtherBasisOfLivestock = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_07[0]"));
        double subCalPartI1c = Income - CostOrOtherBasisOfLivestock;
        fieldValue.put("topmostSubform[0].Page1[0].f1_08[0]", NumberFormat.getCurrencyInstance(Locale.US).format(subCalPartI1c));
        double AccrualCostOfLivestock = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_09[0]"));
        double TaxableCooperativeDistributions = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_11[0]"));
        double TaxableAgriculturalProgramPayments = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_13[0]"));
        double CommodityCreditLoans = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_14[0]"));
        double TaxableCommodityCreditLoans = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_16[0]"));
        double TaxableCropInsuranceProceeds = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_18[0]"));
        double amountDeferred = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_19[0]"));
        double IncomeCustomHire = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_20[0]"));
        double OtherIncome = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_21[0]"));
        double GrossIncome = 0;
        GrossIncome += subCalPartI1c + AccrualCostOfLivestock + TaxableCooperativeDistributions + TaxableAgriculturalProgramPayments
                + CommodityCreditLoans + TaxableCommodityCreditLoans + TaxableCropInsuranceProceeds + amountDeferred
                + IncomeCustomHire + OtherIncome;
        fieldValue.put("topmostSubform[0].Page1[0].f1_22[0]", NumberFormat.getCurrencyInstance(Locale.US).format(GrossIncome));
        double CarAndTruckExpenses = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines10-22[0].f1_23[0]"));
        double Chemicals = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines10-22[0].f1_24[0]"));
        double ConservationExpenses = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines10-22[0].f1_25[0]"));
        double CustomHire = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines10-22[0].f1_26[0]"));
        double Depreciation = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines10-22[0].f1_27[0]"));
        double EmployeeBenefitPrograms = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines10-22[0].f1_28[0]"));
        double FeedPurchased = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines10-22[0].f1_29[0]"));
        double FertilizerAndLime = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines10-22[0].f1_30[0]"));
        double FreightAndTrucking = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines10-22[0].f1_31[0]"));
        double GasolineFuelAndOil = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines10-22[0].f1_32[0]"));
        double Insurance = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines10-22[0].f1_33[0]"));
        double MortgageInterest = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines10-22[0].f1_34[0]"));
        double OtherInterest = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines10-22[0].f1_35[0]"));
        double LaborHired = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines10-22[0].f1_36[0]"));
        double PensionAndProfitSharing = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_37[0]"));
        double RentVehiclesMachineryAndEquipment = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_38[0]"));
        double RentOther = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_39[0]"));
        double RepairsAndMaintenance = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_40[0]"));
        double SeedAndPlantsPurchased = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_41[0]"));
        double StorageAndWarehousing = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_42[0]"));
        double SuppliesPurchased = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_43[0]"));
        double Taxes = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_44[0]"));
        double Utilities = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_45[0]"));
        double VeterinaryBreedingAndMedicine = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_46[0]"));
        double OtherExpensesAValue = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_48[0]"));
        double OtherExpensesBValue = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_50[0]"));
        double OtherExpensesCValue = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_52[0]"));
        double OtherExpensesDValue = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_54[0]"));
        double OtherExpensesEValue = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_56[0]"));
        double OtherExpensesFValue = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_58[0]"));
        double TotalExpenses = 0;
        TotalExpenses += CarAndTruckExpenses + Chemicals + ConservationExpenses + CustomHire + Depreciation + EmployeeBenefitPrograms
                + FeedPurchased + FertilizerAndLime + FreightAndTrucking + GasolineFuelAndOil + Insurance + MortgageInterest + OtherInterest
                + LaborHired + PensionAndProfitSharing + RentVehiclesMachineryAndEquipment + RentOther + RepairsAndMaintenance
                + SeedAndPlantsPurchased + StorageAndWarehousing + SuppliesPurchased + Taxes + Utilities + VeterinaryBreedingAndMedicine
                + OtherExpensesAValue + OtherExpensesBValue + OtherExpensesCValue + OtherExpensesDValue + OtherExpensesEValue + OtherExpensesFValue;
        fieldValue.put("topmostSubform[0].Page1[0].f1_59[0]", NumberFormat.getCurrencyInstance(Locale.US).format(TotalExpenses));
        double Net = GrossIncome - TotalExpenses;
        fieldValue.put("topmostSubform[0].Page1[0].f1_60[0]", NumberFormat.getCurrencyInstance(Locale.US).format(Net));
    }

}