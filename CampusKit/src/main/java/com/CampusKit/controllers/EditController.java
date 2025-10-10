package com.CampusKit.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.CampusKit.models.Assets;
import com.CampusKit.repositories.AssetRepository;

import java.util.List;

@Controller
public class EditController {

    @Autowired
    private AssetRepository aRepo;

    @GetMapping("/assets")
    public String viewAssets(Model mv) {
        List<Assets> allAssets = aRepo.findAll();
        mv.addAttribute("assets", allAssets); 
        return "EditAsset.jsp"; 
    }

    @GetMapping("/edit-asset/{id}")
    public String editAsset(@PathVariable("id") Long id, Model mv) {
        List<Assets> allAssets = aRepo.findAll();
        Assets foundAsset = null;

        for (Assets asset : allAssets) {
            if (asset.getId() == (id)) {
                foundAsset = asset;
                break;
            }
        }
        
        mv.addAttribute("asset", foundAsset);
        return "EditForm.jsp";
    }


    @PostMapping("/update-asset")
    public String updateAsset(@ModelAttribute("asset") Assets updatedAsset, Model model) {
        List<Assets> allAssets = aRepo.findAll();

        String updatedName = updatedAsset.getAsset_name().trim().toLowerCase();

        for (Assets existing : allAssets) {
            String existingName = existing.getAsset_name().trim().toLowerCase();

            if (existing.getId() != updatedAsset.getId() && existingName.equals(updatedName)) {
                model.addAttribute("errorMessage", "Another asset with this name already exists.");
                model.addAttribute("asset", updatedAsset);
                return "EditForm.jsp";
            }
        }

        aRepo.save(updatedAsset);
        return "redirect:/assets";
    }

    
    @PostMapping("/delete-asset/{id}")
    public String deleteAsset(@PathVariable("id") long id) {
        aRepo.deleteById(id); 
        return "redirect:/assets";
    }
    
    @GetMapping("/add-asset")
    public String showAddForm(Model mv) {

    	mv.addAttribute("asset", new Assets()); 
        return "AddAsset.jsp"; 
    }
    
    @PostMapping("/save-asset")
    public String saveAsset(@ModelAttribute("asset") Assets asset, Model mv) {
    	List<Assets> allAssets = aRepo.findAll();
   	 	boolean nameExists = false;

   	    for (Assets a : allAssets) {
   	        if (a.getAsset_name().equalsIgnoreCase(asset.getAsset_name())) {
   	            nameExists = true;
   	            
   	            if (nameExists) {
   	    	    	mv.addAttribute("errorMessage", "Asset already exists. Please choose a different name.");
   	    	    	mv.addAttribute("asset", asset);
   	    	        return "AddAsset.jsp"; 
   	    	    }
   	            
   	            break;
   	        }
   	    }
   	    
        aRepo.save(asset);
        return "redirect:/assets";
    }



}

