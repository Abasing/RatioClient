import java.io.IOException;

public class ib implements ff<fj> {
   private int a;
   private byte b;
   private byte c;
   private int d;
   private byte e;

   public ib() {
   }

   public ib(int var1, pf var2) {
      this.a = snowman;
      this.b = (byte)(snowman.a() & 0xFF);
      this.c = (byte)(snowman.c() & 0xFF);
      if (snowman.b() > 32767) {
         this.d = 32767;
      } else {
         this.d = snowman.b();
      }

      this.e = (byte)(snowman.f() ? 1 : 0);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.e();
      this.b = snowman.readByte();
      this.c = snowman.readByte();
      this.d = snowman.e();
      this.e = snowman.readByte();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.b(this.a);
      snowman.writeByte(this.b);
      snowman.writeByte(this.c);
      snowman.b(this.d);
      snowman.writeByte(this.e);
   }

   public boolean a() {
      return this.d == 32767;
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public int b() {
      return this.a;
   }

   public byte c() {
      return this.b;
   }

   public byte d() {
      return this.c;
   }

   public int e() {
      return this.d;
   }

   public boolean f() {
      return this.e != 0;
   }
}
