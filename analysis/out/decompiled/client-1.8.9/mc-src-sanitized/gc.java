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
      this(snowman, snowman, snowman, 0);
   }

   public gc(int var1, String var2, eu var3, int var4) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
   }

   public gc(int var1, String var2, eu var3, int var4, int var5) {
      this(snowman, snowman, snowman, snowman);
      this.e = snowman;
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readUnsignedByte();
      this.b = snowman.c(32);
      this.c = snowman.d();
      this.d = snowman.readUnsignedByte();
      if (this.b.equals("EntityHorse")) {
         this.e = snowman.readInt();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeByte(this.a);
      snowman.a(this.b);
      snowman.a(this.c);
      snowman.writeByte(this.d);
      if (this.b.equals("EntityHorse")) {
         snowman.writeInt(this.e);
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
