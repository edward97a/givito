package menuItemList;

import storage.AdStorageContract;
import storage.JsonAdRepository;

import java.util.Scanner;

public class DeleteAllFreeAction extends MenuAction {
    private Scanner scanner;
    private AdStorageContract storage;

    public DeleteAllFreeAction(Scanner scanner, AdStorageContract storage) {
        super("8: Delete all free ads");
        this.scanner = scanner;
        this.storage = storage;
    }

    @Override
    public void execute() {
        System.out.println("Please confirm Y/N");
        String enteredValue = scanner.nextLine();
        if (enteredValue.equalsIgnoreCase("Y")) {
//            storage.deleteAllFreeAds();
            storage.deleteByCondition(ad -> ad.getPrice() >= 0);
            System.out.println("Free ads are deleted");
        }
    }
}