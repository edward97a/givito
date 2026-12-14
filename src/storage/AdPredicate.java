package storage;

import model.Ad;

public interface AdPredicate {
    boolean test(Ad ad);
}
