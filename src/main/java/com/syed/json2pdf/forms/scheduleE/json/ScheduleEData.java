package com.syed.json2pdf.forms.scheduleE.json;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleEData {

    private String label;

    private String key;

    private String priorYearValue;

    private String currentYearValue;

}