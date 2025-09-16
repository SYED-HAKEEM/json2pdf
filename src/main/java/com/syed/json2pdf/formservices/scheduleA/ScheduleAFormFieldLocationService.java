package com.syed.json2pdf.formservices.scheduleA;

import com.syed.json2pdf.utils.CommonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@Component
@Slf4j
public class ScheduleAFormFieldLocationService {

    public static Map<String, Object> getScheduleAFieldsLocationMap() {
        log.debug("in getScheduleAFieldsLocationMap");
        Map<String, Object> scheduleAFieldsLocations = new HashMap<>();
        scheduleAFieldsLocations.put("name", "topmostSubform[0].Page1[0].f1_1[0]");
        scheduleAFieldsLocations.put("ssn", "topmostSubform[0].Page1[0].f1_2[0]");
        scheduleAFieldsLocations.put("medicalExpenses", "topmostSubform[0].Page1[0].f1_3[0]");
        scheduleAFieldsLocations.put("form1040Amount", "topmostSubform[0].Page1[0].f1_4[0]");
        scheduleAFieldsLocations.put("multiplyLine", "topmostSubform[0].Page1[0].f1_5[0]");
        scheduleAFieldsLocations.put("subtractLine", "topmostSubform[0].Page1[0].f1_6[0]");
        scheduleAFieldsLocations.put("taxCheckBox", "topmostSubform[0].Page1[0].c1_1[0]");
        scheduleAFieldsLocations.put("stateAndLocalIncomeTax", "topmostSubform[0].Page1[0].f1_7[0]");
        scheduleAFieldsLocations.put("stateAndLocalRealEstateTax", "topmostSubform[0].Page1[0].f1_8[0]");
        scheduleAFieldsLocations.put("stateAndLocalPersonalPropertyTaxes", "topmostSubform[0].Page1[0].f1_9[0]");
        scheduleAFieldsLocations.put("totalStateTaxes", "topmostSubform[0].Page1[0].f1_10[0]");
        scheduleAFieldsLocations.put("taxCal", "topmostSubform[0].Page1[0].f1_11[0]");
        scheduleAFieldsLocations.put("otherTaxTypeLine1", "topmostSubform[0].Page1[0].f1_12[0]");
        scheduleAFieldsLocations.put("otherTaxTypeLine2", "topmostSubform[0].Page1[0].f1_13[0]");
        scheduleAFieldsLocations.put("otherTaxesAmount", "topmostSubform[0].Page1[0].f1_14[0]");
        scheduleAFieldsLocations.put("totalTaxes", "topmostSubform[0].Page1[0].f1_15[0]");
        scheduleAFieldsLocations.put("mortgageCheckBox", "topmostSubform[0].Page1[0].Line8_ReadOrder[0].c1_2[0]");
        scheduleAFieldsLocations.put("mortgageReported", "topmostSubform[0].Page1[0].f1_16[0]");
        scheduleAFieldsLocations.put("mortgageInfoLine1", "topmostSubform[0].Page1[0].f1_17[0]");
        scheduleAFieldsLocations.put("mortgageInfoLine2", "topmostSubform[0].Page1[0].f1_18[0]");
        scheduleAFieldsLocations.put("mortgageNotReported", "topmostSubform[0].Page1[0].f1_19[0]");
        scheduleAFieldsLocations.put("pointsNotReported", "topmostSubform[0].Page1[0].f1_20[0]");
        scheduleAFieldsLocations.put("interestCal", "topmostSubform[0].Page1[0].f1_22[0]");
        scheduleAFieldsLocations.put("investmentInterest", "topmostSubform[0].Page1[0].f1_23[0]");
        scheduleAFieldsLocations.put("finalInterestCal", "topmostSubform[0].Page1[0].f1_24[0]");
        scheduleAFieldsLocations.put("giftsByCash", "topmostSubform[0].Page1[0].f1_25[0]");
        scheduleAFieldsLocations.put("otherThanByCash", "topmostSubform[0].Page1[0].f1_26[0]");
        scheduleAFieldsLocations.put("carryOver", "topmostSubform[0].Page1[0].f1_27[0]");
        scheduleAFieldsLocations.put("giftCal", "topmostSubform[0].Page1[0].f1_28[0]");
        scheduleAFieldsLocations.put("casualtyLosses", "topmostSubform[0].Page1[0].f1_29[0]");
        scheduleAFieldsLocations.put("otherDeductionTypeLine1", "topmostSubform[0].Page1[0].f1_30[0]");
        scheduleAFieldsLocations.put("otherDeductionTypeLine2", "topmostSubform[0].Page1[0].f1_31[0]");
        scheduleAFieldsLocations.put("otherDeductionTypeLine3", "topmostSubform[0].Page1[0].f1_32[0]");
        scheduleAFieldsLocations.put("otherDeductionAmount", "topmostSubform[0].Page1[0].f1_33[0]");
        scheduleAFieldsLocations.put("finalCal", "topmostSubform[0].Page1[0].f1_34[0]");
        scheduleAFieldsLocations.put("electCheckBox", "topmostSubform[0].Page1[0].Line18_ReadOrder[0].c1_3[0]");
        return scheduleAFieldsLocations;
    }

    public static void setDynamicFields(Map<String, Object> fieldValue) {
        log.debug("in setDynamicFields");
        fieldValue.put("topmostSubform[0].Page1[0].f1_5[0]", fieldValue.get(CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_5[0]"))));
        double medicalExpense = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_3[0]"));
        double multiplyLine = 0.075 * CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_4[0]"));
        double net = multiplyLine - medicalExpense;
        if (net > 0) net = 0;
        if (multiplyLine != 0)
            fieldValue.put("topmostSubform[0].Page1[0].f1_5[0]", NumberFormat.getCurrencyInstance(Locale.US).format(multiplyLine));
        if (medicalExpense == 0 && multiplyLine == 0) fieldValue.put("topmostSubform[0].Page1[0].f1_6[0]", null);
        else
            fieldValue.put("topmostSubform[0].Page1[0].f1_6[0]", NumberFormat.getCurrencyInstance(Locale.US).format(net));
        double fiveA = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_7[0]"));
        double fiveB = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_8[0]"));
        double fiveC = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_9[0]"));
        double fiveD = fiveA + fiveB + fiveC;
        double fiveE = 10000 < fiveD ? 10000 : fiveD;
        double otherTaxes = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_14[0]"));
        double finalTaxCal = fiveE + otherTaxes;
        fieldValue.put("topmostSubform[0].Page1[0].f1_10[0]", NumberFormat.getCurrencyInstance(Locale.US).format(fiveD));
        fieldValue.put("topmostSubform[0].Page1[0].f1_11[0]", NumberFormat.getCurrencyInstance(Locale.US).format(fiveE));
        fieldValue.put("topmostSubform[0].Page1[0].f1_15[0]", NumberFormat.getCurrencyInstance(Locale.US).format(finalTaxCal));
        double eightA = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_16[0]"));
        double eightB = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_17[0]"));
        double eightC = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_20[0]"));
        double eightE = eightA + eightB + eightC;
        double investmentInterest = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_23[0]"));
        double finalInterestCal = eightE + investmentInterest;
        fieldValue.put("topmostSubform[0].Page1[0].f1_22[0]", NumberFormat.getCurrencyInstance(Locale.US).format(eightE));
        fieldValue.put("topmostSubform[0].Page1[0].f1_24[0]", NumberFormat.getCurrencyInstance(Locale.US).format(finalInterestCal));
        double giftsByCash = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_25[0]"));
        double otherThanByCash = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_26[0]"));
        double carryOver = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_27[0]"));
        double totalGifts = giftsByCash + otherThanByCash + carryOver;
        fieldValue.put("topmostSubform[0].Page1[0].f1_28[0]", NumberFormat.getCurrencyInstance(Locale.US).format(totalGifts));
        double casualtyLosses = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_29[0]"));
        double otherDeductions = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_33[0]"));
        double finalCal = net + finalTaxCal + finalInterestCal + totalGifts + casualtyLosses + otherDeductions;
        fieldValue.put("topmostSubform[0].Page1[0].f1_34[0]", NumberFormat.getCurrencyInstance(Locale.US).format(finalCal));
    }

}