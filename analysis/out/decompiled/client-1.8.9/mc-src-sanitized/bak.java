import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Lists;
import com.google.common.collect.Ordering;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class bak implements bag, bah {
   private static final Ordering<bdc> a = Ordering.from(new Comparator<bdc>() {
      public int a(bdc var1, bdc var2) {
         return ComparisonChain.start().compare(snowman.a().getId(), snowman.a().getId()).result();
      }
   });
   private final List<bah> b = Lists.newArrayList();

   public bak() {
      this(a.sortedCopy(ave.A().u().d()));
   }

   public bak(Collection<bdc> var1) {
      for (bdc snowman : a.sortedCopy(snowman)) {
         if (snowman.b() != adp.a.e) {
            this.b.add(new bad(snowman.a()));
         }
      }
   }

   @Override
   public List<bah> a() {
      return this.b;
   }

   @Override
   public eu b() {
      return new fa("Select a player to teleport to");
   }

   @Override
   public void a(baf var1) {
      snowman.a(this);
   }

   @Override
   public eu A_() {
      return new fa("Teleport to player");
   }

   @Override
   public void a(float var1, int var2) {
      ave.A().P().a(awm.a);
      avp.a(0, 0, 0.0F, 0.0F, 16, 16, 256.0F, 256.0F);
   }

   @Override
   public boolean B_() {
      return !this.b.isEmpty();
   }
}
