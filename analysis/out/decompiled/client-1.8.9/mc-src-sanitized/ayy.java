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
      super(new xs(snowman, snowman));
      this.F = snowman;
      this.H = (xs)this.h;
      this.I = snowman;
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
      super.a(snowman, snowman, snowman);
      int snowman = (this.l - this.f) / 2;
      int snowmanx = (this.m - this.g) / 2;

      for (int snowmanxx = 0; snowmanxx < 3; snowmanxx++) {
         int snowmanxxx = snowman - (snowman + 60);
         int snowmanxxxx = snowman - (snowmanx + 14 + 19 * snowmanxx);
         if (snowmanxxx >= 0 && snowmanxxxx >= 0 && snowmanxxx < 108 && snowmanxxxx < 19 && this.H.a(this.j.h, snowmanxx)) {
            this.j.c.a(this.H.d, snowmanxx);
         }
      }
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(C);
      int snowman = (this.l - this.f) / 2;
      int snowmanx = (this.m - this.g) / 2;
      this.b(snowman, snowmanx, 0, 0, this.f, this.g);
      bfl.E();
      bfl.n(5889);
      bfl.E();
      bfl.D();
      avr snowmanxx = new avr(this.j);
      bfl.b((snowmanxx.a() - 320) / 2 * snowmanxx.e(), (snowmanxx.b() - 240) / 2 * snowmanxx.e(), 320 * snowmanxx.e(), 240 * snowmanxx.e());
      bfl.b(-0.34F, 0.23F, 0.0F);
      Project.gluPerspective(90.0F, 1.3333334F, 9.0F, 80.0F);
      float snowmanxxx = 1.0F;
      bfl.n(5888);
      bfl.D();
      avc.b();
      bfl.b(0.0F, 3.3F, -16.0F);
      bfl.a(snowmanxxx, snowmanxxx, snowmanxxx);
      float snowmanxxxx = 5.0F;
      bfl.a(snowmanxxxx, snowmanxxxx, snowmanxxxx);
      bfl.b(180.0F, 0.0F, 0.0F, 1.0F);
      this.j.P().a(D);
      bfl.b(20.0F, 1.0F, 0.0F, 0.0F);
      float snowmanxxxxx = this.A + (this.z - this.A) * snowman;
      bfl.b((1.0F - snowmanxxxxx) * 0.2F, (1.0F - snowmanxxxxx) * 0.1F, (1.0F - snowmanxxxxx) * 0.25F);
      bfl.b(-(1.0F - snowmanxxxxx) * 90.0F - 90.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(180.0F, 1.0F, 0.0F, 0.0F);
      float snowmanxxxxxx = this.w + (this.v - this.w) * snowman + 0.25F;
      float snowmanxxxxxxx = this.w + (this.v - this.w) * snowman + 0.75F;
      snowmanxxxxxx = (snowmanxxxxxx - ns.b((double)snowmanxxxxxx)) * 1.6F - 0.3F;
      snowmanxxxxxxx = (snowmanxxxxxxx - ns.b((double)snowmanxxxxxxx)) * 1.6F - 0.3F;
      if (snowmanxxxxxx < 0.0F) {
         snowmanxxxxxx = 0.0F;
      }

      if (snowmanxxxxxxx < 0.0F) {
         snowmanxxxxxxx = 0.0F;
      }

      if (snowmanxxxxxx > 1.0F) {
         snowmanxxxxxx = 1.0F;
      }

      if (snowmanxxxxxxx > 1.0F) {
         snowmanxxxxxxx = 1.0F;
      }

      bfl.B();
      E.a(null, 0.0F, snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxx, 0.0F, 0.0625F);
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
      int snowmanxxxxxxxx = this.H.e();

      for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < 3; snowmanxxxxxxxxx++) {
         int snowmanxxxxxxxxxx = snowman + 60;
         int snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx + 20;
         int snowmanxxxxxxxxxxxx = 86;
         String snowmanxxxxxxxxxxxxx = ayx.a().b();
         this.e = 0.0F;
         this.j.P().a(C);
         int snowmanxxxxxxxxxxxxxx = this.H.g[snowmanxxxxxxxxx];
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         if (snowmanxxxxxxxxxxxxxx == 0) {
            this.b(snowmanxxxxxxxxxx, snowmanx + 14 + 19 * snowmanxxxxxxxxx, 0, 185, 108, 19);
         } else {
            String snowmanxxxxxxxxxxxxxxx = "" + snowmanxxxxxxxxxxxxxx;
            avn snowmanxxxxxxxxxxxxxxxx = this.j.l;
            int snowmanxxxxxxxxxxxxxxxxx = 6839882;
            if ((snowmanxxxxxxxx < snowmanxxxxxxxxx + 1 || this.j.h.bB < snowmanxxxxxxxxxxxxxx) && !this.j.h.bA.d) {
               this.b(snowmanxxxxxxxxxx, snowmanx + 14 + 19 * snowmanxxxxxxxxx, 0, 185, 108, 19);
               this.b(snowmanxxxxxxxxxx + 1, snowmanx + 15 + 19 * snowmanxxxxxxxxx, 16 * snowmanxxxxxxxxx, 239, 16, 16);
               snowmanxxxxxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanx + 16 + 19 * snowmanxxxxxxxxx, snowmanxxxxxxxxxxxx, (snowmanxxxxxxxxxxxxxxxxx & 16711422) >> 1);
               snowmanxxxxxxxxxxxxxxxxx = 4226832;
            } else {
               int snowmanxxxxxxxxxxxxxxxxxx = snowman - (snowman + 60);
               int snowmanxxxxxxxxxxxxxxxxxxx = snowman - (snowmanx + 14 + 19 * snowmanxxxxxxxxx);
               if (snowmanxxxxxxxxxxxxxxxxxx >= 0 && snowmanxxxxxxxxxxxxxxxxxxx >= 0 && snowmanxxxxxxxxxxxxxxxxxx < 108 && snowmanxxxxxxxxxxxxxxxxxxx < 19) {
                  this.b(snowmanxxxxxxxxxx, snowmanx + 14 + 19 * snowmanxxxxxxxxx, 0, 204, 108, 19);
                  snowmanxxxxxxxxxxxxxxxxx = 16777088;
               } else {
                  this.b(snowmanxxxxxxxxxx, snowmanx + 14 + 19 * snowmanxxxxxxxxx, 0, 166, 108, 19);
               }

               this.b(snowmanxxxxxxxxxx + 1, snowmanx + 15 + 19 * snowmanxxxxxxxxx, 16 * snowmanxxxxxxxxx, 223, 16, 16);
               snowmanxxxxxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanx + 16 + 19 * snowmanxxxxxxxxx, snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx);
               snowmanxxxxxxxxxxxxxxxxx = 8453920;
            }

            snowmanxxxxxxxxxxxxxxxx = this.j.k;
            snowmanxxxxxxxxxxxxxxxx.a(
               snowmanxxxxxxxxxxxxxxx, (float)(snowmanxxxxxxxxxxx + 86 - snowmanxxxxxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxx)), (float)(snowmanx + 16 + 19 * snowmanxxxxxxxxx + 7), snowmanxxxxxxxxxxxxxxxxx
            );
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      super.a(snowman, snowman, snowman);
      boolean snowman = this.j.h.bA.d;
      int snowmanx = this.H.e();

      for (int snowmanxx = 0; snowmanxx < 3; snowmanxx++) {
         int snowmanxxx = this.H.g[snowmanxx];
         int snowmanxxxx = this.H.h[snowmanxx];
         int snowmanxxxxx = snowmanxx + 1;
         if (this.c(60, 14 + 19 * snowmanxx, 108, 17, snowman, snowman) && snowmanxxx > 0 && snowmanxxxx >= 0) {
            List<String> snowmanxxxxxx = Lists.newArrayList();
            if (snowmanxxxx >= 0 && aci.c(snowmanxxxx & 0xFF) != null) {
               String snowmanxxxxxxx = aci.c(snowmanxxxx & 0xFF).d((snowmanxxxx & 0xFF00) >> 8);
               snowmanxxxxxx.add(a.p.toString() + a.u.toString() + bnq.a("container.enchant.clue", snowmanxxxxxxx));
            }

            if (!snowman) {
               if (snowmanxxxx >= 0) {
                  snowmanxxxxxx.add("");
               }

               if (this.j.h.bB < snowmanxxx) {
                  snowmanxxxxxx.add(a.m.toString() + "Level Requirement: " + this.H.g[snowmanxx]);
               } else {
                  String snowmanxxxxxxx = "";
                  if (snowmanxxxxx == 1) {
                     snowmanxxxxxxx = bnq.a("container.enchant.lapis.one");
                  } else {
                     snowmanxxxxxxx = bnq.a("container.enchant.lapis.many", snowmanxxxxx);
                  }

                  if (snowmanx >= snowmanxxxxx) {
                     snowmanxxxxxx.add(a.h.toString() + "" + snowmanxxxxxxx);
                  } else {
                     snowmanxxxxxx.add(a.m.toString() + "" + snowmanxxxxxxx);
                  }

                  if (snowmanxxxxx == 1) {
                     snowmanxxxxxxx = bnq.a("container.enchant.level.one");
                  } else {
                     snowmanxxxxxxx = bnq.a("container.enchant.level.many", snowmanxxxxx);
                  }

                  snowmanxxxxxx.add(a.h.toString() + "" + snowmanxxxxxxx);
               }
            }

            this.a(snowmanxxxxxx, snowman, snowman);
            break;
         }
      }
   }

   @Override
   public void a() {
      zx snowman = this.h.a(0).d();
      if (!zx.b(snowman, this.B)) {
         this.B = snowman;

         do {
            this.x = this.x + (this.G.nextInt(4) - this.G.nextInt(4));
         } while (this.v <= this.x + 1.0F && this.v >= this.x - 1.0F);
      }

      this.u++;
      this.w = this.v;
      this.A = this.z;
      boolean snowmanx = false;

      for (int snowmanxx = 0; snowmanxx < 3; snowmanxx++) {
         if (this.H.g[snowmanxx] != 0) {
            snowmanx = true;
         }
      }

      if (snowmanx) {
         this.z += 0.2F;
      } else {
         this.z -= 0.2F;
      }

      this.z = ns.a(this.z, 0.0F, 1.0F);
      float snowmanxxx = (this.x - this.v) * 0.4F;
      float snowmanxxxx = 0.2F;
      snowmanxxx = ns.a(snowmanxxx, -snowmanxxxx, snowmanxxxx);
      this.y = this.y + (snowmanxxx - this.y) * 0.9F;
      this.v = this.v + this.y;
   }
}
