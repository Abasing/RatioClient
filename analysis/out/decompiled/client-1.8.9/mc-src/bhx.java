import java.util.BitSet;
import java.util.Set;

public class bhx {
   private static final int a = cq.values().length;
   private final BitSet b = new BitSet(a * a);

   public void a(Set<cq> var1) {
      for (cq ☃ : ☃) {
         for (cq ☃x : ☃) {
            this.a(☃, ☃x, true);
         }
      }
   }

   public void a(cq var1, cq var2, boolean var3) {
      this.b.set(☃.ordinal() + ☃.ordinal() * a, ☃);
      this.b.set(☃.ordinal() + ☃.ordinal() * a, ☃);
   }

   public void a(boolean var1) {
      this.b.set(0, this.b.size(), ☃);
   }

   public boolean a(cq var1, cq var2) {
      return this.b.get(☃.ordinal() + ☃.ordinal() * a);
   }

   @Override
   public String toString() {
      StringBuilder ☃ = new StringBuilder();
      ☃.append(' ');

      for (cq ☃x : cq.values()) {
         ☃.append(' ').append(☃x.toString().toUpperCase().charAt(0));
      }

      ☃.append('\n');

      for (cq ☃x : cq.values()) {
         ☃.append(☃x.toString().toUpperCase().charAt(0));

         for (cq ☃xx : cq.values()) {
            if (☃x == ☃xx) {
               ☃.append("  ");
            } else {
               boolean ☃xxx = this.a(☃x, ☃xx);
               ☃.append(' ').append((char)(☃xxx ? 'Y' : 'n'));
            }
         }

         ☃.append('\n');
      }

      return ☃.toString();
   }
}
