import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import org.lwjgl.util.glu.Project;

public class ayy extends ayl {
   private static final jy C = new jy("textures/gui/container/enchanting_table.png");
   private static final jy D = new jy("textures/entity/enchanting_table_book.png");
   private static final bay E = new bay();
   private final wm F;
   private Random G = new Random();
   private xs H;
   public int u;
   public float v;
   public float w;
   public float x;
   public float y;
   public float z;
   public float A;
   zx B;
   private final op I;

   public ayy(wm var1, adm var2, op var3) {
      super(new xs(☃, ☃));
      this.F = ☃;
      this.H = (xs)this.h;
      this.I = ☃;
   }

   @Override
   protected void b(int var1, int var2) {
      this.q.a(this.I.f_().c(), 12, 5, 4210752);
      this.q.a(this.F.f_().c(), 8, this.g - 96 + 2, 4210752);
   }

   @Override
   public void e() {
      super.e();
      this.a();
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(☃, ☃, ☃);
      int ☃ = (this.l - this.f) / 2;
      int ☃x = (this.m - this.g) / 2;

      for (int ☃xx = 0; ☃xx < 3; ☃xx++) {
         int ☃xxx = ☃ - (☃ + 60);
         int ☃xxxx = ☃ - (☃x + 14 + 19 * ☃xx);
         if (☃xxx >= 0 && ☃xxxx >= 0 && ☃xxx < 108 && ☃xxxx < 19 && this.H.a(this.j.h, ☃xx)) {
            this.j.c.a(this.H.d, ☃xx);
         }
      }
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(C);
      int ☃ = (this.l - this.f) / 2;
      int ☃x = (this.m - this.g) / 2;
      this.b(☃, ☃x, 0, 0, this.f, this.g);
      bfl.E();
      bfl.n(5889);
      bfl.E();
      bfl.D();
      avr ☃xx = new avr(this.j);
      bfl.b((☃xx.a() - 320) / 2 * ☃xx.e(), (☃xx.b() - 240) / 2 * ☃xx.e(), 320 * ☃xx.e(), 240 * ☃xx.e());
      bfl.b(-0.34F, 0.23F, 0.0F);
      Project.gluPerspective(90.0F, 1.3333334F, 9.0F, 80.0F);
      float ☃xxx = 1.0F;
      bfl.n(5888);
      bfl.D();
      avc.b();
      bfl.b(0.0F, 3.3F, -16.0F);
      bfl.a(☃xxx, ☃xxx, ☃xxx);
      float ☃xxxx = 5.0F;
      bfl.a(☃xxxx, ☃xxxx, ☃xxxx);
      bfl.b(180.0F, 0.0F, 0.0F, 1.0F);
      this.j.P().a(D);
      bfl.b(20.0F, 1.0F, 0.0F, 0.0F);
      float ☃xxxxx = this.A + (this.z - this.A) * ☃;
      bfl.b((1.0F - ☃xxxxx) * 0.2F, (1.0F - ☃xxxxx) * 0.1F, (1.0F - ☃xxxxx) * 0.25F);
      bfl.b(-(1.0F - ☃xxxxx) * 90.0F - 90.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(180.0F, 1.0F, 0.0F, 0.0F);
      float ☃xxxxxx = this.w + (this.v - this.w) * ☃ + 0.25F;
      float ☃xxxxxxx = this.w + (this.v - this.w) * ☃ + 0.75F;
      ☃xxxxxx = (☃xxxxxx - ns.b((double)☃xxxxxx)) * 1.6F - 0.3F;
      ☃xxxxxxx = (☃xxxxxxx - ns.b((double)☃xxxxxxx)) * 1.6F - 0.3F;
      if (☃xxxxxx < 0.0F) {
         ☃xxxxxx = 0.0F;
      }

      if (☃xxxxxxx < 0.0F) {
         ☃xxxxxxx = 0.0F;
      }

      if (☃xxxxxx > 1.0F) {
         ☃xxxxxx = 1.0F;
      }

      if (☃xxxxxxx > 1.0F) {
         ☃xxxxxxx = 1.0F;
      }

      bfl.B();
      E.a(null, 0.0F, ☃xxxxxx, ☃xxxxxxx, ☃xxxxx, 0.0F, 0.0625F);
      bfl.C();
      avc.a();
      bfl.n(5889);
      bfl.b(0, 0, this.j.d, this.j.e);
      bfl.F();
      bfl.n(5888);
      bfl.F();
      avc.a();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      ayx.a().a(this.H.f);
      int ☃xxxxxxxx = this.H.e();

      for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < 3; ☃xxxxxxxxx++) {
         int ☃xxxxxxxxxx = ☃ + 60;
         int ☃xxxxxxxxxxx = ☃xxxxxxxxxx + 20;
         int ☃xxxxxxxxxxxx = 86;
         String ☃xxxxxxxxxxxxx = ayx.a().b();
         this.e = 0.0F;
         this.j.P().a(C);
         int ☃xxxxxxxxxxxxxx = this.H.g[☃xxxxxxxxx];
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         if (☃xxxxxxxxxxxxxx == 0) {
            this.b(☃xxxxxxxxxx, ☃x + 14 + 19 * ☃xxxxxxxxx, 0, 185, 108, 19);
         } else {
            String ☃xxxxxxxxxxxxxxx = "" + ☃xxxxxxxxxxxxxx;
            avn ☃xxxxxxxxxxxxxxxx = this.j.l;
            int ☃xxxxxxxxxxxxxxxxx = 6839882;
            if ((☃xxxxxxxx < ☃xxxxxxxxx + 1 || this.j.h.bB < ☃xxxxxxxxxxxxxx) && !this.j.h.bA.d) {
               this.b(☃xxxxxxxxxx, ☃x + 14 + 19 * ☃xxxxxxxxx, 0, 185, 108, 19);
               this.b(☃xxxxxxxxxx + 1, ☃x + 15 + 19 * ☃xxxxxxxxx, 16 * ☃xxxxxxxxx, 239, 16, 16);
               ☃xxxxxxxxxxxxxxxx.a(☃xxxxxxxxxxxxx, ☃xxxxxxxxxxx, ☃x + 16 + 19 * ☃xxxxxxxxx, ☃xxxxxxxxxxxx, (☃xxxxxxxxxxxxxxxxx & 16711422) >> 1);
               ☃xxxxxxxxxxxxxxxxx = 4226832;
            } else {
               int ☃xxxxxxxxxxxxxxxxxx = ☃ - (☃ + 60);
               int ☃xxxxxxxxxxxxxxxxxxx = ☃ - (☃x + 14 + 19 * ☃xxxxxxxxx);
               if (☃xxxxxxxxxxxxxxxxxx >= 0 && ☃xxxxxxxxxxxxxxxxxxx >= 0 && ☃xxxxxxxxxxxxxxxxxx < 108 && ☃xxxxxxxxxxxxxxxxxxx < 19) {
                  this.b(☃xxxxxxxxxx, ☃x + 14 + 19 * ☃xxxxxxxxx, 0, 204, 108, 19);
                  ☃xxxxxxxxxxxxxxxxx = 16777088;
               } else {
                  this.b(☃xxxxxxxxxx, ☃x + 14 + 19 * ☃xxxxxxxxx, 0, 166, 108, 19);
               }

               this.b(☃xxxxxxxxxx + 1, ☃x + 15 + 19 * ☃xxxxxxxxx, 16 * ☃xxxxxxxxx, 223, 16, 16);
               ☃xxxxxxxxxxxxxxxx.a(☃xxxxxxxxxxxxx, ☃xxxxxxxxxxx, ☃x + 16 + 19 * ☃xxxxxxxxx, ☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx);
               ☃xxxxxxxxxxxxxxxxx = 8453920;
            }

            ☃xxxxxxxxxxxxxxxx = this.j.k;
            ☃xxxxxxxxxxxxxxxx.a(
               ☃xxxxxxxxxxxxxxx, (float)(☃xxxxxxxxxxx + 86 - ☃xxxxxxxxxxxxxxxx.a(☃xxxxxxxxxxxxxxx)), (float)(☃x + 16 + 19 * ☃xxxxxxxxx + 7), ☃xxxxxxxxxxxxxxxxx
            );
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      super.a(☃, ☃, ☃);
      boolean ☃ = this.j.h.bA.d;
      int ☃x = this.H.e();

      for (int ☃xx = 0; ☃xx < 3; ☃xx++) {
         int ☃xxx = this.H.g[☃xx];
         int ☃xxxx = this.H.h[☃xx];
         int ☃xxxxx = ☃xx + 1;
         if (this.c(60, 14 + 19 * ☃xx, 108, 17, ☃, ☃) && ☃xxx > 0 && ☃xxxx >= 0) {
            List<String> ☃xxxxxx = Lists.newArrayList();
            if (☃xxxx >= 0 && aci.c(☃xxxx & 0xFF) != null) {
               String ☃xxxxxxx = aci.c(☃xxxx & 0xFF).d((☃xxxx & 0xFF00) >> 8);
               ☃xxxxxx.add(a.p.toString() + a.u.toString() + bnq.a("container.enchant.clue", ☃xxxxxxx));
            }

            if (!☃) {
               if (☃xxxx >= 0) {
                  ☃xxxxxx.add("");
               }

               if (this.j.h.bB < ☃xxx) {
                  ☃xxxxxx.add(a.m.toString() + "Level Requirement: " + this.H.g[☃xx]);
               } else {
                  String ☃xxxxxxx = "";
                  if (☃xxxxx == 1) {
                     ☃xxxxxxx = bnq.a("container.enchant.lapis.one");
                  } else {
                     ☃xxxxxxx = bnq.a("container.enchant.lapis.many", ☃xxxxx);
                  }

                  if (☃x >= ☃xxxxx) {
                     ☃xxxxxx.add(a.h.toString() + "" + ☃xxxxxxx);
                  } else {
                     ☃xxxxxx.add(a.m.toString() + "" + ☃xxxxxxx);
                  }

                  if (☃xxxxx == 1) {
                     ☃xxxxxxx = bnq.a("container.enchant.level.one");
                  } else {
                     ☃xxxxxxx = bnq.a("container.enchant.level.many", ☃xxxxx);
                  }

                  ☃xxxxxx.add(a.h.toString() + "" + ☃xxxxxxx);
               }
            }

            this.a(☃xxxxxx, ☃, ☃);
            break;
         }
      }
   }

   @Override
   public void a() {
      zx ☃ = this.h.a(0).d();
      if (!zx.b(☃, this.B)) {
         this.B = ☃;

         do {
            this.x = this.x + (this.G.nextInt(4) - this.G.nextInt(4));
         } while (this.v <= this.x + 1.0F && this.v >= this.x - 1.0F);
      }

      this.u++;
      this.w = this.v;
      this.A = this.z;
      boolean ☃x = false;

      for (int ☃xx = 0; ☃xx < 3; ☃xx++) {
         if (this.H.g[☃xx] != 0) {
            ☃x = true;
         }
      }

      if (☃x) {
         this.z += 0.2F;
      } else {
         this.z -= 0.2F;
      }

      this.z = ns.a(this.z, 0.0F, 1.0F);
      float ☃xxx = (this.x - this.v) * 0.4F;
      float ☃xxxx = 0.2F;
      ☃xxx = ns.a(☃xxx, -☃xxxx, ☃xxxx);
      this.y = this.y + (☃xxx - this.y) * 0.9F;
      this.v = this.v + this.y;
   }
}
