package menuItemList;

import model.Ad;
import storage.AdStorageContract;
import storage.JsonAdRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SortByPriceAction extends MenuAction {
    private Scanner scanner;
    private AdStorageContract jsonAdRepository;

    public SortByPriceAction(Scanner scanner, AdStorageContract jsonAdRepository) {
        super("9: Sort ads by price");
        this.scanner = scanner;
        this.jsonAdRepository = jsonAdRepository;
    }

    @Override
    public void execute() {
    List<Ad> adList = new ArrayList<>(jsonAdRepository.getAllAds());
        adList.sort((a1, a2) -> Integer.compare(a1.getPrice(), a2.getPrice()));
        for (Ad ad : adList) {
            System.out.println(ad);
        }
    }
}
