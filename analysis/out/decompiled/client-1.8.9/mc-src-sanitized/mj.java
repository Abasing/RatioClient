import net.minecraft.server.MinecraftServer;

public class mj implements m {
   private static final mj a = new mj();
   private StringBuffer b = new StringBuffer();

   @Override
   public String e_() {
      return "Rcon";
   }

   @Override
   public eu f_() {
      return new fa(this.e_());
   }

   @Override
   public void a(eu var1) {
      this.b.append(snowman.c());
   }

   @Override
   public boolean a(int var1, String var2) {
      return true;
   }

   @Override
   public cj c() {
      return new cj(0, 0, 0);
   }

   @Override
   public aui d() {
      return new aui(0.0, 0.0, 0.0);
   }

   @Override
   public adm e() {
      return MinecraftServer.N().e();
   }

   @Override
   public pk f() {
      return null;
   }

   @Override
   public boolean u_() {
      return true;
   }

   @Override
   public void a(n.a var1, int var2) {
   }
}
