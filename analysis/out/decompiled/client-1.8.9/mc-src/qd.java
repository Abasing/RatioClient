import io.netty.util.internal.ThreadLocalRandom;
import java.util.UUID;
import org.apache.commons.lang3.Validate;

public class qd {
   private final double a;
   private final int b;
   private final String c;
   private final UUID d;
   private boolean e = true;

   public qd(String var1, double var2, int var4) {
      this(ns.a(ThreadLocalRandom.current()), ☃, ☃, ☃);
   }

   public qd(UUID var1, String var2, double var3, int var5) {
      this.d = ☃;
      this.c = ☃;
      this.a = ☃;
      this.b = ☃;
      Validate.notEmpty(☃, "Modifier name cannot be empty", new Object[0]);
      Validate.inclusiveBetween(0L, 2L, ☃, "Invalid operation");
   }

   public UUID a() {
      return this.d;
   }

   public String b() {
      return this.c;
   }

   public int c() {
      return this.b;
   }

   public double d() {
      return this.a;
   }

   public boolean e() {
      return this.e;
   }

   public qd a(boolean var1) {
      this.e = ☃;
      return this;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (☃ != null && this.getClass() == ☃.getClass()) {
         qd ☃ = (qd)☃;
         return this.d != null ? this.d.equals(☃.d) : ☃.d == null;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.d != null ? this.d.hashCode() : 0;
   }

   @Override
   public String toString() {
      return "AttributeModifier{amount=" + this.a + ", operation=" + this.b + ", name='" + this.c + '\'' + ", id=" + this.d + ", serialize=" + this.e + '}';
   }
}
