package com.syed.json2pdf.forms.scheduleA.locations;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleAFieldsLocations {

    private String name;

    private String ssn;

    private String medicalExpenses;

    private String form1040Amount;

    private String multiplyLine;

    private String subtractLine;

    private String taxCheckBox;

    private String stateAndLocalIncomeTax;

    private String stateAndLocalRealEstateTax;

    private String stateAndLocalPersonalPropertyTaxes;

    private String totalStateTaxes;

    private String taxCal;

    private String otherTaxTypeLine1;

    private String otherTaxTypeLine2;

    private String otherTaxesAmount;

    private String totalTaxes;

    private String mortgageCheckBox;

    private String mortgageReported;

    private String mortgageInfoLine1;

    private String mortgageInfoLine2;

    private String mortgageNotReported;

    private String pointsNotReported;

    private String interestCal;

    private String investmentInterest;

    private String finalInterestCal;

    private String giftsByCash;

    private String otherThanByCash;

    private String carryOver;

    private String giftCal;

    private String casualtyLosses;

    private String otherDeductionTypeLine1;

    private String otherDeductionTypeLine2;

    private String otherDeductionTypeLine3;

    private String otherDeductionAmount;

    private String finalCal;

    private String electCheckBox;

}