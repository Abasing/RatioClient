package net.badlion.a;

import java.util.List;

@aBN
public class aIL {
   public List<aIM> data;
   public aIL.a paginator;

   @aBN
   public static class a {
      public aIL.a.a links;
      public aIL.a.b meta;

      @aBN
      public static class a {
         public String first;
         public String last;
         public String prev;
         public String next;
      }

      @aBN
      public static class b {
         public int current_page;
         public int from;
         public int last_page;
         public String path;
         public int per_page;
         public int to;
         public int total;
      }
   }
}
