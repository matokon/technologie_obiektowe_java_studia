package source;

import model.CurrencyTable;

public interface RateProvider {
    CurrencyTable loadRates() throws Exception;
}
