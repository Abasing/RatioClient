import com.google.common.base.Function;

public class aae extends yo {
   protected final afh b;
   protected final Function<zx, String> c;

   public aae(afh var1, afh var2, Function<zx, String> var3) {
      super(snowman);
      this.b = snowman;
      this.c = snowman;
      this.d(0);
      this.a(true);
   }

   public aae(afh var1, afh var2, final String[] var3) {
      this(snowman, snowman, new Function<zx, String>() {
         public String a(zx var1) {
            int snowman = snowman.i();
            if (snowman < 0 || snowman >= snowman.length) {
               snowman = 0;
            }

            return snowman[snowman];
         }
      });
   }

   @Override
   public int a(int var1) {
      return snowman;
   }

   @Override
   public String e_(zx var1) {
      return super.a() + "." + (String)this.c.apply(snowman);
   }
}
