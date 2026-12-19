import com.google.common.collect.Lists;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.Collections;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.Sys;

public class azo extends axu {
   private static final Logger a = LogManager.getLogger();
   private final axu f;
   private List<azp> g;
   private List<azp> h;
   private azt i;
   private azv r;
   private boolean s = false;

   public azo(axu var1) {
      this.f = snowman;
   }

   @Override
   public void b() {
      this.n.add(new awe(2, this.l / 2 - 154, this.m - 48, bnq.a("resourcePack.openFolder")));
      this.n.add(new awe(1, this.l / 2 + 4, this.m - 48, bnq.a("gui.done")));
      if (!this.s) {
         this.g = Lists.newArrayList();
         this.h = Lists.newArrayList();
         bnm snowman = this.j.R();
         snowman.a();
         List<bnm.a> snowmanx = Lists.newArrayList(snowman.b());
         snowmanx.removeAll(snowman.c());

         for (bnm.a snowmanxx : snowmanx) {
            this.g.add(new azr(this, snowmanxx));
         }

         for (bnm.a snowmanxx : Lists.reverse(snowman.c())) {
            this.h.add(new azr(this, snowmanxx));
         }

         this.h.add(new azq(this));
      }

      this.i = new azt(this.j, 200, this.m, this.g);
      this.i.i(this.l / 2 - 4 - 200);
      this.i.d(7, 8);
      this.r = new azv(this.j, 200, this.m, this.h);
      this.r.i(this.l / 2 + 4);
      this.r.d(7, 8);
   }

   @Override
   public void k() {
      super.k();
      this.r.p();
      this.i.p();
   }

   public boolean a(azp var1) {
      return this.h.contains(snowman);
   }

   public List<azp> b(azp var1) {
      return this.a(snowman) ? this.h : this.g;
   }

   public List<azp> a() {
      return this.g;
   }

   public List<azp> f() {
      return this.h;
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         if (snowman.k == 2) {
            File snowman = this.j.R().d();
            String snowmanx = snowman.getAbsolutePath();
            if (g.a() == g.a.d) {
               try {
                  a.info(snowmanx);
                  Runtime.getRuntime().exec(new String[]{"/usr/bin/open", snowmanx});
                  return;
               } catch (IOException var9) {
                  a.error("Couldn't open file", var9);
               }
            } else if (g.a() == g.a.c) {
               String snowmanxx = String.format("cmd.exe /C start \"Open file\" \"%s\"", snowmanx);

               try {
                  Runtime.getRuntime().exec(snowmanxx);
                  return;
               } catch (IOException var8) {
                  a.error("Couldn't open file", var8);
               }
            }

            boolean snowmanxx = false;

            try {
               Class<?> snowmanxxx = Class.forName("java.awt.Desktop");
               Object snowmanxxxx = snowmanxxx.getMethod("getDesktop").invoke(null);
               snowmanxxx.getMethod("browse", URI.class).invoke(snowmanxxxx, snowman.toURI());
            } catch (Throwable var7) {
               a.error("Couldn't open link", var7);
               snowmanxx = true;
            }

            if (snowmanxx) {
               a.info("Opening via system class!");
               Sys.openURL("file://" + snowmanx);
            }
         } else if (snowman.k == 1) {
            if (this.s) {
               List<bnm.a> snowmanxx = Lists.newArrayList();

               for (azp snowmanxxx : this.h) {
                  if (snowmanxxx instanceof azr) {
                     snowmanxx.add(((azr)snowmanxxx).j());
                  }
               }

               Collections.reverse(snowmanxx);
               this.j.R().a(snowmanxx);
               this.j.t.k.clear();
               this.j.t.l.clear();

               for (bnm.a snowmanxxxx : snowmanxx) {
                  this.j.t.k.add(snowmanxxxx.d());
                  if (snowmanxxxx.f() != 1) {
                     this.j.t.l.add(snowmanxxxx.d());
                  }
               }

               this.j.t.b();
               this.j.e();
            }

            this.j.a(this.f);
         }
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(snowman, snowman, snowman);
      this.i.b(snowman, snowman, snowman);
      this.r.b(snowman, snowman, snowman);
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      super.b(snowman, snowman, snowman);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c(0);
      this.i.a(snowman, snowman, snowman);
      this.r.a(snowman, snowman, snowman);
      this.a(this.q, bnq.a("resourcePack.title"), this.l / 2, 16, 16777215);
      this.a(this.q, bnq.a("resourcePack.folderInfo"), this.l / 2 - 77, this.m - 26, 8421504);
      super.a(snowman, snowman, snowman);
   }

   public void g() {
      this.s = true;
   }
}
