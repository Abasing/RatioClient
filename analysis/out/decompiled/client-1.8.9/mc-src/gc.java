import java.io.IOException;

public class gc implements ff<fj> {
   private int a;
   private String b;
   private eu c;
   private int d;
   private int e;

   public gc() {
   }

   public gc(int var1, String var2, eu var3) {
      this(☃, ☃, ☃, 0);
   }

   public gc(int var1, String var2, eu var3, int var4) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
   }

   public gc(int var1, String var2, eu var3, int var4, int var5) {
      this(☃, ☃, ☃, ☃);
      this.e = ☃;
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.readUnsignedByte();
      this.b = ☃.c(32);
      this.c = ☃.d();
      this.d = ☃.readUnsignedByte();
      if (this.b.equals("EntityHorse")) {
         this.e = ☃.readInt();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeByte(this.a);
      ☃.a(this.b);
      ☃.a(this.c);
      ☃.writeByte(this.d);
      if (this.b.equals("EntityHorse")) {
         ☃.writeInt(this.e);
      }
   }

   public int a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }

   public eu c() {
      return this.c;
   }

   public int d() {
      return this.d;
   }

   public int e() {
      return this.e;
   }

   public boolean f() {
      return this.d > 0;
   }
}
