public enum oj {
   a(0, "options.difficulty.peaceful"),
   b(1, "options.difficulty.easy"),
   c(2, "options.difficulty.normal"),
   d(3, "options.difficulty.hard");

   private static final oj[] e = new oj[values().length];
   private final int f;
   private final String g;

   private oj(int var3, String var4) {
      this.f = snowman;
      this.g = snowman;
   }

   public int a() {
      return this.f;
   }

   public static oj a(int var0) {
      return e[snowman % e.length];
   }

   public String b() {
      return this.g;
   }

   static {
      for (oj snowman : values()) {
         e[snowman.f] = snowman;
      }
   }
}
