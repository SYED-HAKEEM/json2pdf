package com.syed.json2pdf.formservices.scheduleE;

import com.syed.json2pdf.utils.CommonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.text.NumberFormat;
import java.util.*;

@Component
@Slf4j
public class ScheduleEFormFieldLocationService {

    public static Map<String, Object> getScheduleEFieldsLocationMap() {
        log.debug("in getScheduleEFieldsLocationMap");
        Map<String, Object> scheduleEFieldsLocations = new HashMap<>();
        List<Map<String, String>> propertyFieldsLocationsList = new ArrayList<>();
        int k = 0;
        for (int j = 0; j < 3; j++) {
            Map<String, String> propertyFieldsLocations = new HashMap<>();
            propertyFieldsLocations.put("propertyAddress", "topmostSubform[0].Page1[0].Table_Line1a[0].Row" + (char) ('A' + j) + "[0].f1_" + (3 + j) + "[0]");
            propertyFieldsLocations.put("propertyType", "topmostSubform[0].Page1[0].Table_Line1b[0].Row" + (char) ('A' + j) + "[0].f1_" + (6 + j) + "[0]");
            propertyFieldsLocations.put("fairRentalDays", "topmostSubform[0].Page1[0].Table_Line2[0].Row" + (char) ('A' + j) + "[0].f1_" + (9 + j + k) + "[0]");
            propertyFieldsLocations.put("personalUseDays", "topmostSubform[0].Page1[0].Table_Line2[0].Row" + (char) ('A' + j) + "[0].f1_" + (10 + j + k) + "[0]");
            propertyFieldsLocations.put("QJV", "topmostSubform[0].Page1[0].Table_Line2[0].Row" + (char) ('A' + j) + "[0].c1_" + (3 + j) + "[0]");
            propertyFieldsLocations.put("rents", "topmostSubform[0].Page1[0].Table_Income[0].Line3[0].f1_" + (16 + j) + "[0]");
            propertyFieldsLocations.put("royalties", "topmostSubform[0].Page1[0].Table_Income[0].Line4[0].f1_" + (19 + j) + "[0]");
            propertyFieldsLocations.put("advertising", "topmostSubform[0].Page1[0].Table_Expenses[0].Line5[0].f1_" + (22 + j) + "[0]");
            propertyFieldsLocations.put("travel", "topmostSubform[0].Page1[0].Table_Expenses[0].Line6[0].f1_" + (25 + j) + "[0]");
            propertyFieldsLocations.put("maintenance", "topmostSubform[0].Page1[0].Table_Expenses[0].Line7[0].f1_" + (28 + j) + "[0]");
            propertyFieldsLocations.put("commissions", "topmostSubform[0].Page1[0].Table_Expenses[0].Line8[0].f1_" + (31 + j) + "[0]");
            propertyFieldsLocations.put("insurance", "topmostSubform[0].Page1[0].Table_Expenses[0].Line9[0].f1_" + (34 + j) + "[0]");
            propertyFieldsLocations.put("legalFee", "topmostSubform[0].Page1[0].Table_Expenses[0].Line10[0].f1_" + (37 + j) + "[0]");
            propertyFieldsLocations.put("managementFee", "topmostSubform[0].Page1[0].Table_Expenses[0].Line11[0].f1_" + (40 + j) + "[0]");
            propertyFieldsLocations.put("mortgageInterest", "topmostSubform[0].Page1[0].Table_Expenses[0].Line12[0].f1_" + (43 + j) + "[0]");
            propertyFieldsLocations.put("otherInterest", "topmostSubform[0].Page1[0].Table_Expenses[0].Line13[0].f1_" + (46 + j) + "[0]");
            propertyFieldsLocations.put("repairs", "topmostSubform[0].Page1[0].Table_Expenses[0].Line14[0].f1_" + (49 + j) + "[0]");
            propertyFieldsLocations.put("supplies", "topmostSubform[0].Page1[0].Table_Expenses[0].Line15[0].f1_" + (52 + j) + "[0]");
            propertyFieldsLocations.put("taxes", "topmostSubform[0].Page1[0].Table_Expenses[0].Line16[0].f1_" + (55 + j) + "[0]");
            propertyFieldsLocations.put("utilites", "topmostSubform[0].Page1[0].Table_Expenses[0].Line17[0].f1_" + (58 + j) + "[0]");
            propertyFieldsLocations.put("depreciationExpense", "topmostSubform[0].Page1[0].Table_Expenses[0].Line18[0].f1_" + (61 + j) + "[0]");
            propertyFieldsLocations.put("other", "topmostSubform[0].Page1[0].Table_Expenses[0].Line19[0].f1_" + (65 + j) + "[0]");
            propertyFieldsLocations.put("totalExpenses", "topmostSubform[0].Page1[0].Table_Expenses[0].Line20[0].f1_" + (68 + j) + "[0]");
            propertyFieldsLocations.put("profit", "topmostSubform[0].Page1[0].Table_Expenses[0].Line21[0].f1_" + (71 + j) + "[0]");
            propertyFieldsLocations.put("deductible", "topmostSubform[0].Page1[0].Table_Expenses[0].Line22[0].f1_" + (74 + j) + "[0]");
            propertyFieldsLocationsList.add(propertyFieldsLocations);
            k++;
        }
        scheduleEFieldsLocations.put("name", "topmostSubform[0].Page1[0].f1_1[0]");
        scheduleEFieldsLocations.put("ssn", "topmostSubform[0].Page1[0].f1_2[0]");
        scheduleEFieldsLocations.put("paymentsYes", "topmostSubform[0].Page1[0].c1_1[0]");
        scheduleEFieldsLocations.put("paymentsNo", "topmostSubform[0].Page1[0].c1_1[1]");
        scheduleEFieldsLocations.put("filedYes", "topmostSubform[0].Page1[0].c1_2[0]");
        scheduleEFieldsLocations.put("filedNo", "topmostSubform[0].Page1[0].c1_2[1]");
        scheduleEFieldsLocations.put("properties", propertyFieldsLocationsList);
        scheduleEFieldsLocations.put("otherPropertyType", "topmostSubform[0].Page1[0].f1_15[0]");
        scheduleEFieldsLocations.put("otherExpenses", "topmostSubform[0].Page1[0].Table_Expenses[0].Line19[0].f1_64[0]");
        scheduleEFieldsLocations.put("totalRentalProperties", "topmostSubform[0].Page1[0].f1_77[0]");
        scheduleEFieldsLocations.put("totalRoyaltyProperties", "topmostSubform[0].Page1[0].f1_78[0]");
        scheduleEFieldsLocations.put("totalMortgageInterest", "topmostSubform[0].Page1[0].f1_79[0]");
        scheduleEFieldsLocations.put("totalDepreciationExpense", "topmostSubform[0].Page1[0].f1_80[0]");
        scheduleEFieldsLocations.put("totalExpenses", "topmostSubform[0].Page1[0].f1_81[0]");
        scheduleEFieldsLocations.put("income", "topmostSubform[0].Page1[0].f1_82[0]");
        scheduleEFieldsLocations.put("losses", "topmostSubform[0].Page1[0].f1_83[0]");
        scheduleEFieldsLocations.put("total", "topmostSubform[0].Page1[0].f1_84[0]");
        return scheduleEFieldsLocations;
    }

    public static void setDynamicFields(Map<String, Object> fieldValue) {
        log.debug("in setDynamicFields");
        double totalExpensesA = 0;
        double totalExpensesB = 0;
        double totalExpensesC = 0;
        int constant = 0;
        for (int line = 5; line < 20; line++) {
            totalExpensesA += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_Expenses[0].Line" + line + "[0].f1_" + (22 + constant) + "[0]"));
            totalExpensesB += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_Expenses[0].Line" + line + "[0].f1_" + (23 + constant) + "[0]"));
            totalExpensesC += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_Expenses[0].Line" + line + "[0].f1_" + (24 + constant) + "[0]"));
            constant += 3;
            if (line == 18) constant++;
        }
        fieldValue.put("topmostSubform[0].Page1[0].Table_Expenses[0].Line20[0].f1_68[0]", totalExpensesA != 0 ? NumberFormat.getCurrencyInstance(Locale.US).format(totalExpensesA) : null);
        fieldValue.put("topmostSubform[0].Page1[0].Table_Expenses[0].Line20[0].f1_69[0]", totalExpensesB != 0 ? NumberFormat.getCurrencyInstance(Locale.US).format(totalExpensesB) : null);
        fieldValue.put("topmostSubform[0].Page1[0].Table_Expenses[0].Line20[0].f1_70[0]", totalExpensesC != 0 ? NumberFormat.getCurrencyInstance(Locale.US).format(totalExpensesC) : null);
        double totalRentalProperties = 0;
        for (int i = 0; i < 3; i++) {
            totalRentalProperties += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_Income[0].Line3[0].f1_" + (16 + i) + "[0]"));
        }
        fieldValue.put("topmostSubform[0].Page1[0].f1_77[0]", NumberFormat.getCurrencyInstance(Locale.US).format(totalRentalProperties));
        double totalRoyaltyProperties = 0;
        for (int i = 0; i < 3; i++) {
            totalRoyaltyProperties += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_Income[0].Line4[0].f1_" + (19 + i) + "[0]"));
        }
        fieldValue.put("topmostSubform[0].Page1[0].f1_78[0]", NumberFormat.getCurrencyInstance(Locale.US).format(totalRoyaltyProperties));
        double totalMortgageInterest = 0;
        for (int i = 0; i < 3; i++) {
            totalMortgageInterest += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_Expenses[0].Line12[0].f1_" + (43 + i) + "[0]"));
        }
        fieldValue.put("topmostSubform[0].Page1[0].f1_79[0]", NumberFormat.getCurrencyInstance(Locale.US).format(totalMortgageInterest));
        double totalDepreciationExpenses = 0;
        for (int i = 0; i < 3; i++) {
            totalDepreciationExpenses += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_Expenses[0].Line18[0].f1_" + (61 + i) + "[0]"));
        }
        fieldValue.put("topmostSubform[0].Page1[0].f1_80[0]", NumberFormat.getCurrencyInstance(Locale.US).format(totalDepreciationExpenses));
        fieldValue.put("topmostSubform[0].Page1[0].f1_81[0]", NumberFormat.getCurrencyInstance(Locale.US).format(totalExpensesA + totalExpensesB + totalExpensesC));
        double totalPositiveIncome = 0;
        double totalNegativeIncome = 0;
        for (int i = 0; i < 3; i++) {
            double net = 0;
            if (fieldValue.get("topmostSubform[0].Page1[0].Table_Income[0].Line3[0].f1_" + (16 + i) + "[0]") != null)
                net += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_Income[0].Line3[0].f1_" + (16 + i) + "[0]"));
            if (fieldValue.get("topmostSubform[0].Page1[0].Table_Income[0].Line4[0].f1_" + (19 + i) + "[0]") != null)
                net += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_Income[0].Line4[0].f1_" + (19 + i) + "[0]"));
            net -= CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_Expenses[0].Line20[0].f1_" + (68 + i) + "[0]"));
            fieldValue.put("topmostSubform[0].Page1[0].Table_Expenses[0].Line21[0].f1_" + (71 + i) + "[0]", net != 0 ? NumberFormat.getCurrencyInstance(Locale.US).format(net) : null);
            if (net > 0) totalPositiveIncome += net;
            if (net < 0) totalNegativeIncome += net;
            if (fieldValue.get("topmostSubform[0].Page1[0].Table_Expenses[0].Line22[0].f1_" + (74 + i) + "[0]") != null) {
                totalNegativeIncome += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_Expenses[0].Line22[0].f1_" + (74 + i) + "[0]"));
            }
        }
        fieldValue.put("topmostSubform[0].Page1[0].f1_82[0]", NumberFormat.getCurrencyInstance(Locale.US).format(totalPositiveIncome));
        fieldValue.put("topmostSubform[0].Page1[0].f1_83[0]", NumberFormat.getCurrencyInstance(Locale.US).format(totalNegativeIncome));
        fieldValue.put("topmostSubform[0].Page1[0].f1_84[0]", NumberFormat.getCurrencyInstance(Locale.US).format(totalPositiveIncome + totalNegativeIncome));

    }

    public static List<Map<String, String>> scheduleE() {

        List<Map<String, String>> fieldsLocation = new ArrayList<>();
        Map<String, String> fieldLocation = new HashMap<>();
        fieldLocation.put("propertyName", "topmostSubform[0].Page1[0].Table_Line1a[0].RowA[0].f1_3[0]");
        fieldLocation.put("rentsReceived", "topmostSubform[0].Page1[0].Table_Income[0].Line3[0].f1_16[0]");
        fieldLocation.put("royaltiesReceived", "topmostSubform[0].Page1[0].Table_Income[0].Line4[0].f1_19[0]");
        fieldLocation.put("advertising", "topmostSubform[0].Page1[0].Table_Expenses[0].Line5[0].f1_22[0]");
        fieldLocation.put("insurance", "topmostSubform[0].Page1[0].Table_Expenses[0].Line9[0].f1_34[0]");
        fieldsLocation.add(fieldLocation);
        fieldLocation = new HashMap<>();
        fieldLocation.put("propertyName", "topmostSubform[0].Page1[0].Table_Line1a[0].RowB[0].f1_4[0]");
        fieldLocation.put("rentsReceived", "topmostSubform[0].Page1[0].Table_Income[0].Line3[0].f1_17[0]");
        fieldLocation.put("royaltiesReceived", "topmostSubform[0].Page1[0].Table_Income[0].Line4[0].f1_20[0]");
        fieldLocation.put("advertising", "topmostSubform[0].Page1[0].Table_Expenses[0].Line5[0].f1_23[0]");
        fieldLocation.put("insurance", "topmostSubform[0].Page1[0].Table_Expenses[0].Line9[0].f1_35[0]");
        fieldsLocation.add(fieldLocation);
        fieldLocation = new HashMap<>();
        fieldLocation.put("propertyName", "topmostSubform[0].Page1[0].Table_Line1a[0].RowC[0].f1_5[0]");
        fieldLocation.put("rentsReceived", "topmostSubform[0].Page1[0].Table_Income[0].Line3[0].f1_18[0]");
        fieldLocation.put("royaltiesReceived", "topmostSubform[0].Page1[0].Table_Income[0].Line4[0].f1_21[0]");
        fieldLocation.put("advertising", "topmostSubform[0].Page1[0].Table_Expenses[0].Line5[0].f1_24[0]");
        fieldLocation.put("insurance", "topmostSubform[0].Page1[0].Table_Expenses[0].Line9[0].f1_36[0]");
        fieldsLocation.add(fieldLocation);

        return fieldsLocation;
    }

}