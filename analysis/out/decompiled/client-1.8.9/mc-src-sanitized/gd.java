import java.io.IOException;
import java.util.List;

public class gd implements ff<fj> {
   private int a;
   private zx[] b;

   public gd() {
   }

   public gd(int var1, List<zx> var2) {
      this.a = snowman;
      this.b = new zx[snowman.size()];

      for (int snowman = 0; snowman < this.b.length; snowman++) {
         zx snowmanx = snowman.get(snowman);
         this.b[snowman] = snowmanx == null ? null : snowmanx.k();
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readUnsignedByte();
      int snowman = snowman.readShort();
      this.b = new zx[snowman];

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         this.b[snowmanx] = snowman.i();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeByte(this.a);
      snowman.writeShort(this.b.length);

      for (zx snowman : this.b) {
         snowman.a(snowman);
      }
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public int a() {
      return this.a;
   }

   public zx[] b() {
      return this.b;
   }
}
