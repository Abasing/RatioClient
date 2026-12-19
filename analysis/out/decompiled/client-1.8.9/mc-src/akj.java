import com.google.common.base.Objects;
import java.util.Random;

public class akj extends afh {
   public static final aml a = aml.a("facing", cq.c.a);
   public static final amk b = amk.a("powered");
   public static final amk N = amk.a("attached");
   public static final amk O = amk.a("suspended");

   public akj() {
      super(arm.q);
      this.j(this.M.b().a(a, cq.c).a(b, false).a(N, false).a(O, false));
      this.a(yz.d);
      this.a(true);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      return ☃.a(O, !adm.a(☃, ☃.b()));
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean b(adm var1, cj var2, cq var3) {
      return ☃.k().c() && ☃.p(☃.a(☃.d())).c().v();
   }

   @Override
   public boolean d(adm var1, cj var2) {
      for (cq ☃ : cq.c.a) {
         if (☃.p(☃.a(☃)).c().v()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      alz ☃ = this.Q().a(b, false).a(N, false).a(O, false);
      if (☃.k().c()) {
         ☃ = ☃.a(a, ☃);
      }

      return ☃;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      this.a(☃, ☃, ☃, false, false, -1, null);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (☃ != this) {
         if (this.e(☃, ☃, ☃)) {
            cq ☃ = ☃.b(a);
            if (!☃.p(☃.a(☃.d())).c().v()) {
               this.b(☃, ☃, ☃, 0);
               ☃.g(☃);
            }
         }
      }
   }

   public void a(adm var1, cj var2, alz var3, boolean var4, boolean var5, int var6, alz var7) {
      cq ☃ = ☃.b(a);
      boolean ☃x = ☃.b(N);
      boolean ☃xx = ☃.b(b);
      boolean ☃xxx = !adm.a(☃, ☃.b());
      boolean ☃xxxx = !☃;
      boolean ☃xxxxx = false;
      int ☃xxxxxx = 0;
      alz[] ☃xxxxxxx = new alz[42];

      for (int ☃xxxxxxxx = 1; ☃xxxxxxxx < 42; ☃xxxxxxxx++) {
         cj ☃xxxxxxxxx = ☃.a(☃, ☃xxxxxxxx);
         alz ☃xxxxxxxxxx = ☃.p(☃xxxxxxxxx);
         if (☃xxxxxxxxxx.c() == afi.bR) {
            if (☃xxxxxxxxxx.b(a) == ☃.d()) {
               ☃xxxxxx = ☃xxxxxxxx;
            }
            break;
         }

         if (☃xxxxxxxxxx.c() != afi.bS && ☃xxxxxxxx != ☃) {
            ☃xxxxxxx[☃xxxxxxxx] = null;
            ☃xxxx = false;
         } else {
            if (☃xxxxxxxx == ☃) {
               ☃xxxxxxxxxx = (alz)Objects.firstNonNull(☃, ☃xxxxxxxxxx);
            }

            boolean ☃xxxxxxxxxxx = !☃xxxxxxxxxx.b(aki.O);
            boolean ☃xxxxxxxxxxxx = ☃xxxxxxxxxx.b(aki.a);
            boolean ☃xxxxxxxxxxxxx = ☃xxxxxxxxxx.b(aki.b);
            ☃xxxx &= ☃xxxxxxxxxxxxx == ☃xxx;
            ☃xxxxx |= ☃xxxxxxxxxxx && ☃xxxxxxxxxxxx;
            ☃xxxxxxx[☃xxxxxxxx] = ☃xxxxxxxxxx;
            if (☃xxxxxxxx == ☃) {
               ☃.a(☃, this, this.a(☃));
               ☃xxxx &= ☃xxxxxxxxxxx;
            }
         }
      }

      ☃xxxx &= ☃xxxxxx > 1;
      ☃xxxxx &= ☃xxxx;
      alz ☃xxxxxxxx = this.Q().a(N, ☃xxxx).a(b, ☃xxxxx);
      if (☃xxxxxx > 0) {
         cj ☃xxxxxxxxxxx = ☃.a(☃, ☃xxxxxx);
         cq ☃xxxxxxxxxxxx = ☃.d();
         ☃.a(☃xxxxxxxxxxx, ☃xxxxxxxx.a(a, ☃xxxxxxxxxxxx), 3);
         this.a(☃, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx);
         this.a(☃, ☃xxxxxxxxxxx, ☃xxxx, ☃xxxxx, ☃x, ☃xx);
      }

      this.a(☃, ☃, ☃xxxx, ☃xxxxx, ☃x, ☃xx);
      if (!☃) {
         ☃.a(☃, ☃xxxxxxxx.a(a, ☃), 3);
         if (☃) {
            this.a(☃, ☃, ☃);
         }
      }

      if (☃x != ☃xxxx) {
         for (int ☃xxxxxxxxxxx = 1; ☃xxxxxxxxxxx < ☃xxxxxx; ☃xxxxxxxxxxx++) {
            cj ☃xxxxxxxxxxxx = ☃.a(☃, ☃xxxxxxxxxxx);
            alz ☃xxxxxxxxxxxxx = ☃xxxxxxx[☃xxxxxxxxxxx];
            if (☃xxxxxxxxxxxxx != null && ☃.p(☃xxxxxxxxxxxx).c() != afi.a) {
               ☃.a(☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx.a(N, ☃xxxx), 3);
            }
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, Random var4) {
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      this.a(☃, ☃, ☃, false, true, -1, null);
   }

   private void a(adm var1, cj var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      if (☃ && !☃) {
         ☃.a(☃.n() + 0.5, ☃.o() + 0.1, ☃.p() + 0.5, "random.click", 0.4F, 0.6F);
      } else if (!☃ && ☃) {
         ☃.a(☃.n() + 0.5, ☃.o() + 0.1, ☃.p() + 0.5, "random.click", 0.4F, 0.5F);
      } else if (☃ && !☃) {
         ☃.a(☃.n() + 0.5, ☃.o() + 0.1, ☃.p() + 0.5, "random.click", 0.4F, 0.7F);
      } else if (!☃ && ☃) {
         ☃.a(☃.n() + 0.5, ☃.o() + 0.1, ☃.p() + 0.5, "random.bowhit", 0.4F, 1.2F / (☃.s.nextFloat() * 0.2F + 0.9F));
      }
   }

   private void a(adm var1, cj var2, cq var3) {
      ☃.c(☃, this);
      ☃.c(☃.a(☃.d()), this);
   }

   private boolean e(adm var1, cj var2, alz var3) {
      if (!this.d(☃, ☃)) {
         this.b(☃, ☃, ☃, 0);
         ☃.g(☃);
         return false;
      } else {
         return true;
      }
   }

   @Override
   public void a(adq var1, cj var2) {
      float ☃ = 0.1875F;
      switch ((cq)☃.p(☃).b(a)) {
         case f:
            this.a(0.0F, 0.2F, 0.5F - ☃, ☃ * 2.0F, 0.8F, 0.5F + ☃);
            break;
         case e:
            this.a(1.0F - ☃ * 2.0F, 0.2F, 0.5F - ☃, 1.0F, 0.8F, 0.5F + ☃);
            break;
         case d:
            this.a(0.5F - ☃, 0.2F, 0.0F, 0.5F + ☃, 0.8F, ☃ * 2.0F);
            break;
         case c:
            this.a(0.5F - ☃, 0.2F, 1.0F - ☃ * 2.0F, 0.5F + ☃, 0.8F, 1.0F);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      boolean ☃ = ☃.b(N);
      boolean ☃x = ☃.b(b);
      if (☃ || ☃x) {
         this.a(☃, ☃, ☃, true, false, -1, null);
      }

      if (☃x) {
         ☃.c(☃, this);
         ☃.c(☃.a(☃.b(a).d()), this);
      }

      super.b(☃, ☃, ☃);
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      return ☃.b(b) ? 15 : 0;
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      if (!☃.b(b)) {
         return 0;
      } else {
         return ☃.b(a) == ☃ ? 15 : 0;
      }
   }

   @Override
   public boolean i() {
      return true;
   }

   @Override
   public adf m() {
      return adf.b;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, cq.b(☃ & 3)).a(b, (☃ & 8) > 0).a(N, (☃ & 4) > 0);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(a).b();
      if (☃.b(b)) {
         ☃ |= 8;
      }

      if (☃.b(N)) {
         ☃ |= 4;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b, N, O);
   }
}
