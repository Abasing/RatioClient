import java.util.BitSet;
import java.util.Set;

public class bhx {
   private static final int a = cq.values().length;
   private final BitSet b = new BitSet(a * a);

   public void a(Set<cq> var1) {
      for (cq snowman : snowman) {
         for (cq snowmanx : snowman) {
            this.a(snowman, snowmanx, true);
         }
      }
   }

   public void a(cq var1, cq var2, boolean var3) {
      this.b.set(snowman.ordinal() + snowman.ordinal() * a, snowman);
      this.b.set(snowman.ordinal() + snowman.ordinal() * a, snowman);
   }

   public void a(boolean var1) {
      this.b.set(0, this.b.size(), snowman);
   }

   public boolean a(cq var1, cq var2) {
      return this.b.get(snowman.ordinal() + snowman.ordinal() * a);
   }

   @Override
   public String toString() {
      StringBuilder snowman = new StringBuilder();
      snowman.append(' ');

      for (cq snowmanx : cq.values()) {
         snowman.append(' ').append(snowmanx.toString().toUpperCase().charAt(0));
      }

      snowman.append('\n');

      for (cq snowmanx : cq.values()) {
         snowman.append(snowmanx.toString().toUpperCase().charAt(0));

         for (cq snowmanxx : cq.values()) {
            if (snowmanx == snowmanxx) {
               snowman.append("  ");
            } else {
               boolean snowmanxxx = this.a(snowmanx, snowmanxx);
               snowman.append(' ').append((char)(snowmanxxx ? 'Y' : 'n'));
            }
         }

         snowman.append('\n');
      }

      return snowman.toString();
   }
}
