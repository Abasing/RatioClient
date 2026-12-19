import com.google.gson.JsonParseException;
import java.util.List;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.lang3.exception.ExceptionUtils;

public class aq extends i {
   @Override
   public String c() {
      return "tellraw";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.tellraw.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 2) {
         throw new cf("commands.tellraw.usage");
      } else {
         wn snowman = a(snowman, snowman[0]);
         String snowmanx = a(snowman, 1);

         try {
            eu snowmanxx = eu.a.a(snowmanx);
            snowman.a(ev.a(snowman, snowmanxx, snowman));
         } catch (JsonParseException var7) {
            Throwable snowmanxxx = ExceptionUtils.getRootCause(var7);
            throw new cc("commands.tellraw.jsonException", snowmanxxx == null ? "" : snowmanxxx.getMessage());
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length == 1 ? a(snowman, MinecraftServer.N().K()) : null;
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman == 0;
   }
}
