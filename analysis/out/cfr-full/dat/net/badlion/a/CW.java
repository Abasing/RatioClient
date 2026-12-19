/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FileUtils
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import net.badlion.a.Ly;
import net.badlion.clientcommon.util.x;
import org.apache.commons.io.FileUtils;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class cw
implements Runnable {
    private static final Logger LOGGER = LogManager.getLogger(cw.class);
    private final Ly.b hM;
    private final bma hN;

    public cw(bma bma2, Ly.b b2) {
        this.hN = bma2;
        this.hM = b2;
    }

    @Override
    public void run() {
        switch (this.hM) {
            case SKIN_IMAGE: {
                this.eL();
                break;
            }
            case SKIN_CACHE: {
                this.eM();
            }
        }
    }

    private void eL() {
        LOGGER.debug("Downloading http texture from {} to {}", new Object[]{this.hN.j, this.hN.i});
        try (CloseableHttpResponse closeableHttpResponse = x.bAs().execute((HttpUriRequest)new HttpGet(this.hN.j));){
            BufferedImage bufferedImage;
            if (this.hN.i != null) {
                FileUtils.copyInputStreamToFile((InputStream)closeableHttpResponse.getEntity().getContent(), (File)this.hN.i);
                bufferedImage = ImageIO.read(this.hN.i);
            } else {
                bufferedImage = bml.a(closeableHttpResponse.getEntity().getContent());
            }
            if (this.hN.k != null) {
                bufferedImage = this.hN.k.a(bufferedImage);
            }
            this.hN.a(bufferedImage);
        }
        catch (Exception exception) {
            LOGGER.error("Couldn't download http texture: " + exception.getClass().getName() + ": " + exception.getMessage());
        }
    }

    private void eM() {
        LOGGER.debug("Loading http texture from local cache ({})", (Object)this.hN.i);
        try {
            BufferedImage bufferedImage = ImageIO.read(this.hN.i);
            if (this.hN.k != null) {
                bufferedImage = this.hN.k.a(bufferedImage);
            }
            this.hN.a(bufferedImage);
        }
        catch (IOException iOException) {
            LOGGER.error("Couldn't load skin " + this.hN.i, (Throwable)iOException);
            this.eL();
        }
    }
}

