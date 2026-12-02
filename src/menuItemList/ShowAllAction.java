package menuItemList;

import model.Ad;
import storage.AdStorageContract;
import storage.JsonAdRepository;
import view.ViewHelper;

import java.util.List;
import java.util.Scanner;

public class ShowAllAction extends MenuAction {
    private AdStorageContract storage;
    Scanner scanner = new Scanner(System.in);

   public ShowAllAction(AdStorageContract storage) {
       super("2: Show all ads");
       this.storage = storage;
   }

   @Override
   public void execute () {
       List<Ad> all = storage.getAllAds();
       if (all.isEmpty()) {
           System.out.println("model.Ad list is empty");
           return;
       } else {
           String answer = "y";

           do {
               System.out.println("Please enter page:");
               int page = scanner.nextInt();
               ViewHelper.printPage(all, page, 5);

               System.out.println("Show more? y\\n");
               answer = scanner.next();

           } while (answer.equals("y"));
       }
       }
   }

