package com.syed.json2pdf.formservices.scheduleD;

import com.syed.json2pdf.utils.CommonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@Component
@Slf4j
public class ScheduleDFormFieldLocationService {

    public static Map<String, Object> getScheduleDFieldsLocationMap() {
        log.debug("in getScheduleDFieldsLocationMap");
        Map<String, Object> scheduleDFieldsLocations = new HashMap<>();
        scheduleDFieldsLocations.put("name", "topmostSubform[0].Page1[0].f1_01[0]");
        scheduleDFieldsLocations.put("ssn", "topmostSubform[0].Page1[0].f1_02[0]");
        scheduleDFieldsLocations.put("disposeInvestmentsYes", "topmostSubform[0].Page1[0].c1_1[0]");
        scheduleDFieldsLocations.put("disposeInvestmentsNo", "topmostSubform[0].Page1[0].c1_1[1]");
        scheduleDFieldsLocations.put("row1AColumnD", "topmostSubform[0].Page1[0].Table_PartI[0].Row1a[0].f1_03[0]");
        scheduleDFieldsLocations.put("row1AColumnE", "topmostSubform[0].Page1[0].Table_PartI[0].Row1a[0].f1_04[0]");
        scheduleDFieldsLocations.put("row1AColumnH", "topmostSubform[0].Page1[0].Table_PartI[0].Row1a[0].f1_06[0]");
        scheduleDFieldsLocations.put("row1BColumnD", "topmostSubform[0].Page1[0].Table_PartI[0].Row1b[0].f1_07[0]");
        scheduleDFieldsLocations.put("row1BColumnE", "topmostSubform[0].Page1[0].Table_PartI[0].Row1b[0].f1_08[0]");
        scheduleDFieldsLocations.put("row1BColumnG", "topmostSubform[0].Page1[0].Table_PartI[0].Row1b[0].f1_09[0]");
        scheduleDFieldsLocations.put("row1BColumnH", "topmostSubform[0].Page1[0].Table_PartI[0].Row1b[0].f1_10[0]");
        scheduleDFieldsLocations.put("row2ColumnD", "topmostSubform[0].Page1[0].Table_PartI[0].Row2[0].f1_11[0]");
        scheduleDFieldsLocations.put("row2ColumnE", "topmostSubform[0].Page1[0].Table_PartI[0].Row2[0].f1_12[0]");
        scheduleDFieldsLocations.put("row2ColumnG", "topmostSubform[0].Page1[0].Table_PartI[0].Row2[0].f1_13[0]");
        scheduleDFieldsLocations.put("row2ColumnH", "topmostSubform[0].Page1[0].Table_PartI[0].Row2[0].f1_14[0]");
        scheduleDFieldsLocations.put("row3ColumnD", "topmostSubform[0].Page1[0].Table_PartI[0].Row3[0].f1_15[0]");
        scheduleDFieldsLocations.put("row3ColumnE", "topmostSubform[0].Page1[0].Table_PartI[0].Row3[0].f1_16[0]");
        scheduleDFieldsLocations.put("row3ColumnG", "topmostSubform[0].Page1[0].Table_PartI[0].Row3[0].f1_17[0]");
        scheduleDFieldsLocations.put("row3ColumnH", "topmostSubform[0].Page1[0].Table_PartI[0].Row3[0].f1_18[0]");
        scheduleDFieldsLocations.put("row4", "topmostSubform[0].Page1[0].f1_19[0]");
        scheduleDFieldsLocations.put("row5", "topmostSubform[0].Page1[0].f1_20[0]");
        scheduleDFieldsLocations.put("row6", "topmostSubform[0].Page1[0].f1_21[0]");
        scheduleDFieldsLocations.put("row7", "topmostSubform[0].Page1[0].f1_22[0]");
        scheduleDFieldsLocations.put("row8AColumnD", "topmostSubform[0].Page1[0].Table_PartII[0].Row8a[0].f1_23[0]");
        scheduleDFieldsLocations.put("row8AColumnE", "topmostSubform[0].Page1[0].Table_PartII[0].Row8a[0].f1_24[0]");
        scheduleDFieldsLocations.put("row8AColumnH", "topmostSubform[0].Page1[0].Table_PartII[0].Row8a[0].f1_26[0]");
        scheduleDFieldsLocations.put("row8BColumnD", "topmostSubform[0].Page1[0].Table_PartII[0].Row8b[0].f1_27[0]");
        scheduleDFieldsLocations.put("row8BColumnE", "topmostSubform[0].Page1[0].Table_PartII[0].Row8b[0].f1_28[0]");
        scheduleDFieldsLocations.put("row8BColumnG", "topmostSubform[0].Page1[0].Table_PartII[0].Row8b[0].f1_29[0]");
        scheduleDFieldsLocations.put("row8BColumnH", "topmostSubform[0].Page1[0].Table_PartII[0].Row8b[0].f1_30[0]");
        scheduleDFieldsLocations.put("row9ColumnD", "topmostSubform[0].Page1[0].Table_PartII[0].Row9[0].f1_31[0]");
        scheduleDFieldsLocations.put("row9ColumnE", "topmostSubform[0].Page1[0].Table_PartII[0].Row9[0].f1_32[0]");
        scheduleDFieldsLocations.put("row9ColumnG", "topmostSubform[0].Page1[0].Table_PartII[0].Row9[0].f1_33[0]");
        scheduleDFieldsLocations.put("row9ColumnH", "topmostSubform[0].Page1[0].Table_PartII[0].Row9[0].f1_34[0]");
        scheduleDFieldsLocations.put("row10ColumnD", "topmostSubform[0].Page1[0].Table_PartII[0].Row10[0].f1_35[0]");
        scheduleDFieldsLocations.put("row10ColumnE", "topmostSubform[0].Page1[0].Table_PartII[0].Row10[0].f1_36[0]");
        scheduleDFieldsLocations.put("row10ColumnG", "topmostSubform[0].Page1[0].Table_PartII[0].Row10[0].f1_37[0]");
        scheduleDFieldsLocations.put("row10ColumnH", "topmostSubform[0].Page1[0].Table_PartII[0].Row10[0].f1_38[0]");
        scheduleDFieldsLocations.put("row11", "topmostSubform[0].Page1[0].f1_39[0]");
        scheduleDFieldsLocations.put("row12", "topmostSubform[0].Page1[0].f1_40[0]");
        scheduleDFieldsLocations.put("row13", "topmostSubform[0].Page1[0].f1_41[0]");
        scheduleDFieldsLocations.put("row14", "topmostSubform[0].Page1[0].f1_42[0]");
        scheduleDFieldsLocations.put("row15", "topmostSubform[0].Page1[0].f1_43[0]");
        scheduleDFieldsLocations.put("row16", "topmostSubform[0].Page2[0].f2_01[0]");
        scheduleDFieldsLocations.put("bothGainsYes", "topmostSubform[0].Page2[0].c2_1[0]");
        scheduleDFieldsLocations.put("bothGainsNo", "topmostSubform[0].Page2[0].c2_1[1]");
        scheduleDFieldsLocations.put("row18", "topmostSubform[0].Page2[0].f2_02[0]");
        scheduleDFieldsLocations.put("row19", "topmostSubform[0].Page2[0].f2_03[0]");
        scheduleDFieldsLocations.put("bothBlankYes", "topmostSubform[0].Page2[0].c2_2[0]");
        scheduleDFieldsLocations.put("bothBlankNo", "topmostSubform[0].Page2[0].c2_2[1]");
        scheduleDFieldsLocations.put("row21", "topmostSubform[0].Page2[0].TagCorrectingSubform[0].f2_04[0]");
        scheduleDFieldsLocations.put("qualifiedDividendsYes", "topmostSubform[0].Page2[0].c2_3[0]");
        scheduleDFieldsLocations.put("qualifiedDividendsNo", "topmostSubform[0].Page2[0].c2_3[1]");
        return scheduleDFieldsLocations;
    }

    public static void setDynamicFields(Map<String, Object> fieldValue) {
        log.debug("in setDynamicFields");
        double row1AColumnD = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartI[0].Row1a[0].f1_03[0]"));
        double row1AColumnE = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartI[0].Row1a[0].f1_04[0]"));
        double row1AColumnH = row1AColumnD - row1AColumnE;

        double row1BColumnD = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartI[0].Row1b[0].f1_07[0]"));
        double row1BColumnE = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartI[0].Row1b[0].f1_08[0]"));
        double row1BColumnG = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartI[0].Row1b[0].f1_09[0]"));
        double row1BColumnH = row1BColumnD - row1BColumnE + row1BColumnG;

        double row2ColumnD = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartI[0].Row2[0].f1_11[0]"));
        double row2ColumnE = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartI[0].Row2[0].f1_12[0]"));
        double row2ColumnG = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartI[0].Row2[0].f1_13[0]"));
        double row2ColumnH = row2ColumnD - row2ColumnE + row2ColumnG;

        double row3ColumnD = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartI[0].Row3[0].f1_15[0]"));
        double row3ColumnE = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartI[0].Row3[0].f1_16[0]"));
        double row3ColumnG = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartI[0].Row3[0].f1_17[0]"));
        double row3ColumnH = row3ColumnD - row3ColumnE + row3ColumnG;

        double row4 = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_19[0]"));
        double row5 = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_20[0]"));
        double row6 = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_21[0]"));
        double row7 = row1AColumnH + row1BColumnH + row2ColumnH + row3ColumnH + row4 + row5 + row6;

        double row8AColumnD = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartII[0].Row8a[0].f1_23[0]"));
        double row8AColumnE = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartII[0].Row8a[0].f1_24[0]"));
        double row8AColumnH = row8AColumnD - row8AColumnE;

        double row8BColumnD = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartII[0].Row8b[0].f1_27[0]"));
        double row8BColumnE = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartII[0].Row8b[0].f1_28[0]"));
        double row8BColumnG = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartII[0].Row8b[0].f1_29[0]"));
        double row8BColumnH = row8BColumnD - row8BColumnE + row8BColumnG;

        double row9ColumnD = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartII[0].Row9[0].f1_31[0]"));
        double row9ColumnE = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartII[0].Row9[0].f1_32[0]"));
        double row9ColumnG = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartII[0].Row9[0].f1_33[0]"));
        double row9ColumnH = row9ColumnD - row9ColumnE + row9ColumnG;

        double row10ColumnD = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartII[0].Row10[0].f1_35[0]"));
        double row10ColumnE = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartII[0].Row10[0].f1_36[0]"));
        double row10ColumnG = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].Table_PartII[0].Row10[0].f1_37[0]"));
        double row10ColumnH = row10ColumnD - row10ColumnE + row10ColumnG;

        double row11 = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_39[0]"));
        double row12 = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_40[0]"));
        double row13 = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_41[0]"));
        double row14 = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_42[0]"));
        double row15 = row8AColumnH + row8BColumnH + row9ColumnH + row10ColumnH + row11 + row12 + row13 + row14;
        double row16 = row7 + row15;

        fieldValue.put("topmostSubform[0].Page1[0].Table_PartI[0].Row1a[0].f1_06[0]", NumberFormat.getCurrencyInstance(Locale.US).format(row1AColumnH));
        fieldValue.put("topmostSubform[0].Page1[0].Table_PartI[0].Row1b[0].f1_10[0]", NumberFormat.getCurrencyInstance(Locale.US).format(row1BColumnH));
        fieldValue.put("topmostSubform[0].Page1[0].Table_PartI[0].Row2[0].f1_14[0]", NumberFormat.getCurrencyInstance(Locale.US).format(row2ColumnH));
        fieldValue.put("topmostSubform[0].Page1[0].Table_PartI[0].Row3[0].f1_18[0]", NumberFormat.getCurrencyInstance(Locale.US).format(row3ColumnH));
        fieldValue.put("topmostSubform[0].Page1[0].f1_22[0]", NumberFormat.getCurrencyInstance(Locale.US).format(row7));

        fieldValue.put("topmostSubform[0].Page1[0].Table_PartII[0].Row8a[0].f1_26[0]", NumberFormat.getCurrencyInstance(Locale.US).format(row8AColumnH));
        fieldValue.put("topmostSubform[0].Page1[0].Table_PartII[0].Row8b[0].f1_30[0]", NumberFormat.getCurrencyInstance(Locale.US).format(row8BColumnH));
        fieldValue.put("topmostSubform[0].Page1[0].Table_PartII[0].Row9[0].f1_34[0]", NumberFormat.getCurrencyInstance(Locale.US).format(row9ColumnH));
        fieldValue.put("topmostSubform[0].Page1[0].Table_PartII[0].Row10[0].f1_38[0]", NumberFormat.getCurrencyInstance(Locale.US).format(row10ColumnH));
        fieldValue.put("topmostSubform[0].Page1[0].f1_43[0]", NumberFormat.getCurrencyInstance(Locale.US).format(row15));
        fieldValue.put("topmostSubform[0].Page2[0].f2_01[0]", NumberFormat.getCurrencyInstance(Locale.US).format(row16));
    }

}