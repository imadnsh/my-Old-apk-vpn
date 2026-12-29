package p000;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimedValueQueue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cM1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10440cM1 implements Um2, InterfaceC1384Ut {

    /* renamed from: i */
    public int f22445i;

    /* renamed from: j */
    public SurfaceTexture f22446j;

    /* renamed from: m */
    public byte[] f22449m;

    /* renamed from: a */
    public final AtomicBoolean f22437a = new AtomicBoolean();

    /* renamed from: b */
    public final AtomicBoolean f22438b = new AtomicBoolean(true);

    /* renamed from: c */
    public final C11341ht1 f22439c = new C11341ht1();

    /* renamed from: d */
    public final C12273ne0 f22440d = new C12273ne0(3, false);

    /* renamed from: e */
    public final TimedValueQueue f22441e = new TimedValueQueue();

    /* renamed from: f */
    public final TimedValueQueue f22442f = new TimedValueQueue();

    /* renamed from: g */
    public final float[] f22443g = new float[16];

    /* renamed from: h */
    public final float[] f22444h = new float[16];

    /* renamed from: k */
    public volatile int f22447k = 0;

    /* renamed from: l */
    public int f22448l = -1;

    /* renamed from: a */
    public final SurfaceTexture m11024a() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.checkGlError();
            this.f22439c.m30137a();
            GlUtil.checkGlError();
            this.f22445i = GlUtil.createExternalTexture();
        } catch (GlUtil.GlException e) {
            Log.m10129e("SceneRenderer", "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f22445i);
        this.f22446j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: bM1
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                C10440cM1.this.f22437a.set(true);
            }
        });
        return this.f22446j;
    }

    @Override // p000.InterfaceC1384Ut
    public final void onCameraMotion(long j, float[] fArr) {
        ((TimedValueQueue) this.f22440d.f53353d).add(j, fArr);
    }

    @Override // p000.InterfaceC1384Ut
    public final void onCameraMotionReset() {
        this.f22441e.clear();
        C12273ne0 c12273ne0 = this.f22440d;
        ((TimedValueQueue) c12273ne0.f53353d).clear();
        c12273ne0.f53350a = false;
        this.f22438b.set(true);
    }

    @Override // p000.Um2
    public final void onVideoFrameAboutToBeRendered(long j, long j2, Format format, MediaFormat mediaFormat) {
        int i;
        ArrayList arrayList;
        int readInt;
        this.f22441e.add(j2, Long.valueOf(j));
        byte[] bArr = format.projectionData;
        int i2 = format.stereoMode;
        byte[] bArr2 = this.f22449m;
        int i3 = this.f22448l;
        this.f22449m = bArr;
        if (i2 == -1) {
            i2 = this.f22447k;
        }
        this.f22448l = i2;
        if (i3 == i2 && Arrays.equals(bArr2, this.f22449m)) {
            return;
        }
        byte[] bArr3 = this.f22449m;
        C11178gt1 c11178gt1 = null;
        if (bArr3 != null) {
            int i4 = this.f22448l;
            ParsableByteArray parsableByteArray = new ParsableByteArray(bArr3);
            try {
                parsableByteArray.skipBytes(4);
                readInt = parsableByteArray.readInt();
                parsableByteArray.setPosition(0);
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (readInt == 1886547818) {
                parsableByteArray.skipBytes(8);
                int position = parsableByteArray.getPosition();
                int limit = parsableByteArray.limit();
                while (position < limit) {
                    int readInt2 = parsableByteArray.readInt() + position;
                    if (readInt2 <= position || readInt2 > limit) {
                        break;
                    }
                    int readInt3 = parsableByteArray.readInt();
                    if (readInt3 != 2037673328 && readInt3 != 1836279920) {
                        parsableByteArray.setPosition(readInt2);
                        position = readInt2;
                    }
                    parsableByteArray.setLimit(readInt2);
                    arrayList = AbstractC1676ZI.m8912L(parsableByteArray);
                    break;
                }
                arrayList = null;
            } else {
                arrayList = AbstractC1676ZI.m8912L(parsableByteArray);
            }
            if (arrayList != null) {
                int size = arrayList.size();
                if (size == 1) {
                    C11015ft1 c11015ft1 = (C11015ft1) arrayList.get(0);
                    c11178gt1 = new C11178gt1(c11015ft1, c11015ft1, i4);
                } else if (size == 2) {
                    c11178gt1 = new C11178gt1((C11015ft1) arrayList.get(0), (C11015ft1) arrayList.get(1), i4);
                }
            }
        }
        if (c11178gt1 == null || !C11341ht1.m30136b(c11178gt1)) {
            int i5 = this.f22448l;
            Assertions.checkArgument(true);
            Assertions.checkArgument(true);
            Assertions.checkArgument(true);
            Assertions.checkArgument(true);
            Assertions.checkArgument(true);
            float radians = (float) Math.toRadians(180.0f);
            float radians2 = (float) Math.toRadians(360.0f);
            float f = radians / 36;
            float f2 = radians2 / 72;
            float[] fArr = new float[15984];
            float[] fArr2 = new float[10656];
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            for (int i9 = 36; i6 < i9; i9 = 36) {
                float f3 = radians / 2.0f;
                float f4 = (i6 * f) - f3;
                int i10 = i6 + 1;
                float f5 = (i10 * f) - f3;
                int i11 = 0;
                while (i11 < 73) {
                    int i12 = i10;
                    float f6 = f5;
                    float f7 = radians;
                    int i13 = i7;
                    int i14 = i8;
                    int i15 = 0;
                    int i16 = 2;
                    while (i15 < i16) {
                        float f8 = i15 == 0 ? f4 : f6;
                        float f9 = radians2;
                        float f10 = i11 * f2;
                        float f11 = f4;
                        float f12 = f;
                        double d = 50.0f;
                        double d2 = (f10 + 3.1415927f) - (f9 / 2.0f);
                        double d3 = f8;
                        fArr[i13] = -((float) (Math.cos(d3) * Math.sin(d2) * d));
                        fArr[i13 + 1] = (float) (Math.sin(d3) * d);
                        int i17 = i13 + 3;
                        fArr[i13 + 2] = (float) (Math.cos(d3) * Math.cos(d2) * d);
                        fArr2[i14] = f10 / f9;
                        int i18 = i14 + 2;
                        fArr2[i14 + 1] = ((i6 + i15) * f12) / f7;
                        if ((i11 != 0 || i15 != 0) && (i11 != 72 || i15 != 1)) {
                            i = 2;
                            i13 = i17;
                            i14 = i18;
                            i15++;
                            i16 = i;
                            radians2 = f9;
                            f4 = f11;
                            f = f12;
                        }
                        System.arraycopy(fArr, i13, fArr, i17, 3);
                        i13 += 6;
                        i = 2;
                        System.arraycopy(fArr2, i14, fArr2, i18, 2);
                        i14 += 4;
                        i15++;
                        i16 = i;
                        radians2 = f9;
                        f4 = f11;
                        f = f12;
                    }
                    i11++;
                    i7 = i13;
                    i8 = i14;
                    i10 = i12;
                    f5 = f6;
                    radians = f7;
                    radians2 = radians2;
                    f = f;
                }
                i6 = i10;
            }
            C11015ft1 c11015ft12 = new C11015ft1(new C1774aj(0, 1, fArr, fArr2));
            c11178gt1 = new C11178gt1(c11015ft12, c11015ft12, i5);
        }
        this.f22442f.add(j2, c11178gt1);
    }
}
