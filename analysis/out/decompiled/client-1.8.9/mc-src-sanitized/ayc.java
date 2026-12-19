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
      bpv snowman = this.j.r();
      bpz snowmanx = this.j.W();
      if (this.h == 0) {
         snowman.a();
         snowman.a(bpv.a.d);
         snowmanx.e();
      }

      snowmanx.c();
      this.h++;
      float snowmanxx = (this.r + this.m + this.m + 24) / this.s;
      if (this.h > snowmanxx) {
         this.a();
      }
   }

   @Override
   protected void a(char var1, int var2) {
      if (snowman == 1) {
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
            String snowman = "";
            String snowmanx = "" + a.p + a.q + a.k + a.l;
            int snowmanxx = 274;
            InputStream snowmanxxx = this.j.Q().a(new jy("texts/end.txt")).b();
            BufferedReader snowmanxxxx = new BufferedReader(new InputStreamReader(snowmanxxx, Charsets.UTF_8));
            Random snowmanxxxxx = new Random(8124371L);

            while ((snowman = snowmanxxxx.readLine()) != null) {
               snowman = snowman.replaceAll("PLAYERNAME", this.j.L().c());

               while (snowman.contains(snowmanx)) {
                  int snowmanxxxxxx = snowman.indexOf(snowmanx);
                  String snowmanxxxxxxx = snowman.substring(0, snowmanxxxxxx);
                  String snowmanxxxxxxxx = snowman.substring(snowmanxxxxxx + snowmanx.length());
                  snowman = snowmanxxxxxxx + a.p + a.q + "XXXXXXXX".substring(0, snowmanxxxxx.nextInt(4) + 3) + snowmanxxxxxxxx;
               }

               this.i.addAll(this.j.k.c(snowman, snowmanxx));
               this.i.add("");
            }

            snowmanxxx.close();

            for (int snowmanxxxxxx = 0; snowmanxxxxxx < 8; snowmanxxxxxx++) {
               this.i.add("");
            }

            snowmanxxx = this.j.Q().a(new jy("texts/credits.txt")).b();
            snowmanxxxx = new BufferedReader(new InputStreamReader(snowmanxxx, Charsets.UTF_8));

            while ((snowman = snowmanxxxx.readLine()) != null) {
               snowman = snowman.replaceAll("PLAYERNAME", this.j.L().c());
               snowman = snowman.replaceAll("\t", "    ");
               this.i.addAll(this.j.k.c(snowman, snowmanxx));
               this.i.add("");
            }

            snowmanxxx.close();
            this.r = this.i.size() * 12;
         } catch (Exception var10) {
            a.error("Couldn't load credits", var10);
         }
      }
   }

   private void b(int var1, int var2, float var3) {
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      this.j.P().a(avp.b);
      snowmanx.a(7, bms.i);
      int snowmanxx = this.l;
      float snowmanxxx = 0.0F - (this.h + snowman) * 0.5F * this.s;
      float snowmanxxxx = this.m - (this.h + snowman) * 0.5F * this.s;
      float snowmanxxxxx = 0.015625F;
      float snowmanxxxxxx = (this.h + snowman - 0.0F) * 0.02F;
      float snowmanxxxxxxx = (this.r + this.m + this.m + 24) / this.s;
      float snowmanxxxxxxxx = (snowmanxxxxxxx - 20.0F - (this.h + snowman)) * 0.005F;
      if (snowmanxxxxxxxx < snowmanxxxxxx) {
         snowmanxxxxxx = snowmanxxxxxxxx;
      }

      if (snowmanxxxxxx > 1.0F) {
         snowmanxxxxxx = 1.0F;
      }

      snowmanxxxxxx *= snowmanxxxxxx;
      snowmanxxxxxx = snowmanxxxxxx * 96.0F / 255.0F;
      snowmanx.b(0.0, (double)this.m, (double)this.e).a(0.0, (double)(snowmanxxx * snowmanxxxxx)).a(snowmanxxxxxx, snowmanxxxxxx, snowmanxxxxxx, 1.0F).d();
      snowmanx.b((double)snowmanxx, (double)this.m, (double)this.e).a((double)(snowmanxx * snowmanxxxxx), (double)(snowmanxxx * snowmanxxxxx)).a(snowmanxxxxxx, snowmanxxxxxx, snowmanxxxxxx, 1.0F).d();
      snowmanx.b((double)snowmanxx, 0.0, (double)this.e).a((double)(snowmanxx * snowmanxxxxx), (double)(snowmanxxxx * snowmanxxxxx)).a(snowmanxxxxxx, snowmanxxxxxx, snowmanxxxxxx, 1.0F).d();
      snowmanx.b(0.0, 0.0, (double)this.e).a(0.0, (double)(snowmanxxxx * snowmanxxxxx)).a(snowmanxxxxxx, snowmanxxxxxx, snowmanxxxxxx, 1.0F).d();
      snowman.b();
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.b(snowman, snowman, snowman);
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      int snowmanxx = 274;
      int snowmanxxx = this.l / 2 - snowmanxx / 2;
      int snowmanxxxx = this.m + 50;
      float snowmanxxxxx = -(this.h + snowman) * this.s;
      bfl.E();
      bfl.b(0.0F, snowmanxxxxx, 0.0F);
      this.j.P().a(f);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.b(snowmanxxx, snowmanxxxx, 0, 0, 155, 44);
      this.b(snowmanxxx + 155, snowmanxxxx, 0, 45, 155, 44);
      int snowmanxxxxxx = snowmanxxxx + 200;

      for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < this.i.size(); snowmanxxxxxxx++) {
         if (snowmanxxxxxxx == this.i.size() - 1) {
            float snowmanxxxxxxxx = snowmanxxxxxx + snowmanxxxxx - (this.m / 2 - 6);
            if (snowmanxxxxxxxx < 0.0F) {
               bfl.b(0.0F, -snowmanxxxxxxxx, 0.0F);
            }
         }

         if (snowmanxxxxxx + snowmanxxxxx + 12.0F + 8.0F > 0.0F && snowmanxxxxxx + snowmanxxxxx < this.m) {
            String snowmanxxxxxxxx = this.i.get(snowmanxxxxxxx);
            if (snowmanxxxxxxxx.startsWith("[C]")) {
               this.q.a(snowmanxxxxxxxx.substring(3), (float)(snowmanxxx + (snowmanxx - this.q.a(snowmanxxxxxxxx.substring(3))) / 2), (float)snowmanxxxxxx, 16777215);
            } else {
               this.q.b.setSeed(snowmanxxxxxxx * 4238972211L + this.h / 4);
               this.q.a(snowmanxxxxxxxx, (float)snowmanxxx, (float)snowmanxxxxxx, 16777215);
            }
         }

         snowmanxxxxxx += 12;
      }

      bfl.F();
      this.j.P().a(g);
      bfl.l();
      bfl.b(0, 769);
      int snowmanxxxxxxx = this.l;
      int snowmanxxxxxxxx = this.m;
      snowmanx.a(7, bms.i);
      snowmanx.b(0.0, (double)snowmanxxxxxxxx, (double)this.e).a(0.0, 1.0).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      snowmanx.b((double)snowmanxxxxxxx, (double)snowmanxxxxxxxx, (double)this.e).a(1.0, 1.0).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      snowmanx.b((double)snowmanxxxxxxx, 0.0, (double)this.e).a(1.0, 0.0).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      snowmanx.b(0.0, 0.0, (double)this.e).a(0.0, 0.0).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      snowman.b();
      bfl.k();
      super.a(snowman, snowman, snowman);
   }
}
