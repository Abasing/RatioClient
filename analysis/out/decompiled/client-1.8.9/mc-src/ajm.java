import com.google.common.base.Predicate;
import java.util.Random;

public class ajm extends afc {
   public static final aml a = aml.a("facing");
   public static final amk b = amk.a("nodrop");
   private static final Predicate<amc> N = new Predicate<amc>() {
      public boolean a(amc var1) {
         return ☃.a() != null && ☃.a().c() == afi.ce && ☃.b() instanceof alo && ((alo)☃.b()).c() == 1;
      }
   };
   private amd O;
   private amd P;

   protected ajm() {
      super(arm.q);
      this.j(this.M.b().a(a, cq.c).a(b, false));
      this.a(0.25F, 0.0F, 0.25F, 0.75F, 0.5F, 0.75F);
   }

   @Override
   public String f() {
      return di.a("tile.skull.skeleton.name");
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
   public void a(adq var1, cj var2) {
      switch ((cq)☃.p(☃).b(a)) {
         case b:
         default:
            this.a(0.25F, 0.0F, 0.25F, 0.75F, 0.5F, 0.75F);
            break;
         case c:
            this.a(0.25F, 0.25F, 0.5F, 0.75F, 0.75F, 1.0F);
            break;
         case d:
            this.a(0.25F, 0.25F, 0.0F, 0.75F, 0.75F, 0.5F);
            break;
         case e:
            this.a(0.5F, 0.25F, 0.25F, 1.0F, 0.75F, 0.75F);
            break;
         case f:
            this.a(0.0F, 0.25F, 0.25F, 0.5F, 0.75F, 0.75F);
      }
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      this.a(☃, ☃);
      return super.a(☃, ☃, ☃);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(a, ☃.aP()).a(b, false);
   }

   @Override
   public akw a(adm var1, int var2) {
      return new alo();
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zy.bX;
   }

   @Override
   public int j(adm var1, cj var2) {
      akw ☃ = ☃.s(☃);
      return ☃ instanceof alo ? ((alo)☃).c() : super.j(☃, ☃);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
   }

   @Override
   public void a(adm var1, cj var2, alz var3, wn var4) {
      if (☃.bA.d) {
         ☃ = ☃.a(b, true);
         ☃.a(☃, ☃, 4);
      }

      super.a(☃, ☃, ☃, ☃);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      if (!☃.D) {
         if (!☃.b(b)) {
            akw ☃ = ☃.s(☃);
            if (☃ instanceof alo) {
               alo ☃x = (alo)☃;
               zx ☃xx = new zx(zy.bX, 1, this.j(☃, ☃));
               if (☃x.c() == 3 && ☃x.b() != null) {
                  ☃xx.d(new dn());
                  dn ☃xxx = new dn();
                  dy.a(☃xxx, ☃x.b());
                  ☃xx.o().a("SkullOwner", ☃xxx);
               }

               a(☃, ☃, ☃xx);
            }
         }

         super.b(☃, ☃, ☃);
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.bX;
   }

   public boolean b(adm var1, cj var2, zx var3) {
      return ☃.i() == 1 && ☃.o() >= 2 && ☃.aa() != oj.a && !☃.D ? this.l().a(☃, ☃) != null : false;
   }

   public void a(adm var1, cj var2, alo var3) {
      if (☃.c() == 1 && ☃.o() >= 2 && ☃.aa() != oj.a && !☃.D) {
         amd ☃ = this.n();
         amd.b ☃x = ☃.a(☃, ☃);
         if (☃x != null) {
            for (int ☃xx = 0; ☃xx < 3; ☃xx++) {
               amc ☃xxx = ☃x.a(☃xx, 0, 0);
               ☃.a(☃xxx.d(), ☃xxx.a().a(b, true), 2);
            }

            for (int ☃xx = 0; ☃xx < ☃.c(); ☃xx++) {
               for (int ☃xxx = 0; ☃xxx < ☃.b(); ☃xxx++) {
                  amc ☃xxxx = ☃x.a(☃xx, ☃xxx, 0);
                  ☃.a(☃xxxx.d(), afi.a.Q(), 2);
               }
            }

            cj ☃xx = ☃x.a(1, 0, 0).d();
            uk ☃xxx = new uk(☃);
            cj ☃xxxx = ☃x.a(1, 2, 0).d();
            ☃xxx.b(☃xxxx.n() + 0.5, ☃xxxx.o() + 0.55, ☃xxxx.p() + 0.5, ☃x.b().k() == cq.a.a ? 0.0F : 90.0F, 0.0F);
            ☃xxx.aI = ☃x.b().k() == cq.a.a ? 0.0F : 90.0F;
            ☃xxx.n();

            for (wn ☃xxxxx : ☃.a(wn.class, ☃xxx.aR().b(50.0, 50.0, 50.0))) {
               ☃xxxxx.b(mr.I);
            }

            ☃.d(☃xxx);

            for (int ☃xxxxx = 0; ☃xxxxx < 120; ☃xxxxx++) {
               ☃.a(cy.F, ☃xx.n() + ☃.s.nextDouble(), ☃xx.o() - 2 + ☃.s.nextDouble() * 3.9, ☃xx.p() + ☃.s.nextDouble(), 0.0, 0.0, 0.0);
            }

            for (int ☃xxxxx = 0; ☃xxxxx < ☃.c(); ☃xxxxx++) {
               for (int ☃xxxxxx = 0; ☃xxxxxx < ☃.b(); ☃xxxxxx++) {
                  amc ☃xxxxxxx = ☃x.a(☃xxxxx, ☃xxxxxx, 0);
                  ☃.b(☃xxxxxxx.d(), afi.a);
               }
            }
         }
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, cq.a(☃ & 7)).a(b, (☃ & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(a).a();
      if (☃.b(b)) {
         ☃ |= 8;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }

   protected amd l() {
      if (this.O == null) {
         this.O = ame.a().a("   ", "###", "~#~").a('#', amc.a(amh.a(afi.aW))).a('~', amc.a(amh.a(afi.a))).b();
      }

      return this.O;
   }

   protected amd n() {
      if (this.P == null) {
         this.P = ame.a().a("^^^", "###", "~#~").a('#', amc.a(amh.a(afi.aW))).a('^', N).a('~', amc.a(amh.a(afi.a))).b();
      }

      return this.P;
   }
}
