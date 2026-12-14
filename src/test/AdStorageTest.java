package test;

import model.Ad;
import model.AdCategory;
import org.junit.jupiter.api.Test;
import storage.JsonAdRepository;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class AdStorageTest {

    @Test
    public void addAdTest() {
        JsonAdRepository jsonAdRepository = new JsonAdRepository();
        Ad ad = new Ad(1, "test", 1, AdCategory.OTHER );

        int adSizeBeforeTest = jsonAdRepository.getAllAds().size();

        jsonAdRepository.addAd(ad);
        int adSizeAfterTest = jsonAdRepository.getAllAds().size();

        assertEquals(adSizeBeforeTest + 1, adSizeAfterTest);
    }

    @Test
    public void findByIdTest(){
        JsonAdRepository jsonAdRepository = new JsonAdRepository();
        Ad ad = new Ad(999, "testID", 1, AdCategory.OTHER);

        jsonAdRepository.addAd(ad);

        assertNotNull(jsonAdRepository.findById(999));
    }
}
