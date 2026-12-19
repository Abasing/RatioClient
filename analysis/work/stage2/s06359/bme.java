import java.io.FileNotFoundException;
import java.io.StreamCorruptedException;
import net.badlion.clientcommon.util.aT;
import net.optifine.EmissiveTextures;
import net.optifine.shaders.ShadersTex;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bme extends bly {
   private static final Logger g = LogManager.getLogger();
   protected final jy f;
   public jy locationEmissive;
   public boolean isEmissive;

   public bme(jy var1) {
      this.f = var1;
   }

   public void a(bni var1) {
      this.c();
      bnh var2 = var1.getResourceImage(this.f);
      int[] var3 = null;
      int var4 = 0;
      int var5 = 0;

      try {
         aT var6 = var2.readImageData();
         var4 = var6.getWidth();
         var5 = var6.getHeight();
         var3 = var6.bBL();
      } catch (FileNotFoundException var10) {
      }

      if (var3 == null) {
         throw new StreamCorruptedException();
      } else {
         boolean var11 = false;
         boolean var7 = false;
         if (var2.c()) {
            try {
               bon var8 = (bon)var2.a("texture");
               if (var8 != null) {
                  var11 = var8.a();
                  var7 = var8.b();
               }
            } catch (RuntimeException var9) {
               g.warn("Failed reading metadata of: " + this.f, var9);
            }
         }

         if (Config.isShaders()) {
            this.b();
            int[] var12 = ShadersTex.getIntArray(var4 * var5 * 3);
            System.arraycopy(var3, 0, var12, 0, var3.length);
            ShadersTex.loadNSMap(var1, this.f, var4, var5, var12);
            ShadersTex.setupTexture(this.getMultiTexID(), var12, var4, var5, var11, var7);
            ShadersTex.intArray = null;
         } else {
            bml.uploadTextureImageAllocate(this.b(), var3, var4, var5, var11, var7);
         }

         if (EmissiveTextures.isActive()) {
            EmissiveTextures.loadTexture(this.f, this);
         }
      }
   }
}
