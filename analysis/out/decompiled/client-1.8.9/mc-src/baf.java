import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import java.util.List;

public class baf {
   private static final bah b = new baf.a();
   private static final bah c = new baf.b(-1, true);
   private static final bah d = new baf.b(1, true);
   private static final bah e = new baf.b(1, false);
   public static final bah a = new bah() {
      @Override
      public void a(baf var1) {
      }

      @Override
      public eu A_() {
         return new fa("");
      }

      @Override
      public void a(float var1, int var2) {
      }

      @Override
      public boolean B_() {
         return false;
      }
   };
   private final bai f;
   private final List<baj> g = Lists.newArrayList();
   private bag h;
   private int i = -1;
   private int j;

   public baf(bai var1) {
      this.h = new bae();
      this.f = ☃;
   }

   public bah a(int var1) {
      int ☃ = ☃ + this.j * 6;
      if (this.j > 0 && ☃ == 0) {
         return c;
      } else if (☃ == 7) {
         return ☃ < this.h.a().size() ? d : e;
      } else if (☃ == 8) {
         return b;
      } else {
         return ☃ >= 0 && ☃ < this.h.a().size() ? (bah)Objects.firstNonNull(this.h.a().get(☃), a) : a;
      }
   }

   public List<bah> a() {
      List<bah> ☃ = Lists.newArrayList();

      for (int ☃x = 0; ☃x <= 8; ☃x++) {
         ☃.add(this.a(☃x));
      }

      return ☃;
   }

   public bah b() {
      return this.a(this.i);
   }

   public bag c() {
      return this.h;
   }

   public void b(int var1) {
      bah ☃ = this.a(☃);
      if (☃ != a) {
         if (this.i == ☃ && ☃.B_()) {
            ☃.a(this);
         } else {
            this.i = ☃;
         }
      }
   }

   public void d() {
      this.f.a(this);
   }

   public int e() {
      return this.i;
   }

   public void a(bag var1) {
      this.g.add(this.f());
      this.h = ☃;
      this.i = -1;
      this.j = 0;
   }

   public baj f() {
      return new baj(this.h, this.a(), this.i);
   }

   static class a implements bah {
      private a() {
      }

      @Override
      public void a(baf var1) {
         ☃.d();
      }

      @Override
      public eu A_() {
         return new fa("Close menu");
      }

      @Override
      public void a(float var1, int var2) {
         ave.A().P().a(awm.a);
         avp.a(0, 0, 128.0F, 0.0F, 16, 16, 256.0F, 256.0F);
      }

      @Override
      public boolean B_() {
         return true;
      }
   }

   static class b implements bah {
      private final int a;
      private final boolean b;

      public b(int var1, boolean var2) {
         this.a = ☃;
         this.b = ☃;
      }

      @Override
      public void a(baf var1) {
         ☃.j += this.a;
      }

      @Override
      public eu A_() {
         return this.a < 0 ? new fa("Previous Page") : new fa("Next Page");
      }

      @Override
      public void a(float var1, int var2) {
         ave.A().P().a(awm.a);
         if (this.a < 0) {
            avp.a(0, 0, 144.0F, 0.0F, 16, 16, 256.0F, 256.0F);
         } else {
            avp.a(0, 0, 160.0F, 0.0F, 16, 16, 256.0F, 256.0F);
         }
      }

      @Override
      public boolean B_() {
         return this.b;
      }
   }
}
