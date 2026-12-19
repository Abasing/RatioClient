package mc;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.Set;
import net.badlion.clientcommon.util.aT;

public interface bnk {
   InputStream a(jy var1);

   boolean b(jy var1);

   Set<String> c();

   <T extends bnw> T a(bny var1, String var2);

   BufferedImage a();

   String b();

   InputStream getInputStreamIfExists(jy var1);

   bgm getBlockDefinitionIfExists(jy var1);

   bgl getModelBlockIfExists(jy var1);

   aT getImageDataIfExists(jy var1);
}
