import com.google.common.base.Predicate;
import java.util.Random;

public class ajm extends afc {
   public static final aml a = aml.a("facing");
   public static final amk b = amk.a("nodrop");
   private static final Predicate<amc> N = new Predicate<amc>() {
      public boolean a(amc var1) {
         return snowman.a() != null && snowman.a().c() == afi.ce && snowman.b() instanceof alo && ((alo)snowman.b()).c() == 1;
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
      switch ((cq)snowman.p(snowman).b(a)) {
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
      this.a(snowman, snowman);
      return super.a(snowman, snowman, snowman);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(a, snowman.aP()).a(b, false);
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
      akw snowman = snowman.s(snowman);
      return snowman instanceof alo ? ((alo)snowman).c() : super.j(snowman, snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
   }

   @Override
   public void a(adm var1, cj var2, alz var3, wn var4) {
      if (snowman.bA.d) {
         snowman = snowman.a(b, true);
         snowman.a(snowman, snowman, 4);
      }

      super.a(snowman, snowman, snowman, snowman);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      if (!snowman.D) {
         if (!snowman.b(b)) {
            akw snowman = snowman.s(snowman);
            if (snowman instanceof alo) {
               alo snowmanx = (alo)snowman;
               zx snowmanxx = new zx(zy.bX, 1, this.j(snowman, snowman));
               if (snowmanx.c() == 3 && snowmanx.b() != null) {
                  snowmanxx.d(new dn());
                  dn snowmanxxx = new dn();
                  dy.a(snowmanxxx, snowmanx.b());
                  snowmanxx.o().a("SkullOwner", snowmanxxx);
               }

               a(snowman, snowman, snowmanxx);
            }
         }

         super.b(snowman, snowman, snowman);
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.bX;
   }

   public boolean b(adm var1, cj var2, zx var3) {
      return snowman.i() == 1 && snowman.o() >= 2 && snowman.aa() != oj.a && !snowman.D ? this.l().a(snowman, snowman) != null : false;
   }

   public void a(adm var1, cj var2, alo var3) {
      if (snowman.c() == 1 && snowman.o() >= 2 && snowman.aa() != oj.a && !snowman.D) {
         amd snowman = this.n();
         amd.b snowmanx = snowman.a(snowman, snowman);
         if (snowmanx != null) {
            for (int snowmanxx = 0; snowmanxx < 3; snowmanxx++) {
               amc snowmanxxx = snowmanx.a(snowmanxx, 0, 0);
               snowman.a(snowmanxxx.d(), snowmanxxx.a().a(b, true), 2);
            }

            for (int snowmanxx = 0; snowmanxx < snowman.c(); snowmanxx++) {
               for (int snowmanxxx = 0; snowmanxxx < snowman.b(); snowmanxxx++) {
                  amc snowmanxxxx = snowmanx.a(snowmanxx, snowmanxxx, 0);
                  snowman.a(snowmanxxxx.d(), afi.a.Q(), 2);
               }
            }

            cj snowmanxx = snowmanx.a(1, 0, 0).d();
            uk snowmanxxx = new uk(snowman);
            cj snowmanxxxx = snowmanx.a(1, 2, 0).d();
            snowmanxxx.b(snowmanxxxx.n() + 0.5, snowmanxxxx.o() + 0.55, snowmanxxxx.p() + 0.5, snowmanx.b().k() == cq.a.a ? 0.0F : 90.0F, 0.0F);
            snowmanxxx.aI = snowmanx.b().k() == cq.a.a ? 0.0F : 90.0F;
            snowmanxxx.n();

            for (wn snowmanxxxxx : snowman.a(wn.class, snowmanxxx.aR().b(50.0, 50.0, 50.0))) {
               snowmanxxxxx.b(mr.I);
            }

            snowman.d(snowmanxxx);

            for (int snowmanxxxxx = 0; snowmanxxxxx < 120; snowmanxxxxx++) {
               snowman.a(cy.F, snowmanxx.n() + snowman.s.nextDouble(), snowmanxx.o() - 2 + snowman.s.nextDouble() * 3.9, snowmanxx.p() + snowman.s.nextDouble(), 0.0, 0.0, 0.0);
            }

            for (int snowmanxxxxx = 0; snowmanxxxxx < snowman.c(); snowmanxxxxx++) {
               for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowman.b(); snowmanxxxxxx++) {
                  amc snowmanxxxxxxx = snowmanx.a(snowmanxxxxx, snowmanxxxxxx, 0);
                  snowman.b(snowmanxxxxxxx.d(), afi.a);
               }
            }
         }
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, cq.a(snowman & 7)).a(b, (snowman & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(a).a();
      if (snowman.b(b)) {
         snowman |= 8;
      }

      return snowman;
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
