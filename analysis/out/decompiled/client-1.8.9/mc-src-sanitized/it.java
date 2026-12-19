import java.io.IOException;

public class it implements ff<ic> {
   private float a;
   private float b;
   private boolean c;
   private boolean d;

   public it() {
   }

   public it(float var1, float var2, boolean var3, boolean var4) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readFloat();
      this.b = snowman.readFloat();
      byte snowman = snowman.readByte();
      this.c = (snowman & 1) > 0;
      this.d = (snowman & 2) > 0;
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeFloat(this.a);
      snowman.writeFloat(this.b);
      byte snowman = 0;
      if (this.c) {
         snowman = (byte)(snowman | 1);
      }

      if (this.d) {
         snowman = (byte)(snowman | 2);
      }

      snowman.writeByte(snowman);
   }

   public void a(ic var1) {
      snowman.a(this);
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
