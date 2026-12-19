/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  el
 *  em
 *  ff
 *  fg
 *  fi
 *  fk
 *  fl
 *  fm
 *  fo
 *  fq
 *  fr
 *  fs
 *  ft
 *  fu
 *  fv
 *  fw
 *  fx
 *  fy
 *  ga
 *  gb
 *  gc
 *  gd
 *  ge
 *  gf
 *  gg
 *  gh
 *  gi
 *  gj
 *  gk
 *  gm
 *  gn
 *  go
 *  gp
 *  gq
 *  gr
 *  gs
 *  gt
 *  gv
 *  gw
 *  gx
 *  gy
 *  ha
 *  hb
 *  hc
 *  hd
 *  he
 *  hf
 *  hg
 *  hh
 *  hi
 *  hj
 *  hk
 *  hl
 *  hm
 *  hn
 *  ho
 *  hp
 *  hq
 *  hs
 *  ht
 *  hu
 *  hv
 *  hw
 *  hx
 *  hy
 *  hz
 *  ia
 *  ib
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.ByteToMessageDecoder
 *  jh
 *  ji
 *  net.jpountz.xxhash.XXHashFactory
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.apache.logging.log4j.Marker
 *  org.apache.logging.log4j.MarkerManager
 */
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.io.IOException;
import java.net.InetAddress;
import java.util.List;
import net.badlion.a.aN;
import net.badlion.a.afR;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.jpountz.xxhash.XXHashFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class en
extends ByteToMessageDecoder {
    private static final Logger a = LogManager.getLogger();
    private static final Marker b = MarkerManager.getMarker((String)"PACKET_RECEIVED", (Marker)ek.b);
    private final fg c;
    private final StringBuilder packetHash = new StringBuilder();
    private int packet;
    private final XXHashFactory factory = XXHashFactory.fastestInstance();
    private int currentIndex;

    public en(fg fg2) {
        this.c = fg2;
    }

    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        if (byteBuf.readableBytes() != 0) {
            Object object;
            int n2;
            em em2 = new em(byteBuf);
            boolean bl2 = true;
            afR afR2 = db.getInstance().fC();
            boolean bl3 = bl2 && Wrapper.getInstance().currentPremiumConnection != null && Wrapper.getInstance().isPremium();
            boolean bl4 = afR2.isRecording();
            boolean bl5 = bl3 || bl4;
            ByteBuf byteBuf2 = null;
            if (bl5) {
                byteBuf2 = byteBuf.slice();
            }
            String string = "";
            if (bl3) {
                n2 = this.factory.hash32().hash(byteBuf2.nioBuffer(), 0);
                string = String.valueOf(n2);
            }
            n2 = em2.e();
            ff ff2 = ((el)channelHandlerContext.channel().attr(ek.c).get()).a(this.c, n2);
            if (bl2 && Wrapper.getInstance().currentPremiumConnection != null && Wrapper.getInstance().isPremium()) {
                object = InetAddress.getByName(Wrapper.getInstance().currentPremiumConnection.split(":")[0]).getHostAddress() + ":" + Wrapper.getInstance().currentPremiumConnection.split(":")[1];
                if (channelHandlerContext.channel().remoteAddress().toString().split("/")[1].equalsIgnoreCase((String)object) && this.isPlayPacket(ff2)) {
                    this.packetHash.append(string);
                    if (++this.packet >= 2000) {
                        this.packet = 0;
                        Wrapper.getInstance().sendServerToClient(this.packetHash.toString(), this.currentIndex);
                        ++this.currentIndex;
                        this.packetHash.setLength(0);
                    }
                }
            }
            if (ff2 == null) {
                throw new IOException("Bad packet id " + n2);
            }
            ff2.a(em2);
            if (em2.readableBytes() > 0) {
                throw new IOException("Packet " + ((el)channelHandlerContext.channel().attr(ek.c).get()).a() + "/" + n2 + " (" + ff2.getClass().getSimpleName() + ") was larger than I expected, found " + em2.readableBytes() + " bytes extra whilst reading packet " + n2);
            }
            list.add(ff2);
            if (a.isDebugEnabled()) {
                a.debug(b, " IN: [{}:{}] {}", new Object[]{channelHandlerContext.channel().attr(ek.c).get(), n2, ff2.getClass().getName()});
            }
            if (bl4 && (this.isPlayPacket(ff2) || this.isLoginPacket(ff2))) {
                object = new byte[byteBuf2.readableBytes()];
                byteBuf2.readBytes(object);
                afR2.b(new aN(ff2), (byte[])object);
            }
        }
    }

    public boolean isPlayPacket(ff ff2) {
        return ff2 instanceof gn || ff2 instanceof gt || ff2 instanceof fy || ff2 instanceof hu || ff2 instanceof hn || ff2 instanceof ht || ff2 instanceof hp || ff2 instanceof he || ff2 instanceof fi || ff2 instanceof hi || ff2 instanceof ha || ff2 instanceof fq || ff2 instanceof fp || ff2 instanceof hy || ff2 instanceof fk || ff2 instanceof fn || ff2 instanceof fo || ff2 instanceof fl || ff2 instanceof hm || ff2 instanceof hb || ff2 instanceof gv || ff2 instanceof hz || ff2 instanceof hf || ff2 instanceof gi || ff2 instanceof hl || ff2 instanceof hk || ff2 instanceof ib || ff2 instanceof hc || ff2 instanceof ho || ff2 instanceof ia || ff2 instanceof go || ff2 instanceof fz || ff2 instanceof fv || ff2 instanceof fu || ff2 instanceof fs || ff2 instanceof gp || ff2 instanceof gk || ff2 instanceof gq || ff2 instanceof gs || ff2 instanceof gr || ff2 instanceof gm || ff2 instanceof fm || ff2 instanceof gc || ff2 instanceof gb || ff2 instanceof gf || ff2 instanceof gd || ff2 instanceof ge || ff2 instanceof ga || ff2 instanceof hw || ff2 instanceof gu || ff2 instanceof ft || ff2 instanceof gw || ff2 instanceof fr || ff2 instanceof gz || ff2 instanceof gx || ff2 instanceof fx || ff2 instanceof hq || ff2 instanceof hs || ff2 instanceof hj || ff2 instanceof hr || ff2 instanceof gg || ff2 instanceof gh || ff2 instanceof fw || ff2 instanceof gy || ff2 instanceof hh || ff2 instanceof hg || ff2 instanceof hv || ff2 instanceof hx || ff2 instanceof hd || ff2 instanceof gj;
    }

    public boolean isLoginPacket(ff ff2) {
        return ff2 instanceof gn || ff2 instanceof jh || ff2 instanceof jg || ff2 instanceof ji;
    }
}

