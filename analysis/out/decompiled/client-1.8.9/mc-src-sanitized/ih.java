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
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.c(7);
      this.b = snowman.readByte();
      this.c = wn.b.a(snowman.readByte());
      this.d = snowman.readBoolean();
      this.e = snowman.readUnsignedByte();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      snowman.writeByte(this.b);
      snowman.writeByte(this.c.a());
      snowman.writeBoolean(this.d);
      snowman.writeByte(this.e);
   }

   public void a(ic var1) {
      snowman.a(this);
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
