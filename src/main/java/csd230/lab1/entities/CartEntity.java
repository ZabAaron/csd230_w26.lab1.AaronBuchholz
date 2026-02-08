package csd230.lab1.entities;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "cart_entity")
public class CartEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    // LinkedHashSet for NO duplicate items
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "cart_products",
            joinColumns = @JoinColumn(name = "cart_id"),
            inverseJoinColumns = @JoinColumn(name = "product_id")
    )

    private Set<ProductEntity> products = new LinkedHashSet<>();
    @OneToOne
    @JoinColumn(name ="user_id", unique = true )
    private UserEntity user;


    public void addProduct(ProductEntity product) {
        if(this.products == null){
            this.products = new LinkedHashSet<>();
        }
        this.products.add(product);

        if(product.getCarts() == null){
            product.setCarts(new LinkedHashSet<>());
        }
        product.getCarts().add(this); // Maintain the link on both sides
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Set<ProductEntity> getProducts() { return products; }
    public void setProducts(Set<ProductEntity> products) { this.products = products; }

    public UserEntity getUser() { return user; }
    public void setUser(UserEntity user) { this.user = user; }



    @Override
    public String toString() {
        return "CartEntity{" + "id=" + id + ", products=" + products.size() + " items" + '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CartEntity other = (CartEntity) obj;
        return Objects.equals(id, other.id);
    }
}

