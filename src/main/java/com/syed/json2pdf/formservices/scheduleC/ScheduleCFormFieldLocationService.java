package com.syed.json2pdf.formservices.scheduleC;

import com.syed.json2pdf.utils.CommonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@Component
@Slf4j
public class ScheduleCFormFieldLocationService {

    public static Map<String, Object> getScheduleCFieldsLocationMap() {
        log.debug("in getScheduleCFieldsLocationMap");
        Map<String, Object> scheduleCFieldsLocations = new HashMap<>();
        scheduleCFieldsLocations.put("name", "topmostSubform[0].Page1[0].Pg1Header[0].f1_1[0]");
        scheduleCFieldsLocations.put("ssn", "topmostSubform[0].Page1[0].f1_2[0]");
        scheduleCFieldsLocations.put("principleBusiness", "topmostSubform[0].Page1[0].f1_3[0]");
        scheduleCFieldsLocations.put("code", "topmostSubform[0].Page1[0].BComb[0].f1_4[0]");
        scheduleCFieldsLocations.put("businessName", "topmostSubform[0].Page1[0].f1_5[0]");
        scheduleCFieldsLocations.put("employerId", "topmostSubform[0].Page1[0].DComb[0].f1_6[0]");
        scheduleCFieldsLocations.put("businessAddressLine1", "topmostSubform[0].Page1[0].f1_7[0]");
        scheduleCFieldsLocations.put("businessAddressLine2", "topmostSubform[0].Page1[0].f1_8[0]");
        scheduleCFieldsLocations.put("cashCheckBox", "topmostSubform[0].Page1[0].c1_1[0]");
        scheduleCFieldsLocations.put("accrualCheckBox", "topmostSubform[0].Page1[0].c1_1[1]");
        scheduleCFieldsLocations.put("otherCheckBox", "topmostSubform[0].Page1[0].c1_1[2]");
        scheduleCFieldsLocations.put("specifyOthers", "topmostSubform[0].Page1[0].f1_9[0]");
        scheduleCFieldsLocations.put("materiallyParticipatedYes", "topmostSubform[0].Page1[0].c1_2[0]");
        scheduleCFieldsLocations.put("materiallyParticipatedNo", "topmostSubform[0].Page1[0].c1_2[1]");
        scheduleCFieldsLocations.put("businessCheckBox", "topmostSubform[0].Page1[0].c1_3[0]");
        scheduleCFieldsLocations.put("paymentsYes", "topmostSubform[0].Page1[0].c1_4[0]");
        scheduleCFieldsLocations.put("paymentsNo", "topmostSubform[0].Page1[0].c1_4[1]");
        scheduleCFieldsLocations.put("filedYes", "topmostSubform[0].Page1[0].c1_5[0]");
        scheduleCFieldsLocations.put("filedNo", "topmostSubform[0].Page1[0].c1_5[1]");
        scheduleCFieldsLocations.put("grossReceiptsCheckBox", "topmostSubform[0].Page1[0].c1_6[0]");
        scheduleCFieldsLocations.put("grossReceiptsAmount", "topmostSubform[0].Page1[0].f1_10[0]");
        scheduleCFieldsLocations.put("returnsAndAllowances", "topmostSubform[0].Page1[0].f1_11[0]");
        scheduleCFieldsLocations.put("incomeSubLine", "topmostSubform[0].Page1[0].f1_12[0]");
        scheduleCFieldsLocations.put("goodsSoldCost", "topmostSubform[0].Page1[0].f1_13[0]");
        scheduleCFieldsLocations.put("grossProfitSubLine", "topmostSubform[0].Page1[0].f1_14[0]");
        scheduleCFieldsLocations.put("otherIncome", "topmostSubform[0].Page1[0].f1_15[0]");
        scheduleCFieldsLocations.put("grossIncomeAddLine", "topmostSubform[0].Page1[0].f1_16[0]");
        scheduleCFieldsLocations.put("advertising", "topmostSubform[0].Page1[0].Lines8-17[0].f1_17[0]");
        scheduleCFieldsLocations.put("carAndTruckExpenses", "topmostSubform[0].Page1[0].Lines8-17[0].f1_18[0]");
        scheduleCFieldsLocations.put("commissionAndFees", "topmostSubform[0].Page1[0].Lines8-17[0].f1_19[0]");
        scheduleCFieldsLocations.put("contractLabour", "topmostSubform[0].Page1[0].Lines8-17[0].f1_20[0]");
        scheduleCFieldsLocations.put("depletion", "topmostSubform[0].Page1[0].Lines8-17[0].f1_21[0]");
        scheduleCFieldsLocations.put("depreciation", "topmostSubform[0].Page1[0].Lines8-17[0].f1_22[0]");
        scheduleCFieldsLocations.put("employeeBenefitPrograms", "topmostSubform[0].Page1[0].Lines8-17[0].f1_23[0]");
        scheduleCFieldsLocations.put("insurance", "topmostSubform[0].Page1[0].Lines8-17[0].f1_24[0]");
        scheduleCFieldsLocations.put("mortgageInterest", "topmostSubform[0].Page1[0].Lines8-17[0].f1_25[0]");
        scheduleCFieldsLocations.put("otherInterest", "topmostSubform[0].Page1[0].Lines8-17[0].f1_26[0]");
        scheduleCFieldsLocations.put("legalServices", "topmostSubform[0].Page1[0].Lines8-17[0].f1_27[0]");
        scheduleCFieldsLocations.put("officeExpense", "topmostSubform[0].Page1[0].Lines18-27[0].f1_28[0]");
        scheduleCFieldsLocations.put("pensionPlan", "topmostSubform[0].Page1[0].Lines18-27[0].f1_29[0]");
        scheduleCFieldsLocations.put("machineryRents", "topmostSubform[0].Page1[0].Lines18-27[0].f1_30[0]");
        scheduleCFieldsLocations.put("otherBusinessProperty", "topmostSubform[0].Page1[0].Lines18-27[0].f1_31[0]");
        scheduleCFieldsLocations.put("repairsAndMaintenance", "topmostSubform[0].Page1[0].Lines18-27[0].f1_32[0]");
        scheduleCFieldsLocations.put("supplies", "topmostSubform[0].Page1[0].Lines18-27[0].f1_33[0]");
        scheduleCFieldsLocations.put("taxesAndLicenses", "topmostSubform[0].Page1[0].Lines18-27[0].f1_34[0]");
        scheduleCFieldsLocations.put("travel", "topmostSubform[0].Page1[0].Lines18-27[0].f1_35[0]");
        scheduleCFieldsLocations.put("deductibleMeals", "topmostSubform[0].Page1[0].Lines18-27[0].f1_36[0]");
        scheduleCFieldsLocations.put("utilities", "topmostSubform[0].Page1[0].Lines18-27[0].f1_37[0]");
        scheduleCFieldsLocations.put("wages", "topmostSubform[0].Page1[0].Lines18-27[0].f1_38[0]");
        scheduleCFieldsLocations.put("otherExpenses", "topmostSubform[0].Page1[0].Lines18-27[0].f1_39[0]");
        scheduleCFieldsLocations.put("energy", "topmostSubform[0].Page1[0].Lines18-27[0].f1_40[0]");
        scheduleCFieldsLocations.put("totalExpenses", "topmostSubform[0].Page1[0].f1_41[0]");
        scheduleCFieldsLocations.put("tentativeProfit", "topmostSubform[0].Page1[0].f1_42[0]");
        scheduleCFieldsLocations.put("totalSquareFootage", "topmostSubform[0].Page1[0].Line30_ReadOrder[0].f1_43[0]");
        scheduleCFieldsLocations.put("businessSquareFootage", "topmostSubform[0].Page1[0].Line30_ReadOrder[0].f1_44[0]");
        scheduleCFieldsLocations.put("squareFootage", "topmostSubform[0].Page1[0].f1_45[0]");
        scheduleCFieldsLocations.put("netProfit", "topmostSubform[0].Page1[0].f1_46[0]");
        scheduleCFieldsLocations.put("allInvestmentRiskCheckBox", "topmostSubform[0].Page1[0].c1_7[0]");
        scheduleCFieldsLocations.put("someInvestmentRiskCheckBox", "topmostSubform[0].Page1[0].c1_7[1]");
        scheduleCFieldsLocations.put("costCheckBox", "topmostSubform[0].Page2[0].c2_1[0]");
        scheduleCFieldsLocations.put("costLowerCheckBox", "topmostSubform[0].Page2[0].c2_2[0]");
        scheduleCFieldsLocations.put("otherInventoryCheckBox", "topmostSubform[0].Page2[0].c2_3[0]");
        scheduleCFieldsLocations.put("inventoryChangeYes", "topmostSubform[0].Page2[0].c2_4[0]");
        scheduleCFieldsLocations.put("inventoryChangeNo", "topmostSubform[0].Page2[0].c2_4[1]");
        scheduleCFieldsLocations.put("beginningInventory", "topmostSubform[0].Page2[0].f2_1[0]");
        scheduleCFieldsLocations.put("purchases", "topmostSubform[0].Page2[0].f2_2[0]");
        scheduleCFieldsLocations.put("labourCost", "topmostSubform[0].Page2[0].f2_3[0]");
        scheduleCFieldsLocations.put("materialsAndSupplies", "topmostSubform[0].Page2[0].f2_4[0]");
        scheduleCFieldsLocations.put("otherCosts", "topmostSubform[0].Page2[0].f2_5[0]");
        scheduleCFieldsLocations.put("goodsAddLine", "topmostSubform[0].Page2[0].f2_6[0]");
        scheduleCFieldsLocations.put("endingInventory", "topmostSubform[0].Page2[0].f2_7[0]");
        scheduleCFieldsLocations.put("goodsSubLine", "topmostSubform[0].Page2[0].f2_8[0]");
        scheduleCFieldsLocations.put("month", "topmostSubform[0].Page2[0].f2_9[0]");
        scheduleCFieldsLocations.put("day", "topmostSubform[0].Page2[0].f2_10[0]");
        scheduleCFieldsLocations.put("year", "topmostSubform[0].Page2[0].f2_11[0]");
        scheduleCFieldsLocations.put("businessMiles", "topmostSubform[0].Page2[0].f2_12[0]");
        scheduleCFieldsLocations.put("commutingMiles", "topmostSubform[0].Page2[0].f2_13[0]");
        scheduleCFieldsLocations.put("otherMiles", "topmostSubform[0].Page2[0].f2_14[0]");
        scheduleCFieldsLocations.put("vehicleAvailabilityYes", "topmostSubform[0].Page2[0].c2_5[0]");
        scheduleCFieldsLocations.put("vehicleAvailabilityNo", "topmostSubform[0].Page2[0].c2_5[1]");
        scheduleCFieldsLocations.put("anotherVehicleYes", "topmostSubform[0].Page2[0].c2_6[0]");
        scheduleCFieldsLocations.put("anotherVehicleNo", "topmostSubform[0].Page2[0].c2_6[1]");
        scheduleCFieldsLocations.put("evidenceSupportYes", "topmostSubform[0].Page2[0].c2_7[0]");
        scheduleCFieldsLocations.put("evidenceSupportNo", "topmostSubform[0].Page2[0].c2_7[1]");
        scheduleCFieldsLocations.put("writtenEvidenceYes", "topmostSubform[0].Page2[0].c2_8[0]");
        scheduleCFieldsLocations.put("writtenEvidenceNo", "topmostSubform[0].Page2[0].c2_8[1]");
        scheduleCFieldsLocations.put("businessExpense1", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_15[0]");
        scheduleCFieldsLocations.put("businessExpenseAmount1", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_16[0]");
        scheduleCFieldsLocations.put("businessExpense2", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_17[0]");
        scheduleCFieldsLocations.put("businessExpenseAmount2", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_18[0]");
        scheduleCFieldsLocations.put("businessExpense3", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_19[0]");
        scheduleCFieldsLocations.put("businessExpenseAmount3", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_20[0]");
        scheduleCFieldsLocations.put("businessExpense4", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_21[0]");
        scheduleCFieldsLocations.put("businessExpenseAmount4", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_22[0]");
        scheduleCFieldsLocations.put("businessExpense5", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_23[0]");
        scheduleCFieldsLocations.put("businessExpenseAmount5", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_24[0]");
        scheduleCFieldsLocations.put("businessExpense6", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_25[0]");
        scheduleCFieldsLocations.put("businessExpenseAmount6", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_26[0]");
        scheduleCFieldsLocations.put("businessExpense7", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_27[0]");
        scheduleCFieldsLocations.put("businessExpenseAmount7", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_28[0]");
        scheduleCFieldsLocations.put("businessExpense8", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_29[0]");
        scheduleCFieldsLocations.put("businessExpenseAmount8", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_30[0]");
        scheduleCFieldsLocations.put("businessExpense9", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_31[0]");
        scheduleCFieldsLocations.put("businessExpenseAmount9", "topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_32[0]");
        scheduleCFieldsLocations.put("totalOtherExpenses", "topmostSubform[0].Page2[0].f2_33[0]");
        return scheduleCFieldsLocations;
    }

    public static void setDynamicFields(Map<String, Object> fieldValue) {
        log.debug("in setDynamicFields");
        double grossReceiptsAmount = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_10[0]"));
        double returnsAndAllowances = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_11[0]"));
        double incomeSubLine = grossReceiptsAmount - returnsAndAllowances;
        double totalOtherExpenses = 0;
        double endingInventory = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page2[0].f2_7[0]"));
        double goodsSold = 0;
        double businessExpenses = 0;
        for (int i = 1; i < 6; i++)
            goodsSold += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page2[0].f2_" + i + "[0]"));
        for (int i = 16; i < 34; i += 2)
            totalOtherExpenses += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page2[0].PartVTable[0].Item1[0].f2_" + i + "[0]"));
        businessExpenses = totalOtherExpenses;
        fieldValue.put("topmostSubform[0].Page2[0].f2_33[0]", NumberFormat.getCurrencyInstance(Locale.US).format(totalOtherExpenses));
        totalOtherExpenses += goodsSold - endingInventory;
        double otherIncome = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_15[0]"));
        double grossIncome = incomeSubLine - totalOtherExpenses + otherIncome;
        fieldValue.put("topmostSubform[0].Page1[0].f1_12[0]", NumberFormat.getCurrencyInstance(Locale.US).format(incomeSubLine));
        fieldValue.put("topmostSubform[0].Page1[0].f1_13[0]", NumberFormat.getCurrencyInstance(Locale.US).format(totalOtherExpenses));
        fieldValue.put("topmostSubform[0].Page1[0].f1_14[0]", NumberFormat.getCurrencyInstance(Locale.US).format(incomeSubLine - totalOtherExpenses));
        fieldValue.put("topmostSubform[0].Page1[0].f1_16[0]", NumberFormat.getCurrencyInstance(Locale.US).format(grossIncome));
        double totalExpenses = 0;
        for (int i = 17; i < 28; i++)
            totalExpenses += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines8-17[0].f1_" + i + "[0]"));
        fieldValue.put("topmostSubform[0].Page1[0].Lines18-27[0].f1_39[0]", NumberFormat.getCurrencyInstance(Locale.US).format(businessExpenses));
        for (int i = 28; i < 41; i++)
            totalExpenses += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Lines18-27[0].f1_" + i + "[0]"));
        fieldValue.put("topmostSubform[0].Page1[0].f1_41[0]", NumberFormat.getCurrencyInstance(Locale.US).format(totalExpenses));
        double tentativeProfit = grossIncome - totalExpenses;
        fieldValue.put("topmostSubform[0].Page1[0].f1_42[0]", NumberFormat.getCurrencyInstance(Locale.US).format(tentativeProfit));
        double squareFootage = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_45[0]"));
        fieldValue.put("topmostSubform[0].Page1[0].f1_46[0]", NumberFormat.getCurrencyInstance(Locale.US).format(tentativeProfit - squareFootage));
        fieldValue.put("topmostSubform[0].Page2[0].f2_6[0]", NumberFormat.getCurrencyInstance(Locale.US).format(goodsSold));
        fieldValue.put("topmostSubform[0].Page2[0].f2_8[0]", NumberFormat.getCurrencyInstance(Locale.US).format(goodsSold - endingInventory));
    }

}