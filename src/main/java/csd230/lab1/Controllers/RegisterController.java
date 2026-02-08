package csd230.lab1.Controllers;

import csd230.lab1.entities.CartEntity;
import csd230.lab1.entities.UserEntity;
import csd230.lab1.pojos.Cart;
import csd230.lab1.repositories.CartRepository;
import csd230.lab1.repositories.UserEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RegisterController {

    @Autowired
    private UserEntityRepository userEntityRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    PasswordEncoder passwordEncoder;


    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new UserEntity());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute UserEntity user, RedirectAttributes redirectAttributes) {
        if(userEntityRepository.findByUsername(user.getUsername()) != null) {
            redirectAttributes.addAttribute("error", true);
            return "redirects:/register";

        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        user.setRole("USER");

        userEntityRepository.save(user);

        CartEntity cartEntity = new CartEntity();
        cartEntity.setUser(user);
        user.setCart(cartEntity);

        cartRepository.save(cartEntity);
        userEntityRepository.save(user);

        return "redirect:/login?registered=true";
    }
}
