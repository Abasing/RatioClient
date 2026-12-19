/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Optional;
import java.util.Queue;
import java.util.regex.Pattern;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.asn;

public class asm {
    private static final Pattern bWB = Pattern.compile("[ _,]");
    private static final Pattern bWC = Pattern.compile("[0-9.]");
    private static final Pattern bWD = Pattern.compile("[\\(\\)]");
    private static final Pattern bWE = Pattern.compile("[\\(\\)0-9 _.,kmbtKMBT+\\-*/x^%]");
    private static final HashMap<String, Double> bWF = new HashMap();
    private static final DecimalFormat bWG = (DecimalFormat)DecimalFormat.getInstance(Locale.ROOT).clone();

    public static String aq(double d2) {
        if (XG.F(d2, 0.0, 1.0E-8) || Math.abs(d2) >= 1.0E12) {
            return bWG.format(d2);
        }
        if (XG.F(d2 % 1.0, 0.0, 1.0E-8)) {
            char c2 = DecimalFormatSymbols.getInstance().getDecimalSeparator();
            return String.format("%,f", d2).split("\\" + c2)[0];
        }
        return String.format("%,f", d2).replaceAll("0+$", "");
    }

    public static double jX(String string) {
        try {
            LinkedList<String> linkedList = new LinkedList<String>();
            for (String string2 : string.toLowerCase(Locale.ROOT).split("")) {
                if (bWB.matcher(string2).matches()) continue;
                linkedList.add(string2);
            }
            Queue<d> queue = asm.a(linkedList);
            a a2 = asm.b(queue);
            return a2.baE();
        }
        catch (Exception exception) {
            return Double.NaN;
        }
    }

    public static Optional<Double> jY(String string) {
        String string2 = bWE.matcher(string).replaceAll("");
        if (!string2.isEmpty()) {
            return Optional.empty();
        }
        double d2 = asm.jX(string);
        if (Double.isNaN(d2)) {
            return Optional.empty();
        }
        return Optional.of(d2);
    }

    public static String jZ(String string) {
        Double d2;
        boolean bl2 = (string = string.replaceAll(" ", "")).endsWith("=");
        if (bl2) {
            string = string.substring(0, string.length() - 1);
        }
        if ((d2 = (Double)asm.jY(string).orElse(null)) == null) {
            return "";
        }
        String string2 = asm.aq(d2);
        return (bl2 ? " " : (Object)((Object)WY.GRAY) + " = ") + (Object)((Object)WY.GREEN) + string2;
    }

    private static Queue<d> a(Queue<String> queue) {
        LinkedList<d> linkedList = new LinkedList<d>();
        d d2 = null;
        while (!queue.isEmpty()) {
            Object object;
            Object object2;
            String string = queue.remove();
            char c2 = string.charAt(0);
            if (bWF.containsKey(string)) {
                object2 = linkedList.removeLast();
                object = new ArrayList<Object>();
                ((ArrayList)object).add(object2);
                if (((d)object2).baF() == e.GROUP && ((d)object2).getValue().equals(")")) {
                    int n2 = 1;
                    while (n2 > 0 && !linkedList.isEmpty()) {
                        d d3 = linkedList.removeLast();
                        ((ArrayList)object).add(d3);
                        if (d3.baF() == e.GROUP && d3.getValue().equals(")")) {
                            ++n2;
                        }
                        if (d3.baF() != e.GROUP || !d3.getValue().equals("(")) continue;
                        --n2;
                    }
                }
                Collections.reverse(object);
                if (linkedList.peekLast() != null && linkedList.peekLast().baF() == e.GROUP && linkedList.peekLast().getValue().equals(")")) {
                    linkedList.add(new d("*", e.OPERATION));
                }
                linkedList.add(new d("(", e.GROUP));
                linkedList.addAll((Collection<d>)object);
                linkedList.add(new d("*", e.OPERATION));
                linkedList.add(new d(bWF.get(string)));
                d2 = new d(")", e.GROUP);
                linkedList.add(d2);
                continue;
            }
            if (bWC.matcher(string).matches()) {
                object2 = new StringBuilder();
                ((StringBuilder)object2).append(c2);
                while (!queue.isEmpty() && bWC.matcher(queue.peek()).matches()) {
                    ((StringBuilder)object2).append(queue.remove());
                }
                object = ((StringBuilder)object2).toString();
                if (d2 != null && d2.getValue().equals(")")) {
                    linkedList.add(new d("*", e.OPERATION));
                }
                d2 = new d((String)object, e.NUMBER);
                linkedList.add(d2);
                continue;
            }
            if (bWD.matcher(string).matches()) {
                if (d2 != null && d2.getValue().equals(")") && string.equals("(")) {
                    linkedList.add(new d("*", e.OPERATION));
                }
                if (d2 != null && d2.baF() == e.NUMBER && string.equals("(")) {
                    linkedList.add(new d("*", e.OPERATION));
                }
                d2 = new d(string, e.GROUP);
                linkedList.add(d2);
                continue;
            }
            d2 = new d(string, e.OPERATION);
            linkedList.add(d2);
        }
        return linkedList;
    }

    private static a b(Queue<d> queue) {
        return a.c(queue);
    }

    static {
        bWF.put("k", 1000.0);
        bWF.put("m", 1000000.0);
        bWF.put("b", 1.0E9);
        bWF.put("t", 1.0E12);
        bWG.applyPattern("#.#####E0");
    }

    private static class c
    extends a {
        private d bWM;

        public c(double d2) {
            super(null);
            this.bWM = new d(d2);
        }

        public c(d d2) {
            super(null);
            this.bWM = d2;
        }

        @Override
        public double baE() {
            return this.bWM.baG();
        }
    }

    private static class b
    extends a {
        public a bWI = null;
        public a bWJ = null;
        public d bWK = null;
        public boolean bWL = false;

        private b() {
            super(null);
        }

        @Override
        public double baE() {
            String string = this.bWK.getValue();
            if (this.bWI == null) {
                if (string.equals("+") || string.equals("-")) {
                    this.bWI = new c(0.0);
                } else {
                    return Double.NaN;
                }
            }
            double d2 = this.bWI.baE();
            double d3 = this.bWJ.baE();
            if (string.equals("+")) {
                return d2 + d3;
            }
            if (string.equals("-")) {
                return d2 - d3;
            }
            if (string.equals("*") || string.equals("x")) {
                return d2 * d3;
            }
            if (string.equals("/")) {
                return d2 / d3;
            }
            if (string.equals("%")) {
                return d2 % d3;
            }
            if (string.equals("^")) {
                return Math.pow(d2, d3);
            }
            return Double.NaN;
        }

        public int getPriority() {
            String string = this.bWK.getValue();
            if (string.equals("+")) {
                return 1;
            }
            if (string.equals("-")) {
                return 1;
            }
            if (string.equals("*") || string.equals("x")) {
                return 2;
            }
            if (string.equals("/")) {
                return 2;
            }
            if (string.equals("%")) {
                return 2;
            }
            if (string.equals("^")) {
                return 3;
            }
            return 0;
        }

        /* synthetic */ b(asn asn2) {
            this();
        }
    }

    private static abstract class a {
        private a() {
        }

        public static a c(Queue<d> queue) {
            if (queue.size() == 0) {
                return new c(Double.NaN);
            }
            ArrayList<a> arrayList = new ArrayList<a>();
            while (!queue.isEmpty()) {
                arrayList.add(a.d(queue));
            }
            boolean bl2 = true;
            while (arrayList.size() > 1 && bl2) {
                int n2 = -1;
                int n3 = -1;
                for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                    a a2 = (a)arrayList.get(i2);
                    if (!(a2 instanceof b)) continue;
                    b b2 = (b)a2;
                    int n4 = b2.getPriority();
                    if (i2 == 0 || arrayList.get(i2 - 1) instanceof b && !((b)arrayList.get((int)(i2 - 1))).bWL) {
                        n4 = 4;
                    }
                    if (n4 <= n3 || b2.bWL) continue;
                    n2 = i2;
                    n3 = n4;
                }
                bl2 = n2 != -1;
                if (!bl2) continue;
                b b3 = (b)arrayList.get(n2);
                if (n2 <= arrayList.size() - 2) {
                    b3.bWJ = (a)arrayList.get(n2 + 1);
                    arrayList.remove(n2 + 1);
                }
                if (n2 >= 1) {
                    b3.bWI = (a)arrayList.get(n2 - 1);
                    if (b3.bWI instanceof b && !((b)b3.bWI).bWL) {
                        b3.bWI = null;
                    } else {
                        arrayList.remove(n2 - 1);
                    }
                }
                b3.bWL = true;
            }
            return (a)arrayList.get(0);
        }

        private static a d(Queue<d> queue) {
            d d2 = queue.remove();
            switch (d2.baF()) {
                case OPERATION: {
                    b b2 = new b(null);
                    b2.bWK = d2;
                    return b2;
                }
                case NUMBER: {
                    return new c(d2);
                }
                case GROUP: {
                    LinkedList<d> linkedList = new LinkedList<d>();
                    int n2 = 1;
                    while (n2 > 0) {
                        d d3 = queue.remove();
                        if (d3.getValue().equals(")") && --n2 == 0) continue;
                        if (d3.getValue().equals("(")) {
                            ++n2;
                        }
                        linkedList.add(d3);
                    }
                    return a.c(linkedList);
                }
            }
            return new c(Double.NaN);
        }

        public abstract double baE();

        /* synthetic */ a(asn asn2) {
            this();
        }
    }

    private static class d {
        private String value = "";
        private e bWN;
        private Double bWO = Double.NaN;

        public d(String string, e e2) {
            this.value = string;
            this.bWN = e2;
            if (this.bWN == e.NUMBER) {
                this.bWO = Double.parseDouble(string);
            }
        }

        public d(double d2) {
            this.bWN = e.NUMBER;
            this.bWO = d2;
        }

        public String getValue() {
            return this.value;
        }

        public e baF() {
            return this.bWN;
        }

        public double baG() {
            return this.bWO;
        }
    }

    private static enum e {
        NUMBER,
        GROUP,
        OPERATION;

    }
}

