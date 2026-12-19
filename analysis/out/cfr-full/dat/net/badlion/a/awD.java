/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import net.badlion.a.WT;
import net.badlion.a.XT;
import net.badlion.a.aBu;
import net.badlion.a.awc;
import net.badlion.a.awf;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class awd {
    private static final Logger LOGGER = LogManager.getLogger((String)"MapManager");
    public static final int cjz = 48;
    private final ExecutorService cjA = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Map Manager Save Thread").build());
    private final EnumMap<XT, Cache<WT, awc>> cjB = new EnumMap(XT.class);
    private final ThreadLocal<ByteBuffer> cjC = ThreadLocal.withInitial(() -> ByteBuffer.allocate(9216));
    private final ThreadLocal<ByteBuffer> cjD = ThreadLocal.withInitial(() -> ByteBuffer.allocate(9216));
    private final awf cjE;

    public awd(awf awf2) {
        this.cjE = awf2;
    }

    public void a(XT xT2, int n2, int n3, int[] nArray) {
        Cache<WT, awc> cache = this.c(xT2);
        cache.put((Object)new WT(n2, n3), (Object)new awc(nArray));
        if (this.cjE.bjT()) {
            this.cjA.execute(() -> {
                ByteBuffer byteBuffer = this.cjC.get();
                byteBuffer.rewind();
                byteBuffer.asIntBuffer().put(nArray);
                Path path = this.cjE.d(xT2, n2, n3);
                try (GZIPOutputStream gZIPOutputStream = new GZIPOutputStream((OutputStream)new BufferedOutputStream(Files.newOutputStream(path, new OpenOption[0])), byteBuffer.capacity());){
                    ((OutputStream)gZIPOutputStream).write(byteBuffer.array(), 0, byteBuffer.capacity());
                }
                catch (IOException iOException) {
                    LOGGER.warn("Failed to save map image ", (Throwable)iOException);
                }
            });
        }
    }

    public Optional<awc> a(XT xT2, int n2, int n3) {
        Cache<WT, awc> cache = this.c(xT2);
        WT wT2 = new WT(n2, n3);
        return Optional.ofNullable(cache.getIfPresent((Object)wT2));
    }

    public Optional<awc> b(XT xT2, int n2, int n3) {
        Optional<awc> optional = this.a(xT2, n2, n3);
        if (optional.isPresent()) {
            return optional;
        }
        if (!this.cjE.bjT()) {
            return Optional.empty();
        }
        Optional<awc> optional2 = this.c(xT2, n2, n3);
        Cache<WT, awc> cache = this.c(xT2);
        if (optional2.isPresent()) {
            WT wT2 = new WT(n2, n3);
            cache.put((Object)wT2, (Object)optional2.get());
        }
        return optional2;
    }

    public void bjO() {
        this.cjB.clear();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @NotNull
    private Optional<awc> c(XT xT2, int n2, int n3) {
        Path path = this.cjE.d(xT2, n2, n3);
        if (!Files.exists(path, new LinkOption[0])) {
            return Optional.empty();
        }
        int[] nArray = new int[2304];
        ByteBuffer byteBuffer = this.cjD.get();
        byteBuffer.rewind();
        try (GZIPInputStream gZIPInputStream = new GZIPInputStream((InputStream)new BufferedInputStream(Files.newInputStream(path, new OpenOption[0])), byteBuffer.capacity());){
            int n4 = gZIPInputStream.read(byteBuffer.array(), 0, byteBuffer.capacity());
            if (n4 == -1) return Optional.empty();
            byteBuffer.asIntBuffer().get(nArray);
            Optional<awc> optional = Optional.of(new awc(nArray));
            return optional;
        }
        catch (IOException iOException) {
            LOGGER.warn("Invalid cached map image {}, deleting it...", (Object)path, (Object)iOException);
            try {
                Files.delete(path);
                return Optional.empty();
            }
            catch (IOException iOException2) {
                LOGGER.warn("Failed to delete invalid cached map image {}", (Object)path);
            }
        }
        return Optional.empty();
    }

    @NotNull
    private Cache<WT, awc> c(XT xT2) {
        Cache cache;
        if (this.cjB.containsKey((Object)xT2)) {
            cache = this.cjB.get((Object)xT2);
        } else {
            cache = Caffeine.newBuilder().maximumSize(8192L).expireAfterAccess(5L, TimeUnit.MINUTES).build();
            this.cjB.put(xT2, (Cache<WT, awc>)cache);
        }
        return cache;
    }
}

