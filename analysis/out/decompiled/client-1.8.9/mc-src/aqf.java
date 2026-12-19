import java.util.Map;
import java.util.Map.Entry;

public class aqf extends aqq {
   private double d = 0.004;

   public aqf() {
   }

   @Override
   public String a() {
      return "Mineshaft";
   }

   public aqf(Map<String, String> var1) {
      for (Entry<String, String> ☃ : ☃.entrySet()) {
         if (☃.getKey().equals("chance")) {
            this.d = ns.a(☃.getValue(), this.d);
         }
      }
   }

   @Override
   protected boolean a(int var1, int var2) {
      return this.b.nextDouble() < this.d && this.b.nextInt(80) < Math.max(Math.abs(☃), Math.abs(☃));
   }

   @Override
   protected aqu b(int var1, int var2) {
      return new aqh(this.c, this.b, ☃, ☃);
   }
}
