import com.google.common.collect.Lists;
import java.net.URI;
import java.util.Arrays;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import tv.twitch.ErrorCode;

public class baa extends axu {
   private static final Logger a = LogManager.getLogger();
   private final eu f = new fb("stream.unavailable.title");
   private final axu g;
   private final baa.a h;
   private final List<fb> i;
   private final List<String> r = Lists.newArrayList();

   public baa(axu var1, baa.a var2) {
      this(snowman, snowman, null);
   }

   public baa(axu var1, baa.a var2, List<fb> var3) {
      this.g = snowman;
      this.h = snowman;
      this.i = snowman;
   }

   @Override
   public void b() {
      if (this.r.isEmpty()) {
         this.r.addAll(this.q.c(this.h.a().d(), (int)(this.l * 0.75F)));
         if (this.i != null) {
            this.r.add("");

            for (fb snowman : this.i) {
               this.r.add(snowman.e());
            }
         }
      }

      if (this.h.b() != null) {
         this.n.add(new avs(0, this.l / 2 - 155, this.m - 50, 150, 20, bnq.a("gui.cancel")));
         this.n.add(new avs(1, this.l / 2 - 155 + 160, this.m - 50, 150, 20, bnq.a(this.h.b().d())));
      } else {
         this.n.add(new avs(0, this.l / 2 - 75, this.m - 50, 150, 20, bnq.a("gui.cancel")));
      }
   }

   @Override
   public void m() {
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      int snowman = Math.max((int)(this.m * 0.85 / 2.0 - this.r.size() * this.q.a / 2.0F), 50);
      this.a(this.q, this.f.d(), this.l / 2, snowman - this.q.a * 2, 16777215);

      for (String snowmanx : this.r) {
         this.a(this.q, snowmanx, this.l / 2, snowman, 10526880);
         snowman += this.q.a;
      }

      super.a(snowman, snowman, snowman);
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         if (snowman.k == 1) {
            switch (this.h) {
               case h:
               case i:
                  this.a("https://account.mojang.com/me/settings");
                  break;
               case g:
                  this.a("https://account.mojang.com/migrate");
                  break;
               case e:
                  this.a("http://www.apple.com/osx/");
                  break;
               case l:
               case c:
               case k:
                  this.a("http://bugs.mojang.com/browse/MC");
            }
         }

         this.j.a(this.g);
      }
   }

   private void a(String var1) {
      try {
         Class<?> snowman = Class.forName("java.awt.Desktop");
         Object snowmanx = snowman.getMethod("getDesktop").invoke(null);
         snowman.getMethod("browse", URI.class).invoke(snowmanx, new URI(snowman));
      } catch (Throwable var4) {
         a.error("Couldn't open link", var4);
      }
   }

   public static void a(axu var0) {
      ave snowman = ave.A();
      bqm snowmanx = snowman.Y();
      if (!bqs.l) {
         List<fb> snowmanxx = Lists.newArrayList();
         snowmanxx.add(new fb("stream.unavailable.no_fbo.version", GL11.glGetString(7938)));
         snowmanxx.add(new fb("stream.unavailable.no_fbo.blend", GLContext.getCapabilities().GL_EXT_blend_func_separate));
         snowmanxx.add(new fb("stream.unavailable.no_fbo.arb", GLContext.getCapabilities().GL_ARB_framebuffer_object));
         snowmanxx.add(new fb("stream.unavailable.no_fbo.ext", GLContext.getCapabilities().GL_EXT_framebuffer_object));
         snowman.a(new baa(snowman, baa.a.a, snowmanxx));
      } else if (snowmanx instanceof bqo) {
         if (((bqo)snowmanx).a().getMessage().contains("Can't load AMD 64-bit .dll on a IA 32-bit platform")) {
            snowman.a(new baa(snowman, baa.a.b));
         } else {
            snowman.a(new baa(snowman, baa.a.c));
         }
      } else if (!snowmanx.A() && snowmanx.B() == ErrorCode.TTV_EC_OS_TOO_OLD) {
         switch (g.a()) {
            case c:
               snowman.a(new baa(snowman, baa.a.d));
               break;
            case d:
               snowman.a(new baa(snowman, baa.a.e));
               break;
            default:
               snowman.a(new baa(snowman, baa.a.f));
         }
      } else if (!snowman.M().containsKey("twitch_access_token")) {
         if (snowman.L().f() == avm.a.a) {
            snowman.a(new baa(snowman, baa.a.g));
         } else {
            snowman.a(new baa(snowman, baa.a.h));
         }
      } else if (!snowmanx.C()) {
         switch (snowmanx.E()) {
            case b:
               snowman.a(new baa(snowman, baa.a.i));
               break;
            case a:
            default:
               snowman.a(new baa(snowman, baa.a.j));
         }
      } else if (snowmanx.B() != null) {
         List<fb> snowmanxx = Arrays.asList(new fb("stream.unavailable.initialization_failure.extra", ErrorCode.getString(snowmanx.B())));
         snowman.a(new baa(snowman, baa.a.k, snowmanxx));
      } else {
         snowman.a(new baa(snowman, baa.a.l));
      }
   }

   public static enum a {
      a(new fb("stream.unavailable.no_fbo")),
      b(new fb("stream.unavailable.library_arch_mismatch")),
      c(new fb("stream.unavailable.library_failure"), new fb("stream.unavailable.report_to_mojang")),
      d(new fb("stream.unavailable.not_supported.windows")),
      e(new fb("stream.unavailable.not_supported.mac"), new fb("stream.unavailable.not_supported.mac.okay")),
      f(new fb("stream.unavailable.not_supported.other")),
      g(new fb("stream.unavailable.account_not_migrated"), new fb("stream.unavailable.account_not_migrated.okay")),
      h(new fb("stream.unavailable.account_not_bound"), new fb("stream.unavailable.account_not_bound.okay")),
      i(new fb("stream.unavailable.failed_auth"), new fb("stream.unavailable.failed_auth.okay")),
      j(new fb("stream.unavailable.failed_auth_error")),
      k(new fb("stream.unavailable.initialization_failure"), new fb("stream.unavailable.report_to_mojang")),
      l(new fb("stream.unavailable.unknown"), new fb("stream.unavailable.report_to_mojang"));

      private final eu m;
      private final eu n;

      private a(eu var3) {
         this(snowman, null);
      }

      private a(eu var3, eu var4) {
         this.m = snowman;
         this.n = snowman;
      }

      public eu a() {
         return this.m;
      }

      public eu b() {
         return this.n;
      }
   }
}
