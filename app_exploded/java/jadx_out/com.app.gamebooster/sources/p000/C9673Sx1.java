package p000;

import android.graphics.Point;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaPlayer;
import android.view.Surface;
import com.facebook.jni.annotations.DoNotStrip;

/* renamed from: Sx1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9673Sx1 {

    /* renamed from: a */
    public MediaExtractor f14260a;

    /* renamed from: b */
    public MediaCodec f14261b;

    /* renamed from: c */
    public ImageReader f14262c;

    /* renamed from: d */
    public Surface f14263d;

    /* renamed from: e */
    public MediaPlayer f14264e;

    /* renamed from: f */
    public double f14265f;

    /* renamed from: g */
    public double f14266g;

    /* renamed from: h */
    public int f14267h;

    /* renamed from: i */
    public int f14268i;

    /* renamed from: j */
    public int f14269j;

    /* renamed from: k */
    public boolean f14270k;

    /* renamed from: l */
    public boolean f14271l;

    /* renamed from: m */
    public boolean f14272m;

    /* renamed from: n */
    public boolean f14273n;

    /* renamed from: o */
    public HardwareBuffer f14274o;

    /* renamed from: p */
    public boolean f14275p;

    /* renamed from: q */
    public double f14276q;

    /* renamed from: a */
    public final void m6878a() {
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int dequeueInputBuffer = this.f14261b.dequeueInputBuffer(10000L);
        if (dequeueInputBuffer >= 0) {
            int readSampleData = this.f14260a.readSampleData(this.f14261b.getInputBuffer(dequeueInputBuffer), 0);
            if (readSampleData < 0) {
                this.f14261b.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
            } else {
                this.f14261b.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, this.f14260a.getSampleTime(), 0);
                this.f14260a.advance();
            }
        }
        int dequeueOutputBuffer = this.f14261b.dequeueOutputBuffer(bufferInfo, 10000L);
        if (dequeueOutputBuffer >= 0) {
            this.f14276q = bufferInfo.presentationTimeUs / 1000.0d;
            this.f14261b.releaseOutputBuffer(dequeueOutputBuffer, true);
        }
    }

    @DoNotStrip
    public double getCurrentTime() {
        return this.f14276q;
    }

    @DoNotStrip
    public double getDuration() {
        return this.f14265f;
    }

    @DoNotStrip
    public double getFrameRate() {
        return this.f14266g;
    }

    @DoNotStrip
    public boolean getIsPlaying() {
        return this.f14270k;
    }

    @DoNotStrip
    public int getRotationDegrees() {
        return this.f14267h;
    }

    @DoNotStrip
    public Point getSize() {
        return new Point(this.f14268i, this.f14269j);
    }

    @DoNotStrip
    public HardwareBuffer nextImage() {
        HardwareBuffer hardwareBuffer;
        HardwareBuffer hardwareBuffer2;
        if (!this.f14270k && !this.f14275p && (hardwareBuffer2 = this.f14274o) != null) {
            return hardwareBuffer2;
        }
        int dequeueOutputBuffer = this.f14261b.dequeueOutputBuffer(new MediaCodec.BufferInfo(), 0L);
        if (dequeueOutputBuffer >= 0) {
            this.f14261b.releaseOutputBuffer(dequeueOutputBuffer, true);
        } else {
            m6878a();
        }
        Image acquireLatestImage = this.f14262c.acquireLatestImage();
        if (acquireLatestImage == null) {
            return this.f14274o;
        }
        hardwareBuffer = acquireLatestImage.getHardwareBuffer();
        acquireLatestImage.close();
        this.f14274o = hardwareBuffer;
        if (this.f14275p) {
            this.f14275p = false;
        }
        return hardwareBuffer;
    }

    @DoNotStrip
    public void pause() {
        this.f14273n = false;
        MediaPlayer mediaPlayer = this.f14264e;
        if (mediaPlayer == null || !this.f14270k) {
            return;
        }
        mediaPlayer.pause();
        this.f14270k = false;
    }

    @DoNotStrip
    public void play() {
        MediaPlayer mediaPlayer = this.f14264e;
        if (mediaPlayer == null || this.f14270k) {
            return;
        }
        if (!this.f14272m) {
            this.f14273n = true;
        } else {
            mediaPlayer.start();
            this.f14270k = true;
        }
    }

    @DoNotStrip
    public void seek(double d) {
        this.f14260a.seekTo((long) (1000.0d * d), 2);
        MediaPlayer mediaPlayer = this.f14264e;
        if (mediaPlayer != null && this.f14272m) {
            mediaPlayer.seekTo((int) d, 3);
        }
        MediaCodec mediaCodec = this.f14261b;
        if (mediaCodec != null) {
            mediaCodec.flush();
        }
        this.f14275p = true;
        m6878a();
    }

    @DoNotStrip
    public void setLooping(boolean z) {
        this.f14271l = z;
        MediaPlayer mediaPlayer = this.f14264e;
        if (mediaPlayer == null || !this.f14272m) {
            return;
        }
        mediaPlayer.setLooping(z);
    }

    @DoNotStrip
    public void setVolume(float f) {
        MediaPlayer mediaPlayer = this.f14264e;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f, f);
        }
    }
}
