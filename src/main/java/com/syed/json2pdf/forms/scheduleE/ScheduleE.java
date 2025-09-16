package com.syed.json2pdf.forms.scheduleE;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleE {

    private String name;

    private String ssn;

    private Boolean payments;

    private Boolean filed;

    private List<Property> properties;

    private String otherPropertyType;

    private String otherExpenses;

    private String totalRentalProperties;

    private String totalRoyaltyProperties;

    private String totalMortgageInterest;

    private String totalDepreciationExpense;

    private String totalExpenses;

    private String income;

    private String losses;

    private String total;

}