public abstract class bhd<T extends akw> {
   protected static final jy[] a = new jy[]{
      new jy("textures/blocks/destroy_stage_0.png"),
      new jy("textures/blocks/destroy_stage_1.png"),
      new jy("textures/blocks/destroy_stage_2.png"),
      new jy("textures/blocks/destroy_stage_3.png"),
      new jy("textures/blocks/destroy_stage_4.png"),
      new jy("textures/blocks/destroy_stage_5.png"),
      new jy("textures/blocks/destroy_stage_6.png"),
      new jy("textures/blocks/destroy_stage_7.png"),
      new jy("textures/blocks/destroy_stage_8.png"),
      new jy("textures/blocks/destroy_stage_9.png")
   };
   protected bhc b;

   public abstract void a(T var1, double var2, double var4, double var6, float var8, int var9);

   protected void a(jy var1) {
      bmj snowman = this.b.e;
      if (snowman != null) {
         snowman.a(snowman);
      }
   }

   protected adm b() {
      return this.b.f;
   }

   public void a(bhc var1) {
      this.b = snowman;
   }

   public avn c() {
      return this.b.a();
   }

   public boolean a() {
      return false;
   }
}
