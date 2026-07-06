package org.example;

import lombok.NonNull;

public class Car {

    @NonNull
    String number;
    @NonNull
    String brand;

    @NonNull
    String colour;


    public Car() {
    }

    public Car(@NonNull String number, @NonNull String brand, @NonNull String colour) {
        this.number = number;
        this.brand = brand;
        this.colour = colour;
    }


    public @NonNull String getNumber() {
        return this.number;
    }

    public @NonNull String getBrand() {
        return this.brand;
    }

    public @NonNull String getColour() {
        return this.colour;
    }

    public void setNumber(@NonNull String number) {
        this.number = number;
    }

    public void setBrand(@NonNull String brand) {
        this.brand = brand;
    }

    public void setColour(@NonNull String colour) {
        this.colour = colour;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof Car)) return false;
        final Car other = (Car) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$number = this.getNumber();
        final Object other$number = other.getNumber();
        if (this$number == null ? other$number != null : !this$number.equals(other$number)) return false;
        final Object this$brand = this.getBrand();
        final Object other$brand = other.getBrand();
        if (this$brand == null ? other$brand != null : !this$brand.equals(other$brand)) return false;
        final Object this$colour = this.getColour();
        final Object other$colour = other.getColour();
        if (this$colour == null ? other$colour != null : !this$colour.equals(other$colour)) return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Car;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $number = this.getNumber();
        result = result * PRIME + ($number == null ? 43 : $number.hashCode());
        final Object $brand = this.getBrand();
        result = result * PRIME + ($brand == null ? 43 : $brand.hashCode());
        final Object $colour = this.getColour();
        result = result * PRIME + ($colour == null ? 43 : $colour.hashCode());
        return result;
    }

    public String toString() {
        return "Car(number=" + this.getNumber() + ", brand=" + this.getBrand() + ", colour=" + this.getColour() + ")";
    }

}
