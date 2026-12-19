import java.io.IOException;
import java.util.List;

public class gd implements ff<fj> {
   private int a;
   private zx[] b;

   public gd() {
   }

   public gd(int var1, List<zx> var2) {
      this.a = ☃;
      this.b = new zx[☃.size()];

      for (int ☃ = 0; ☃ < this.b.length; ☃++) {
         zx ☃x = ☃.get(☃);
         this.b[☃] = ☃x == null ? null : ☃x.k();
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.readUnsignedByte();
      int ☃ = ☃.readShort();
      this.b = new zx[☃];

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         this.b[☃x] = ☃.i();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeByte(this.a);
      ☃.writeShort(this.b.length);

      for (zx ☃ : this.b) {
         ☃.a(☃);
      }
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public int a() {
      return this.a;
   }

   public zx[] b() {
      return this.b;
   }
}
