package com.crio.warmup.stock.utils;

import java.util.Comparator;
import com.crio.warmup.stock.dto.AnnualizedReturn;

public class AnnualizeReturnComparator implements Comparator<AnnualizedReturn> {

    @Override //descending order
    public int compare(AnnualizedReturn return1, AnnualizedReturn return2) {
        if (return1.getAnnualizedReturn().compareTo(return2.getAnnualizedReturn()) > 0) {
            return -1;
        } else if (return1.getAnnualizedReturn().compareTo(return2.getAnnualizedReturn()) < 0) {
            return 1;
        }
        return 0;
    }

}
