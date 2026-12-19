import com.google.common.base.Predicate;

public final class po {
   public static final Predicate<pk> a = new Predicate<pk>() {
      public boolean a(pk var1) {
         return snowman.ai();
      }
   };
   public static final Predicate<pk> b = new Predicate<pk>() {
      public boolean a(pk var1) {
         return snowman.ai() && snowman.l == null && snowman.m == null;
      }
   };
   public static final Predicate<pk> c = new Predicate<pk>() {
      public boolean a(pk var1) {
         return snowman instanceof og && snowman.ai();
      }
   };
   public static final Predicate<pk> d = new Predicate<pk>() {
      public boolean a(pk var1) {
         return !(snowman instanceof wn) || !((wn)snowman).v();
      }
   };

   public static class a implements Predicate<pk> {
      private final zx a;

      public a(zx var1) {
         this.a = snowman;
      }

      public boolean a(pk var1) {
         if (!snowman.ai()) {
            return false;
         } else if (!(snowman instanceof pr)) {
            return false;
         } else {
            pr snowman = (pr)snowman;
            if (snowman.p(ps.c(this.a)) != null) {
               return false;
            } else if (snowman instanceof ps) {
               return ((ps)snowman).bY();
            } else {
               return snowman instanceof um ? true : snowman instanceof wn;
            }
         }
      }
   }
}
