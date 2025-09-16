package com.syed.json2pdf.forms.scheduleE.locations;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PropertyFieldsLocations {

    private String propertyAddress;

    private String propertyType;

    private String fairRentalDays;

    private String personalUseDays;

    private String QJV;

    private String rents;

    private String royalties;

    private String advertising;

    private String travel;

    private String maintenance;

    private String commissions;

    private String insurance;

    private String legalFee;

    private String managementFee;

    private String mortgageInterest;

    private String otherInterest;

    private String repairs;

    private String supplies;

    private String taxes;

    private String utilities;

    private String depreciationExpense;

    private String other;

    private String totalExpenses;

    private String profit;

    private String deductible;

}