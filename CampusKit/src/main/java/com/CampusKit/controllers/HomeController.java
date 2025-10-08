package com.CampusKit.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
                               Model model) {
        String[] namesArray = assetNames.split(",");
        String[] quantitiesArray = quantities.split(",");

        for (int i = 0; i < namesArray.length; i++) {
            BorrowAssets newAsset = new BorrowAssets();
            newAsset.setAsset_name(namesArray[i]);
            newAsset.setAsset_quantity(Integer.parseInt(quantitiesArray[i]));
            bRepo.save(newAsset);
        }

        model.addAttribute("message", "Assets submitted successfully!");
        return "success";
    }

	
}
