public class bgd implements bnj {
   private bgc a;
   private final avh b;
   private final bgf c = new bgf();
   private final bgb d = new bgb();
   private final bge e = new bge();

   public bgd(bgc var1, avh var2) {
      this.a = snowman;
      this.b = snowman;
   }

   public bgc a() {
      return this.a;
   }

   public void a(alz var1, cj var2, bmi var3, adq var4) {
      afh snowman = snowman.c();
      int snowmanx = snowman.b();
      if (snowmanx == 3) {
         snowman = snowman.a(snowman, snowman, snowman);
         boq snowmanxx = this.a.b(snowman);
         boq snowmanxxx = new bow.a(snowmanxx, snowman).b();
         this.c.a(snowman, snowmanxxx, snowman, snowman, bfx.a().c());
      }
   }

   public boolean a(alz var1, cj var2, adq var3, bfd var4) {
      try {
         int snowman = snowman.c().b();
         if (snowman == -1) {
            return false;
         } else {
            switch (snowman) {
               case 1:
                  return this.e.a(snowman, snowman, snowman, snowman);
               case 2:
                  return false;
               case 3:
                  boq snowmanx = this.a(snowman, snowman, snowman);
                  return this.c.a(snowman, snowmanx, snowman, snowman, snowman);
               default:
                  return false;
            }
         }
      } catch (Throwable var8) {
         b snowmanx = b.a(var8, "Tesselating block in world");
         c snowmanxx = snowmanx.a("Block being tesselated");
         c.a(snowmanxx, snowman, snowman.c(), snowman.c().c(snowman));
         throw new e(snowmanx);
      }
   }

   public bgf b() {
      return this.c;
   }

   private boq a(alz var1, cj var2) {
      boq snowman = this.a.b(snowman);
      if (snowman != null && this.b.v && snowman instanceof box) {
         snowman = ((box)snowman).a(ns.a(snowman));
      }

      return snowman;
   }

   public boq a(alz var1, adq var2, cj var3) {
      afh snowman = snowman.c();
      if (snowman.G() != adr.g) {
         try {
            snowman = snowman.a(snowman, snowman, snowman);
         } catch (Exception var6) {
         }
      }

      boq snowmanx = this.a.b(snowman);
      if (snowman != null && this.b.v && snowmanx instanceof box) {
         snowmanx = ((box)snowmanx).a(ns.a(snowman));
      }

      return snowmanx;
   }

   public void a(alz var1, float var2) {
      int snowman = snowman.c().b();
      if (snowman != -1) {
         switch (snowman) {
            case 1:
            default:
               break;
            case 2:
               this.d.a(snowman.c(), snowman);
               break;
            case 3:
               boq snowmanx = this.a(snowman, null);
               this.c.a(snowmanx, snowman, snowman, true);
         }
      }
   }

   public boolean a(afh var1, int var2) {
      if (snowman == null) {
         return false;
      } else {
         int snowman = snowman.b();
         return snowman == 3 ? false : snowman == 2;
      }
   }

   @Override
   public void a(bni var1) {
      this.e.a();
   }
}
