package com.syed.json2pdf.utils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDNonTerminalField;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

@Component
@RequiredArgsConstructor
@Slf4j
public class CommonUtils {

    public String formatAmount(Object amountObj) {
        if (amountObj == null) return "";
        String amount = amountObj.toString();
        if (StringUtils.isBlank(amount)) {
            return "";
        }
        amount = amount.replace("$", "");
        amount = amount.replace(",", "");
        amount = amount.replace(" ", "");
        String regex = "^-?\\d+(\\.\\d+)?$";
        Pattern pattern = Pattern.compile(regex);
        if (pattern.matcher(amount).matches()) {
            NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.US);
            currencyFormatter.setMaximumFractionDigits(0);
            return currencyFormatter.format(Double.valueOf(amount));
        }
        return "";
    }

    public Double amountConverter(String amount) {
        if (StringUtils.isBlank(amount)) return null;
        boolean negative = false;
        if (amount.contains("-")) negative = true;
        amount = StringUtils.isNotBlank(amount) ? amount.replaceAll("[^0-9.]", "") : null;
        if (StringUtils.isBlank(amount)) return null;
        int lastIndex = amount.lastIndexOf('.');
        if (lastIndex < 0) lastIndex = amount.length();
        String result = amount.substring(0, lastIndex).replace(".", "") + amount.substring(lastIndex);
        return negative ? (-1) * (Double.parseDouble(result)) : Double.parseDouble(result);
    }

    public Double convertAmount(String amount) {
        Double value = amountConverter(amount);
        return value == null ? 0 : value;
    }

    public static Double amountConverters(Object amountObj) {
        String amount = amountObj != null ? amountObj.toString().replaceAll("[^0-9.]", "") : null;
        if (StringUtils.isBlank(amount)) return Double.valueOf(0);
        int lastIndex = amount.lastIndexOf('.');
        if (lastIndex < 0) lastIndex = amount.length();
        String result = amount.substring(0, lastIndex).replace(".", "") + amount.substring(lastIndex);
        return result.equals(".") ? 0.0 : Double.parseDouble(result);
    }

    public void fillPdf(String inputPath, String outputPath, Map<String, Object> formData) throws IOException {
        try (PDDocument document = Loader.loadPDF(new File(inputPath))) {
            PDAcroForm acroForm = document.getDocumentCatalog().getAcroForm();
            if (acroForm != null) {
                List<PDField> fields = new ArrayList<>(acroForm.getFields());
                PDResources resources = new PDResources();
                processFields(fields, resources, formData);
                acroForm.flatten();
                document.save(outputPath);
            }
        }
    }

    public void processFields(List<PDField> fields, PDResources resources, Map<String, Object> fieldValue) {
        fields.stream().forEach(f -> {
            f.setReadOnly(true);
            System.out.println(f.getFullyQualifiedName());
//            String map = "map.put(\""+f.getFullyQualifiedName() +"\"" + ", null" +");";
//            System.out.println(map);
            COSDictionary cosObject = f.getCOSObject();
            String value = cosObject.getString(COSName.DV) == null ?
                    cosObject.getString(COSName.V) : cosObject.getString(COSName.DV);
            try {
                if (fieldValue.get(f.getFullyQualifiedName()) != null)
                    value = value == null ? fieldValue.get(f.getFullyQualifiedName()).toString() : value;
                if (value != null) {
                    if (f instanceof PDTextField) {
                        ((PDTextField) f).setValue(value);
                    }
                }
            } catch (IOException e) {
                if (e.getMessage().matches("Could not find font: /.*")) {
                    String fontName = e.getMessage().replaceAll("^[^/]*/", "");
                    System.out.println("Adding fallback font for: " + fontName);
                    resources.put(COSName.getPDFName(fontName), new PDType1Font(Standard14Fonts.FontName.HELVETICA));
                    try {
                        f.setValue(value);
                    } catch (IOException e1) {
                        e1.printStackTrace();
                    }
                } else {
                    e.printStackTrace();
                }
            }
            if (f instanceof PDNonTerminalField) {
                processFields(((PDNonTerminalField) f).getChildren(), resources, fieldValue);
            }
        });
    }

}