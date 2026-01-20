package csd230.lab1;

import csd230.lab1.entities.*;
import csd230.lab1.repositories.*;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class EntityCRUDTests {


@Autowired
private BookRepository bookRepository;
@Autowired
private PhoneRepository phoneRepository;
@Autowired
private LaptopRepository laptopRepository;
@Autowired
private MagazineRepository  magazineRepository;
@Autowired
private DiscMagRepository discMagRepository;
@Autowired
private TicketRepository ticketRepository;
    @Autowired
    private CartRepository cartRepository;

    @Test
    public void testBookCRUD(){
    BookEntity book = new BookEntity();
    book.setTitle("Book Title");
    book.setAuthor("Book Author");
    book.setPrice(19.99);

    BookEntity savedBook = bookRepository.save(book);
    Long bookId = savedBook.getId();
    assertNotNull(bookId);

    Optional<BookEntity> bookEntity = bookRepository.findById(bookId);
    assertTrue(bookEntity.isPresent());
    assertEquals("Book Title", bookEntity.get().getTitle());

    bookEntity.get().setAuthor("Aaron");
    bookEntity.get().setPrice(10.99);
    bookRepository.save(bookEntity.get());

    Optional<BookEntity> updatedBook = bookRepository.findById(bookId);
    assertTrue(updatedBook.isPresent());
    assertEquals("Aaron", updatedBook.get().getAuthor());

    bookRepository.deleteById(bookId);
    Optional<BookEntity> deletedBook = bookRepository.findById(bookId);
    assertFalse(deletedBook.isPresent());


}


@Test
    public void testPhoneCRUD(){
    PhoneEntity phone = new PhoneEntity();
    phone.setBrand("Phone Brand");
    phone.setScreenSize(5.5);
    PhoneEntity savedPhone = phoneRepository.save(phone);
    Long phoneId = savedPhone.getId();
    assertNotNull(phoneId);


    Optional<PhoneEntity> phoneEntity = phoneRepository.findById(phoneId);
    assertTrue(phoneEntity.isPresent());
    assertEquals("Phone Brand", phoneEntity.get().getBrand());

    phoneEntity.get().setBrand("Phone Brand2");
    phoneRepository.save(phoneEntity.get());

    Optional<PhoneEntity> updatedPhone = phoneRepository.findById(phoneId);
    assertTrue(updatedPhone.isPresent());
    assertEquals("Phone Brand2", updatedPhone.get().getBrand());

    phoneRepository.deleteById(phoneId);
    Optional<PhoneEntity> deletedPhone = phoneRepository.findById(phoneId);
    assertFalse(deletedPhone.isPresent());

    }

    @Test
    public void testLaptopCRUD(){

    LaptopEntity laptop = new LaptopEntity();
    laptop.setBrand("Laptop Brand");
    laptop.setChipSet("Laptop Chip Set");

    LaptopEntity savedLaptop = laptopRepository.save(laptop);
    Long laptopId = savedLaptop.getId();
    assertNotNull(laptopId);

    Optional<LaptopEntity> laptopEntity = laptopRepository.findById(laptopId);
    assertTrue(laptopEntity.isPresent());
    assertEquals("Laptop Brand", laptopEntity.get().getBrand());

    laptopEntity.get().setBrand("Laptop Brand2");
    laptopRepository.save(laptopEntity.get());

    Optional<LaptopEntity> updatedLaptop = laptopRepository.findById(laptopId);
    assertTrue(updatedLaptop.isPresent());
    assertEquals("Laptop Brand2", updatedLaptop.get().getBrand());

    laptopRepository.deleteById(laptopId);
    Optional<LaptopEntity> deletedLaptop = laptopRepository.findById(laptopId);
    assertFalse(deletedLaptop.isPresent());

    }

    @Test
    public void testMagazineCRUD(){

    MagazineEntity magazine = new MagazineEntity();
    magazine.setCurrentIssue(LocalDateTime.now());
    magazine.setPrice(19.99);
    MagazineEntity savedMagazine = magazineRepository.save(magazine);
    Long magazineId = savedMagazine.getId();
    assertNotNull(magazineId);

    Optional<MagazineEntity> foundMagazine = magazineRepository.findById(magazineId);
    assertTrue(foundMagazine.isPresent());
    assertEquals(19.99, foundMagazine.get().getPrice());

    foundMagazine.get().setPrice(10.99);
    magazineRepository.save(foundMagazine.get());

    Optional<MagazineEntity> updatedMagazine = magazineRepository.findById(magazineId);
    assertTrue(updatedMagazine.isPresent());
    assertEquals(10.99, updatedMagazine.get().getPrice());

    magazineRepository.deleteById(magazineId);
    Optional<MagazineEntity> deletedMagazine = magazineRepository.findById(magazineId);
    assertFalse(deletedMagazine.isPresent());
    }

    @Test
    public void testDiscMagCRUD(){

    DiscMagEntity discMag = new DiscMagEntity();
    discMag.setCurrentIssue(LocalDateTime.now());
    discMag.setPrice(19.99);
    discMag.setHasDisc(true);
    DiscMagEntity savedDiscMag = discMagRepository.save(discMag);
    Long discMagId = savedDiscMag.getId();
    assertNotNull(discMagId);

    Optional<DiscMagEntity> foundDiscMag = discMagRepository.findById(discMagId);
    assertTrue(foundDiscMag.isPresent());
    assertTrue(foundDiscMag.get().isHasDisc());

    foundDiscMag.get().setHasDisc(false);
    discMagRepository.save(foundDiscMag.get());

    Optional<DiscMagEntity> updatedDiscMag = discMagRepository.findById(discMagId);
        assertTrue(updatedDiscMag.isPresent());
        assertFalse(updatedDiscMag.get().isHasDisc());

        discMagRepository.deleteById(discMagId);
        Optional<DiscMagEntity> deletedDisc = discMagRepository.findById(discMagId);
        assertFalse(deletedDisc.isPresent());

    }

    @Test
    public void testTicketCRUD(){
    TicketEntity ticket = new TicketEntity();
    ticket.setPrice(19.99);
    ticket.setDescription("Ticket Description");

    TicketEntity savedTicket = ticketRepository.save(ticket);
    Long ticketId = savedTicket.getId();
    assertNotNull(ticketId);

    Optional<TicketEntity> foundTicket = ticketRepository.findById(ticketId);
    assertTrue(foundTicket.isPresent());
    assertEquals(19.99, foundTicket.get().getPrice());

    foundTicket.get().setPrice(10.99);
    ticketRepository.save(foundTicket.get());

    Optional<TicketEntity> updatedTicket = ticketRepository.findById(ticketId);
    assertTrue(updatedTicket.isPresent());
    assertEquals(10.99, updatedTicket.get().getPrice());

    ticketRepository.deleteById(ticketId);

    Optional<TicketEntity> deletedTicket = ticketRepository.findById(ticketId);
    assertFalse(deletedTicket.isPresent());


    }

    @Test
    @Transactional
    public void testCartCRUD(){
    CartEntity cart = new CartEntity();
    CartEntity savedCart = cartRepository.save(cart);

    Long cartId = savedCart.getId();
    assertNotNull(cartId);

    BookEntity book = new BookEntity("Test Book", 19.99, 10, "Author", "1111111111");
    bookRepository.save(book);

    Optional<CartEntity> foundCart = cartRepository.findById(cartId);

    assertTrue(foundCart.isPresent());
    foundCart.get().addProduct(book);
    cartRepository.save(foundCart.get());

    Optional<CartEntity> updatedCart = cartRepository.findById(cartId);
    assertTrue(updatedCart.isPresent());
    assertEquals(1, updatedCart.get().getProducts().size());

    cartRepository.deleteById(cartId);
    Optional<CartEntity> deletedCart = cartRepository.findById(cartId);
    assertFalse(deletedCart.isPresent());


    }


}
