public class bgd implements bnj {
   private bgc a;
   private final avh b;
   private final bgf c = new bgf();
   private final bgb d = new bgb();
   private final bge e = new bge();

   public bgd(bgc var1, avh var2) {
      this.a = ☃;
      this.b = ☃;
   }

   public bgc a() {
      return this.a;
   }

   public void a(alz var1, cj var2, bmi var3, adq var4) {
      afh ☃ = ☃.c();
      int ☃x = ☃.b();
      if (☃x == 3) {
         ☃ = ☃.a(☃, ☃, ☃);
         boq ☃xx = this.a.b(☃);
         boq ☃xxx = new bow.a(☃xx, ☃).b();
         this.c.a(☃, ☃xxx, ☃, ☃, bfx.a().c());
      }
   }

   public boolean a(alz var1, cj var2, adq var3, bfd var4) {
      try {
         int ☃ = ☃.c().b();
         if (☃ == -1) {
            return false;
         } else {
            switch (☃) {
               case 1:
                  return this.e.a(☃, ☃, ☃, ☃);
               case 2:
                  return false;
               case 3:
                  boq ☃x = this.a(☃, ☃, ☃);
                  return this.c.a(☃, ☃x, ☃, ☃, ☃);
               default:
                  return false;
            }
         }
      } catch (Throwable var8) {
         b ☃x = b.a(var8, "Tesselating block in world");
         c ☃xx = ☃x.a("Block being tesselated");
         c.a(☃xx, ☃, ☃.c(), ☃.c().c(☃));
         throw new e(☃x);
      }
   }

   public bgf b() {
      return this.c;
   }

   private boq a(alz var1, cj var2) {
      boq ☃ = this.a.b(☃);
      if (☃ != null && this.b.v && ☃ instanceof box) {
         ☃ = ((box)☃).a(ns.a(☃));
      }

      return ☃;
   }

   public boq a(alz var1, adq var2, cj var3) {
      afh ☃ = ☃.c();
      if (☃.G() != adr.g) {
         try {
            ☃ = ☃.a(☃, ☃, ☃);
         } catch (Exception var6) {
         }
      }

      boq ☃x = this.a.b(☃);
      if (☃ != null && this.b.v && ☃x instanceof box) {
         ☃x = ((box)☃x).a(ns.a(☃));
      }

      return ☃x;
   }

   public void a(alz var1, float var2) {
      int ☃ = ☃.c().b();
      if (☃ != -1) {
         switch (☃) {
            case 1:
            default:
               break;
            case 2:
               this.d.a(☃.c(), ☃);
               break;
            case 3:
               boq ☃x = this.a(☃, null);
               this.c.a(☃x, ☃, ☃, true);
         }
      }
   }

   public boolean a(afh var1, int var2) {
      if (☃ == null) {
         return false;
      } else {
         int ☃ = ☃.b();
         return ☃ == 3 ? false : ☃ == 2;
      }
   }

   @Override
   public void a(bni var1) {
      this.e.a();
   }
}
