import com.google.common.base.Function;

public class aae extends yo {
   protected final afh b;
   protected final Function<zx, String> c;

   public aae(afh var1, afh var2, Function<zx, String> var3) {
      super(☃);
      this.b = ☃;
      this.c = ☃;
      this.d(0);
      this.a(true);
   }

   public aae(afh var1, afh var2, final String[] var3) {
      this(☃, ☃, new Function<zx, String>() {
         public String a(zx var1) {
            int ☃ = ☃.i();
            if (☃ < 0 || ☃ >= ☃.length) {
               ☃ = 0;
            }

            return ☃[☃];
         }
      });
   }

   @Override
   public int a(int var1) {
      return ☃;
   }

   @Override
   public String e_(zx var1) {
      return super.a() + "." + (String)this.c.apply(☃);
   }
}
