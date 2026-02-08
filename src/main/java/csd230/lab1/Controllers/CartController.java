package csd230.lab1.Controllers;
import csd230.lab1.entities.*;
import csd230.lab1.repositories.BookRepository;
import csd230.lab1.repositories.CartRepository;
import csd230.lab1.repositories.OrderEntityRepository;
import csd230.lab1.repositories.UserEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/cart")
public class CartController {
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private OrderEntityRepository orderRepository;

    @Autowired
    private UserEntityRepository userRepository;


    private CartEntity getCartForUser(Principal principal) {

        String username = principal.getName();

        UserEntity user = userRepository.findByUsername(username);

        if(user == null) {
            throw new RuntimeException("User not found");

        }

        CartEntity cart = cartRepository.findByUser(user);
        if(cart == null) {
            cart = new CartEntity();
            cart.setUser(user);
            user.setCart(cart);
            cartRepository.save(cart);
            userRepository.save(user);
        }
        return cart;
    }

    // 1. View the contents of the cart
    @GetMapping
    public String viewCart(Model model, Principal principal) {
        // HARDCODED ID: In a real app, this comes from the Session or SecurityContext
        CartEntity cart = getCartForUser(principal);

        double total = cart.getProducts().stream().mapToDouble(ProductEntity::getPrice).sum();
        model.addAttribute("total", total);
        model.addAttribute("cart", cart);
        return "cartDetails";
    }
    // 2. Add a specific book to the cart
    @GetMapping("/add/{bookId}")
    public String addToCart(@PathVariable Long bookId, Principal principal) {

        CartEntity cart = getCartForUser(principal);
        BookEntity book = bookRepository.findById(bookId).orElse(null);

        if (cart != null && book != null) {
            cart.addProduct(book); // Uses the helper method in CartEntity
            cartRepository.save(cart); // Updates the Join Table
        }
        return "redirect:/books"; // Send them back to the shopping list
    }

    // 3. Remove item from cart
    @GetMapping("/remove/{bookId}")
    public String removeFromCart(@PathVariable Long bookId, Principal principal) {

        CartEntity cart = getCartForUser(principal);
        BookEntity book = bookRepository.findById(bookId).orElse(null);
        if(cart != null && book != null) {
            cart.getProducts().remove(book);
            cartRepository.save(cart);
        }
        return "redirect:/cart";
    }

    @GetMapping("/order/confirmation")
    public String orderConfirmation(Model model) {
        List<OrderEntity> orders = orderRepository.findAll();
        if(!orders.isEmpty()) {
            OrderEntity latestOrder = orders.get(orders.size()-1);
            model.addAttribute("order", latestOrder);
        }
        return "orderDetails";
    }

    @PostMapping("/checkout")
    public String checkout(Principal principal) {


        CartEntity cart = getCartForUser(principal);

        if (cart == null || cart.getProducts().isEmpty()) {
            return "redirect:/cart";
        }

        OrderEntity order = new OrderEntity();
        order.setOrderDate(LocalDateTime.now());


        double total = 0.0;

        for (ProductEntity product : cart.getProducts()) {

            total += product.getPrice();

            if (product instanceof BookEntity) {
                BookEntity book =(BookEntity) product;
                int currentCopies = book.getCopies();
                if(currentCopies > 0) {
                    book.setCopies(currentCopies - 1);
                    bookRepository.save(book);

                }

            }
            order.getProducts().add(product);
        }
        order.setTotalAmount(total);
        orderRepository.save(order);

        cart.getProducts().clear();
        cartRepository.save(cart);
        return "redirect:/cart/order/confirmation";
    }
}
