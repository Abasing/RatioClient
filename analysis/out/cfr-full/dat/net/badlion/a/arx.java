/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.YN;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.alo;
import net.badlion.a.amf;
import net.badlion.a.amm;
import net.badlion.a.anB;
import net.badlion.a.anD;
import net.badlion.a.any;
import net.badlion.a.app;
import net.badlion.a.ary;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fY;
import net.badlion.clientcommon.util.ci;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3ic;

public class arx
extends aiP {
    private static final anB<?> bTJ = anD.ic("glaciteTunnels");
    private static final Map<app, List<Vector3ic>> bTK = new ary();
    private static final aCN brp = new aCN(-16711936);
    private static final aCN bTL = new aCN(0x5500FF00);
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(true);
    @aBP
    @aiM
    private amm lineStyle = amm.ARROW_DASHED;
    @Nullable
    private transient app bTM = null;
    @Nullable
    private transient List<int[]> bTN = null;

    public arx() {
        super(aiO.MINING);
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new alo((YN)new Zh(LC.b("Glacite Tunnels Commission Waypoints", new Object[0]), this.enabled, mutableBoolean -> runnable.run()), this.aDV(), runnable).b(this.enabled.isTrue(), new Ze<amm>(LC.b("Pathfind Display Type", new Object[0]), this.lineStyle, amm.values(), amm2 -> {
            this.lineStyle = amm2;
        }, amm::getDisplayName));
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false && asw.getCurrentLocation() != null && asw.getCurrentLocation().isGlaciteMineshaftsArea() && asw.getCurrentLocation() != asw.GLACITE_MINESHAFT;
    }

    /*
     * Exception decompiling
     */
    @aiK(aDT=5)
    private void update() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.NewAnonymousArray.getDimSize(NewAnonymousArray.java:142)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.isNewArrayLambda(LambdaRewriter.java:455)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteDynamicExpression(LambdaRewriter.java:409)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteDynamicExpression(LambdaRewriter.java:167)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:105)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.rewriters.ExpressionRewriterHelper.applyForwards(ExpressionRewriterHelper.java:12)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriterToArgs(AbstractMemberFunctionInvokation.java:101)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriter(AbstractMemberFunctionInvokation.java:88)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:103)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriter(AbstractMemberFunctionInvokation.java:87)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:103)
         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredAssignment.rewriteExpressions(StructuredAssignment.java:146)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewrite(LambdaRewriter.java:88)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.rewriteLambdas(Op04StructuredStatement.java:1137)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:912)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private List<app> aZn() {
        return ais.bhA.iA("Commissions").map(apl2 -> {
            HashSet<app> hashSet = new HashSet<app>();
            for (String string2 : apl2.keySet()) {
                if (!string2.endsWith("Gemstone Collector") || !apl2.iF(string2).map(string -> !string.contains("DONE")).orElse(false).booleanValue()) continue;
                for (app app2 : bTK.keySet()) {
                    if (!string2.toLowerCase(Locale.ROOT).startsWith(app2.getName().toLowerCase(Locale.ROOT))) continue;
                    hashSet.add(app2);
                }
            }
            return new ArrayList(hashSet);
        }).orElse(new ArrayList());
    }

    @aiG
    private void c(fY fY2) {
        if (this.bTN == null || this.bTN.isEmpty() || this.bTM == null) {
            return;
        }
        int[] nArray = this.bTN.get(this.bTN.size() - 1);
        ci.a((double)nArray[0], (double)nArray[1], (double)nArray[2], 1.0, 1.0, 1.0, brp, false, 2.0f, true, fY2.lY());
        ci.a((double)nArray[0], (double)nArray[1], (double)nArray[2], 1.0, 1.0, 1.0, bTL, true, true, fY2.lY());
        ci.a((double)nArray[0] + 0.5, (double)nArray[1] + 1.5, (double)nArray[2] + 0.5, this.bTM.getName(), false, true, false, true, brp, fY2.lY());
        if (this.lineStyle != amm.NONE) {
            amf.a(this.bTN, null, this.lineStyle, brp, fY2.lY());
        }
    }

    private any<?> a(app app2) {
        List<Vector3ic> list = bTK.get((Object)app2);
        if (list == null) {
            return any.aPU();
        }
        UP uP2 = db.minecraft.UP();
        int n2 = (int)Math.floor(uP2.lO());
        int n3 = (int)Math.floor(uP2.lP());
        int n4 = (int)Math.floor(uP2.lQ());
        double d2 = Double.MAX_VALUE;
        any<Object> any2 = any.aPU();
        for (Vector3ic vector3ic : list) {
            double d3;
            any<?> any3 = bTJ.a(n2, n3, n4, vector3ic.x(), vector3ic.y(), vector3ic.z(), d2);
            if (!any3.isSuccess() || !((d3 = any3.length()) < d2)) continue;
            d2 = d3;
            any2 = any3;
        }
        return any2;
    }
}

