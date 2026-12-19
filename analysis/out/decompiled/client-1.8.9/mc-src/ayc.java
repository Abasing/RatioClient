import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Random;
import org.apache.commons.io.Charsets;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ayc extends axu {
   private static final Logger a = LogManager.getLogger();
   private static final jy f = new jy("textures/gui/title/minecraft.png");
   private static final jy g = new jy("textures/misc/vignette.png");
   private int h;
   private List<String> i;
   private int r;
   private float s = 0.5F;

   @Override
   public void e() {
      bpv ☃ = this.j.r();
      bpz ☃x = this.j.W();
      if (this.h == 0) {
         ☃.a();
         ☃.a(bpv.a.d);
         ☃x.e();
      }

      ☃x.c();
      this.h++;
      float ☃xx = (this.r + this.m + this.m + 24) / this.s;
      if (this.h > ☃xx) {
         this.a();
      }
   }

   @Override
   protected void a(char var1, int var2) {
      if (☃ == 1) {
         this.a();
      }
   }

   private void a() {
      this.j.h.a.a(new ig(ig.a.a));
      this.j.a(null);
   }

   @Override
   public boolean d() {
      return true;
   }

   @Override
   public void b() {
      if (this.i == null) {
         this.i = Lists.newArrayList();

         try {
            String ☃ = "";
            String ☃x = "" + a.p + a.q + a.k + a.l;
            int ☃xx = 274;
            InputStream ☃xxx = this.j.Q().a(new jy("texts/end.txt")).b();
            BufferedReader ☃xxxx = new BufferedReader(new InputStreamReader(☃xxx, Charsets.UTF_8));
            Random ☃xxxxx = new Random(8124371L);

            while ((☃ = ☃xxxx.readLine()) != null) {
               ☃ = ☃.replaceAll("PLAYERNAME", this.j.L().c());

               while (☃.contains(☃x)) {
                  int ☃xxxxxx = ☃.indexOf(☃x);
                  String ☃xxxxxxx = ☃.substring(0, ☃xxxxxx);
                  String ☃xxxxxxxx = ☃.substring(☃xxxxxx + ☃x.length());
                  ☃ = ☃xxxxxxx + a.p + a.q + "XXXXXXXX".substring(0, ☃xxxxx.nextInt(4) + 3) + ☃xxxxxxxx;
               }

               this.i.addAll(this.j.k.c(☃, ☃xx));
               this.i.add("");
            }

            ☃xxx.close();

            for (int ☃xxxxxx = 0; ☃xxxxxx < 8; ☃xxxxxx++) {
               this.i.add("");
            }

            ☃xxx = this.j.Q().a(new jy("texts/credits.txt")).b();
            ☃xxxx = new BufferedReader(new InputStreamReader(☃xxx, Charsets.UTF_8));

            while ((☃ = ☃xxxx.readLine()) != null) {
               ☃ = ☃.replaceAll("PLAYERNAME", this.j.L().c());
               ☃ = ☃.replaceAll("\t", "    ");
               this.i.addAll(this.j.k.c(☃, ☃xx));
               this.i.add("");
            }

            ☃xxx.close();
            this.r = this.i.size() * 12;
         } catch (Exception var10) {
            a.error("Couldn't load credits", var10);
         }
      }
   }

   private void b(int var1, int var2, float var3) {
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      this.j.P().a(avp.b);
      ☃x.a(7, bms.i);
      int ☃xx = this.l;
      float ☃xxx = 0.0F - (this.h + ☃) * 0.5F * this.s;
      float ☃xxxx = this.m - (this.h + ☃) * 0.5F * this.s;
      float ☃xxxxx = 0.015625F;
      float ☃xxxxxx = (this.h + ☃ - 0.0F) * 0.02F;
      float ☃xxxxxxx = (this.r + this.m + this.m + 24) / this.s;
      float ☃xxxxxxxx = (☃xxxxxxx - 20.0F - (this.h + ☃)) * 0.005F;
      if (☃xxxxxxxx < ☃xxxxxx) {
         ☃xxxxxx = ☃xxxxxxxx;
      }

      if (☃xxxxxx > 1.0F) {
         ☃xxxxxx = 1.0F;
      }

      ☃xxxxxx *= ☃xxxxxx;
      ☃xxxxxx = ☃xxxxxx * 96.0F / 255.0F;
      ☃x.b(0.0, (double)this.m, (double)this.e).a(0.0, (double)(☃xxx * ☃xxxxx)).a(☃xxxxxx, ☃xxxxxx, ☃xxxxxx, 1.0F).d();
      ☃x.b((double)☃xx, (double)this.m, (double)this.e).a((double)(☃xx * ☃xxxxx), (double)(☃xxx * ☃xxxxx)).a(☃xxxxxx, ☃xxxxxx, ☃xxxxxx, 1.0F).d();
      ☃x.b((double)☃xx, 0.0, (double)this.e).a((double)(☃xx * ☃xxxxx), (double)(☃xxxx * ☃xxxxx)).a(☃xxxxxx, ☃xxxxxx, ☃xxxxxx, 1.0F).d();
      ☃x.b(0.0, 0.0, (double)this.e).a(0.0, (double)(☃xxxx * ☃xxxxx)).a(☃xxxxxx, ☃xxxxxx, ☃xxxxxx, 1.0F).d();
      ☃.b();
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.b(☃, ☃, ☃);
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      int ☃xx = 274;
      int ☃xxx = this.l / 2 - ☃xx / 2;
      int ☃xxxx = this.m + 50;
      float ☃xxxxx = -(this.h + ☃) * this.s;
      bfl.E();
      bfl.b(0.0F, ☃xxxxx, 0.0F);
      this.j.P().a(f);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.b(☃xxx, ☃xxxx, 0, 0, 155, 44);
      this.b(☃xxx + 155, ☃xxxx, 0, 45, 155, 44);
      int ☃xxxxxx = ☃xxxx + 200;

      for (int ☃xxxxxxx = 0; ☃xxxxxxx < this.i.size(); ☃xxxxxxx++) {
         if (☃xxxxxxx == this.i.size() - 1) {
            float ☃xxxxxxxx = ☃xxxxxx + ☃xxxxx - (this.m / 2 - 6);
            if (☃xxxxxxxx < 0.0F) {
               bfl.b(0.0F, -☃xxxxxxxx, 0.0F);
            }
         }

         if (☃xxxxxx + ☃xxxxx + 12.0F + 8.0F > 0.0F && ☃xxxxxx + ☃xxxxx < this.m) {
            String ☃xxxxxxxx = this.i.get(☃xxxxxxx);
            if (☃xxxxxxxx.startsWith("[C]")) {
               this.q.a(☃xxxxxxxx.substring(3), (float)(☃xxx + (☃xx - this.q.a(☃xxxxxxxx.substring(3))) / 2), (float)☃xxxxxx, 16777215);
            } else {
               this.q.b.setSeed(☃xxxxxxx * 4238972211L + this.h / 4);
               this.q.a(☃xxxxxxxx, (float)☃xxx, (float)☃xxxxxx, 16777215);
            }
         }

         ☃xxxxxx += 12;
      }

      bfl.F();
      this.j.P().a(g);
      bfl.l();
      bfl.b(0, 769);
      int ☃xxxxxxx = this.l;
      int ☃xxxxxxxx = this.m;
      ☃x.a(7, bms.i);
      ☃x.b(0.0, (double)☃xxxxxxxx, (double)this.e).a(0.0, 1.0).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      ☃x.b((double)☃xxxxxxx, (double)☃xxxxxxxx, (double)this.e).a(1.0, 1.0).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      ☃x.b((double)☃xxxxxxx, 0.0, (double)this.e).a(1.0, 0.0).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      ☃x.b(0.0, 0.0, (double)this.e).a(0.0, 0.0).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      ☃.b();
      bfl.k();
      super.a(☃, ☃, ☃);
   }
}
