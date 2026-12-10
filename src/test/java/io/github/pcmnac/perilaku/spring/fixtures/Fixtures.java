package io.github.pcmnac.perilaku.spring.fixtures;

import io.github.pcmnac.perilaku.annotation.Behavior;
import io.github.pcmnac.perilaku.annotation.BehaviorOf;
import io.github.pcmnac.perilaku.annotation.Domain;
import org.springframework.beans.factory.annotation.Autowired;

/** Domain classes and behaviors used by the auto-configuration tests (scanned by package). */
public final class Fixtures {
  private Fixtures() {}

  public static class Order {
    public final long cents;

    public Order(long cents) {
      this.cents = cents;
    }
  }

  public static class ExpressOrder extends Order {
    public ExpressOrder(long cents) {
      super(cents);
    }
  }

  public static class TaxTable {
    public long apply(long cents) {
      return cents * 110 / 100;
    }
  }

  @Behavior
  public interface Pricing {
    long totalCents();
  }

  /** Constructor takes the domain object; the Spring bean arrives by @Autowired field. */
  @BehaviorOf(Order.class)
  public static class TaxedPricing implements Pricing {
    private final Order order;
    @Autowired private TaxTable taxes;

    public TaxedPricing(Order order) {
      this.order = order;
    }

    @Override
    public long totalCents() {
      return taxes.apply(order.cents);
    }
  }

  /**
   * No domain constructor: Spring injects the bean through the constructor, the domain via @Domain.
   */
  @BehaviorOf(ExpressOrder.class)
  public static class ExpressPricing implements Pricing {
    private final TaxTable taxes;
    @Domain private Order order;

    public ExpressPricing(TaxTable taxes) {
      this.taxes = taxes;
    }

    @Override
    public long totalCents() {
      return taxes.apply(order.cents) + 1500;
    }
  }
}
