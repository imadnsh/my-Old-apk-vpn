package p000;

import android.graphics.Bitmap;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.exoplayer.image.ImageDecoderException;
import androidx.media3.exoplayer.image.ImageOutput;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.ArrayDeque;

/* renamed from: Fr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8958Fr0 extends AbstractC0578Im {

    /* renamed from: A */
    public int f4555A;

    /* renamed from: B */
    public Format f4556B;

    /* renamed from: C */
    public C8460xo f4557C;

    /* renamed from: D */
    public C0616JM f4558D;

    /* renamed from: E */
    public ImageOutput f4559E;

    /* renamed from: F */
    public Bitmap f4560F;

    /* renamed from: G */
    public boolean f4561G;

    /* renamed from: H */
    public C8904Er0 f4562H;

    /* renamed from: I */
    public C8904Er0 f4563I;

    /* renamed from: J */
    public int f4564J;

    /* renamed from: r */
    public final InterfaceC10355br0 f4565r;

    /* renamed from: s */
    public final C0616JM f4566s;

    /* renamed from: t */
    public final ArrayDeque f4567t;

    /* renamed from: u */
    public boolean f4568u;

    /* renamed from: v */
    public boolean f4569v;

    /* renamed from: w */
    public C8850Dr0 f4570w;

    /* renamed from: x */
    public long f4571x;

    /* renamed from: y */
    public long f4572y;

    /* renamed from: z */
    public int f4573z;

    public C8958Fr0(InterfaceC10355br0 interfaceC10355br0) {
        super(4);
        this.f4565r = interfaceC10355br0;
        this.f4559E = ImageOutput.f21230a;
        this.f4566s = new C0616JM(0);
        this.f4570w = C8850Dr0.f2964c;
        this.f4567t = new ArrayDeque();
        this.f4572y = C1848C.TIME_UNSET;
        this.f4571x = C1848C.TIME_UNSET;
        this.f4573z = 0;
        this.f4555A = 1;
    }

    /* renamed from: A */
    public final boolean m2419A(long j) {
        boolean z;
        Bitmap bitmap;
        Bitmap bitmap2 = this.f4560F;
        if ((bitmap2 == null || this.f4562H != null) && (this.f4555A != 0 || this.f6588h == 2)) {
            ArrayDeque arrayDeque = this.f4567t;
            if (bitmap2 == null) {
                Assertions.checkStateNotNull(this.f4557C);
                C8391wo c8391wo = (C8391wo) this.f4557C.mo3061b();
                if (c8391wo != null) {
                    if (!((C8391wo) Assertions.checkStateNotNull(c8391wo)).m7988i(4)) {
                        Assertions.checkStateNotNull(c8391wo.f59974e, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.f4560F = c8391wo.f59974e;
                        ((C8391wo) Assertions.checkStateNotNull(c8391wo)).mo4114u();
                    } else {
                        if (this.f4573z == 3) {
                            m2422D();
                            Assertions.checkStateNotNull(this.f4556B);
                            m2421C();
                            return false;
                        }
                        ((C8391wo) Assertions.checkStateNotNull(c8391wo)).mo4114u();
                        if (arrayDeque.isEmpty()) {
                            this.f4569v = true;
                            return false;
                        }
                    }
                }
            }
            if (this.f4561G && this.f4560F != null && this.f4562H != null) {
                Assertions.checkStateNotNull(this.f4556B);
                Format format = this.f4556B;
                int i = format.tileCountHorizontal;
                boolean z2 = ((i == 1 && format.tileCountVertical == 1) || i == -1 || format.tileCountVertical == -1) ? false : true;
                C8904Er0 c8904Er0 = this.f4562H;
                if (c8904Er0.f3769c == null) {
                    if (z2) {
                        int i2 = c8904Er0.f3767a;
                        Assertions.checkStateNotNull(this.f4560F);
                        int width = this.f4560F.getWidth() / ((Format) Assertions.checkStateNotNull(this.f4556B)).tileCountHorizontal;
                        int height = this.f4560F.getHeight() / ((Format) Assertions.checkStateNotNull(this.f4556B)).tileCountVertical;
                        int i3 = this.f4556B.tileCountHorizontal;
                        bitmap = Bitmap.createBitmap(this.f4560F, (i2 % i3) * width, (i2 / i3) * height, width, height);
                    } else {
                        bitmap = (Bitmap) Assertions.checkStateNotNull(this.f4560F);
                    }
                    c8904Er0.f3769c = bitmap;
                }
                Bitmap bitmap3 = (Bitmap) Assertions.checkStateNotNull(this.f4562H.f3769c);
                long j2 = this.f4562H.f3768b;
                long j3 = j2 - j;
                boolean z3 = this.f6588h == 2;
                int i4 = this.f4555A;
                if (i4 != 0) {
                    if (i4 == 1) {
                        z3 = true;
                    } else {
                        if (i4 != 3) {
                            throw new IllegalStateException();
                        }
                        z3 = false;
                    }
                }
                if (z3 || j3 < DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS) {
                    this.f4559E.onImageAvailable(j2 - this.f4570w.f2966b, bitmap3);
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    long j4 = ((C8904Er0) Assertions.checkStateNotNull(this.f4562H)).f3768b;
                    this.f4571x = j4;
                    while (!arrayDeque.isEmpty() && j4 >= ((C8850Dr0) arrayDeque.peek()).f2965a) {
                        this.f4570w = (C8850Dr0) arrayDeque.removeFirst();
                    }
                    this.f4555A = 3;
                    if (!z2 || ((C8904Er0) Assertions.checkStateNotNull(this.f4562H)).f3767a == (((Format) Assertions.checkStateNotNull(this.f4556B)).tileCountVertical * ((Format) Assertions.checkStateNotNull(this.f4556B)).tileCountHorizontal) - 1) {
                        this.f4560F = null;
                    }
                    this.f4562H = this.f4563I;
                    this.f4563I = null;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r2 == null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0129, code lost:
    
        if (r2 == false) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0129  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m2420B(long r15) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8958Fr0.m2420B(long):boolean");
    }

    /* renamed from: C */
    public final void m2421C() {
        Format format = this.f4556B;
        Q71 q71 = (Q71) this.f4565r;
        int m5884C = q71.m5884C(format);
        if (m5884C != UG1.m7298c(4, 0, 0, 0) && m5884C != UG1.m7298c(3, 0, 0, 0)) {
            throw m3666l(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.f4556B, false, PlaybackException.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED);
        }
        C8460xo c8460xo = this.f4557C;
        if (c8460xo != null) {
            c8460xo.release();
        }
        this.f4557C = new C8460xo((C1058Ps) q71.f12243a);
    }

    /* renamed from: D */
    public final void m2422D() {
        this.f4558D = null;
        this.f4573z = 0;
        this.f4572y = C1848C.TIME_UNSET;
        C8460xo c8460xo = this.f4557C;
        if (c8460xo != null) {
            c8460xo.release();
            this.f4557C = null;
        }
    }

    @Override // p000.UG1
    /* renamed from: e */
    public final int mo2423e(Format format) {
        return ((Q71) this.f4565r).m5884C(format);
    }

    @Override // p000.TG1, p000.UG1
    public final String getName() {
        return "ImageRenderer";
    }

    @Override // p000.AbstractC0578Im, p000.InterfaceC13777wp1
    public final void handleMessage(int i, Object obj) {
        if (i != 15) {
            return;
        }
        ImageOutput imageOutput = obj instanceof ImageOutput ? (ImageOutput) obj : null;
        if (imageOutput == null) {
            imageOutput = ImageOutput.f21230a;
        }
        this.f4559E = imageOutput;
    }

    @Override // p000.AbstractC0578Im, p000.TG1
    public final boolean isEnded() {
        return this.f4569v;
    }

    @Override // p000.TG1
    public final boolean isReady() {
        int i = this.f4555A;
        if (i != 3) {
            return i == 0 && this.f4561G;
        }
        return true;
    }

    @Override // p000.TG1
    /* renamed from: j */
    public final void mo2424j(long j, long j2) {
        if (this.f4569v) {
            return;
        }
        if (this.f4556B == null) {
            C11197gz2 c11197gz2 = this.f6583c;
            c11197gz2.m29962k();
            C0616JM c0616jm = this.f4566s;
            c0616jm.mo3790t();
            int m3672x = m3672x(c11197gz2, c0616jm, 2);
            if (m3672x != -5) {
                if (m3672x == -4) {
                    Assertions.checkState(c0616jm.m7988i(4));
                    this.f4568u = true;
                    this.f4569v = true;
                    return;
                }
                return;
            }
            this.f4556B = (Format) Assertions.checkStateNotNull((Format) c11197gz2.f45980c);
            m2421C();
        }
        try {
            TraceUtil.beginSection("drainAndFeedDecoder");
            while (m2419A(j)) {
            }
            while (m2420B(j)) {
            }
            TraceUtil.endSection();
        } catch (ImageDecoderException e) {
            throw m3666l(e, null, false, PlaybackException.ERROR_CODE_DECODING_FAILED);
        }
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: p */
    public final void mo2425p() {
        this.f4556B = null;
        this.f4570w = C8850Dr0.f2964c;
        this.f4567t.clear();
        m2422D();
        this.f4559E.mo10211a();
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: q */
    public final void mo2426q(boolean z, boolean z2) {
        this.f4555A = z2 ? 1 : 0;
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: r */
    public final void mo2427r(long j, boolean z) {
        this.f4555A = Math.min(this.f4555A, 1);
        this.f4569v = false;
        this.f4568u = false;
        this.f4560F = null;
        this.f4562H = null;
        this.f4563I = null;
        this.f4561G = false;
        this.f4558D = null;
        C8460xo c8460xo = this.f4557C;
        if (c8460xo != null) {
            c8460xo.flush();
        }
        this.f4567t.clear();
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: s */
    public final void mo2428s() {
        m2422D();
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: t */
    public final void mo2429t() {
        m2422D();
        this.f4555A = Math.min(this.f4555A, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r7) goto L15;
     */
    @Override // p000.AbstractC0578Im
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo2430w(androidx.media3.common.Format[] r6, long r7, long r9) {
        /*
            r5 = this;
            Dr0 r6 = r5.f4570w
            long r6 = r6.f2966b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 == 0) goto L31
            java.util.ArrayDeque r6 = r5.f4567t
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L26
            long r7 = r5.f4572y
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r2 == 0) goto L31
            long r2 = r5.f4571x
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 == 0) goto L26
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 < 0) goto L26
            goto L31
        L26:
            Dr0 r7 = new Dr0
            long r0 = r5.f4572y
            r7.<init>(r0, r9)
            r6.add(r7)
            return
        L31:
            Dr0 r6 = new Dr0
            r6.<init>(r0, r9)
            r5.f4570w = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8958Fr0.mo2430w(androidx.media3.common.Format[], long, long):void");
    }
}
