package com.shopify.reactnative.skia;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.ReactContext;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import p000.AbstractC13032sC2;
import p000.C9565Qx1;
import p000.C9619Rx1;
import p000.C9673Sx1;
import p000.InterfaceC7539kV;
import p000.LV1;
import p000.RunnableC12416oV0;
import p000.RunnableC12529p80;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class PlatformContext {

    /* renamed from: a */
    public final ReactContext f41247a;

    /* renamed from: b */
    public final Handler f41248b = new Handler(Looper.getMainLooper());

    @InterfaceC7539kV
    private final HybridData mHybridData;

    public PlatformContext(ReactContext reactContext) {
        this.f41247a = reactContext;
        this.mHybridData = initHybrid(reactContext.getResources().getDisplayMetrics().density);
    }

    private native HybridData initHybrid(float f);

    /* JADX INFO: Access modifiers changed from: private */
    public native void notifyTaskReadyNative();

    @InterfaceC7539kV
    public Object createVideo(String str) {
        ImageReader newInstance;
        ReactContext reactContext = this.f41247a;
        C9673Sx1 c9673Sx1 = new C9673Sx1();
        c9673Sx1.f14267h = 0;
        c9673Sx1.f14268i = 0;
        c9673Sx1.f14269j = 0;
        c9673Sx1.f14270k = false;
        c9673Sx1.f14271l = false;
        c9673Sx1.f14272m = false;
        c9673Sx1.f14273n = false;
        c9673Sx1.f14274o = null;
        c9673Sx1.f14275p = false;
        c9673Sx1.f14276q = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        Uri parse = Uri.parse(str);
        MediaExtractor mediaExtractor = new MediaExtractor();
        c9673Sx1.f14260a = mediaExtractor;
        try {
            mediaExtractor.setDataSource(reactContext, parse, (Map<String, String>) null);
            MediaExtractor mediaExtractor2 = c9673Sx1.f14260a;
            int trackCount = mediaExtractor2.getTrackCount();
            int i = 0;
            while (true) {
                if (i >= trackCount) {
                    i = -1;
                    break;
                }
                if (mediaExtractor2.getTrackFormat(i).getString("mime").startsWith("video/")) {
                    break;
                }
                i++;
            }
            if (i < 0) {
                throw new RuntimeException("No video track found in " + parse);
            }
            c9673Sx1.f14260a.selectTrack(i);
            MediaFormat trackFormat = c9673Sx1.f14260a.getTrackFormat(i);
            MediaPlayer mediaPlayer = new MediaPlayer();
            c9673Sx1.f14264e = mediaPlayer;
            mediaPlayer.setDataSource(reactContext, parse);
            c9673Sx1.f14264e.setAudioStreamType(3);
            c9673Sx1.f14264e.setOnPreparedListener(new C9565Qx1(c9673Sx1, 0));
            c9673Sx1.f14264e.setOnCompletionListener(new C9619Rx1(c9673Sx1, 0));
            c9673Sx1.f14264e.prepareAsync();
            if (trackFormat.containsKey("durationUs")) {
                c9673Sx1.f14265f = trackFormat.getLong("durationUs") / 1000;
            }
            if (trackFormat.containsKey("frame-rate")) {
                c9673Sx1.f14266g = trackFormat.getInteger("frame-rate");
            }
            if (trackFormat.containsKey("rotation-degrees")) {
                c9673Sx1.f14267h = trackFormat.getInteger("rotation-degrees");
            }
            c9673Sx1.f14268i = trackFormat.getInteger("width");
            int integer = trackFormat.getInteger("height");
            c9673Sx1.f14269j = integer;
            if (Build.VERSION.SDK_INT >= 29) {
                newInstance = ImageReader.newInstance(c9673Sx1.f14268i, integer, 34, 2, 256L);
                c9673Sx1.f14262c = newInstance;
            } else {
                c9673Sx1.f14262c = ImageReader.newInstance(c9673Sx1.f14268i, integer, 34, 2);
            }
            c9673Sx1.f14263d = c9673Sx1.f14262c.getSurface();
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
            c9673Sx1.f14261b = createDecoderByType;
            createDecoderByType.configure(trackFormat, c9673Sx1.f14263d, (MediaCrypto) null, 0);
            c9673Sx1.f14261b.start();
            return c9673Sx1;
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize extractor or decoder", e);
        }
    }

    public final void finalize() {
        this.mHybridData.resetNative();
        super.finalize();
    }

    @InterfaceC7539kV
    public byte[] getJniStreamFromSource(String str) throws IOException {
        ReactContext reactContext = this.f41247a;
        int identifier = reactContext.getResources().getIdentifier(str, "drawable", reactContext.getPackageName());
        if (identifier == 0) {
            identifier = reactContext.getResources().getIdentifier(str, "raw", reactContext.getPackageName());
        }
        if (identifier != 0) {
            InputStream openRawResource = reactContext.getResources().openRawResource(identifier);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int read = openRawResource.read(bArr, 0, 4096);
                if (read == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } else {
            try {
                URI uri = new URI(str);
                if (uri.getScheme() == null) {
                    throw new Exception("Invalid URI scheme");
                }
                URL url = uri.toURL();
                url.openConnection().connect();
                BufferedInputStream bufferedInputStream = new BufferedInputStream(url.openStream(), 8192);
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byte[] bArr2 = new byte[4096];
                while (true) {
                    int read2 = bufferedInputStream.read(bArr2, 0, 4096);
                    if (read2 == -1) {
                        return byteArrayOutputStream2.toByteArray();
                    }
                    byteArrayOutputStream2.write(bArr2, 0, read2);
                }
            } catch (MalformedURLException e) {
                e.printStackTrace();
                return null;
            } catch (IOException e2) {
                e2.printStackTrace();
                return null;
            } catch (URISyntaxException e3) {
                e3.printStackTrace();
                return null;
            } catch (Exception e4) {
                e4.printStackTrace();
                return null;
            }
        }
    }

    @InterfaceC7539kV
    public void notifyTaskReady() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            notifyTaskReadyNative();
        } else {
            this.f41248b.post(new RunnableC12416oV0(this, 19));
        }
    }

    @InterfaceC7539kV
    public void raise(String str) {
        this.f41248b.post(new RunnableC12529p80(6, this, str));
    }

    @InterfaceC7539kV
    public Object takeScreenshotFromViewTag(int i) {
        View view;
        ReactContext reactContext = this.f41247a;
        try {
            view = LV1.m4353I(reactContext, i).resolveView(i);
        } catch (RuntimeException e) {
            reactContext.handleException(e);
            view = null;
        }
        if (view == null) {
            return null;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        canvas.save();
        canvas.translate(-view.getLeft(), -view.getTop());
        AbstractC13032sC2.m34162P(canvas, view, paint, 1.0f);
        canvas.restore();
        return createBitmap;
    }
}
