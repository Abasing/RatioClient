import java.util.List;

public class abd extends zw {
   public abd() {
      this.c(1);
   }

   public static boolean b(dn var0) {
      if (!abc.b(☃)) {
         return false;
      } else if (!☃.b("title", 8)) {
         return false;
      } else {
         String ☃ = ☃.j("title");
         return ☃ == null || ☃.length() > 32 ? false : ☃.b("author", 8);
      }
   }

   public static int h(zx var0) {
      return ☃.o().f("generation");
   }

   @Override
   public String a(zx var1) {
      if (☃.n()) {
         dn ☃ = ☃.o();
         String ☃x = ☃.j("title");
         if (!nx.b(☃x)) {
            return ☃x;
         }
      }

      return super.a(☃);
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      if (☃.n()) {
         dn ☃ = ☃.o();
         String ☃x = ☃.j("author");
         if (!nx.b(☃x)) {
            ☃.add(a.h + di.a("book.byAuthor", ☃x));
         }

         ☃.add(a.h + di.a("book.generation." + ☃.f("generation")));
      }
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      if (!☃.D) {
         this.a(☃, ☃);
      }

      ☃.a(☃);
      ☃.b(na.ad[zw.b(this)]);
      return ☃;
   }

   private void a(zx var1, wn var2) {
      if (☃ != null && ☃.o() != null) {
         dn ☃ = ☃.o();
         if (!☃.n("resolved")) {
            ☃.a("resolved", true);
            if (b(☃)) {
               du ☃x = ☃.c("pages", 8);

               for (int ☃xx = 0; ☃xx < ☃x.c(); ☃xx++) {
                  String ☃xxx = ☃x.f(☃xx);

                  eu ☃xxxx;
                  try {
                     ☃xxxx = eu.a.a(☃xxx);
                     ☃xxxx = ev.a(☃, ☃xxxx, ☃);
                  } catch (Exception var9) {
                     ☃xxxx = new fa(☃xxx);
                  }

                  ☃x.a(☃xx, new ea(eu.a.a(☃xxxx)));
               }

               ☃.a("pages", ☃x);
               if (☃ instanceof lf && ☃.bZ() == ☃) {
                  yg ☃xx = ☃.bk.a(☃.bi, ☃.bi.c);
                  ((lf)☃).a.a(new gf(0, ☃xx.e, ☃));
               }
            }
         }
      }
   }

   @Override
   public boolean f(zx var1) {
      return true;
   }
}
