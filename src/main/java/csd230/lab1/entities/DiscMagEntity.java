package csd230.lab1.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity @DiscriminatorValue("DISCMAG")
public class DiscMagEntity extends MagazineEntity {
    private Boolean hasDisc;  // Changed from boolean to Boolean

    public DiscMagEntity() {}

    public DiscMagEntity(String t, Double p, Integer c, Integer o, LocalDateTime d, Boolean h) {
        super(t, p, c, o, d);
        this.hasDisc = h;
    }

    public Boolean isHasDisc() { return hasDisc; }
    public void setHasDisc(Boolean h) { this.hasDisc = h; }

    @Override
    public String toString() {
        return "DiscMag{disc=" + hasDisc + ", " + super.toString() + "}";
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), hasDisc);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        DiscMagEntity that = (DiscMagEntity) o;
        return Objects.equals(hasDisc, that.hasDisc);
    }
}