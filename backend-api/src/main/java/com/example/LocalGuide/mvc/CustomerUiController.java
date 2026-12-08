package com.example.LocalGuide.mvc;

import java.time.LocalDate;

import javax.security.auth.login.LoginException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.LocalGuide.entity.Customer;
import com.example.LocalGuide.entity.GuideTour;
import com.example.LocalGuide.entity.Guide;
import com.example.LocalGuide.entity.Review;
import com.example.LocalGuide.entity.Booking;
import com.example.LocalGuide.entity.Timeslot;
import com.example.LocalGuide.service.CustomerService;
import com.example.LocalGuide.service.GuideService;
import com.example.LocalGuide.service.GuideTourService;
import com.example.LocalGuide.service.BookingService;
import com.example.LocalGuide.service.ReviewService;
import com.example.LocalGuide.service.TimeslotService;
import com.example.LocalGuide.repository.TimeslotRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import com.example.LocalGuide.dto.ReviewResponse;
import com.example.LocalGuide.dto.bookingResponse;


@Controller
//@RequestMapping("/customer")
public class CustomerUiController {

    private final CustomerService service;
    private final GuideTourService guideTourService;
    private final GuideService guideService;
    private final BookingService bookingService;
    private final ReviewService reviewService;
    private final TimeslotService timeslotService;
    private final TimeslotRepository timeslotRepository;

    public CustomerUiController(CustomerService service, GuideTourService guideTourService, GuideService guideService, BookingService bookingService, ReviewService reviewService, TimeslotService timeslotService, TimeslotRepository timeslotRepository) {
        this.service = service;
        this.guideTourService = guideTourService;
        this.guideService = guideService;
        this.bookingService = bookingService;
        this.reviewService = reviewService;
        this.timeslotService = timeslotService;
        this.timeslotRepository = timeslotRepository;
    }

    @GetMapping({"/"})
    public String viewLoginPage() {
        return "/index/login";
    }

    @GetMapping("/customers/customer-dash")
    public String viewCustomerDashboard(@RequestParam(required = false) String tourCity,
      @RequestParam(required = false) String tourState, Model model, HttpSession session) {
        Long userId;
        try{
          userId = UiSession.requireId(session, "customer");
        }
        catch(LoginException e){
          model.addAttribute("error", e.getMessage());
          return "redirect:/customers/customer-login";
        }
        Customer customer = service.getCustomerById(userId);
        model.addAttribute("customer", customer);
        model.addAttribute("guideTours", guideTourService.searchGuideTours(null, tourCity, tourState));
        model.addAttribute("tourCity", tourCity == null ? "" : tourCity);
        model.addAttribute("tourState", tourState == null ? "" : tourState);
        return "/customer/customer-dash";
    }

    @GetMapping("/guideTours/{id}")
  public String details(@PathVariable Long id, Model model, HttpSession session, @RequestParam(required = false) String replyText, @RequestParam(required = false) String comments) {
    Long userId;
    try{
          userId = UiSession.requireId(session, "customer");
        }
        catch(LoginException e){
          model.addAttribute("error", e.getMessage());
          return "redirect:/customers/customer-login";
        }
         Customer customer = service.getCustomerById(userId);
        model.addAttribute("customer", customer);
    try {
      GuideTour guideTour = guideTourService.getGuideTourById(id);
      model.addAttribute("guideTour", guideTour);
      model.addAttribute("reviews", reviewService.getReviewByGuideTourId(id));
      return "customer/customer-nature-tour";
    } catch (RuntimeException exception) {
      model.addAttribute("errorMessage",
          exception.getMessage() == null ? "Guide tour not found" : exception.getMessage());
      return "error";
    }
  }

  @GetMapping ("/customers/{id}/bookings")
  public String viewCustomerBookings(@PathVariable Long id, Model model, HttpSession session){
    Long userId;
    try{
          userId = UiSession.requireId(session, "customer");
        }
        catch(LoginException e){
          model.addAttribute("error", e.getMessage());
          return "redirect:/customers/customer-login";
        }
        Customer customer = service.getCustomerById(userId);
        model.addAttribute("customer", customer);
        model.addAttribute("bookings", bookingService.getBookingsById(userId));
          return "/customer/customer-subscriptions";
  }


  @PostMapping("customers/{id}/bookings")
    public String createBooking(@Valid bookingResponse response,
            HttpSession session,
          @ModelAttribute Timeslot timeslot) {
      Long userId;
              Long timeslotId = response.timeslotId();
              try{
                userId = UiSession.requireId(session, "customer");
              }
              catch(LoginException e){
                return "redirect:/customers/customer-login";
              }
        bookingService.createBookingResponse(timeslotId, response, userId, session);
        return "redirect:/customers/{id}/bookings";
    }


    @GetMapping("/customers/customer-login")
    public String viewCustomerLoginPage() {
        return "/customer/customer-login";
    }

    
    @PostMapping ("/customers/customer-login")
    public String handleCustomerLogin(@RequestParam String email, @RequestParam String password, Model model, HttpSession session) {
        try {
            Customer customer = service.authenticateCustomer(email, password);
            session.setAttribute("userId", customer.getId());
            session.setAttribute("role", "customer");
            return "redirect:/customers/customer-dash";
        } catch (RuntimeException exception) {
            model.addAttribute("errorMessage",
                    exception.getMessage() == null ? "Invalid email or password" : exception.getMessage());
            return "/customer/customer-login";
        }
    }
      

    @GetMapping("/customers/customer-registration")
    public String viewCustomerRegistrationPage(Model model) {
    model.addAttribute("formTitle", "Add a Customer");
    model.addAttribute("formAction", "/customers");
        return "/customer/customer-registration";
    }


    @GetMapping("/customers/{id}")
    public String viewCustomerProfile(@PathVariable Long id, Model model) {
       try {
      Customer customer = service.getCustomerById(id);
      model.addAttribute("customer", customer);
      return "/customer/customer-profile";
    } catch (RuntimeException exception) {
      model.addAttribute("errorMessage",
          exception.getMessage() == null ? "Customer not found" : exception.getMessage());
      return "/shared/error";
    }
    }

@PostMapping("/customers")
  public String createCustomer(@Valid @ModelAttribute Customer customer) {
    Customer createdCustomer = service.createCustomer(customer);
    return "redirect:/customers/" + createdCustomer.getId();
  }


@PostMapping("/reviews")
    public String createReview(
            @Valid ReviewResponse response,
            HttpSession session,
          Model model) {
              Long userId;
              Long bookingId = response.bookingId();
             GuideTour guideTour = bookingService.getBookingById(bookingId).getGuideTour();
             Long guideTourId = guideTour.getId();
              try{
                userId = UiSession.requireId(session, "customer");
              }
              catch(LoginException e){
                return "redirect:/customers/customer-login";
              }
              reviewService.createReviewResponse(bookingId, response);
        return "redirect:/guideTours/" + guideTourId;
    }

  @GetMapping("/customers/{id}/edit")
  public String editForm(@PathVariable() Long id, Model model) {
    Customer customer = service.getCustomerById(id);
    model.addAttribute("customer", customer);
    model.addAttribute("formTitle", "Edit Customer");
    model.addAttribute("formAction", "/customers/" + id);
    return "/customer/customer-edit-profile";
  }

  @PostMapping("/customers/{id}")
  public String updateCustomer(@PathVariable Long id, @Valid @ModelAttribute Customer customer) {
    Customer updatedCustomer = service.updateCustomer(id, customer);
    return "redirect:/customers/" + updatedCustomer.getId();
  }

  @PostMapping("/customers/{id}/delete")
  public String deleteCustomer(@PathVariable Long id) {
    service.deleteCustomer(id);
    return "redirect:/";
  }

  /* 
  @PostMapping("/customers/{id}/bookings/{bookingId}/delete")
  public String deleteBooking(@PathVariable Long bookingId) {
    bookingService.deleteBooking(bookingId);
    return "redirect:/customers/{id}/bookings";
  }
 */
    

   /*
  @PostMapping("/customers/{id}/bookings/{bookingId}/delete")
  public String deleteBooking(@PathVariable Long bookingId) {
    Booking booking = bookingService.getBookingById(bookingId);
    Timeslot updatedTimeslot = timeslotService.getTimeslotById(booking.getTimeslot().getId());
    updatedTimeslot.setIsAvailable(true);
    timeslotRepository.save(updatedTimeslot);
    bookingService.deleteBooking(bookingId);
    return "redirect:/customers/{id}/bookings";
  }
  */

/*
  @PostMapping("/customers/{id}/bookings/{bookingId}/delete")
  public String deleteBooking(@PathVariable Long bookingId, HttpSession session, Long timeSlotId,
          @ModelAttribute Timeslot timeslot) {
    
    bookingService.deleteBooking(bookingId);
    Timeslot updatedTimeslot = timeslotService.getTimeslotById(timeSlotId);
    updatedTimeslot.setIsAvailable(true);
    timeslotService.updateTimeslot(updatedTimeslot.getId(), updatedTimeslot);
    return "redirect:/customers/{id}/bookings";
  }
    */

  @PostMapping("/customers/{id}/bookings/{bookingId}/delete")
  public String deleteBooking(@PathVariable Long bookingId, HttpSession session, Long timeSlotId,
          @ModelAttribute Timeslot timeslot) {
    
    bookingService.deleteBooking(bookingId);
    Long userId;
    try{
                userId = UiSession.requireId(session, "customer");
              }
              catch(LoginException e){
                return "redirect:/customers/customer-login";
              }
    Timeslot updatedTimeslot = timeslotService.getTimeslotById(timeSlotId);
    updatedTimeslot.setIsAvailable(true);
    timeslotService.updateTimeslot(updatedTimeslot.getId(), updatedTimeslot);
    return "redirect:/customers/" + userId + "/bookings";
  }

}