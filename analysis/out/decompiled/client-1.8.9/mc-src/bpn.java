import com.mojang.authlib.GameProfile;
import java.net.SocketAddress;

public class bpn extends lx {
   private dn f;

   public bpn(bpo var1) {
      super(☃);
      this.a(10);
   }

   @Override
   protected void b(lf var1) {
      if (☃.e_().equals(this.b().S())) {
         this.f = new dn();
         ☃.e(this.f);
      }

      super.b(☃);
   }

   @Override
   public String a(SocketAddress var1, GameProfile var2) {
      return ☃.getName().equalsIgnoreCase(this.b().S()) && this.a(☃.getName()) != null ? "That name is already taken." : super.a(☃, ☃);
   }

   public bpo b() {
      return (bpo)super.c();
   }

   @Override
   public dn t() {
      return this.f;
   }
}
