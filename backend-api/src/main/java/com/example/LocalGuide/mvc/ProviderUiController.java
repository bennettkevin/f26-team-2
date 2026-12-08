package com.example.LocalGuide.mvc;

import java.util.ArrayList;
import java.util.List;

import javax.security.auth.login.LoginException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.LocalGuide.dto.GuideStatisticsResponse;
import com.example.LocalGuide.dto.GuideTourStatisticsResponse;
import com.example.LocalGuide.entity.Guide;
import com.example.LocalGuide.entity.GuideTour;
import com.example.LocalGuide.entity.Review;
import com.example.LocalGuide.entity.Timeslot;
import com.example.LocalGuide.service.GuideService;
import com.example.LocalGuide.service.GuideTourService;
import com.example.LocalGuide.service.ReviewService;
import com.example.LocalGuide.service.TimeslotService;

import jakarta.servlet.http.HttpSession;

@Controller 
@RequestMapping("/provider")
public class ProviderUiController {
    GuideService guideService;
    GuideTourService guideTourService;
    TimeslotService timeSlotService;
    ReviewService reviewService;

    public ProviderUiController(GuideService guideService, GuideTourService guideTourService, TimeslotService timeSlotService, ReviewService reviewService) {
        this.guideService = guideService;
        this.guideTourService = guideTourService;
        this.timeSlotService = timeSlotService;
        this.reviewService = reviewService;
    }

    @GetMapping("/login")
    public String login() {
        return "provider/provider-login";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        Long userId;
        try {
            userId = UiSession.requireId(session, "provider");
        } catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }

        model.addAttribute("guide", guideService.getGuideById(userId));

        return "/provider/provider-profile";
    }

    @GetMapping("/edit-profile")
    public String editProfile(HttpSession session, Model model) {
        Long userId;
        try {
            userId = UiSession.requireId(session, "provider");
        } catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }

        model.addAttribute("guide", guideService.getGuideById(userId));
        return "provider/edit-profile";
    }

    @PostMapping("/edit-profile")
    public String submitProfileChanges(@ModelAttribute Guide updatedGuide, HttpSession session, Model model) {
        Long userId;
        try {
            userId = UiSession.requireId(session, "provider");
        } catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }

        Guide existing = guideService.getGuideById(userId);

        // Keep the existing password if its left blank.
        if (updatedGuide.getPassword() == null || updatedGuide.getPassword().isBlank()) {
            updatedGuide.setPassword(existing.getPassword());
        }

        guideService.updateGuide(userId, updatedGuide);
        return "redirect:/provider/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Long userId;
        // Catch the error and give a graceful response to user.
        try {
        userId = UiSession.requireId(session, "provider");
        } 
        catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }
        Guide guide = guideService.getGuideById(userId);
        model.addAttribute("guide", guide);
        model.addAttribute("tours", guideTourService.getGuideToursByGuideId(userId));
        return "provider/provider-dashboard";
    }

    @GetMapping("/statistics")
    public String statistics(HttpSession session, Model model) {
        Long userId;
        // Catch the error and give a graceful response to user.
        try {
            userId = UiSession.requireId(session, "provider");
        }
        catch(LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }
        
        Guide guide = guideService.getGuideById(userId);
        GuideStatisticsResponse statistics = guideService.getGuideStatistics(userId);
        model.addAttribute("statistics", statistics);
        //model.addAttribute("labels", List.of("Total Tours", "Total Timeslots", "Available Timeslots", "Booked Timeslots"));
        //model.addAttribute("statistics", List.of(statistics.totalTours(), statistics.totalTimeslots(), statistics.availableTimeslots(), statistics.unavailableTimeslots()));
        
        model.addAttribute("guide", guide);

        List<GuideTour> tours = guideTourService.getGuideToursByGuideId(userId);
        List<GuideTourStatisticsResponse> tourStats = new ArrayList<>();
        for (GuideTour tour : tours) {
            tourStats.add(guideTourService.getGuideTourStatistics(tour));
        }

        model.addAttribute("tourStats", tourStats);

        return "provider/provider-statistics";
    }

    @GetMapping("/register")
    public String register() {
        return "provider/provider-registration";
    }

    @GetMapping("/add-tour")
    public String addTour(HttpSession session, Model model) {
        Long userId;
        try {
        userId = UiSession.requireId(session, "provider");
        } 
        catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }
        model.addAttribute("guide", guideService.getGuideById(userId));
        return "provider/add-tour";
    }

    @GetMapping("/tour/{tourId}")
    public String viewTour(@PathVariable Long tourId, HttpSession session, Model model) {
        // Used for validation.
        Long userId;
        try {
            userId = UiSession.requireId(session, "provider");
        } 
        catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }

        model.addAttribute("guideTour", guideTourService.getGuideTourById(tourId));
        model.addAttribute("guide", guideService.getGuideById(userId));
        model.addAttribute("reviews", reviewService.getRecentReviewsByGuideTourId(tourId));
        model.addAttribute("reviewCount", reviewService.countReviewsByGuideTourId(tourId));
        return "provider/view-tour";
    }

    @GetMapping("/tour/{tourId}/edit")
    public String editTour(@PathVariable Long tourId, HttpSession session, Model model) {
        Long userId;
        try {
            userId = UiSession.requireId(session, "provider");
        } 
        catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }

        GuideTour guideTour = guideTourService.getGuideTourById(tourId);
        if (guideTour == null || !guideTour.getGuide().getId().equals(userId)) {
            model.addAttribute("error", "You do not have permission to edit this tour.");
            return "provider/provider-login";
        }

        model.addAttribute("guideTour", guideTour);
        model.addAttribute("guide", guideService.getGuideById(userId));
        return "provider/edit-tour";
    }

    @GetMapping("/tour/{tourId}/reviews")
    public String tourReviews(@PathVariable Long tourId, HttpSession session, Model model){
        Long userId;
        try {
            userId = UiSession.requireId(session, "provider");
        } 
        catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }

        GuideTour guideTour = guideTourService.getGuideTourById(tourId);
        if (guideTour == null || !guideTour.getGuide().getId().equals(userId)) {
            model.addAttribute("error", "You do not have permission to view reviews for this tour.");
            return "provider/provider-login";
        }

        model.addAttribute("guideTour", guideTour);
        model.addAttribute("guide", guideService.getGuideById(userId));
        model.addAttribute("reviews", reviewService.getAllReviewsByGuideTourId(tourId));
        return "provider/tour-reviews";
    }

    @PostMapping("/tour/{tourId}/reviews/{reviewId}/reply")
    public String replyToReview(@PathVariable Long tourId, @PathVariable Long reviewId, @RequestParam String replyText, HttpSession session, Model model) {
        Long userId;
        try {
            userId = UiSession.requireId(session, "provider");
        } 
        catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }

        GuideTour guideTour = guideTourService.getGuideTourById(tourId);
        if (guideTour == null || !guideTour.getGuide().getId().equals(userId)) {
            model.addAttribute("error", "You do not have permission to reply to reviews for this tour.");
            return "provider/provider-login";
        }
        
        Review review = reviewService.getReviewById(reviewId);
        if (review == null || !review.getGuideTour().getId().equals(tourId)) {
            model.addAttribute("error", "Review not found or does not belong to this tour.");
            return "provider/provider-login";
        }

        reviewService.replyToReview(reviewId, replyText);
        return "redirect:/provider/tour/" + tourId + "/reviews";
    }

    @PostMapping("/register")
    public String registerSubmit(@ModelAttribute Guide guide) {
        guideService.createGuide(guide);

        return "redirect:/provider/login";
    }

    @PostMapping("/login")
    public String providerLogin(@RequestParam String email, @RequestParam String password, HttpSession session, Model model) {
        Guide guide = guideService.guideLogin(email, password);

        if (guide != null) {
            session.setAttribute("userId", guide.getId());
            session.setAttribute("role", "provider");
            return "redirect:/provider/dashboard";
        } 
        else {
            model.addAttribute("error", "Invalid email or password.");
            return "provider/provider-login";
        }
    }

    @PostMapping("/delete-account")
    public String deleteAccount(HttpSession session, Model model) {
        // Verify user
        Long userId;
        try {
            userId = UiSession.requireId(session, "provider");
        } catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }

        guideService.deleteGuide(userId);
        session.invalidate();
        return "redirect:/provider/login";
    }


    @PostMapping("/add-tour")
    // @ModelAttribute can bind form data to a java object. In this case GuideTour.
    public String addTourSubmit(HttpSession session, @ModelAttribute GuideTour guideTour, Model model) {
        Long userId;
        try {
            userId = UiSession.requireId(session, "provider");
        } 
        catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }

        guideTour.setGuide(guideService.getGuideById(userId));
        guideTourService.createGuideTour(guideTour);

        return "redirect:/provider/dashboard";
    }

    @PostMapping("/tour/{tourId}/delete")
    public String deleteTour(@PathVariable Long tourId, HttpSession session, Model model) {
        // Verify the user.
        Long userId;
        try {
            userId = UiSession.requireId(session, "provider");
        } catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }

        // Verify tour belongs to user
        GuideTour guideTour = guideTourService.getGuideTourById(tourId);
        if (guideTour == null || !guideTour.getGuide().getId().equals(userId)) {
            // Need to add error message.
            return "redirect:/provider/dashboard";
        }

        guideTourService.deleteGuideTour(tourId);
        return "redirect:/provider/dashboard";
    }


    @PostMapping("/tour/{tourId}/edit")
    public String submitTourChanges(@PathVariable Long tourId, @ModelAttribute GuideTour guideTour, HttpSession session, Model model) {
        Long userId;
        try {
            userId = UiSession.requireId(session, "provider");
        } catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }
        
        GuideTour existing = guideTourService.getGuideTourById(tourId);
        if (existing == null || !existing.getGuide().getId().equals(userId)) {
            model.addAttribute("error", "You do not have permission to edit this tour.");
            return "provider/provider-login";
        }

        guideTour.setGuide(guideService.getGuideById(userId));
        guideTourService.updateGuideTour(tourId, guideTour);

        return "redirect:/provider/tour/" + tourId;
    }

    @PostMapping("/tour/{tourId}/timeslots")
    public String addTimeslots(@PathVariable Long tourId,@ModelAttribute Timeslot timeslot, HttpSession session, Model model) {
        // Verify the user
        Long userId;
        try {
            userId = UiSession.requireId(session, "provider");
        } 
        catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }

        // Verify the tour and that its from the valid user. 
        GuideTour guideTour = guideTourService.getGuideTourById(tourId);
        if (guideTour == null || !guideTour.getGuide().getId().equals(userId)) {
            model.addAttribute("error", "You do not have permission to add timeslots to this tour.");
            return "provider/provider-dashboard";
        }

        timeslot.setGuideTour(guideTour);
        timeslot.setIsAvailable(true);
        timeSlotService.createTimeslot(timeslot);

        return "redirect:/provider/tour/" + tourId + "/edit";
    }

    @PostMapping("/tour/{tourId}/timeslots/{slotId}/delete")
    public String deleteTimeslot(@PathVariable Long tourId, @PathVariable Long slotId, HttpSession session, Model model) {
        // Verify the user.
        Long userId;
        try {
            userId = UiSession.requireId(session, "provider");
        } catch (LoginException e) {
            model.addAttribute("error", e.getMessage());
            return "provider/provider-login";
        }

        // Verify tour belongs to user
        GuideTour guideTour = guideTourService.getGuideTourById(tourId);
        if (guideTour == null || !guideTour.getGuide().getId().equals(userId)) {
            return "redirect:/provider/dashboard";
        }

        // Verify the timeslot belongs to the tour 
        Timeslot slot = timeSlotService.getTimeslotById(slotId);
        if (slot != null && slot.getGuideTour().getId().equals(tourId)) {
            timeSlotService.deleteTimeslot(slotId);
        }
        return "redirect:/provider/tour/" + tourId + "/edit";
    }


    @GetMapping("/logout")
    public String providerLogout(HttpSession session) {
        session.invalidate();
        return "redirect:/provider/login";
    }
}
