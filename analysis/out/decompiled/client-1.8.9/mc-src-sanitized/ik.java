import java.io.IOException;

public class ik implements ff<ic> {
   private int a;
   private int b;
   private int c;
   private short d;
   private zx e;
   private int f;

   public ik() {
   }

   public ik(int var1, int var2, int var3, int var4, zx var5, short var6) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.e = snowman != null ? snowman.k() : null;
      this.d = snowman;
      this.f = snowman;
   }

   public void a(ic var1) {
      snowman.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readByte();
      this.b = snowman.readShort();
      this.c = snowman.readByte();
      this.d = snowman.readShort();
      this.f = snowman.readByte();
      this.e = snowman.i();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeByte(this.a);
      snowman.writeShort(this.b);
      snowman.writeByte(this.c);
      snowman.writeShort(this.d);
      snowman.writeByte(this.f);
      snowman.a(this.e);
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

   public short d() {
      return this.d;
   }

   public zx e() {
      return this.e;
   }

   public int f() {
      return this.f;
   }
}
