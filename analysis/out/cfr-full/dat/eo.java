/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  el
 *  em
 *  ff
 *  fg
 *  id
 *  ig
 *  ih
 *  ii
 *  ij
 *  ik
 *  il
 *  im
 *  in
 *  io
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.MessageToByteEncoder
 *  ip
 *  iq
 *  ir
 *  is
 *  it
 *  iu
 *  iv
 *  iw
 *  ix
 *  iy
 *  iz
 *  ja
 *  jl
 *  jm
 *  net.jpountz.xxhash.XXHashFactory
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.apache.logging.log4j.Marker
 *  org.apache.logging.log4j.MarkerManager
 */
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.io.IOException;
import java.net.InetAddress;
import net.badlion.a.aN;
import net.badlion.a.afR;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.jpountz.xxhash.XXHashFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class eo
extends MessageToByteEncoder<ff> {
    private static final Logger a = LogManager.getLogger();
    private static final Marker b = MarkerManager.getMarker((String)"PACKET_SENT", (Marker)ek.b);
    private final fg c;
    private int packet = 0;
    private final StringBuilder packetHash = new StringBuilder();
    private final XXHashFactory factory = XXHashFactory.fastestInstance();
    private int currentIndex;

    public eo(fg fg2) {
        this.c = fg2;
    }

    protected void a(ChannelHandlerContext channelHandlerContext, ff ff2, ByteBuf byteBuf) {
        Object object;
        Integer n2 = ((el)channelHandlerContext.channel().attr(ek.c).get()).a(this.c, ff2);
        if (a.isDebugEnabled()) {
            a.debug(b, "OUT: [{}:{}] {}", new Object[]{channelHandlerContext.channel().attr(ek.c).get(), n2, ff2.getClass().getName()});
        }
        if (n2 == null) {
            throw new IOException("Can't serialize unregistered packet");
        }
        em em2 = new em(byteBuf);
        em2.b(n2.intValue());
        try {
            ff2.b(em2);
        }
        catch (Throwable throwable) {
            a.error((Object)throwable);
        }
        try {
            object = db.getInstance().fC();
            if (((afR)object).isRecording() && (this.isPlayPacket(ff2) || this.isLoginPacket(ff2))) {
                ((afR)object).a(new aN(ff2));
            }
        }
        catch (Exception exception) {
            LogManager.getLogger().catching((Throwable)exception);
        }
        boolean bl2 = true;
        if (bl2 && Wrapper.getInstance().currentPremiumConnection != null && Wrapper.getInstance().isPremium()) {
            object = InetAddress.getByName(Wrapper.getInstance().currentPremiumConnection.split(":")[0]).getHostAddress() + ":" + Wrapper.getInstance().currentPremiumConnection.split(":")[1];
            if (channelHandlerContext.channel().remoteAddress().toString().split("/")[1].equalsIgnoreCase((String)object) && this.isPlayPacket(ff2)) {
                ByteBuf byteBuf2 = byteBuf;
                int n3 = this.factory.hash32().hash(byteBuf2.nioBuffer(), 0);
                this.packetHash.append(n3);
                if (++this.packet >= 2000) {
                    Wrapper.getInstance().sendClientToServer(this.packetHash.toString(), this.currentIndex);
                    ++this.currentIndex;
                    this.packetHash.setLength(0);
                    this.packet = 0;
                }
            }
        }
    }

    public boolean isPlayPacket(ff ff2) {
        return ff2 instanceof io || ff2 instanceof ie || ff2 instanceof in || ff2 instanceof ip || ff2 instanceof ir || ff2 instanceof ja || ff2 instanceof iv || ff2 instanceof iy || ff2 instanceof is || ff2 instanceof it || ff2 instanceof il || ff2 instanceof ik || ff2 instanceof ii || ff2 instanceof iw || ff2 instanceof ij || ff2 instanceof ix || ff2 instanceof iq || ff2 instanceof id || ff2 instanceof ih || ff2 instanceof ig || ff2 instanceof im || ff2 instanceof iz || ff2 instanceof iu;
    }

    public boolean isLoginPacket(ff ff2) {
        return ff2 instanceof jl || ff2 instanceof jm;
    }

    protected /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, Object object, ByteBuf byteBuf) {
        this.a(channelHandlerContext, (ff)object, byteBuf);
    }
}

