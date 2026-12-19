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
      ☃ = ☃.trim();
      if (!☃.startsWith("{")) {
         throw new ec("Invalid tag encountered, expected '{' as first char.");
      } else if (b(☃) != 1) {
         throw new ec("Encountered multiple top tags, only one expected");
      } else {
         return (dn)a("tag", ☃).a();
      }
   }

   static int b(String var0) throws ec {
      int ☃ = 0;
      boolean ☃x = false;
      Stack<Character> ☃xx = new Stack<>();

      for (int ☃xxx = 0; ☃xxx < ☃.length(); ☃xxx++) {
         char ☃xxxx = ☃.charAt(☃xxx);
         if (☃xxxx == '"') {
            if (b(☃, ☃xxx)) {
               if (!☃x) {
                  throw new ec("Illegal use of \\\": " + ☃);
               }
            } else {
               ☃x = !☃x;
            }
         } else if (!☃x) {
            if (☃xxxx != '{' && ☃xxxx != '[') {
               if (☃xxxx == '}' && (☃xx.isEmpty() || ☃xx.pop() != '{')) {
                  throw new ec("Unbalanced curly brackets {}: " + ☃);
               }

               if (☃xxxx == ']' && (☃xx.isEmpty() || ☃xx.pop() != '[')) {
                  throw new ec("Unbalanced square brackets []: " + ☃);
               }
            } else {
               if (☃xx.isEmpty()) {
                  ☃++;
               }

               ☃xx.push(☃xxxx);
            }
         }
      }

      if (☃x) {
         throw new ec("Unbalanced quotation: " + ☃);
      } else if (!☃xx.isEmpty()) {
         throw new ec("Unbalanced brackets: " + ☃);
      } else {
         if (☃ == 0 && !☃.isEmpty()) {
            ☃ = 1;
         }

         return ☃;
      }
   }

   static ed.a a(String... var0) throws ec {
      return a(☃[0], ☃[1]);
   }

   static ed.a a(String var0, String var1) throws ec {
      ☃ = ☃.trim();
      if (☃.startsWith("{")) {
         ☃ = ☃.substring(1, ☃.length() - 1);
         ed.b ☃ = new ed.b(☃);

         while (☃.length() > 0) {
            String ☃x = b(☃, true);
            if (☃x.length() > 0) {
               boolean ☃xx = false;
               ☃.b.add(a(☃x, ☃xx));
            }

            if (☃.length() < ☃x.length() + 1) {
               break;
            }

            char ☃xx = ☃.charAt(☃x.length());
            if (☃xx != ',' && ☃xx != '{' && ☃xx != '}' && ☃xx != '[' && ☃xx != ']') {
               throw new ec("Unexpected token '" + ☃xx + "' at: " + ☃.substring(☃x.length()));
            }

            ☃ = ☃.substring(☃x.length() + 1);
         }

         return ☃;
      } else if (☃.startsWith("[") && !b.matcher(☃).matches()) {
         ☃ = ☃.substring(1, ☃.length() - 1);
         ed.c ☃ = new ed.c(☃);

         while (☃.length() > 0) {
            String ☃xx = b(☃, false);
            if (☃xx.length() > 0) {
               boolean ☃xxx = true;
               ☃.b.add(a(☃xx, ☃xxx));
            }

            if (☃.length() < ☃xx.length() + 1) {
               break;
            }

            char ☃xxx = ☃.charAt(☃xx.length());
            if (☃xxx != ',' && ☃xxx != '{' && ☃xxx != '}' && ☃xxx != '[' && ☃xxx != ']') {
               throw new ec("Unexpected token '" + ☃xxx + "' at: " + ☃.substring(☃xx.length()));
            }

            ☃ = ☃.substring(☃xx.length() + 1);
         }

         return ☃;
      } else {
         return new ed.d(☃, ☃);
      }
   }

   private static ed.a a(String var0, boolean var1) throws ec {
      String ☃ = c(☃, ☃);
      String ☃x = d(☃, ☃);
      return a(☃, ☃x);
   }

   private static String b(String var0, boolean var1) throws ec {
      int ☃ = a(☃, ':');
      int ☃x = a(☃, ',');
      if (☃) {
         if (☃ == -1) {
            throw new ec("Unable to locate name/value separator for string: " + ☃);
         }

         if (☃x != -1 && ☃x < ☃) {
            throw new ec("Name error at: " + ☃);
         }
      } else if (☃ == -1 || ☃ > ☃x) {
         ☃ = -1;
      }

      return a(☃, ☃);
   }

   private static String a(String var0, int var1) throws ec {
      Stack<Character> ☃ = new Stack<>();
      int ☃x = ☃ + 1;
      boolean ☃xx = false;
      boolean ☃xxx = false;
      boolean ☃xxxx = false;

      for (int ☃xxxxx = 0; ☃x < ☃.length(); ☃x++) {
         char ☃xxxxxx = ☃.charAt(☃x);
         if (☃xxxxxx == '"') {
            if (b(☃, ☃x)) {
               if (!☃xx) {
                  throw new ec("Illegal use of \\\": " + ☃);
               }
            } else {
               ☃xx = !☃xx;
               if (☃xx && !☃xxxx) {
                  ☃xxx = true;
               }

               if (!☃xx) {
                  ☃xxxxx = ☃x;
               }
            }
         } else if (!☃xx) {
            if (☃xxxxxx != '{' && ☃xxxxxx != '[') {
               if (☃xxxxxx == '}' && (☃.isEmpty() || ☃.pop() != '{')) {
                  throw new ec("Unbalanced curly brackets {}: " + ☃);
               }

               if (☃xxxxxx == ']' && (☃.isEmpty() || ☃.pop() != '[')) {
                  throw new ec("Unbalanced square brackets []: " + ☃);
               }

               if (☃xxxxxx == ',' && ☃.isEmpty()) {
                  return ☃.substring(0, ☃x);
               }
            } else {
               ☃.push(☃xxxxxx);
            }
         }

         if (!Character.isWhitespace(☃xxxxxx)) {
            if (!☃xx && ☃xxx && ☃xxxxx != ☃x) {
               return ☃.substring(0, ☃xxxxx + 1);
            }

            ☃xxxx = true;
         }
      }

      return ☃.substring(0, ☃x);
   }

   private static String c(String var0, boolean var1) throws ec {
      if (☃) {
         ☃ = ☃.trim();
         if (☃.startsWith("{") || ☃.startsWith("[")) {
            return "";
         }
      }

      int ☃ = a(☃, ':');
      if (☃ != -1) {
         return ☃.substring(0, ☃).trim();
      } else if (☃) {
         return "";
      } else {
         throw new ec("Unable to locate name/value separator for string: " + ☃);
      }
   }

   private static String d(String var0, boolean var1) throws ec {
      if (☃) {
         ☃ = ☃.trim();
         if (☃.startsWith("{") || ☃.startsWith("[")) {
            return ☃;
         }
      }

      int ☃ = a(☃, ':');
      if (☃ != -1) {
         return ☃.substring(☃ + 1).trim();
      } else if (☃) {
         return ☃;
      } else {
         throw new ec("Unable to locate name/value separator for string: " + ☃);
      }
   }

   private static int a(String var0, char var1) {
      int ☃ = 0;

      for (boolean ☃x = true; ☃ < ☃.length(); ☃++) {
         char ☃xx = ☃.charAt(☃);
         if (☃xx == '"') {
            if (!b(☃, ☃)) {
               ☃x = !☃x;
            }
         } else if (☃x) {
            if (☃xx == ☃) {
               return ☃;
            }

            if (☃xx == '{' || ☃xx == '[') {
               return -1;
            }
         }
      }

      return -1;
   }

   private static boolean b(String var0, int var1) {
      return ☃ > 0 && ☃.charAt(☃ - 1) == '\\' && !b(☃, ☃ - 1);
   }

   abstract static class a {
      protected String a;

      public abstract eb a() throws ec;
   }

   static class b extends ed.a {
      protected List<ed.a> b = Lists.newArrayList();

      public b(String var1) {
         this.a = ☃;
      }

      @Override
      public eb a() throws ec {
         dn ☃ = new dn();

         for (ed.a ☃x : this.b) {
            ☃.a(☃x.a, ☃x.a());
         }

         return ☃;
      }
   }

   static class c extends ed.a {
      protected List<ed.a> b = Lists.newArrayList();

      public c(String var1) {
         this.a = ☃;
      }

      @Override
      public eb a() throws ec {
         du ☃ = new du();

         for (ed.a ☃x : this.b) {
            ☃.a(☃x.a());
         }

         return ☃;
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
         this.a = ☃;
         this.b = ☃;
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
            String ☃ = this.b.substring(1, this.b.length() - 1);
            String[] ☃x = (String[])Iterables.toArray(j.split(☃), String.class);

            try {
               int[] ☃xx = new int[☃x.length];

               for (int ☃xxx = 0; ☃xxx < ☃x.length; ☃xxx++) {
                  ☃xx[☃xxx] = Integer.parseInt(☃x[☃xxx].trim());
               }

               return new ds(☃xx);
            } catch (NumberFormatException var5) {
               return new ea(this.b);
            }
         } else {
            if (this.b.startsWith("\"") && this.b.endsWith("\"")) {
               this.b = this.b.substring(1, this.b.length() - 1);
            }

            this.b = this.b.replaceAll("\\\\\"", "\"");
            StringBuilder ☃ = new StringBuilder();

            for (int ☃x = 0; ☃x < this.b.length(); ☃x++) {
               if (☃x < this.b.length() - 1 && this.b.charAt(☃x) == '\\' && this.b.charAt(☃x + 1) == '\\') {
                  ☃.append('\\');
                  ☃x++;
               } else {
                  ☃.append(this.b.charAt(☃x));
               }
            }

            return new ea(☃.toString());
         }
      }
   }
}
