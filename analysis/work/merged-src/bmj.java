import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.Mx;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;
import net.optifine.CustomGuis;
import net.optifine.EmissiveTextures;
import net.optifine.RandomEntities;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.ShadersTex;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmj implements bmm, bnj {
   private static final Logger a = LogManager.getLogger();
   public final Map<jy, bmk> b = new ConcurrentHashMap<>();
   private final List<bmm> c = Lists.newArrayList();
   public final Map<String, Integer> d = Maps.newHashMap();
   private bni e;
   private bmk boundTexture;
   private jy boundTextureLocation;

   public bmj(bni var1) {
      this.e = var1;
   }

   public void a(jy var1) {
      if (Config.isRandomEntities()) {
         var1 = RandomEntities.getTextureLocation(var1);
      }

      if (Config.isCustomGuis()) {
         var1 = CustomGuis.getTextureLocation(var1);
      }

      Object var2 = this.b.get(var1);
      if (EmissiveTextures.isActive()) {
         var2 = EmissiveTextures.getEmissiveTexture((bmk)var2, this.b);
      }

      if (var2 == null) {
         var2 = new bme(var1);
         this.a(var1, (bmk)var2);
      }

      if (Config.isShaders()) {
         ShadersTex.bindTexture((bmk)var2);
      } else {
         Mx.awT = var1.a();
         if (!aF.cFR) {
            bml.b(var2.b());
         }
      }

      this.boundTexture = (bmk)var2;
      this.boundTextureLocation = var1;
   }

   public boolean a(jy var1, bmn var2) {
      if (this.a(var1, (bmk)var2)) {
         this.c.add(var2);
         return true;
      } else {
         return false;
      }
   }

   public boolean a(jy var1, bmk var2) {
      boolean var3 = true;

      try {
         var2.a(this.e);
      } catch (IOException var11) {
         a.warn("Failed to load texture: " + var1, var11);
         var2 = bml.a;
         this.b.put(var1, (bmk)var2);
         var3 = false;
      } catch (Throwable var12) {
         if (var12 instanceof OutOfMemoryError) {
            long var5 = Runtime.getRuntime().totalMemory();
            long var7 = Runtime.getRuntime().maxMemory();
            long var9 = Runtime.getRuntime().freeMemory();
            db.jZ = "TextureManager.loadTexture: "
               + var1
               + " (totalMemory: "
               + var5
               + ", maxMemory: "
               + var7
               + ", freeMemory: "
               + var9
               + ")Shaders: "
               + Shaders.getShaderPackName();
         }

         b var13 = b.a(var12, "Registering texture");
         c var6 = var13.a("Resource location being registered");
         var6.a("Resource location", var1);
         var6.a("Texture object class", new bmj$1(this, (bmk)var2));
         throw new e(var13);
      }

      this.b.put(var1, (bmk)var2);
      return var3;
   }

   public bmk b(jy var1) {
      return this.b.get(var1);
   }

   public jy a(String var1, blz var2) {
      if (var1.equals("logo")) {
         var2 = Config.getMojangLogoTexture(var2);
      }

      Integer var3 = this.d.get(var1);
      if (var3 == null) {
         var3 = 1;
      } else {
         var3 = var3 + 1;
      }

      this.d.put(var1, var3);
      jy var4 = new jy(String.format("dynamic/%s_%d", var1, var3));
      this.a(var4, var2);
      return var4;
   }

   public void e() {
      for (bmm var2 : this.c) {
         var2.e();
      }
   }

   public void c(jy var1) {
      bmk var2 = this.b(var1);
      if (var2 != null) {
         this.b.remove(var1);
         bml.a(var2.b());
      }
   }

   public void a(bni var1) {
      Config.dbg("*** Reloading textures ***");
      Config.log("Resource packs: " + Config.getResourcePackNames());
      Iterator var2 = this.b.keySet().iterator();

      while (var2.hasNext()) {
         jy var3 = (jy)var2.next();
         String var4 = var3.a();
         if (var4.startsWith("mcpatcher/") || var4.startsWith("optifine/") || EmissiveTextures.isEmissive(var3)) {
            bmk var5 = this.b.get(var3);
            if (var5 instanceof bly) {
               bly var6 = (bly)var5;
               var6.c();
            }

            var2.remove();
         }
      }

      EmissiveTextures.update();

      for (Entry var8 : new HashSet<>(this.b.entrySet())) {
         this.a((jy)var8.getKey(), (bmk)var8.getValue());
      }
   }

   public void reloadBannerTextures() {
      for (Entry var2 : new HashSet<>(this.b.entrySet())) {
         jy var3 = (jy)var2.getKey();
         bmk var4 = (bmk)var2.getValue();
         if (var4 instanceof bmc) {
            this.a(var3, var4);
         }
      }
   }

   public bmk getBoundTexture() {
      return this.boundTexture;
   }

   public jy getBoundTextureLocation() {
      return this.boundTextureLocation;
   }
}
