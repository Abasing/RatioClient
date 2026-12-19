import java.io.IOException;

public class hz implements ff<fj> {
   private int a;
   private int b;
   private int c;
   private int d;
   private byte e;
   private byte f;
   private boolean g;

   public hz() {
   }

   public hz(pk var1) {
      this.a = snowman.F();
      this.b = ns.c(snowman.s * 32.0);
      this.c = ns.c(snowman.t * 32.0);
      this.d = ns.c(snowman.u * 32.0);
      this.e = (byte)(snowman.y * 256.0F / 360.0F);
      this.f = (byte)(snowman.z * 256.0F / 360.0F);
      this.g = snowman.C;
   }

   public hz(int var1, int var2, int var3, int var4, byte var5, byte var6, boolean var7) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
      this.f = snowman;
      this.g = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.e();
      this.b = snowman.readInt();
      this.c = snowman.readInt();
      this.d = snowman.readInt();
      this.e = snowman.readByte();
      this.f = snowman.readByte();
      this.g = snowman.readBoolean();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.b(this.a);
      snowman.writeInt(this.b);
      snowman.writeInt(this.c);
      snowman.writeInt(this.d);
      snowman.writeByte(this.e);
      snowman.writeByte(this.f);
      snowman.writeBoolean(this.g);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public int a() {
      return this.a;
   }

   public int b() {
      return this.b;
   }

   public int c() {
      return this.c;
   }

   public int d() {
      return this.d;
   }

   public byte e() {
      return this.e;
   }

   public byte f() {
      return this.f;
   }

   public boolean g() {
      return this.g;
   }
}
