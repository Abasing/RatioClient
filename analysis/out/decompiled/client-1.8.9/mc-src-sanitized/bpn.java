import com.mojang.authlib.GameProfile;
import java.net.SocketAddress;

public class bpn extends lx {
   private dn f;

   public bpn(bpo var1) {
      super(snowman);
      this.a(10);
   }

   @Override
   protected void b(lf var1) {
      if (snowman.e_().equals(this.b().S())) {
         this.f = new dn();
         snowman.e(this.f);
      }

      super.b(snowman);
   }

   @Override
   public String a(SocketAddress var1, GameProfile var2) {
      return snowman.getName().equalsIgnoreCase(this.b().S()) && this.a(snowman.getName()) != null ? "That name is already taken." : super.a(snowman, snowman);
   }

   public bpo b() {
      return (bpo)super.c();
   }

   @Override
   public dn t() {
      return this.f;
   }
}
