import java.io.IOException;

public class ih implements ff<ic> {
   private String a;
   private int b;
   private wn.b c;
   private boolean d;
   private int e;

   public ih() {
   }

   public ih(String var1, int var2, wn.b var3, boolean var4, int var5) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
      this.e = ☃;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.c(7);
      this.b = ☃.readByte();
      this.c = wn.b.a(☃.readByte());
      this.d = ☃.readBoolean();
      this.e = ☃.readUnsignedByte();
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.a(this.a);
      ☃.writeByte(this.b);
      ☃.writeByte(this.c.a());
      ☃.writeBoolean(this.d);
      ☃.writeByte(this.e);
   }

   public void a(ic var1) {
      ☃.a(this);
   }

   public String a() {
      return this.a;
   }

   public wn.b c() {
      return this.c;
   }

   public boolean d() {
      return this.d;
   }

   public int e() {
      return this.e;
   }
}
