import java.io.IOException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.SecretKey;

public class jm implements ff<jk> {
   private byte[] a = new byte[0];
   private byte[] b = new byte[0];

   public jm() {
   }

   public jm(SecretKey var1, PublicKey var2, byte[] var3) {
      this.a = ng.a(☃, ☃.getEncoded());
      this.b = ng.a(☃, ☃);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.a();
      this.b = ☃.a();
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.a(this.a);
      ☃.a(this.b);
   }

   public void a(jk var1) {
      ☃.a(this);
   }

   public SecretKey a(PrivateKey var1) {
      return ng.a(☃, this.a);
   }

   public byte[] b(PrivateKey var1) {
      return ☃ == null ? this.b : ng.b(☃, this.b);
   }
}
