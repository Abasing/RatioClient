import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Stack;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ed {
   private static final Logger a = LogManager.getLogger();
   private static final Pattern b = Pattern.compile("\\[[-+\\d|,\\s]+\\]");

   public static dn a(String var0) throws ec {
      snowman = snowman.trim();
      if (!snowman.startsWith("{")) {
         throw new ec("Invalid tag encountered, expected '{' as first char.");
      } else if (b(snowman) != 1) {
         throw new ec("Encountered multiple top tags, only one expected");
      } else {
         return (dn)a("tag", snowman).a();
      }
   }

   static int b(String var0) throws ec {
      int snowman = 0;
      boolean snowmanx = false;
      Stack<Character> snowmanxx = new Stack<>();

      for (int snowmanxxx = 0; snowmanxxx < snowman.length(); snowmanxxx++) {
         char snowmanxxxx = snowman.charAt(snowmanxxx);
         if (snowmanxxxx == '"') {
            if (b(snowman, snowmanxxx)) {
               if (!snowmanx) {
                  throw new ec("Illegal use of \\\": " + snowman);
               }
            } else {
               snowmanx = !snowmanx;
            }
         } else if (!snowmanx) {
            if (snowmanxxxx != '{' && snowmanxxxx != '[') {
               if (snowmanxxxx == '}' && (snowmanxx.isEmpty() || snowmanxx.pop() != '{')) {
                  throw new ec("Unbalanced curly brackets {}: " + snowman);
               }

               if (snowmanxxxx == ']' && (snowmanxx.isEmpty() || snowmanxx.pop() != '[')) {
                  throw new ec("Unbalanced square brackets []: " + snowman);
               }
            } else {
               if (snowmanxx.isEmpty()) {
                  snowman++;
               }

               snowmanxx.push(snowmanxxxx);
            }
         }
      }

      if (snowmanx) {
         throw new ec("Unbalanced quotation: " + snowman);
      } else if (!snowmanxx.isEmpty()) {
         throw new ec("Unbalanced brackets: " + snowman);
      } else {
         if (snowman == 0 && !snowman.isEmpty()) {
            snowman = 1;
         }

         return snowman;
      }
   }

   static ed.a a(String... var0) throws ec {
      return a(snowman[0], snowman[1]);
   }

   static ed.a a(String var0, String var1) throws ec {
      snowman = snowman.trim();
      if (snowman.startsWith("{")) {
         snowman = snowman.substring(1, snowman.length() - 1);
         ed.b snowman = new ed.b(snowman);

         while (snowman.length() > 0) {
            String snowmanx = b(snowman, true);
            if (snowmanx.length() > 0) {
               boolean snowmanxx = false;
               snowman.b.add(a(snowmanx, snowmanxx));
            }

            if (snowman.length() < snowmanx.length() + 1) {
               break;
            }

            char snowmanxx = snowman.charAt(snowmanx.length());
            if (snowmanxx != ',' && snowmanxx != '{' && snowmanxx != '}' && snowmanxx != '[' && snowmanxx != ']') {
               throw new ec("Unexpected token '" + snowmanxx + "' at: " + snowman.substring(snowmanx.length()));
            }

            snowman = snowman.substring(snowmanx.length() + 1);
         }

         return snowman;
      } else if (snowman.startsWith("[") && !b.matcher(snowman).matches()) {
         snowman = snowman.substring(1, snowman.length() - 1);
         ed.c snowman = new ed.c(snowman);

         while (snowman.length() > 0) {
            String snowmanxx = b(snowman, false);
            if (snowmanxx.length() > 0) {
               boolean snowmanxxx = true;
               snowman.b.add(a(snowmanxx, snowmanxxx));
            }

            if (snowman.length() < snowmanxx.length() + 1) {
               break;
            }

            char snowmanxxx = snowman.charAt(snowmanxx.length());
            if (snowmanxxx != ',' && snowmanxxx != '{' && snowmanxxx != '}' && snowmanxxx != '[' && snowmanxxx != ']') {
               throw new ec("Unexpected token '" + snowmanxxx + "' at: " + snowman.substring(snowmanxx.length()));
            }

            snowman = snowman.substring(snowmanxx.length() + 1);
         }

         return snowman;
      } else {
         return new ed.d(snowman, snowman);
      }
   }

   private static ed.a a(String var0, boolean var1) throws ec {
      String snowman = c(snowman, snowman);
      String snowmanx = d(snowman, snowman);
      return a(snowman, snowmanx);
   }

   private static String b(String var0, boolean var1) throws ec {
      int snowman = a(snowman, ':');
      int snowmanx = a(snowman, ',');
      if (snowman) {
         if (snowman == -1) {
            throw new ec("Unable to locate name/value separator for string: " + snowman);
         }

         if (snowmanx != -1 && snowmanx < snowman) {
            throw new ec("Name error at: " + snowman);
         }
      } else if (snowman == -1 || snowman > snowmanx) {
         snowman = -1;
      }

      return a(snowman, snowman);
   }

   private static String a(String var0, int var1) throws ec {
      Stack<Character> snowman = new Stack<>();
      int snowmanx = snowman + 1;
      boolean snowmanxx = false;
      boolean snowmanxxx = false;
      boolean snowmanxxxx = false;

      for (int snowmanxxxxx = 0; snowmanx < snowman.length(); snowmanx++) {
         char snowmanxxxxxx = snowman.charAt(snowmanx);
         if (snowmanxxxxxx == '"') {
            if (b(snowman, snowmanx)) {
               if (!snowmanxx) {
                  throw new ec("Illegal use of \\\": " + snowman);
               }
            } else {
               snowmanxx = !snowmanxx;
               if (snowmanxx && !snowmanxxxx) {
                  snowmanxxx = true;
               }

               if (!snowmanxx) {
                  snowmanxxxxx = snowmanx;
               }
            }
         } else if (!snowmanxx) {
            if (snowmanxxxxxx != '{' && snowmanxxxxxx != '[') {
               if (snowmanxxxxxx == '}' && (snowman.isEmpty() || snowman.pop() != '{')) {
                  throw new ec("Unbalanced curly brackets {}: " + snowman);
               }

               if (snowmanxxxxxx == ']' && (snowman.isEmpty() || snowman.pop() != '[')) {
                  throw new ec("Unbalanced square brackets []: " + snowman);
               }

               if (snowmanxxxxxx == ',' && snowman.isEmpty()) {
                  return snowman.substring(0, snowmanx);
               }
            } else {
               snowman.push(snowmanxxxxxx);
            }
         }

         if (!Character.isWhitespace(snowmanxxxxxx)) {
            if (!snowmanxx && snowmanxxx && snowmanxxxxx != snowmanx) {
               return snowman.substring(0, snowmanxxxxx + 1);
            }

            snowmanxxxx = true;
         }
      }

      return snowman.substring(0, snowmanx);
   }

   private static String c(String var0, boolean var1) throws ec {
      if (snowman) {
         snowman = snowman.trim();
         if (snowman.startsWith("{") || snowman.startsWith("[")) {
            return "";
         }
      }

      int snowman = a(snowman, ':');
      if (snowman != -1) {
         return snowman.substring(0, snowman).trim();
      } else if (snowman) {
         return "";
      } else {
         throw new ec("Unable to locate name/value separator for string: " + snowman);
      }
   }

   private static String d(String var0, boolean var1) throws ec {
      if (snowman) {
         snowman = snowman.trim();
         if (snowman.startsWith("{") || snowman.startsWith("[")) {
            return snowman;
         }
      }

      int snowman = a(snowman, ':');
      if (snowman != -1) {
         return snowman.substring(snowman + 1).trim();
      } else if (snowman) {
         return snowman;
      } else {
         throw new ec("Unable to locate name/value separator for string: " + snowman);
      }
   }

   private static int a(String var0, char var1) {
      int snowman = 0;

      for (boolean snowmanx = true; snowman < snowman.length(); snowman++) {
         char snowmanxx = snowman.charAt(snowman);
         if (snowmanxx == '"') {
            if (!b(snowman, snowman)) {
               snowmanx = !snowmanx;
            }
         } else if (snowmanx) {
            if (snowmanxx == snowman) {
               return snowman;
            }

            if (snowmanxx == '{' || snowmanxx == '[') {
               return -1;
            }
         }
      }

      return -1;
   }

   private static boolean b(String var0, int var1) {
      return snowman > 0 && snowman.charAt(snowman - 1) == '\\' && !b(snowman, snowman - 1);
   }

   abstract static class a {
      protected String a;

      public abstract eb a() throws ec;
   }

   static class b extends ed.a {
      protected List<ed.a> b = Lists.newArrayList();

      public b(String var1) {
         this.a = snowman;
      }

      @Override
      public eb a() throws ec {
         dn snowman = new dn();

         for (ed.a snowmanx : this.b) {
            snowman.a(snowmanx.a, snowmanx.a());
         }

         return snowman;
      }
   }

   static class c extends ed.a {
      protected List<ed.a> b = Lists.newArrayList();

      public c(String var1) {
         this.a = snowman;
      }

      @Override
      public eb a() throws ec {
         du snowman = new du();

         for (ed.a snowmanx : this.b) {
            snowman.a(snowmanx.a());
         }

         return snowman;
      }
   }

   static class d extends ed.a {
      private static final Pattern c = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+[d|D]");
      private static final Pattern d = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+[f|F]");
      private static final Pattern e = Pattern.compile("[-+]?[0-9]+[b|B]");
      private static final Pattern f = Pattern.compile("[-+]?[0-9]+[l|L]");
      private static final Pattern g = Pattern.compile("[-+]?[0-9]+[s|S]");
      private static final Pattern h = Pattern.compile("[-+]?[0-9]+");
      private static final Pattern i = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+");
      private static final Splitter j = Splitter.on(',').omitEmptyStrings();
      protected String b;

      public d(String var1, String var2) {
         this.a = snowman;
         this.b = snowman;
      }

      @Override
      public eb a() throws ec {
         try {
            if (c.matcher(this.b).matches()) {
               return new dp(Double.parseDouble(this.b.substring(0, this.b.length() - 1)));
            }

            if (d.matcher(this.b).matches()) {
               return new dr(Float.parseFloat(this.b.substring(0, this.b.length() - 1)));
            }

            if (e.matcher(this.b).matches()) {
               return new dm(Byte.parseByte(this.b.substring(0, this.b.length() - 1)));
            }

            if (f.matcher(this.b).matches()) {
               return new dv(Long.parseLong(this.b.substring(0, this.b.length() - 1)));
            }

            if (g.matcher(this.b).matches()) {
               return new dz(Short.parseShort(this.b.substring(0, this.b.length() - 1)));
            }

            if (h.matcher(this.b).matches()) {
               return new dt(Integer.parseInt(this.b));
            }

            if (i.matcher(this.b).matches()) {
               return new dp(Double.parseDouble(this.b));
            }

            if (this.b.equalsIgnoreCase("true") || this.b.equalsIgnoreCase("false")) {
               return new dm((byte)(Boolean.parseBoolean(this.b) ? 1 : 0));
            }
         } catch (NumberFormatException var6) {
            this.b = this.b.replaceAll("\\\\\"", "\"");
            return new ea(this.b);
         }

         if (this.b.startsWith("[") && this.b.endsWith("]")) {
            String snowman = this.b.substring(1, this.b.length() - 1);
            String[] snowmanx = (String[])Iterables.toArray(j.split(snowman), String.class);

            try {
               int[] snowmanxx = new int[snowmanx.length];

               for (int snowmanxxx = 0; snowmanxxx < snowmanx.length; snowmanxxx++) {
                  snowmanxx[snowmanxxx] = Integer.parseInt(snowmanx[snowmanxxx].trim());
               }

               return new ds(snowmanxx);
            } catch (NumberFormatException var5) {
               return new ea(this.b);
            }
         } else {
            if (this.b.startsWith("\"") && this.b.endsWith("\"")) {
               this.b = this.b.substring(1, this.b.length() - 1);
            }

            this.b = this.b.replaceAll("\\\\\"", "\"");
            StringBuilder snowman = new StringBuilder();

            for (int snowmanx = 0; snowmanx < this.b.length(); snowmanx++) {
               if (snowmanx < this.b.length() - 1 && this.b.charAt(snowmanx) == '\\' && this.b.charAt(snowmanx + 1) == '\\') {
                  snowman.append('\\');
                  snowmanx++;
               } else {
                  snowman.append(this.b.charAt(snowmanx));
               }
            }

            return new ea(snowman.toString());
         }
      }
   }
}
