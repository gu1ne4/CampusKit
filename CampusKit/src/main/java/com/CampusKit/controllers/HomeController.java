package com.CampusKit.controllers;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.CampusKit.models.Assets;
import com.CampusKit.models.BorrowAssets;
import com.CampusKit.models.History;
import com.CampusKit.models.HistoryDetail;
import com.CampusKit.repositories.AssetRepository;
import com.CampusKit.repositories.BorrowAssetRepository;
import com.CampusKit.services.HistoryDetailServices;
import com.CampusKit.services.HistoryServices;
import java.time.temporal.ChronoUnit;


@Controller
public class HomeController {

    @Autowired
    private HistoryDetailServices hdService;

    @Autowired
    private HistoryServices hService;

    @Autowired
    private AssetRepository aRepo;

    @Autowired
    private BorrowAssetRepository bRepo;
    
    
    @GetMapping("/Add")
    public String add(Model mv) {
        mv.addAttribute("assets", aRepo.findAll());
        return "AddAsset.jsp";
    }

    // 🏠 HOME PAGE
    @GetMapping("/HomePage")
    public String homePage(Model mv) {
        mv.addAttribute("assets", aRepo.findAll());
        return "HomePage.jsp";
    }

    @GetMapping("/BorrowForm")
    public String borrowForm() {
        return "BorrowForm.jsp";
    }

    // 🧾 SUBMIT BORROW REQUEST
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
            newAsset.setDate_borrowed(LocalDate.now().toString());
            bRepo.save(newAsset);

            // Update available stock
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

    // 📋 BORROWED ITEMS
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

    // 🔁 RETURN ITEM
    @PostMapping("/return-item")
    public String returnItem(@RequestParam("fullName") String fullName,
                             @RequestParam("assetName") String assetName,
                             @RequestParam("returnQuantity") int returnQuantity,
                             @RequestParam(value = "penalties", required = false) List<String> penalties,
                             Model mv) {

        BorrowAssets targetBorrow = bRepo.findAll().stream()
                .filter(b -> b.getUser_name().equalsIgnoreCase(fullName)
                        && b.getAsset_name().equalsIgnoreCase(assetName))
                .findFirst()
                .orElse(null);

        List<BorrowAssets> borrowedList = bRepo.findAll();
        BorrowAssets targetBorrow1 = null;
        for (BorrowAssets b : borrowedList) {
            if (b.getUser_name().equalsIgnoreCase(fullName)
                    && b.getAsset_name().equalsIgnoreCase(assetName)) {
                targetBorrow1 = b;
                break;
            }
        }
        
        if (targetBorrow1 == null) {
            mv.addAttribute("error", "Borrow record not found!");
            return "redirect:/BorrowedItems";
        }

        int newBorrowQty = targetBorrow1.getAsset_quantity() - returnQuantity;
        if (newBorrowQty < 0) newBorrowQty = 0;

        for (Assets asset : aRepo.findAll()) {
            if (asset.getAsset_name().equalsIgnoreCase(assetName)) {
                asset.setAsset_quantity(asset.getAsset_quantity() + returnQuantity);
                aRepo.save(asset);
                break;
            }
        }

        // ✅ Ensure penalties list is initialized
        if (penalties == null) {
            penalties = new ArrayList<>();
        }

        // ✅ Compute overdue days
        LocalDate plannedReturnDate = LocalDate.parse(targetBorrow1.getReturn_date());
        LocalDate actualReturnDate = LocalDate.now();

        if (actualReturnDate.isAfter(plannedReturnDate)) {
            long daysOverdue = ChronoUnit.DAYS.between(plannedReturnDate, actualReturnDate);
            penalties.add("Overdue (" + daysOverdue + " day" + (daysOverdue > 1 ? "s" : "") + ")");
        }

        // ✅ Save record to History
        History history = new History();
        history.setReason(targetBorrow1.getReason());
        history.setName(fullName);
        history.setAssets(assetName);
        history.setQuantity(returnQuantity);
        history.setReturned_date(actualReturnDate.toString());
        history.setPenalties(!penalties.isEmpty() ? String.join(", ", penalties) : "None");
        hService.addHistory(history);

        long historyId = history.getId();

        // ✅ Save record to HistoryDetail
        HistoryDetail detail = new HistoryDetail();
        detail.setHistoryId(historyId);
        detail.setDate_borrowed(targetBorrow1.getDate_borrowed());
        detail.setReturn_date(actualReturnDate.toString());
        detail.setPenalties(!penalties.isEmpty() ? String.join(", ", penalties) : "None");
        detail.setReason(targetBorrow1.getReason());
        hdService.addHistoryDetail(detail);

        // ✅ Update or delete Borrow record
        if (newBorrowQty == 0) {
            bRepo.delete(targetBorrow1);
        } else {
            targetBorrow1.setAsset_quantity(newBorrowQty);
            targetBorrow1.setStatus("Partially Returned");
            bRepo.save(targetBorrow1);
        }

        mv.addAttribute("message", "Return processed successfully!");
        return "redirect:/BorrowedItems";
    }



    // 🕓 HISTORY LIST
    @GetMapping("/History")
    public String history(Model mv) {
        mv.addAttribute("historyList", hService.getAllHistory());
        return "History.jsp";
    }

    // 🕵️‍♂️ HISTORY DETAILS
    @GetMapping("/history/details/{id}")
    public String viewHistoryDetails(@PathVariable("id") long id, Model model) {
        History record = hService.getHistoryById(id);
        HistoryDetail detail = hdService.getHistoryDetailByHistoryId(id);
        model.addAttribute("record", record);
        model.addAttribute("detail", detail);
        return "HistoryDetails.jsp";
    }
}
