import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import tv.twitch.chat.ChatUserInfo;

public abstract class axu extends avp implements awx {
   private static final Logger a = LogManager.getLogger();
   private static final Set<String> f = Sets.newHashSet(new String[]{"http", "https"});
   private static final Splitter g = Splitter.on('\n');
   protected ave j;
   protected bjh k;
   public int l;
   public int m;
   protected List<avs> n = Lists.newArrayList();
   protected List<avy> o = Lists.newArrayList();
   public boolean p;
   protected avn q;
   private avs h;
   private int i;
   private long r;
   private int s;
   private URI t;

   public void a(int var1, int var2, float var3) {
      for (int snowman = 0; snowman < this.n.size(); snowman++) {
         this.n.get(snowman).a(this.j, snowman, snowman);
      }

      for (int snowman = 0; snowman < this.o.size(); snowman++) {
         this.o.get(snowman).a(this.j, snowman, snowman);
      }
   }

   protected void a(char var1, int var2) {
      if (snowman == 1) {
         this.j.a(null);
         if (this.j.m == null) {
            this.j.n();
         }
      }
   }

   public static String o() {
      try {
         Transferable snowman = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null);
         if (snowman != null && snowman.isDataFlavorSupported(DataFlavor.stringFlavor)) {
            return (String)snowman.getTransferData(DataFlavor.stringFlavor);
         }
      } catch (Exception var1) {
      }

      return "";
   }

   public static void e(String var0) {
      if (!StringUtils.isEmpty(snowman)) {
         try {
            StringSelection snowman = new StringSelection(snowman);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(snowman, null);
         } catch (Exception var2) {
         }
      }
   }

   protected void a(zx var1, int var2, int var3) {
      List<String> snowman = snowman.a(this.j.h, this.j.t.y);

      for (int snowmanx = 0; snowmanx < snowman.size(); snowmanx++) {
         if (snowmanx == 0) {
            snowman.set(snowmanx, snowman.u().e + snowman.get(snowmanx));
         } else {
            snowman.set(snowmanx, a.h + snowman.get(snowmanx));
         }
      }

      this.a(snowman, snowman, snowman);
   }

   protected void a(String var1, int var2, int var3) {
      this.a(Arrays.asList(snowman), snowman, snowman);
   }

   protected void a(List<String> var1, int var2, int var3) {
      if (!snowman.isEmpty()) {
         bfl.C();
         avc.a();
         bfl.f();
         bfl.i();
         int snowman = 0;

         for (String snowmanx : snowman) {
            int snowmanxx = this.q.a(snowmanx);
            if (snowmanxx > snowman) {
               snowman = snowmanxx;
            }
         }

         int snowmanxx = snowman + 12;
         int snowmanxxx = snowman - 12;
         int snowmanxxxx = 8;
         if (snowman.size() > 1) {
            snowmanxxxx += 2 + (snowman.size() - 1) * 10;
         }

         if (snowmanxx + snowman > this.l) {
            snowmanxx -= 28 + snowman;
         }

         if (snowmanxxx + snowmanxxxx + 6 > this.m) {
            snowmanxxx = this.m - snowmanxxxx - 6;
         }

         this.e = 300.0F;
         this.k.a = 300.0F;
         int snowmanxxxxx = -267386864;
         this.a(snowmanxx - 3, snowmanxxx - 4, snowmanxx + snowman + 3, snowmanxxx - 3, snowmanxxxxx, snowmanxxxxx);
         this.a(snowmanxx - 3, snowmanxxx + snowmanxxxx + 3, snowmanxx + snowman + 3, snowmanxxx + snowmanxxxx + 4, snowmanxxxxx, snowmanxxxxx);
         this.a(snowmanxx - 3, snowmanxxx - 3, snowmanxx + snowman + 3, snowmanxxx + snowmanxxxx + 3, snowmanxxxxx, snowmanxxxxx);
         this.a(snowmanxx - 4, snowmanxxx - 3, snowmanxx - 3, snowmanxxx + snowmanxxxx + 3, snowmanxxxxx, snowmanxxxxx);
         this.a(snowmanxx + snowman + 3, snowmanxxx - 3, snowmanxx + snowman + 4, snowmanxxx + snowmanxxxx + 3, snowmanxxxxx, snowmanxxxxx);
         int snowmanxxxxxx = 1347420415;
         int snowmanxxxxxxx = (snowmanxxxxxx & 16711422) >> 1 | snowmanxxxxxx & 0xFF000000;
         this.a(snowmanxx - 3, snowmanxxx - 3 + 1, snowmanxx - 3 + 1, snowmanxxx + snowmanxxxx + 3 - 1, snowmanxxxxxx, snowmanxxxxxxx);
         this.a(snowmanxx + snowman + 2, snowmanxxx - 3 + 1, snowmanxx + snowman + 3, snowmanxxx + snowmanxxxx + 3 - 1, snowmanxxxxxx, snowmanxxxxxxx);
         this.a(snowmanxx - 3, snowmanxxx - 3, snowmanxx + snowman + 3, snowmanxxx - 3 + 1, snowmanxxxxxx, snowmanxxxxxx);
         this.a(snowmanxx - 3, snowmanxxx + snowmanxxxx + 2, snowmanxx + snowman + 3, snowmanxxx + snowmanxxxx + 3, snowmanxxxxxxx, snowmanxxxxxxx);

         for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowman.size(); snowmanxxxxxxxx++) {
            String snowmanxxxxxxxxx = snowman.get(snowmanxxxxxxxx);
            this.q.a(snowmanxxxxxxxxx, (float)snowmanxx, (float)snowmanxxx, -1);
            if (snowmanxxxxxxxx == 0) {
               snowmanxxx += 2;
            }

            snowmanxxx += 10;
         }

         this.e = 0.0F;
         this.k.a = 0.0F;
         bfl.e();
         bfl.j();
         avc.b();
         bfl.B();
      }
   }

   protected void a(eu var1, int var2, int var3) {
      if (snowman != null && snowman.b().i() != null) {
         ew snowman = snowman.b().i();
         if (snowman.a() == ew.a.c) {
            zx snowmanx = null;

            try {
               eb snowmanxx = ed.a(snowman.b().c());
               if (snowmanxx instanceof dn) {
                  snowmanx = zx.a((dn)snowmanxx);
               }
            } catch (ec var11) {
            }

            if (snowmanx != null) {
               this.a(snowmanx, snowman, snowman);
            } else {
               this.a(a.m + "Invalid Item!", snowman, snowman);
            }
         } else if (snowman.a() == ew.a.d) {
            if (this.j.t.y) {
               try {
                  eb snowmanx = ed.a(snowman.b().c());
                  if (snowmanx instanceof dn) {
                     List<String> snowmanxx = Lists.newArrayList();
                     dn snowmanxxx = (dn)snowmanx;
                     snowmanxx.add(snowmanxxx.j("name"));
                     if (snowmanxxx.b("type", 8)) {
                        String snowmanxxxx = snowmanxxx.j("type");
                        snowmanxx.add("Type: " + snowmanxxxx + " (" + pm.a(snowmanxxxx) + ")");
                     }

                     snowmanxx.add(snowmanxxx.j("id"));
                     this.a(snowmanxx, snowman, snowman);
                  } else {
                     this.a(a.m + "Invalid Entity!", snowman, snowman);
                  }
               } catch (ec var10) {
                  this.a(a.m + "Invalid Entity!", snowman, snowman);
               }
            }
         } else if (snowman.a() == ew.a.a) {
            this.a(g.splitToList(snowman.b().d()), snowman, snowman);
         } else if (snowman.a() == ew.a.b) {
            mw snowmanx = na.a(snowman.b().c());
            if (snowmanx != null) {
               eu snowmanxx = snowmanx.e();
               eu snowmanxxx = new fb("stats.tooltip.type." + (snowmanx.d() ? "achievement" : "statistic"));
               snowmanxxx.b().b(true);
               String snowmanxxxx = snowmanx instanceof mq ? ((mq)snowmanx).f() : null;
               List<String> snowmanxxxxx = Lists.newArrayList(new String[]{snowmanxx.d(), snowmanxxx.d()});
               if (snowmanxxxx != null) {
                  snowmanxxxxx.addAll(this.q.c(snowmanxxxx, 150));
               }

               this.a(snowmanxxxxx, snowman, snowman);
            } else {
               this.a(a.m + "Invalid statistic/achievement!", snowman, snowman);
            }
         }

         bfl.f();
      }
   }

   protected void a(String var1, boolean var2) {
   }

   protected boolean a(eu var1) {
      if (snowman == null) {
         return false;
      } else {
         et snowman = snowman.b().h();
         if (r()) {
            if (snowman.b().j() != null) {
               this.a(snowman.b().j(), false);
            }
         } else if (snowman != null) {
            if (snowman.a() == et.a.a) {
               if (!this.j.t.o) {
                  return false;
               }

               try {
                  URI snowmanx = new URI(snowman.b());
                  String snowmanxx = snowmanx.getScheme();
                  if (snowmanxx == null) {
                     throw new URISyntaxException(snowman.b(), "Missing protocol");
                  }

                  if (!f.contains(snowmanxx.toLowerCase())) {
                     throw new URISyntaxException(snowman.b(), "Unsupported protocol: " + snowmanxx.toLowerCase());
                  }

                  if (this.j.t.p) {
                     this.t = snowmanx;
                     this.j.a(new aww(this, snowman.b(), 31102009, false));
                  } else {
                     this.a(snowmanx);
                  }
               } catch (URISyntaxException var5) {
                  a.error("Can't open url for " + snowman, var5);
               }
            } else if (snowman.a() == et.a.b) {
               URI snowmanxxx = new File(snowman.b()).toURI();
               this.a(snowmanxxx);
            } else if (snowman.a() == et.a.e) {
               this.a(snowman.b(), true);
            } else if (snowman.a() == et.a.c) {
               this.b(snowman.b(), false);
            } else if (snowman.a() == et.a.d) {
               ChatUserInfo snowmanxxx = this.j.Y().e(snowman.b());
               if (snowmanxxx != null) {
                  this.j.a(new bab(this.j.Y(), snowmanxxx));
               } else {
                  a.error("Tried to handle twitch user but couldn't find them!");
               }
            } else {
               a.error("Don't know how to handle " + snowman);
            }

            return true;
         }

         return false;
      }
   }

   public void f(String var1) {
      this.b(snowman, true);
   }

   public void b(String var1, boolean var2) {
      if (snowman) {
         this.j.q.d().a(snowman);
      }

      this.j.h.e(snowman);
   }

   protected void a(int var1, int var2, int var3) {
      if (snowman == 0) {
         for (int snowman = 0; snowman < this.n.size(); snowman++) {
            avs snowmanx = this.n.get(snowman);
            if (snowmanx.c(this.j, snowman, snowman)) {
               this.h = snowmanx;
               snowmanx.a(this.j.W());
               this.a(snowmanx);
            }
         }
      }
   }

   protected void b(int var1, int var2, int var3) {
      if (this.h != null && snowman == 0) {
         this.h.a(snowman, snowman);
         this.h = null;
      }
   }

   protected void a(int var1, int var2, int var3, long var4) {
   }

   protected void a(avs var1) {
   }

   public void a(ave var1, int var2, int var3) {
      this.j = snowman;
      this.k = snowman.ag();
      this.q = snowman.k;
      this.l = snowman;
      this.m = snowman;
      this.n.clear();
      this.b();
   }

   public void a(int var1, int var2) {
      this.l = snowman;
      this.m = snowman;
   }

   public void b() {
   }

   public void p() {
      if (Mouse.isCreated()) {
         while (Mouse.next()) {
            this.k();
         }
      }

      if (Keyboard.isCreated()) {
         while (Keyboard.next()) {
            this.l();
         }
      }
   }

   public void k() {
      int snowman = Mouse.getEventX() * this.l / this.j.d;
      int snowmanx = this.m - Mouse.getEventY() * this.m / this.j.e - 1;
      int snowmanxx = Mouse.getEventButton();
      if (Mouse.getEventButtonState()) {
         if (this.j.t.A && this.s++ > 0) {
            return;
         }

         this.i = snowmanxx;
         this.r = ave.J();
         this.a(snowman, snowmanx, this.i);
      } else if (snowmanxx != -1) {
         if (this.j.t.A && --this.s > 0) {
            return;
         }

         this.i = -1;
         this.b(snowman, snowmanx, snowmanxx);
      } else if (this.i != -1 && this.r > 0L) {
         long snowmanxxx = ave.J() - this.r;
         this.a(snowman, snowmanx, this.i, snowmanxxx);
      }
   }

   public void l() {
      if (Keyboard.getEventKeyState()) {
         this.a(Keyboard.getEventCharacter(), Keyboard.getEventKey());
      }

      this.j.Z();
   }

   public void e() {
   }

   public void m() {
   }

   public void c() {
      this.b_(0);
   }

   public void b_(int var1) {
      if (this.j.f != null) {
         this.a(0, 0, this.l, this.m, -1072689136, -804253680);
      } else {
         this.c(snowman);
      }
   }

   public void c(int var1) {
      bfl.f();
      bfl.n();
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      this.j.P().a(b);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      float snowmanxx = 32.0F;
      snowmanx.a(7, bms.i);
      snowmanx.b(0.0, (double)this.m, 0.0).a(0.0, (double)(this.m / 32.0F + snowman)).b(64, 64, 64, 255).d();
      snowmanx.b((double)this.l, (double)this.m, 0.0).a((double)(this.l / 32.0F), (double)(this.m / 32.0F + snowman)).b(64, 64, 64, 255).d();
      snowmanx.b((double)this.l, 0.0, 0.0).a((double)(this.l / 32.0F), (double)snowman).b(64, 64, 64, 255).d();
      snowmanx.b(0.0, 0.0, 0.0).a(0.0, (double)snowman).b(64, 64, 64, 255).d();
      snowman.b();
   }

   public boolean d() {
      return true;
   }

   @Override
   public void a(boolean var1, int var2) {
      if (snowman == 31102009) {
         if (snowman) {
            this.a(this.t);
         }

         this.t = null;
         this.j.a(this);
      }
   }

   private void a(URI var1) {
      try {
         Class<?> snowman = Class.forName("java.awt.Desktop");
         Object snowmanx = snowman.getMethod("getDesktop").invoke(null);
         snowman.getMethod("browse", URI.class).invoke(snowmanx, snowman);
      } catch (Throwable var4) {
         a.error("Couldn't open link", var4);
      }
   }

   public static boolean q() {
      return ave.a ? Keyboard.isKeyDown(219) || Keyboard.isKeyDown(220) : Keyboard.isKeyDown(29) || Keyboard.isKeyDown(157);
   }

   public static boolean r() {
      return Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54);
   }

   public static boolean s() {
      return Keyboard.isKeyDown(56) || Keyboard.isKeyDown(184);
   }

   public static boolean d(int var0) {
      return snowman == 45 && q() && !r() && !s();
   }

   public static boolean e(int var0) {
      return snowman == 47 && q() && !r() && !s();
   }

   public static boolean f(int var0) {
      return snowman == 46 && q() && !r() && !s();
   }

   public static boolean g(int var0) {
      return snowman == 30 && q() && !r() && !s();
   }

   public void b(ave var1, int var2, int var3) {
      this.a(snowman, snowman, snowman);
   }
}
