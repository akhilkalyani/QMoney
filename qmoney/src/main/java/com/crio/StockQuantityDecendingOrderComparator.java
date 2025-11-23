package com.crio;

import java.util.Comparator;
import com.crio.warmup.stock.dto.PortfolioTrade;

public class StockQuantityDecendingOrderComparator implements Comparator<PortfolioTrade> {

    @Override
    public int compare(PortfolioTrade trade1, PortfolioTrade trade2) {
        if(trade2.getQuantity()<trade1.getQuantity()){
            return 1;
        }else if(trade2.getQuantity()>trade1.getQuantity()){
            return -1;
        }else{
            return 0;
        }
    }

    
}
