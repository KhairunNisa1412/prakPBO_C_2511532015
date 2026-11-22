package shop.tantangan;

import shop.discount.DiscountStrategy;
import shop.model.Address;
import shop.model.Order;
import shop.model.PhysicalProduct;
import shop.service.Bill;
import shop.service.OrderCalculator;
import shop.shipping.SameDayRate;

public class TantanganA {
    public static void main(String[] args) {
        Address address = new Address("Budi", "Padang");
        PhysicalProduct kopi = new PhysicalProduct("KOPI", "Kopi Arabika", 50_000L, 3_500);
        Order order = new Order("SD-1", address).add(kopi, 1);

        DiscountStrategy noDiscount = subtotal -> 0L;
        OrderCalculator calc = new OrderCalculator(new SameDayRate());
        Bill bill = calc.calculate(order, noDiscount);

        System.out.println("Subtotal: " + bill.subtotal());
        System.out.println("Ongkir Same Day: " + bill.shipping());
        System.out.println("Total: " + bill.total());
    }
}