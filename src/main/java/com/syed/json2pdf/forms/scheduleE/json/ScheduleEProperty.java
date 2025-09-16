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
public class ScheduleEProperty {

    private String propertyName;

    private List<ScheduleEPropertyData> data;

}