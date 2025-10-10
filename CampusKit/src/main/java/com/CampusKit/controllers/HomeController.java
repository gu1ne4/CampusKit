package com.CampusKit.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.CampusKit.models.Assets;
import com.CampusKit.models.BorrowAssets;
import com.CampusKit.repositories.AssetRepository;
import com.CampusKit.repositories.BorrowAssetRepository;

@Controller
public class HomeController {
	
	@Autowired
	private AssetRepository aRepo;
	
	@Autowired
	private BorrowAssetRepository bRepo;


    @GetMapping("/HomePage")
    public String homePage(Model mv) {
    	
        mv.addAttribute("assets", aRepo.findAll());
        return "HomePage.jsp";
    }
    
    @GetMapping("/BorrowForm")
    public String borrowForm(Model mv) {
    
        return "BorrowForm.jsp";
    }
    

    @PostMapping("/submit-assets")
    public String submitAssets(@RequestParam("assetNames") String assetNames,
                               @RequestParam("quantities") String quantities,
                               @RequestParam("fullName") String fullName,
                               @RequestParam("seID") String seID,
                               @RequestParam("reason") String reason,
                               @RequestParam("returnDate") String returnDate,
                               Model mv) {

        if (assetNames == null || assetNames.isEmpty() || quantities == null || quantities.isEmpty()) {
            return "redirect:/HomePage";
        }

        String[] namesArray = assetNames.split(",");
        String[] quantitiesArray = quantities.split(",");

        for (int i = 0; i < namesArray.length; i++) {
            String assetName = namesArray[i].trim();
            String qtyStr = quantitiesArray[i].trim();
            if (assetName.isEmpty() || qtyStr.isEmpty()) continue;

            int qty;
            try {
                qty = Integer.parseInt(qtyStr);
            } catch (NumberFormatException e) {
                continue;
            }

            if (qty <= 0) continue;

            BorrowAssets newAsset = new BorrowAssets();
            newAsset.setAsset_name(assetName);
            newAsset.setAsset_quantity(qty);
            newAsset.setUser_name(fullName);
            newAsset.setUser_ID(seID);
            newAsset.setReason(reason);
            newAsset.setReturn_date(returnDate);
            bRepo.save(newAsset);

            for (Assets asset : aRepo.findAll()) {
                if (asset.getAsset_name().equalsIgnoreCase(assetName)) {
                    int newQty = asset.getAsset_quantity() - qty;
                    if (newQty < 0) newQty = 0;
                    asset.setAsset_quantity(newQty);
                    aRepo.save(asset);
                    break; 
                }
            }
        }

        mv.addAttribute("message", "Assets submitted successfully!");
        return "redirect:/HomePage";
    }



    
    @GetMapping("/BorrowedItems")
    public String borrowedItems(Model mv) {
        List<BorrowAssets> borrowed = bRepo.findAll();

        for (BorrowAssets b : borrowed) {
        	LocalDate returnDate = LocalDate.parse(b.getReturn_date()); 

            if (returnDate.isBefore(LocalDate.now())) {
                b.setStatus("Overdue");
            } else {
                b.setStatus("Pending");
            }
        }

        mv.addAttribute("borrowedList", borrowed);
        return "BorrowedItems.jsp";
    }
    
    
    @PostMapping("/return-item")
    public String returnItem(@RequestParam("fullName") String fullName,
                             @RequestParam("assetName") String assetName,
                             @RequestParam("returnQuantity") int returnQuantity,
                             Model mv) {

        // 1️⃣ Find the borrow record for that user + asset
        List<BorrowAssets> borrowedList = bRepo.findAll();
        BorrowAssets targetBorrow = null;
        for (BorrowAssets b : borrowedList) {
            if (b.getUser_name().equalsIgnoreCase(fullName)
                    && b.getAsset_name().equalsIgnoreCase(assetName)) {
                targetBorrow = b;
                break;
            }
        }

        if (targetBorrow == null) {
            mv.addAttribute("error", "Borrow record not found!");
            return "redirect:/BorrowedItems";
        }

        // 2️⃣ Compute new borrowed quantity
        int newBorrowQty = targetBorrow.getAsset_quantity() - returnQuantity;
        if (newBorrowQty < 0) newBorrowQty = 0;

        // 3️⃣ Add returned quantity back to the Assets table
        for (Assets asset : aRepo.findAll()) {
            if (asset.getAsset_name().equalsIgnoreCase(assetName)) {
                int updatedQty = asset.getAsset_quantity() + returnQuantity;
                asset.setAsset_quantity(updatedQty);
                aRepo.save(asset);
                break;
            }
        }

        // 4️⃣ If fully returned → delete the record
        if (newBorrowQty == 0) {
            bRepo.delete(targetBorrow);
            mv.addAttribute("message", "Item fully returned and removed from records!");
        } else {
            // Otherwise → just update the borrow record
            targetBorrow.setAsset_quantity(newBorrowQty);
            targetBorrow.setStatus("Partially Returned");
            bRepo.save(targetBorrow);
            mv.addAttribute("message", "Partial return recorded successfully!");
        }

        return "redirect:/BorrowedItems";
    }







	
}
