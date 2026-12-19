import auh.a;
import com.google.common.collect.Lists;
import com.google.common.collect.UnmodifiableIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import net.badlion.a.aaU;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.bB;
import net.badlion.clientcommon.util.h;
import net.minecraft.client.ClientBrandRetriever;
import net.optifine.SmartAnimations;
import net.optifine.TextureAnimations;
import net.optifine.util.MemoryMonitor;
import net.optifine.util.NativeMemory;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

public class avv extends avp {
   private final ave a;
   private final avn f;
   private String debugOF = null;
   private List<String> debugInfoLeft = null;
   private List<String> debugInfoRight = null;
   private long updateInfoLeftTimeMs = 0L;
   private long updateInfoRightTimeMs = 0L;

   public avv(ave var1) {
      this.a = var1;
      this.f = var1.k;
   }

   public void a(avr var1) {
      boolean var2 = h.cCx;
      h.cCx = db.jn.Mm();

      try {
         this.a.A.a("debug");
         bfl.E();
         this.a();
         this.b(var1);
         db.jn.b(net.badlion.clientcommon.util.bk.b.F3_MENU);
         bfl.F();
         if (this.a.t.aE) {
            this.e();
         }

         this.a.A.b();
      } finally {
         h.cCx = var2;
      }
   }

   private boolean d() {
      return this.a.h.cq() || this.a.t.w;
   }

   protected void a() {
      List var1 = this.debugInfoLeft;
      if (var1 == null || System.currentTimeMillis() > this.updateInfoLeftTimeMs) {
         var1 = this.b();
         this.debugInfoLeft = var1;
         this.updateInfoLeftTimeMs = System.currentTimeMillis() + 100L;
      }

      aaU var2 = Wrapper.getInstance().getActiveModProfile().getDebugOverlayMod();
      if (var2.isEnabled()) {
         var2.a(var1, net.badlion.a.aaU.b.LEFT, false);
      } else {
         bB.renderDebugListLeft(var1);
      }
   }

   protected void b(avr var1) {
      List var2 = this.debugInfoRight;
      if (var2 == null || System.currentTimeMillis() > this.updateInfoRightTimeMs) {
         var2 = this.c();
         this.debugInfoRight = var2;
         this.updateInfoRightTimeMs = System.currentTimeMillis() + 100L;
      }

      aaU var3 = Wrapper.getInstance().getActiveModProfile().getDebugOverlayMod();
      if (var3.isEnabled()) {
         var3.a(var2, net.badlion.a.aaU.b.RIGHT, false);
      } else {
         bB.renderDebugListRight(var2, var1.a());
      }
   }

   protected List<String> b() {
      cj var1 = new cj(this.a.ac().s, this.a.ac().aR().b, this.a.ac().u);
      if (this.a.C != this.debugOF) {
         StringBuffer var2 = new StringBuffer(this.a.C);
         int var3 = Config.getFpsMin();
         int var4 = this.a.C.indexOf(" fps ");
         if (var4 >= 0) {
            var2.insert(var4, "/" + var3);
         }

         if (Config.isSmoothFps()) {
            var2.append(" sf");
         }

         if (Config.isFastRender()) {
            var2.append(" fr");
         }

         if (Config.isAnisotropicFiltering()) {
            var2.append(" af");
         }

         if (Config.isAntialiasing()) {
            var2.append(" aa");
         }

         if (Config.isRenderRegions()) {
            var2.append(" reg");
         }

         if (Config.isShaders()) {
            var2.append(" sh");
         }

         this.a.C = var2.toString();
         this.debugOF = this.a.C;
      }

      StringBuilder var13 = new StringBuilder();
      bmh var14 = Config.getTextureMap();
      var13.append(", A: ");
      if (SmartAnimations.isActive()) {
         var13.append(var14.getCountAnimationsActive() + TextureAnimations.getCountAnimationsActive());
         var13.append("/");
      }

      var13.append(var14.getCountAnimations() + TextureAnimations.getCountAnimations());
      String var15 = var13.toString();
      if (this.d()) {
         return Lists.newArrayList(
            new String[]{
               "Minecraft 1.8.9 (" + this.a.c() + "/" + ClientBrandRetriever.getClientModName() + ")",
               this.a.C,
               this.a.g.f(),
               this.a.g.g(),
               "P: " + this.a.j.b() + ". T: " + this.a.f.z() + var15,
               this.a.f.A(),
               "",
               String.format("Chunk-relative: %d %d %d", var1.n() & 15, var1.o() & 15, var1.p() & 15)
            }
         );
      } else {
         pk var5 = this.a.ac();
         cq var6 = var5.aP();
         String var7 = "Invalid";
         switch (var6) {
            case c:
               var7 = "Towards negative Z";
               break;
            case d:
               var7 = "Towards positive Z";
               break;
            case e:
               var7 = "Towards negative X";
               break;
            case f:
               var7 = "Towards positive X";
         }

         ArrayList var8 = Lists.newArrayList(
            new String[]{
               "Minecraft 1.8.9 (" + this.a.c() + "/" + ClientBrandRetriever.getClientModName() + ")",
               this.a.C,
               this.a.g.f(),
               this.a.g.g(),
               "P: " + this.a.j.b() + ". T: " + this.a.f.z() + var15,
               this.a.f.A(),
               "",
               String.format("XYZ: %.3f / %.5f / %.3f", this.a.ac().s, this.a.ac().aR().b, this.a.ac().u),
               String.format("Block: %d %d %d", var1.n(), var1.o(), var1.p()),
               String.format("Chunk: %d %d %d in %d %d %d", var1.n() & 15, var1.o() & 15, var1.p() & 15, var1.n() >> 4, var1.o() >> 4, var1.p() >> 4),
               String.format("Facing: %s (%s) (%.1f / %.1f)", var6, var7, ns.g(var5.y), ns.g(var5.z))
            }
         );
         if (this.a.f != null && this.a.f.e(var1)) {
            amy var9 = this.a.f.f(var1);
            var8.add("Biome: " + var9.a(var1, this.a.f.v()).ah);
            var8.add("Light: " + var9.a(var1, 0) + " (" + var9.a(ads.a, var1) + " sky, " + var9.a(ads.b, var1) + " block)");
            ok var10 = this.a.f.E(var1);
            if (this.a.E() && this.a.G() != null) {
               lf var11 = this.a.G().ap().a(this.a.h.aK());
               if (var11 != null) {
                  ok var12 = this.a.G().getDifficultyAsync(var11.o, new cj(var11));
                  if (var12 != null) {
                     var10 = var12;
                  }
               }
            }

            var8.add(String.format("Local Difficulty: %.2f (Day %d)", var10.b(), this.a.f.L() / 24000L));
         }

         if (this.a.o != null && this.a.o.a()) {
            var8.add("Shader: " + this.a.o.f().b());
         }

         if (this.a.s != null && this.a.s.a == auh.a.b && this.a.s.a() != null) {
            cj var16 = this.a.s.a();
            var8.add(String.format("Looking at: %d %d %d", var16.n(), var16.o(), var16.p()));
         }

         return var8;
      }
   }

   protected List<String> c() {
      long var1 = Runtime.getRuntime().maxMemory();
      long var3 = Runtime.getRuntime().totalMemory();
      long var5 = Runtime.getRuntime().freeMemory();
      long var7 = var3 - var5;
      ArrayList var9 = Lists.newArrayList(
         new String[]{
            String.format("Java: %s %dbit", System.getProperty("java.version"), this.a.U() ? 64 : 32),
            String.format("Mem: % 2d%% %03d/%03dMB", var7 * 100L / var1, a(var7), a(var1)),
            String.format("Allocated: % 2d%% %03dMB", var3 * 100L / var1, a(var3)),
            "",
            String.format("CPU: %s", bqs.j()),
            "",
            String.format("Display: %dx%d (%s)", Display.getWidth(), Display.getHeight(), GL11.glGetString(7936)),
            GL11.glGetString(7937),
            GL11.glGetString(7938)
         }
      );
      long var10 = NativeMemory.getBufferAllocated();
      long var12 = NativeMemory.getBufferMaximum();
      String var14 = "Native: " + a(var10) + "/" + a(var12) + "MB";
      var9.add(4, var14);
      boolean var15 = false;
      if (var15) {
         var9.set(5, "GC: " + a(db.jQ.bAj()) + "MB / " + db.jQ.bAk());
      } else {
         var9.set(5, "GC: " + MemoryMonitor.getAllocationRateMb() + "MB/s");
      }

      if (this.d()) {
         return var9;
      } else {
         if (this.a.s != null && this.a.s.a == auh.a.b && this.a.s.a() != null) {
            cj var16 = this.a.s.a();
            alz var17 = this.a.f.p(var16);
            if (this.a.f.G() != adr.g) {
               var17 = var17.c().a(var17, this.a.f, var16);
            }

            var9.add("");
            var9.add(String.valueOf(afh.c.c(var17.c())));
            UnmodifiableIterator var18 = var17.b().entrySet().iterator();

            while (var18.hasNext()) {
               Entry var19 = (Entry)var18.next();
               Object var20 = ((Comparable)var19.getValue()).toString();
               if (var19.getValue() == Boolean.TRUE) {
                  var20 = a.k + var20;
               } else if (var19.getValue() == Boolean.FALSE) {
                  var20 = a.m + var20;
               }

               var9.add(((amo)var19.getKey()).a() + ": " + var20);
            }
         }

         return var9;
      }
   }

   private void e() {
   }

   private int c(int var1, int var2, int var3, int var4) {
      return var1 < var3 ? this.a(-16711936, -256, (float)var1 / var3) : this.a(-256, -65536, (float)(var1 - var3) / (var4 - var3));
   }

   private int a(int var1, int var2, float var3) {
      int var4 = var1 >> 24 & 0xFF;
      int var5 = var1 >> 16 & 0xFF;
      int var6 = var1 >> 8 & 0xFF;
      int var7 = var1 & 0xFF;
      int var8 = var2 >> 24 & 0xFF;
      int var9 = var2 >> 16 & 0xFF;
      int var10 = var2 >> 8 & 0xFF;
      int var11 = var2 & 0xFF;
      int var12 = ns.a((int)(var4 + (var8 - var4) * var3), 0, 255);
      int var13 = ns.a((int)(var5 + (var9 - var5) * var3), 0, 255);
      int var14 = ns.a((int)(var6 + (var10 - var6) * var3), 0, 255);
      int var15 = ns.a((int)(var7 + (var11 - var7) * var3), 0, 255);
      return var12 << 24 | var13 << 16 | var14 << 8 | var15;
   }

   private static long a(long var0) {
      return var0 / 1024L / 1024L;
   }
}
