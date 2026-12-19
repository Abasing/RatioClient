import java.io.IOException;

public class it implements ff<ic> {
   private float a;
   private float b;
   private boolean c;
   private boolean d;

   public it() {
   }

   public it(float var1, float var2, boolean var3, boolean var4) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.readFloat();
      this.b = ☃.readFloat();
      byte ☃ = ☃.readByte();
      this.c = (☃ & 1) > 0;
      this.d = (☃ & 2) > 0;
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeFloat(this.a);
      ☃.writeFloat(this.b);
      byte ☃ = 0;
      if (this.c) {
         ☃ = (byte)(☃ | 1);
      }

      if (this.d) {
         ☃ = (byte)(☃ | 2);
      }

      ☃.writeByte(☃);
   }

   public void a(ic var1) {
      ☃.a(this);
   }

   public float a() {
      return this.a;
   }

   public float b() {
      return this.b;
   }

   public boolean c() {
      return this.c;
   }

   public boolean d() {
      return this.d;
   }
}
