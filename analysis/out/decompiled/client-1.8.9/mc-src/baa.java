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
      this(☃, ☃, null);
   }

   public baa(axu var1, baa.a var2, List<fb> var3) {
      this.g = ☃;
      this.h = ☃;
      this.i = ☃;
   }

   @Override
   public void b() {
      if (this.r.isEmpty()) {
         this.r.addAll(this.q.c(this.h.a().d(), (int)(this.l * 0.75F)));
         if (this.i != null) {
            this.r.add("");

            for (fb ☃ : this.i) {
               this.r.add(☃.e());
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
      int ☃ = Math.max((int)(this.m * 0.85 / 2.0 - this.r.size() * this.q.a / 2.0F), 50);
      this.a(this.q, this.f.d(), this.l / 2, ☃ - this.q.a * 2, 16777215);

      for (String ☃x : this.r) {
         this.a(this.q, ☃x, this.l / 2, ☃, 10526880);
         ☃ += this.q.a;
      }

      super.a(☃, ☃, ☃);
   }

   @Override
   protected void a(avs var1) {
      if (☃.l) {
         if (☃.k == 1) {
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
         Class<?> ☃ = Class.forName("java.awt.Desktop");
         Object ☃x = ☃.getMethod("getDesktop").invoke(null);
         ☃.getMethod("browse", URI.class).invoke(☃x, new URI(☃));
      } catch (Throwable var4) {
         a.error("Couldn't open link", var4);
      }
   }

   public static void a(axu var0) {
      ave ☃ = ave.A();
      bqm ☃x = ☃.Y();
      if (!bqs.l) {
         List<fb> ☃xx = Lists.newArrayList();
         ☃xx.add(new fb("stream.unavailable.no_fbo.version", GL11.glGetString(7938)));
         ☃xx.add(new fb("stream.unavailable.no_fbo.blend", GLContext.getCapabilities().GL_EXT_blend_func_separate));
         ☃xx.add(new fb("stream.unavailable.no_fbo.arb", GLContext.getCapabilities().GL_ARB_framebuffer_object));
         ☃xx.add(new fb("stream.unavailable.no_fbo.ext", GLContext.getCapabilities().GL_EXT_framebuffer_object));
         ☃.a(new baa(☃, baa.a.a, ☃xx));
      } else if (☃x instanceof bqo) {
         if (((bqo)☃x).a().getMessage().contains("Can't load AMD 64-bit .dll on a IA 32-bit platform")) {
            ☃.a(new baa(☃, baa.a.b));
         } else {
            ☃.a(new baa(☃, baa.a.c));
         }
      } else if (!☃x.A() && ☃x.B() == ErrorCode.TTV_EC_OS_TOO_OLD) {
         switch (g.a()) {
            case c:
               ☃.a(new baa(☃, baa.a.d));
               break;
            case d:
               ☃.a(new baa(☃, baa.a.e));
               break;
            default:
               ☃.a(new baa(☃, baa.a.f));
         }
      } else if (!☃.M().containsKey("twitch_access_token")) {
         if (☃.L().f() == avm.a.a) {
            ☃.a(new baa(☃, baa.a.g));
         } else {
            ☃.a(new baa(☃, baa.a.h));
         }
      } else if (!☃x.C()) {
         switch (☃x.E()) {
            case b:
               ☃.a(new baa(☃, baa.a.i));
               break;
            case a:
            default:
               ☃.a(new baa(☃, baa.a.j));
         }
      } else if (☃x.B() != null) {
         List<fb> ☃xx = Arrays.asList(new fb("stream.unavailable.initialization_failure.extra", ErrorCode.getString(☃x.B())));
         ☃.a(new baa(☃, baa.a.k, ☃xx));
      } else {
         ☃.a(new baa(☃, baa.a.l));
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
         this(☃, null);
      }

      private a(eu var3, eu var4) {
         this.m = ☃;
         this.n = ☃;
      }

      public eu a() {
         return this.m;
      }

      public eu b() {
         return this.n;
      }
   }
}
