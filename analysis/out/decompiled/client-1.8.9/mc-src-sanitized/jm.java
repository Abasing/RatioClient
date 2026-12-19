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
      this.a = ng.a(snowman, snowman.getEncoded());
      this.b = ng.a(snowman, snowman);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.a();
      this.b = snowman.a();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      snowman.a(this.b);
   }

   public void a(jk var1) {
      snowman.a(this);
   }

   public SecretKey a(PrivateKey var1) {
      return ng.a(snowman, this.a);
   }

   public byte[] b(PrivateKey var1) {
      return snowman == null ? this.b : ng.b(snowman, this.b);
   }
}
