package com.syed.json2pdf.formservices.scheduleB;

import com.syed.json2pdf.utils.CommonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@Component
@Slf4j
public class ScheduleBFormFieldLocationService {

    public static Map<String, Object> getScheduleBFieldsLocationMap() {
        log.debug("in getScheduleBFieldsLocationMap");
        Map<String, Object> scheduleBFieldsLocations = new HashMap<>();
        scheduleBFieldsLocations.put("name", "topmostSubform[0].Page1[0].f1_01[0]");
        scheduleBFieldsLocations.put("ssn", "topmostSubform[0].Page1[0].f1_02[0]");
        scheduleBFieldsLocations.put("interestPayer1", "topmostSubform[0].Page1[0].Line1_ReadOrder[0].f1_03[0]");
        scheduleBFieldsLocations.put("interestAmount1", "topmostSubform[0].Page1[0].f1_04[0]");
        scheduleBFieldsLocations.put("interestPayer2", "topmostSubform[0].Page1[0].f1_05[0]");
        scheduleBFieldsLocations.put("interestAmount2", "topmostSubform[0].Page1[0].f1_06[0]");
        scheduleBFieldsLocations.put("interestPayer3", "topmostSubform[0].Page1[0].f1_07[0]");
        scheduleBFieldsLocations.put("interestAmount3", "topmostSubform[0].Page1[0].f1_08[0]");
        scheduleBFieldsLocations.put("interestPayer4", "topmostSubform[0].Page1[0].f1_09[0]");
        scheduleBFieldsLocations.put("interestAmount4", "topmostSubform[0].Page1[0].f1_10[0]");
        scheduleBFieldsLocations.put("interestPayer5", "topmostSubform[0].Page1[0].f1_11[0]");
        scheduleBFieldsLocations.put("interestAmount5", "topmostSubform[0].Page1[0].f1_12[0]");
        scheduleBFieldsLocations.put("interestPayer6", "topmostSubform[0].Page1[0].f1_13[0]");
        scheduleBFieldsLocations.put("interestAmount6", "topmostSubform[0].Page1[0].f1_14[0]");
        scheduleBFieldsLocations.put("interestPayer7", "topmostSubform[0].Page1[0].f1_15[0]");
        scheduleBFieldsLocations.put("interestAmount7", "topmostSubform[0].Page1[0].f1_16[0]");
        scheduleBFieldsLocations.put("interestPayer8", "topmostSubform[0].Page1[0].f1_17[0]");
        scheduleBFieldsLocations.put("interestAmount8", "topmostSubform[0].Page1[0].f1_18[0]");
        scheduleBFieldsLocations.put("interestPayer9", "topmostSubform[0].Page1[0].f1_19[0]");
        scheduleBFieldsLocations.put("interestAmount9", "topmostSubform[0].Page1[0].f1_20[0]");
        scheduleBFieldsLocations.put("interestPayer10", "topmostSubform[0].Page1[0].f1_21[0]");
        scheduleBFieldsLocations.put("interestAmount10", "topmostSubform[0].Page1[0].f1_22[0]");
        scheduleBFieldsLocations.put("interestPayer11", "topmostSubform[0].Page1[0].f1_23[0]");
        scheduleBFieldsLocations.put("interestAmount11", "topmostSubform[0].Page1[0].f1_24[0]");
        scheduleBFieldsLocations.put("interestPayer12", "topmostSubform[0].Page1[0].f1_25[0]");
        scheduleBFieldsLocations.put("interestAmount12", "topmostSubform[0].Page1[0].f1_26[0]");
        scheduleBFieldsLocations.put("interestPayer13", "topmostSubform[0].Page1[0].f1_27[0]");
        scheduleBFieldsLocations.put("interestAmount13", "topmostSubform[0].Page1[0].f1_28[0]");
        scheduleBFieldsLocations.put("interestPayer14", "topmostSubform[0].Page1[0].f1_29[0]");
        scheduleBFieldsLocations.put("interestAmount14", "topmostSubform[0].Page1[0].f1_30[0]");
        scheduleBFieldsLocations.put("totalInterest", "topmostSubform[0].Page1[0].f1_31[0]");
        scheduleBFieldsLocations.put("excludableInterest", "topmostSubform[0].Page1[0].f1_32[0]");
        scheduleBFieldsLocations.put("interestCal", "topmostSubform[0].Page1[0].f1_33[0]");
        scheduleBFieldsLocations.put("ordinaryPayer1", "topmostSubform[0].Page1[0].ReadOrderControl[0].f1_34[0]");
        scheduleBFieldsLocations.put("ordinaryAmount1", "topmostSubform[0].Page1[0].f1_35[0]");
        scheduleBFieldsLocations.put("ordinaryPayer2", "topmostSubform[0].Page1[0].f1_36[0]");
        scheduleBFieldsLocations.put("ordinaryAmount2", "topmostSubform[0].Page1[0].f1_37[0]");
        scheduleBFieldsLocations.put("ordinaryPayer3", "topmostSubform[0].Page1[0].f1_38[0]");
        scheduleBFieldsLocations.put("ordinaryAmount3", "topmostSubform[0].Page1[0].f1_39[0]");
        scheduleBFieldsLocations.put("ordinaryPayer4", "topmostSubform[0].Page1[0].f1_40[0]");
        scheduleBFieldsLocations.put("ordinaryAmount4", "topmostSubform[0].Page1[0].f1_41[0]");
        scheduleBFieldsLocations.put("ordinaryPayer5", "topmostSubform[0].Page1[0].f1_42[0]");
        scheduleBFieldsLocations.put("ordinaryAmount5", "topmostSubform[0].Page1[0].f1_43[0]");
        scheduleBFieldsLocations.put("ordinaryPayer6", "topmostSubform[0].Page1[0].f1_44[0]");
        scheduleBFieldsLocations.put("ordinaryAmount6", "topmostSubform[0].Page1[0].f1_45[0]");
        scheduleBFieldsLocations.put("ordinaryPayer7", "topmostSubform[0].Page1[0].f1_46[0]");
        scheduleBFieldsLocations.put("ordinaryAmount7", "topmostSubform[0].Page1[0].f1_47[0]");
        scheduleBFieldsLocations.put("ordinaryPayer8", "topmostSubform[0].Page1[0].f1_48[0]");
        scheduleBFieldsLocations.put("ordinaryAmount8", "topmostSubform[0].Page1[0].f1_49[0]");
        scheduleBFieldsLocations.put("ordinaryPayer9", "topmostSubform[0].Page1[0].f1_50[0]");
        scheduleBFieldsLocations.put("ordinaryAmount9", "topmostSubform[0].Page1[0].f1_51[0]");
        scheduleBFieldsLocations.put("ordinaryPayer10", "topmostSubform[0].Page1[0].f1_52[0]");
        scheduleBFieldsLocations.put("ordinaryAmount10", "topmostSubform[0].Page1[0].f1_53[0]");
        scheduleBFieldsLocations.put("ordinaryPayer11", "topmostSubform[0].Page1[0].f1_54[0]");
        scheduleBFieldsLocations.put("ordinaryAmount11", "topmostSubform[0].Page1[0].f1_55[0]");
        scheduleBFieldsLocations.put("ordinaryPayer12", "topmostSubform[0].Page1[0].f1_56[0]");
        scheduleBFieldsLocations.put("ordinaryAmount12", "topmostSubform[0].Page1[0].f1_57[0]");
        scheduleBFieldsLocations.put("ordinaryPayer13", "topmostSubform[0].Page1[0].f1_58[0]");
        scheduleBFieldsLocations.put("ordinaryAmount13", "topmostSubform[0].Page1[0].f1_59[0]");
        scheduleBFieldsLocations.put("ordinaryPayer14", "topmostSubform[0].Page1[0].f1_60[0]");
        scheduleBFieldsLocations.put("ordinaryAmount14", "topmostSubform[0].Page1[0].f1_61[0]");
        scheduleBFieldsLocations.put("ordinaryPayer15", "topmostSubform[0].Page1[0].f1_62[0]");
        scheduleBFieldsLocations.put("ordinaryAmount15", "topmostSubform[0].Page1[0].f1_63[0]");
        scheduleBFieldsLocations.put("totalAmount", "topmostSubform[0].Page1[0].f1_64[0]");
        scheduleBFieldsLocations.put("sevenAYes", "topmostSubform[0].Page1[0].c1_1[0]");
        scheduleBFieldsLocations.put("sevenANo", "topmostSubform[0].Page1[0].c1_1[1]");
        scheduleBFieldsLocations.put("sevenBYes", "topmostSubform[0].Page1[0].c1_2[0]");
        scheduleBFieldsLocations.put("sevenBNo", "topmostSubform[0].Page1[0].c1_2[1]");
        scheduleBFieldsLocations.put("sevenBLine1", "topmostSubform[0].Page1[0].f1_65[0]");
        scheduleBFieldsLocations.put("sevenBLine2", "topmostSubform[0].Page1[0].f1_66[0]");
        scheduleBFieldsLocations.put("eightYes", "topmostSubform[0].Page1[0].c1_3[0]");
        scheduleBFieldsLocations.put("eightNo", "topmostSubform[0].Page1[0].c1_3[1]");
        return scheduleBFieldsLocations;
    }

    public static void setDynamicFields(Map<String, Object> fieldValue) {
        log.debug("in setDynamicFields");
        double sum = 0;
        for (int i = 4; i < 10; i += 2)
            sum += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_0" + i + "[0]"));
        for (int i = 10; i < 32; i += 2)
            sum += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_" + i + "[0]"));
        fieldValue.put("topmostSubform[0].Page1[0].f1_31[0]", NumberFormat.getCurrencyInstance(Locale.US).format(sum));
        double excludableInterest = CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_32[0]"));
        fieldValue.put("topmostSubform[0].Page1[0].f1_33[0]", NumberFormat.getCurrencyInstance(Locale.US).format(sum - excludableInterest));
        sum = 0;
        for (int i = 35; i < 65; i += 2)
            sum += CommonUtils.amountConverters(fieldValue.get("topmostSubform[0].Page1[0].f1_" + i + "[0]"));
        fieldValue.put("topmostSubform[0].Page1[0].f1_64[0]", NumberFormat.getCurrencyInstance(Locale.US).format(sum));
    }

}