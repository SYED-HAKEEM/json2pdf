package com.syed.json2pdf.forms.scheduleE.locations;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleEFieldsLocations {

    private String name;

    private String ssn;

    private String paymentsYes;

    private String paymentsNo;

    private String filedYes;

    private String filedNo;

    private List<PropertyFieldsLocations> properties;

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