package com.syed.json2pdf.forms.scheduleE.json;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleEPropertyGroupData {

    private String group;

    private String label;

    private String key;

    private String priorYearValue;

    private String currentYearValue;

    private List<ScheduleEData> data;

}