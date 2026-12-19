import com.google.common.collect.Lists;
import java.util.List;

public class bhq {
   public static final bhq a = new bhq() {
      @Override
      protected void a(adf var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void c(adf var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean a(cq var1, cq var2) {
         return false;
      }
   };
   private final boolean[] b = new boolean[adf.values().length];
   private final boolean[] c = new boolean[adf.values().length];
   private boolean d = true;
   private final List<akw> e = Lists.newArrayList();
   private bhx f = new bhx();
   private bfd.a g;

   public boolean a() {
      return this.d;
   }

   protected void a(adf var1) {
      this.d = false;
      this.b[snowman.ordinal()] = true;
   }

   public boolean b(adf var1) {
      return !this.b[snowman.ordinal()];
   }

   public void c(adf var1) {
      this.c[snowman.ordinal()] = true;
   }

   public boolean d(adf var1) {
      return this.c[snowman.ordinal()];
   }

   public List<akw> b() {
      return this.e;
   }

   public void a(akw var1) {
      this.e.add(snowman);
   }

   public boolean a(cq var1, cq var2) {
      return this.f.a(snowman, snowman);
   }

   public void a(bhx var1) {
      this.f = snowman;
   }

   public bfd.a c() {
      return this.g;
   }

   public void a(bfd.a var1) {
      this.g = snowman;
   }
}
