import java.util.List;

public class abd extends zw {
   public abd() {
      this.c(1);
   }

   public static boolean b(dn var0) {
      if (!abc.b(snowman)) {
         return false;
      } else if (!snowman.b("title", 8)) {
         return false;
      } else {
         String snowman = snowman.j("title");
         return snowman == null || snowman.length() > 32 ? false : snowman.b("author", 8);
      }
   }

   public static int h(zx var0) {
      return snowman.o().f("generation");
   }

   @Override
   public String a(zx var1) {
      if (snowman.n()) {
         dn snowman = snowman.o();
         String snowmanx = snowman.j("title");
         if (!nx.b(snowmanx)) {
            return snowmanx;
         }
      }

      return super.a(snowman);
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      if (snowman.n()) {
         dn snowman = snowman.o();
         String snowmanx = snowman.j("author");
         if (!nx.b(snowmanx)) {
            snowman.add(a.h + di.a("book.byAuthor", snowmanx));
         }

         snowman.add(a.h + di.a("book.generation." + snowman.f("generation")));
      }
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      if (!snowman.D) {
         this.a(snowman, snowman);
      }

      snowman.a(snowman);
      snowman.b(na.ad[zw.b(this)]);
      return snowman;
   }

   private void a(zx var1, wn var2) {
      if (snowman != null && snowman.o() != null) {
         dn snowman = snowman.o();
         if (!snowman.n("resolved")) {
            snowman.a("resolved", true);
            if (b(snowman)) {
               du snowmanx = snowman.c("pages", 8);

               for (int snowmanxx = 0; snowmanxx < snowmanx.c(); snowmanxx++) {
                  String snowmanxxx = snowmanx.f(snowmanxx);

                  eu snowmanxxxx;
                  try {
                     snowmanxxxx = eu.a.a(snowmanxxx);
                     snowmanxxxx = ev.a(snowman, snowmanxxxx, snowman);
                  } catch (Exception var9) {
                     snowmanxxxx = new fa(snowmanxxx);
                  }

                  snowmanx.a(snowmanxx, new ea(eu.a.a(snowmanxxxx)));
               }

               snowman.a("pages", snowmanx);
               if (snowman instanceof lf && snowman.bZ() == snowman) {
                  yg snowmanxx = snowman.bk.a(snowman.bi, snowman.bi.c);
                  ((lf)snowman).a.a(new gf(0, snowmanxx.e, snowman));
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
