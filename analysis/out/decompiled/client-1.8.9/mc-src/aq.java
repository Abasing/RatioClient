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
      if (☃.length < 2) {
         throw new cf("commands.tellraw.usage");
      } else {
         wn ☃ = a(☃, ☃[0]);
         String ☃x = a(☃, 1);

         try {
            eu ☃xx = eu.a.a(☃x);
            ☃.a(ev.a(☃, ☃xx, ☃));
         } catch (JsonParseException var7) {
            Throwable ☃xxx = ExceptionUtils.getRootCause(var7);
            throw new cc("commands.tellraw.jsonException", ☃xxx == null ? "" : ☃xxx.getMessage());
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length == 1 ? a(☃, MinecraftServer.N().K()) : null;
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃ == 0;
   }
}
