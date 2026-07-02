package com.scm.controller;

import com.scm.ScmApplication;
import com.scm.entities.Feedback;
import com.scm.entities.User;
import com.scm.forms.ContactForm;
import com.scm.forms.ContactMessageForm;
import com.scm.forms.DirectMessageForm;
import com.scm.forms.FeedbackForm;
import com.scm.forms.UserForm;
import com.scm.helpers.Helper;
import com.scm.helpers.Message;
import com.scm.helpers.MessageType;
import com.scm.repository.ContactRepo;
import com.scm.repository.FeedbackRepo;
import com.scm.repository.UserRepo;
import com.scm.services.EmailService;
import com.scm.services.Userservice;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class HomeController {
    private final UserRepo userRepo;

    @Autowired
    private Userservice userservice;

    private final ScmApplication scmApplication;

    @Autowired
    private FeedbackRepo feedbackRepo;

    @Autowired
    private ContactRepo contactRepo;

    @Autowired
    private EmailService emailService;

    HomeController(ScmApplication scmApplication, UserRepo userRepo) {
        this.scmApplication = scmApplication;
        this.userRepo = userRepo;
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String homePage(Model model) {
        model.addAttribute("name", "SMART CONTACT MANAGER");
        model.addAttribute("source", "Youtube");
        return "home";
    }

    @GetMapping("/about")
    public String aboutPage(Model model) {
        model.addAttribute("isLogin", true);
        return "about";
    }

    @GetMapping("/services")
    public String servicesPage() {
        return "service";
    }

    @GetMapping("/contact")
    public String contactPage(Model model) {

        model.addAttribute("contactMessageForm",
                new ContactMessageForm());

        return "contact";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        UserForm userForm = new UserForm();
        model.addAttribute("userForm", userForm);
        return "register";
    }

    @RequestMapping(value = "/do-register", method = RequestMethod.POST)
    public String processRegister(@Valid @ModelAttribute UserForm userForm, BindingResult rBindingResult,
            HttpSession session) {
        System.out.println("Process Registering");

        // fetch the data
        System.out.println(userForm);

        // validate the data
        if (rBindingResult.hasErrors()) {
            return "register";
        }

        // save to database
        User user = new User();
        user.setName(userForm.getName());
        user.setEmail(userForm.getEmail());
        user.setPassword(userForm.getPassword());
        user.setAbout(userForm.getAbout());
        user.setPhoneNumber(userForm.getPhoneNumber());
        user.setEnabled(false);
        user.setProfilePic(
                "https://tse4.mm.bing.net/th/id/OIP.AUsL1tmCsjakZQ_jn7Z-DAHaFj?cb=thfvnextfalcon2&rs=1&pid=ImgDetMain&o=7&rm=3");

        User savedUser = userservice.saveUser(user);
        System.out.println("User saved");

        // add the meaasge
        Message message = Message.builder().content("Regestration Successful").type(MessageType.green).build();
        session.setAttribute("message", message);

        return "redirect:/register";
    }

    @PostMapping("/user/feedback")
    public String saveFeedback(
            @Valid @ModelAttribute FeedbackForm feedbackForm,
            BindingResult result,
            Authentication authentication,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("feedbackForm", feedbackForm);
            return "user/feedback";
        }

        String email = Helper.getEmailOfLoggedInUser(authentication);

        User user = userservice.getUserByEmail(email);

        Feedback feedback = new Feedback();

        feedback.setSubject(feedbackForm.getSubject());
        feedback.setMessage(feedbackForm.getMessage());
        feedback.setRating(feedbackForm.getRating());
        feedback.setCreatedAt(LocalDateTime.now());
        feedback.setUser(user);

        feedbackRepo.save(feedback);

        return "redirect:/user/feedback?success";
    }

    @GetMapping("/user/feedback")
    public String feedbackPage(Model model) {

        model.addAttribute("feedbackForm", new FeedbackForm());

        return "user/feedback";
    }

    @GetMapping("/user/dashboard")
    public String userDashboard(Model model, Authentication authentication) {

        System.out.println("===== DASHBOARD METHOD CALLED =====");

        String email = Helper.getEmailOfLoggedInUser(authentication);
        System.out.println("Logged in Email = " + email);

        User user = userservice.getUserByEmail(email);
        System.out.println("User = " + user);

        long totalContacts = contactRepo.countByUser(user);
        System.out.println("Total Contacts = " + totalContacts);

        model.addAttribute("totalContacts", totalContacts);

        return "user/dashboard";
    }

    @GetMapping("/user/direct-message")
    public String directMessagePage(Model model) {

        model.addAttribute("directMessageForm",
                new DirectMessageForm());

        return "user/direct_message";
    }

    @PostMapping("/user/send-message")
    public String sendMessage(
            @ModelAttribute DirectMessageForm form) {

        emailService.sendEmail(
                form.getToEmail(),
                form.getSubject(),
                form.getMessage());

        return "redirect:/user/direct-message?success";
    }

    @PostMapping("/contact/send")
    public String sendContactMessage(
            @ModelAttribute ContactMessageForm form) {

        emailService.sendEmail(
                "kidsworld0402@gmail.com",
                form.getSubject(),
                "Name: " + form.getName()
                        + "\nEmail: " + form.getEmail()
                        + "\n\nMessage:\n"
                        + form.getMessage());

        return "redirect:/contact?success";
    }
}
