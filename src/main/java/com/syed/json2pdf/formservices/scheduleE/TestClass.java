package com.syed.json2pdf.formservices.scheduleE;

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

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TestClass {

    public static void fillPdf(String inputPath, String outputPath, Map<String, String> formData) throws IOException {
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


    public static void processFields(List<PDField> fields, PDResources resources, Map<String, String> fieldValue) {
        fields.stream().forEach(f -> {
            f.setReadOnly(true);
            System.out.println(f.getFullyQualifiedName());
//            String map = "map.put(\""+f.getFullyQualifiedName() +"\"" + ", null" +");";
//            System.out.println(map);
            COSDictionary cosObject = f.getCOSObject();
            String value = cosObject.getString(COSName.DV) == null ?
                    cosObject.getString(COSName.V) : cosObject.getString(COSName.DV);
            try {
                value = value == null ? fieldValue.get(f.getFullyQualifiedName()) : value;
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

    public static Map<String, String> fieldValue(String type, List<Map<String, String>> payload) {
        Map<String, String> fieldValue = new HashMap<>();
        if (type.equalsIgnoreCase("se")) {
            List<Map<String, String>> fieldsLocation = ScheduleEFormFieldLocationService.scheduleE();
            for (int i = 0; i < payload.size(); i++) {
                Map<String, String> fieldLocation = fieldsLocation.get(i);
                Map<String, String> mapPayload = payload.get(i);
                for (Map.Entry<String, String> entry : mapPayload.entrySet()) {
                    if (fieldLocation.containsKey(entry.getKey()))
                        fieldValue.put(fieldLocation.get(entry.getKey()), entry.getValue());
                }
            }
        }
        return fieldValue;
    }

    public static void fillPdf(String type, List<Map<String, String>> payload) throws IOException {

        Map<String, String> fieldValue = fieldValue(type, payload);
        String inputPdfPath = "C:\\Users\\syedh\\Downloads\\f1040se.pdf";
        String outputPdfPath = "C:\\Users\\syedh\\Downloads\\f1040se-1.pdf";
        fillPdf(inputPdfPath, outputPdfPath, fieldValue);

    }


//    public static void main(String[] args) throws IOException {
//        Map<String, String> formData = new HashMap<>();
//        formData.put("propertyName", "One");
//        List<Map<String, String>> maps = new ArrayList<>();
//        maps.add(formData);
//        fillPdf("se", maps);
//    }

    public static void main(String[] args) throws IOException {
        scriptFillPdf("C:\\Users\\syedh\\Downloads\\f1040sf.pdf");
    }

    public static void scriptFillPdf(String inputPath) throws IOException {
        try (PDDocument document = Loader.loadPDF(new File(inputPath))) {
            PDAcroForm acroForm = document.getDocumentCatalog().getAcroForm();
            if (acroForm != null) {
                List<PDField> fields = new ArrayList<>(acroForm.getFields());
                PDResources resources = new PDResources();
                scriptProcessFields(fields, resources);
                acroForm.flatten();
            }
        }
    }


    public static void scriptProcessFields(List<PDField> fields, PDResources resources) {
        fields.stream().forEach(f -> {
            f.setReadOnly(true);
            System.out.println(f.getFullyQualifiedName());
//            String map = "map.put(\""+f.getFullyQualifiedName() +"\"" + ", null" +");";
//            System.out.println(map);
            COSDictionary cosObject = f.getCOSObject();
            String value = cosObject.getString(COSName.DV) == null ?
                    cosObject.getString(COSName.V) : cosObject.getString(COSName.DV);
            try {
                if (value != null) {
                    f.setValue(value);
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
                scriptProcessFields(((PDNonTerminalField) f).getChildren(), resources);
            }
        });
    }

}