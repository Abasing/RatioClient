public class ow {
   public static ow a = new ow("inFire").n();
   public static ow b = new ow("lightningBolt");
   public static ow c = new ow("onFire").k().n();
   public static ow d = new ow("lava").n();
   public static ow e = new ow("inWall").k();
   public static ow f = new ow("drown").k();
   public static ow g = new ow("starve").k().m();
   public static ow h = new ow("cactus");
   public static ow i = new ow("fall").k();
   public static ow j = new ow("outOfWorld").k().l();
   public static ow k = new ow("generic").k();
   public static ow l = new ow("magic").k().t();
   public static ow m = new ow("wither").k();
   public static ow n = new ow("anvil");
   public static ow o = new ow("fallingBlock");
   private boolean q;
   private boolean r;
   private boolean s;
   private float t = 0.3F;
   private boolean u;
   private boolean v;
   private boolean w;
   private boolean x;
   private boolean y;
   public String p;

   public static ow a(pr var0) {
      return new ox("mob", snowman);
   }

   public static ow a(wn var0) {
      return new ox("player", snowman);
   }

   public static ow a(wq var0, pk var1) {
      return new oy("arrow", snowman, snowman).b();
   }

   public static ow a(ws var0, pk var1) {
      return snowman == null ? new oy("onFire", snowman, snowman).n().b() : new oy("fireball", snowman, snowman).n().b();
   }

   public static ow a(pk var0, pk var1) {
      return new oy("thrown", snowman, snowman).b();
   }

   public static ow b(pk var0, pk var1) {
      return new oy("indirectMagic", snowman, snowman).k().t();
   }

   public static ow a(pk var0) {
      return new ox("thorns", snowman).v().t();
   }

   public static ow a(adi var0) {
      return snowman != null && snowman.c() != null ? new ox("explosion.player", snowman.c()).q().d() : new ow("explosion").q().d();
   }

   public boolean a() {
      return this.v;
   }

   public ow b() {
      this.v = true;
      return this;
   }

   public boolean c() {
      return this.y;
   }

   public ow d() {
      this.y = true;
      return this;
   }

   public boolean e() {
      return this.q;
   }

   public float f() {
      return this.t;
   }

   public boolean g() {
      return this.r;
   }

   public boolean h() {
      return this.s;
   }

   protected ow(String var1) {
      this.p = snowman;
   }

   public pk i() {
      return this.j();
   }

   public pk j() {
      return null;
   }

   protected ow k() {
      this.q = true;
      this.t = 0.0F;
      return this;
   }

   protected ow l() {
      this.r = true;
      return this;
   }

   protected ow m() {
      this.s = true;
      this.t = 0.0F;
      return this;
   }

   protected ow n() {
      this.u = true;
      return this;
   }

   public eu b(pr var1) {
      pr snowman = snowman.bt();
      String snowmanx = "death.attack." + this.p;
      String snowmanxx = snowmanx + ".player";
      return snowman != null && di.c(snowmanxx) ? new fb(snowmanxx, snowman.f_(), snowman.f_()) : new fb(snowmanx, snowman.f_());
   }

   public boolean o() {
      return this.u;
   }

   public String p() {
      return this.p;
   }

   public ow q() {
      this.w = true;
      return this;
   }

   public boolean r() {
      return this.w;
   }

   public boolean s() {
      return this.x;
   }

   public ow t() {
      this.x = true;
      return this;
   }

   public boolean u() {
      pk snowman = this.j();
      return snowman instanceof wn && ((wn)snowman).bA.d;
   }
}
