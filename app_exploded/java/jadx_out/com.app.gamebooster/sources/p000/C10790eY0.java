package p000;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PreviewingVideoGraph;
import androidx.media3.common.VideoFrameProcessor;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.MediaFormatUtil;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import androidx.media3.exoplayer.video.MediaCodecVideoDecoderException;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import org.apache.commons.net.nntp.NNTPReply;

/* renamed from: eY0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10790eY0 extends UX0 {

    /* renamed from: k1 */
    public static final int[] f44181k1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, NNTPReply.AUTHENTICATION_REQUIRED};

    /* renamed from: l1 */
    public static boolean f44182l1;

    /* renamed from: m1 */
    public static boolean f44183m1;

    /* renamed from: E0 */
    public final Context f44184E0;

    /* renamed from: F0 */
    public final boolean f44185F0;

    /* renamed from: G0 */
    public final C11250hJ1 f44186G0;

    /* renamed from: H0 */
    public final int f44187H0;

    /* renamed from: I0 */
    public final boolean f44188I0;

    /* renamed from: J0 */
    public final Vm2 f44189J0;

    /* renamed from: K0 */
    public final C0098BU f44190K0;

    /* renamed from: L0 */
    public C10463cY0 f44191L0;

    /* renamed from: M0 */
    public boolean f44192M0;

    /* renamed from: N0 */
    public boolean f44193N0;

    /* renamed from: O0 */
    public C0145CC f44194O0;

    /* renamed from: P0 */
    public boolean f44195P0;

    /* renamed from: Q0 */
    public List f44196Q0;

    /* renamed from: R0 */
    public Surface f44197R0;

    /* renamed from: S0 */
    public C11978lo1 f44198S0;

    /* renamed from: T0 */
    public Size f44199T0;

    /* renamed from: U0 */
    public boolean f44200U0;

    /* renamed from: V0 */
    public int f44201V0;

    /* renamed from: W0 */
    public long f44202W0;

    /* renamed from: X0 */
    public int f44203X0;

    /* renamed from: Y0 */
    public int f44204Y0;

    /* renamed from: Z0 */
    public int f44205Z0;

    /* renamed from: a1 */
    public long f44206a1;

    /* renamed from: b1 */
    public int f44207b1;

    /* renamed from: c1 */
    public long f44208c1;

    /* renamed from: d1 */
    public VideoSize f44209d1;

    /* renamed from: e1 */
    public VideoSize f44210e1;

    /* renamed from: f1 */
    public int f44211f1;

    /* renamed from: g1 */
    public boolean f44212g1;

    /* renamed from: h1 */
    public int f44213h1;

    /* renamed from: i1 */
    public C10627dY0 f44214i1;

    /* renamed from: j1 */
    public Um2 f44215j1;

    public C10790eY0(Context context, IX0 ix0, Handler handler, InterfaceC10835en2 interfaceC10835en2) {
        super(2, ix0, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.f44184E0 = applicationContext;
        this.f44187H0 = 50;
        this.f44186G0 = new C11250hJ1(handler, interfaceC10835en2);
        this.f44185F0 = true;
        this.f44189J0 = new Vm2(applicationContext, this);
        this.f44190K0 = new C0098BU();
        this.f44188I0 = "NVIDIA".equals(Util.MANUFACTURER);
        this.f44199T0 = Size.UNKNOWN;
        this.f44201V0 = 1;
        this.f44209d1 = VideoSize.UNKNOWN;
        this.f44213h1 = 0;
        this.f44210e1 = null;
        this.f44211f1 = -1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x0736, code lost:
    
        if (r0.equals("ELUGA_Ray_X") == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x08b7, code lost:
    
        if (r13.equals("JSN-L21") == false) goto L664;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008b A[FALL_THROUGH] */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m29134u0(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 3206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10790eY0.m29134u0(java.lang.String):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0081, code lost:
    
        if (r3.equals("video/av01") == false) goto L18;
     */
    /* renamed from: v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m29135v0(p000.NX0 r10, androidx.media3.common.Format r11) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10790eY0.m29135v0(NX0, androidx.media3.common.Format):int");
    }

    /* renamed from: w0 */
    public static List m29136w0(Context context, VX0 vx0, Format format, boolean z, boolean z2) {
        List m9281e;
        String str = format.sampleMimeType;
        if (str == null) {
            C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
            return C11081gG1.f45491e;
        }
        if (Util.SDK_INT >= 26 && MimeTypes.VIDEO_DOLBY_VISION.equals(str) && !AbstractC10300bY0.m10663a(context)) {
            String m9278b = AbstractC10137aY0.m9278b(format);
            if (m9278b == null) {
                C11663js0 c11663js02 = AbstractC12315ns0.f53588b;
                m9281e = C11081gG1.f45491e;
            } else {
                vx0.getClass();
                m9281e = AbstractC10137aY0.m9281e(m9278b, z, z2);
            }
            if (!m9281e.isEmpty()) {
                return m9281e;
            }
        }
        return AbstractC10137aY0.m9283g(vx0, format, z, z2);
    }

    /* renamed from: x0 */
    public static int m29137x0(NX0 nx0, Format format) {
        if (format.maxInputSize == -1) {
            return m29135v0(nx0, format);
        }
        int size = format.initializationData.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += format.initializationData.get(i2).length;
        }
        return format.maxInputSize + i;
    }

    /* renamed from: A0 */
    public final void m29138A0() {
        int i;
        JX0 jx0;
        if (!this.f44212g1 || (i = Util.SDK_INT) < 23 || (jx0 = this.f15497K) == null) {
            return;
        }
        this.f44214i1 = new C10627dY0(this, jx0);
        if (i >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            jx0.mo3806b(bundle);
        }
    }

    @Override // p000.UX0
    /* renamed from: B */
    public final C0762LM mo4416B(NX0 nx0, Format format, Format format2) {
        C0762LM m4996b = nx0.m4996b(format, format2);
        int i = m4996b.f8654e;
        C10463cY0 c10463cY0 = (C10463cY0) Assertions.checkNotNull(this.f44191L0);
        if (format2.width > c10463cY0.f22584a || format2.height > c10463cY0.f22585b) {
            i |= 256;
        }
        if (m29137x0(nx0, format2) > c10463cY0.f22586c) {
            i |= 64;
        }
        int i2 = i;
        return new C0762LM(nx0.f10236a, format, format2, i2 != 0 ? 0 : m4996b.f8653d, i2);
    }

    /* renamed from: B0 */
    public final void m29139B0() {
        Surface surface = this.f44197R0;
        C11978lo1 c11978lo1 = this.f44198S0;
        if (surface == c11978lo1) {
            this.f44197R0 = null;
        }
        if (c11978lo1 != null) {
            c11978lo1.release();
            this.f44198S0 = null;
        }
    }

    @Override // p000.UX0
    /* renamed from: C */
    public final MediaCodecDecoderException mo7325C(IllegalStateException illegalStateException, NX0 nx0) {
        Surface surface = this.f44197R0;
        MediaCodecVideoDecoderException mediaCodecVideoDecoderException = new MediaCodecVideoDecoderException(illegalStateException, nx0);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return mediaCodecVideoDecoderException;
    }

    /* renamed from: C0 */
    public final void m29140C0(JX0 jx0, int i) {
        Surface surface;
        TraceUtil.beginSection("releaseOutputBuffer");
        jx0.mo3816l(i, true);
        TraceUtil.endSection();
        this.f15547z0.f6334e++;
        this.f44204Y0 = 0;
        if (this.f44194O0 == null) {
            m29147z0(this.f44209d1);
            Vm2 vm2 = this.f44189J0;
            boolean z = vm2.f16476d != 3;
            vm2.f16476d = 3;
            vm2.f16478f = Util.msToUs(vm2.f16483k.elapsedRealtime());
            if (!z || (surface = this.f44197R0) == null) {
                return;
            }
            C11250hJ1 c11250hJ1 = this.f44186G0;
            Handler handler = (Handler) c11250hJ1.f46215a;
            if (handler != null) {
                handler.post(new RunnableC10508cn2(c11250hJ1, surface, SystemClock.elapsedRealtime(), 0));
            }
            this.f44200U0 = true;
        }
    }

    /* renamed from: D0 */
    public final void m29141D0(JX0 jx0, int i, long j) {
        Surface surface;
        TraceUtil.beginSection("releaseOutputBuffer");
        jx0.mo3813i(i, j);
        TraceUtil.endSection();
        this.f15547z0.f6334e++;
        this.f44204Y0 = 0;
        if (this.f44194O0 == null) {
            m29147z0(this.f44209d1);
            Vm2 vm2 = this.f44189J0;
            boolean z = vm2.f16476d != 3;
            vm2.f16476d = 3;
            vm2.f16478f = Util.msToUs(vm2.f16483k.elapsedRealtime());
            if (!z || (surface = this.f44197R0) == null) {
                return;
            }
            C11250hJ1 c11250hJ1 = this.f44186G0;
            Handler handler = (Handler) c11250hJ1.f46215a;
            if (handler != null) {
                handler.post(new RunnableC10508cn2(c11250hJ1, surface, SystemClock.elapsedRealtime(), 0));
            }
            this.f44200U0 = true;
        }
    }

    /* renamed from: E0 */
    public final boolean m29142E0(NX0 nx0) {
        if (Util.SDK_INT < 23 || this.f44212g1 || m29134u0(nx0.f10236a)) {
            return false;
        }
        return !nx0.f10241f || C11978lo1.m32319a(this.f44184E0);
    }

    /* renamed from: F0 */
    public final void m29143F0(JX0 jx0, int i) {
        TraceUtil.beginSection("skipVideoBuffer");
        jx0.mo3816l(i, false);
        TraceUtil.endSection();
        this.f15547z0.f6335f++;
    }

    /* renamed from: G0 */
    public final void m29144G0(int i, int i2) {
        C0552IM c0552im = this.f15547z0;
        c0552im.f6337h += i;
        int i3 = i + i2;
        c0552im.f6336g += i3;
        this.f44203X0 += i3;
        int i4 = this.f44204Y0 + i3;
        this.f44204Y0 = i4;
        c0552im.f6338i = Math.max(i4, c0552im.f6338i);
        int i5 = this.f44187H0;
        if (i5 <= 0 || this.f44203X0 < i5) {
            return;
        }
        m29146y0();
    }

    /* renamed from: H0 */
    public final void m29145H0(long j) {
        C0552IM c0552im = this.f15547z0;
        c0552im.f6340k += j;
        c0552im.f6341l++;
        this.f44206a1 += j;
        this.f44207b1++;
    }

    @Override // p000.UX0
    /* renamed from: K */
    public final int mo7333K(C0616JM c0616jm) {
        return (Util.SDK_INT < 34 || !this.f44212g1 || c0616jm.f7067g >= this.f6592l) ? 0 : 32;
    }

    @Override // p000.UX0
    /* renamed from: L */
    public final boolean mo7334L() {
        return this.f44212g1 && Util.SDK_INT < 23;
    }

    @Override // p000.UX0
    /* renamed from: M */
    public final float mo4417M(float f, Format[] formatArr) {
        float f2 = -1.0f;
        for (Format format : formatArr) {
            float f3 = format.frameRate;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f) {
            return -1.0f;
        }
        return f2 * f;
    }

    @Override // p000.UX0
    /* renamed from: N */
    public final ArrayList mo4418N(VX0 vx0, Format format, boolean z) {
        List m29136w0 = m29136w0(this.f44184E0, vx0, format, z, this.f44212g1);
        Pattern pattern = AbstractC10137aY0.f20118a;
        ArrayList arrayList = new ArrayList(m29136w0);
        Collections.sort(arrayList, new C0880NA(new WX0(format, 0), 3));
        return arrayList;
    }

    @Override // p000.UX0
    /* renamed from: P */
    public final HX0 mo4420P(NX0 nx0, Format format, MediaCrypto mediaCrypto, float f) {
        C10463cY0 c10463cY0;
        Point point;
        int i;
        int i2;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        boolean z;
        Surface surface;
        Pair m9280d;
        int m29135v0;
        C11978lo1 c11978lo1 = this.f44198S0;
        if (c11978lo1 != null && c11978lo1.f51842a != nx0.f10241f) {
            m29139B0();
        }
        String str = nx0.f10238c;
        Format[] formatArr = (Format[]) Assertions.checkNotNull(this.f6590j);
        int i3 = format.width;
        int i4 = format.height;
        int m29137x0 = m29137x0(nx0, format);
        if (formatArr.length == 1) {
            if (m29137x0 != -1 && (m29135v0 = m29135v0(nx0, format)) != -1) {
                m29137x0 = Math.min((int) (m29137x0 * 1.5f), m29135v0);
            }
            c10463cY0 = new C10463cY0(i3, i4, m29137x0);
        } else {
            int length = formatArr.length;
            boolean z2 = false;
            for (int i5 = 0; i5 < length; i5++) {
                Format format2 = formatArr[i5];
                if (format.colorInfo != null && format2.colorInfo == null) {
                    format2 = format2.buildUpon().setColorInfo(format.colorInfo).build();
                }
                if (nx0.m4996b(format, format2).f8653d != 0) {
                    int i6 = format2.width;
                    z2 |= i6 == -1 || format2.height == -1;
                    i3 = Math.max(i3, i6);
                    i4 = Math.max(i4, format2.height);
                    m29137x0 = Math.max(m29137x0, m29137x0(nx0, format2));
                }
            }
            if (z2) {
                Log.m10132w("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i3 + "x" + i4);
                int i7 = format.height;
                int i8 = format.width;
                boolean z3 = i7 > i8;
                int i9 = z3 ? i7 : i8;
                if (z3) {
                    i7 = i8;
                }
                float f2 = i7 / i9;
                int i10 = 0;
                while (i10 < 9) {
                    int i11 = f44181k1[i10];
                    float f3 = f2;
                    int i12 = (int) (i11 * f3);
                    if (i11 <= i9 || i12 <= i7) {
                        break;
                    }
                    int i13 = i7;
                    boolean z4 = z3;
                    if (Util.SDK_INT >= 21) {
                        int i14 = z4 ? i12 : i11;
                        if (!z4) {
                            i11 = i12;
                        }
                        MediaCodecInfo.CodecCapabilities codecCapabilities = nx0.f10239d;
                        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                            i = i9;
                            point = null;
                        } else {
                            int widthAlignment = videoCapabilities.getWidthAlignment();
                            int heightAlignment = videoCapabilities.getHeightAlignment();
                            i = i9;
                            point = new Point(Util.ceilDivide(i14, widthAlignment) * widthAlignment, Util.ceilDivide(i11, heightAlignment) * heightAlignment);
                        }
                        float f4 = format.frameRate;
                        if (point != null) {
                            i2 = i10;
                            if (nx0.m5000f(point.x, point.y, f4)) {
                                break;
                            }
                        } else {
                            i2 = i10;
                        }
                        i10 = i2 + 1;
                        f2 = f3;
                        i7 = i13;
                        z3 = z4;
                        i9 = i;
                    } else {
                        i = i9;
                        i2 = i10;
                        try {
                            int ceilDivide = Util.ceilDivide(i11, 16) * 16;
                            int ceilDivide2 = Util.ceilDivide(i12, 16) * 16;
                            if (ceilDivide * ceilDivide2 <= AbstractC10137aY0.m9286j()) {
                                int i15 = z4 ? ceilDivide2 : ceilDivide;
                                if (!z4) {
                                    ceilDivide = ceilDivide2;
                                }
                                point = new Point(i15, ceilDivide);
                            } else {
                                i10 = i2 + 1;
                                f2 = f3;
                                i7 = i13;
                                z3 = z4;
                                i9 = i;
                            }
                        } catch (MediaCodecUtil$DecoderQueryException unused) {
                        }
                    }
                }
                point = null;
                if (point != null) {
                    i3 = Math.max(i3, point.x);
                    i4 = Math.max(i4, point.y);
                    m29137x0 = Math.max(m29137x0, m29135v0(nx0, format.buildUpon().setWidth(i3).setHeight(i4).build()));
                    Log.m10132w("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i3 + "x" + i4);
                }
            }
            c10463cY0 = new C10463cY0(i3, i4, m29137x0);
        }
        this.f44191L0 = c10463cY0;
        int i16 = this.f44212g1 ? this.f44213h1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", format.width);
        mediaFormat.setInteger("height", format.height);
        MediaFormatUtil.setCsdBuffers(mediaFormat, format.initializationData);
        MediaFormatUtil.maybeSetFloat(mediaFormat, "frame-rate", format.frameRate);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "rotation-degrees", format.rotationDegrees);
        MediaFormatUtil.maybeSetColorInfo(mediaFormat, format.colorInfo);
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(format.sampleMimeType) && (m9280d = AbstractC10137aY0.m9280d(format)) != null) {
            MediaFormatUtil.maybeSetInteger(mediaFormat, "profile", ((Integer) m9280d.first).intValue());
        }
        mediaFormat.setInteger("max-width", c10463cY0.f22584a);
        mediaFormat.setInteger("max-height", c10463cY0.f22585b);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "max-input-size", c10463cY0.f22586c);
        int i17 = Util.SDK_INT;
        if (i17 >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (this.f44188I0) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i16 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i16);
        }
        if (i17 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f44211f1));
        }
        if (this.f44197R0 == null) {
            if (!m29142E0(nx0)) {
                throw new IllegalStateException();
            }
            if (this.f44198S0 == null) {
                this.f44198S0 = C11978lo1.m32320b(this.f44184E0, nx0.f10241f);
            }
            this.f44197R0 = this.f44198S0;
        }
        C0145CC c0145cc = this.f44194O0;
        if (c0145cc != null && !Util.isFrameDropAllowedOnSurfaceInput(c0145cc.f1707a)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        C0145CC c0145cc2 = this.f44194O0;
        if (c0145cc2 != null) {
            Assertions.checkState(c0145cc2.m1124c());
            surface = ((VideoFrameProcessor) Assertions.checkStateNotNull(c0145cc2.f1711e)).getInputSurface();
        } else {
            surface = this.f44197R0;
        }
        return new HX0(nx0, mediaFormat, format, surface, mediaCrypto);
    }

    @Override // p000.UX0
    /* renamed from: Q */
    public final void mo4421Q(C0616JM c0616jm) {
        if (this.f44193N0) {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(c0616jm.f7068h);
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        JX0 jx0 = (JX0) Assertions.checkNotNull(this.f15497K);
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        jx0.mo3806b(bundle);
                    }
                }
            }
        }
    }

    @Override // p000.UX0
    /* renamed from: V */
    public final void mo4422V(Exception exc) {
        Log.m10129e("MediaCodecVideoRenderer", "Video codec error", exc);
        C11250hJ1 c11250hJ1 = this.f44186G0;
        Handler handler = (Handler) c11250hJ1.f46215a;
        if (handler != null) {
            handler.post(new QI1(28, c11250hJ1, exc));
        }
    }

    @Override // p000.UX0
    /* renamed from: W */
    public final void mo4423W(long j, long j2, String str) {
        String str2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        C11250hJ1 c11250hJ1 = this.f44186G0;
        Handler handler = (Handler) c11250hJ1.f46215a;
        if (handler != null) {
            str2 = str;
            handler.post(new RunnableC1247Sj(j, str2, 1, j2, c11250hJ1));
        } else {
            str2 = str;
        }
        this.f44192M0 = m29134u0(str2);
        NX0 nx0 = (NX0) Assertions.checkNotNull(this.f15504R);
        nx0.getClass();
        boolean z = false;
        if (Util.SDK_INT >= 29 && MimeTypes.VIDEO_VP9.equals(nx0.f10237b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = nx0.f10239d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (codecProfileLevelArr[i].profile == 16384) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.f44193N0 = z;
        m29138A0();
    }

    @Override // p000.UX0
    /* renamed from: X */
    public final void mo4424X(String str) {
        C11250hJ1 c11250hJ1 = this.f44186G0;
        Handler handler = (Handler) c11250hJ1.f46215a;
        if (handler != null) {
            handler.post(new QI1(29, c11250hJ1, str));
        }
    }

    @Override // p000.UX0
    /* renamed from: Y */
    public final C0762LM mo4425Y(C11197gz2 c11197gz2) {
        C0762LM mo4425Y = super.mo4425Y(c11197gz2);
        Format format = (Format) Assertions.checkNotNull((Format) c11197gz2.f45980c);
        C11250hJ1 c11250hJ1 = this.f44186G0;
        Handler handler = (Handler) c11250hJ1.f46215a;
        if (handler != null) {
            handler.post(new RunnableC12808qs1(c11250hJ1, format, mo4425Y, 11));
        }
        return mo4425Y;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0121  */
    @Override // p000.UX0
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo4426Z(androidx.media3.common.Format r10, android.media.MediaFormat r11) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10790eY0.mo4426Z(androidx.media3.common.Format, android.media.MediaFormat):void");
    }

    @Override // p000.TG1
    /* renamed from: b */
    public final void mo6988b() {
        C0145CC c0145cc = this.f44194O0;
        if (c0145cc != null) {
            Vm2 vm2 = c0145cc.f1722p.f2511c;
            if (vm2.f16476d == 0) {
                vm2.f16476d = 1;
                return;
            }
            return;
        }
        Vm2 vm22 = this.f44189J0;
        if (vm22.f16476d == 0) {
            vm22.f16476d = 1;
        }
    }

    @Override // p000.UX0
    /* renamed from: b0 */
    public final void mo7339b0(long j) {
        super.mo7339b0(j);
        if (this.f44212g1) {
            return;
        }
        this.f44205Z0--;
    }

    @Override // p000.UX0
    /* renamed from: c0 */
    public final void mo4428c0() {
        C0145CC c0145cc = this.f44194O0;
        if (c0145cc != null) {
            long j = this.f15485A0.f14768c;
            c0145cc.f1715i |= c0145cc.f1714h != j;
            c0145cc.f1714h = j;
        } else {
            this.f44189J0.m7748c(2);
        }
        m29138A0();
    }

    @Override // p000.UX0
    /* renamed from: d0 */
    public final void mo7340d0(C0616JM c0616jm) {
        Surface surface;
        boolean z = this.f44212g1;
        if (!z) {
            this.f44205Z0++;
        }
        if (Util.SDK_INT >= 23 || !z) {
            return;
        }
        long j = c0616jm.f7067g;
        m7352t0(j);
        m29147z0(this.f44209d1);
        this.f15547z0.f6334e++;
        Vm2 vm2 = this.f44189J0;
        boolean z2 = vm2.f16476d != 3;
        vm2.f16476d = 3;
        vm2.f16478f = Util.msToUs(vm2.f16483k.elapsedRealtime());
        if (z2 && (surface = this.f44197R0) != null) {
            C11250hJ1 c11250hJ1 = this.f44186G0;
            Handler handler = (Handler) c11250hJ1.f46215a;
            if (handler != null) {
                handler.post(new RunnableC10508cn2(c11250hJ1, surface, SystemClock.elapsedRealtime(), 0));
            }
            this.f44200U0 = true;
        }
        mo7339b0(j);
    }

    @Override // p000.UX0
    /* renamed from: e0 */
    public final void mo7341e0(Format format) {
        C0145CC c0145cc = this.f44194O0;
        if (c0145cc == null || c0145cc.m1124c()) {
            return;
        }
        try {
            this.f44194O0.m1123b(format);
        } catch (VideoSink$VideoSinkException e) {
            throw m3666l(e, format, false, PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // p000.UX0
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo4429g0(long r21, long r23, p000.JX0 r25, java.nio.ByteBuffer r26, int r27, int r28, int r29, long r30, boolean r32, boolean r33, androidx.media3.common.Format r34) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10790eY0.mo4429g0(long, long, JX0, java.nio.ByteBuffer, int, int, int, long, boolean, boolean, androidx.media3.common.Format):boolean");
    }

    @Override // p000.TG1, p000.UG1
    public final String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // p000.UX0, p000.TG1
    /* renamed from: h */
    public final void mo6990h(float f, float f2) {
        super.mo6990h(f, f2);
        C0145CC c0145cc = this.f44194O0;
        if (c0145cc == null) {
            Vm2 vm2 = this.f44189J0;
            if (f == vm2.f16482j) {
                return;
            }
            vm2.f16482j = f;
            Zm2 zm2 = vm2.f16474b;
            zm2.f19586i = f;
            zm2.f19590m = 0L;
            zm2.f19593p = -1L;
            zm2.f19591n = -1L;
            zm2.m9053d(false);
            return;
        }
        C10182an2 c10182an2 = c0145cc.f1722p.f2512d;
        c10182an2.getClass();
        Assertions.checkArgument(f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Vm2 vm22 = c10182an2.f20334b;
        if (f == vm22.f16482j) {
            return;
        }
        vm22.f16482j = f;
        Zm2 zm22 = vm22.f16474b;
        zm22.f19586i = f;
        zm22.f19590m = 0L;
        zm22.f19593p = -1L;
        zm22.f19591n = -1L;
        zm22.m9053d(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11, types: [android.view.Surface] */
    @Override // p000.AbstractC0578Im, p000.InterfaceC13777wp1
    public final void handleMessage(int i, Object obj) {
        Handler handler;
        Vm2 vm2 = this.f44189J0;
        if (i == 1) {
            C11978lo1 c11978lo1 = obj instanceof Surface ? (Surface) obj : null;
            if (c11978lo1 == null) {
                C11978lo1 c11978lo12 = this.f44198S0;
                if (c11978lo12 != null) {
                    c11978lo1 = c11978lo12;
                } else {
                    NX0 nx0 = this.f15504R;
                    if (nx0 != null && m29142E0(nx0)) {
                        c11978lo1 = C11978lo1.m32320b(this.f44184E0, nx0.f10241f);
                        this.f44198S0 = c11978lo1;
                    }
                }
            }
            Surface surface = this.f44197R0;
            C11250hJ1 c11250hJ1 = this.f44186G0;
            if (surface == c11978lo1) {
                if (c11978lo1 == null || c11978lo1 == this.f44198S0) {
                    return;
                }
                VideoSize videoSize = this.f44210e1;
                if (videoSize != null) {
                    c11250hJ1.m30033m(videoSize);
                }
                Surface surface2 = this.f44197R0;
                if (surface2 == null || !this.f44200U0 || (handler = (Handler) c11250hJ1.f46215a) == null) {
                    return;
                }
                handler.post(new RunnableC10508cn2(c11250hJ1, surface2, SystemClock.elapsedRealtime(), 0));
                return;
            }
            this.f44197R0 = c11978lo1;
            if (this.f44194O0 == null) {
                vm2.m7752g(c11978lo1);
            }
            this.f44200U0 = false;
            int i2 = this.f6588h;
            JX0 jx0 = this.f15497K;
            if (jx0 != null && this.f44194O0 == null) {
                if (Util.SDK_INT < 23 || c11978lo1 == null || this.f44192M0) {
                    m7344i0();
                    m7337T();
                } else {
                    jx0.mo3812h(c11978lo1);
                }
            }
            if (c11978lo1 == null || c11978lo1 == this.f44198S0) {
                this.f44210e1 = null;
                C0145CC c0145cc = this.f44194O0;
                if (c0145cc != null) {
                    C0212DC c0212dc = c0145cc.f1722p;
                    Size size = Size.UNKNOWN;
                    c0212dc.m1478a(null, size.getWidth(), size.getHeight());
                    c0212dc.f2520l = null;
                }
            } else {
                VideoSize videoSize2 = this.f44210e1;
                if (videoSize2 != null) {
                    c11250hJ1.m30033m(videoSize2);
                }
                if (i2 == 2) {
                    vm2.f16481i = true;
                    vm2.f16480h = vm2.f16483k.elapsedRealtime() + C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS;
                }
            }
            m29138A0();
            return;
        }
        if (i == 7) {
            Um2 um2 = (Um2) Assertions.checkNotNull(obj);
            this.f44215j1 = um2;
            C0145CC c0145cc2 = this.f44194O0;
            if (c0145cc2 != null) {
                c0145cc2.f1722p.f2517i = um2;
                return;
            }
            return;
        }
        if (i == 10) {
            int intValue = ((Integer) Assertions.checkNotNull(obj)).intValue();
            if (this.f44213h1 != intValue) {
                this.f44213h1 = intValue;
                if (this.f44212g1) {
                    m7344i0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 16) {
            this.f44211f1 = ((Integer) Assertions.checkNotNull(obj)).intValue();
            JX0 jx02 = this.f15497K;
            if (jx02 != null && Util.SDK_INT >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.f44211f1));
                jx02.mo3806b(bundle);
                return;
            }
            return;
        }
        if (i == 4) {
            int intValue2 = ((Integer) Assertions.checkNotNull(obj)).intValue();
            this.f44201V0 = intValue2;
            JX0 jx03 = this.f15497K;
            if (jx03 != null) {
                jx03.setVideoScalingMode(intValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            int intValue3 = ((Integer) Assertions.checkNotNull(obj)).intValue();
            Zm2 zm2 = vm2.f16474b;
            if (zm2.f19587j == intValue3) {
                return;
            }
            zm2.f19587j = intValue3;
            zm2.m9053d(true);
            return;
        }
        if (i == 13) {
            List list = (List) Assertions.checkNotNull(obj);
            this.f44196Q0 = list;
            C0145CC c0145cc3 = this.f44194O0;
            if (c0145cc3 != null) {
                ArrayList arrayList = c0145cc3.f1709c;
                if (arrayList.equals(list)) {
                    return;
                }
                arrayList.clear();
                arrayList.addAll(list);
                c0145cc3.m1125d();
                return;
            }
            return;
        }
        if (i != 14) {
            if (i == 11) {
                this.f15492F = (SG1) obj;
                return;
            }
            return;
        }
        Size size2 = (Size) Assertions.checkNotNull(obj);
        if (size2.getWidth() == 0 || size2.getHeight() == 0) {
            return;
        }
        this.f44199T0 = size2;
        C0145CC c0145cc4 = this.f44194O0;
        if (c0145cc4 != null) {
            c0145cc4.m1127f((Surface) Assertions.checkStateNotNull(this.f44197R0), size2);
        }
    }

    @Override // p000.AbstractC0578Im, p000.TG1
    public final boolean isEnded() {
        if (!this.f15539v0) {
            return false;
        }
        C0145CC c0145cc = this.f44194O0;
        if (c0145cc == null) {
            return true;
        }
        if (!c0145cc.m1124c()) {
            return false;
        }
        long j = c0145cc.f1716j;
        if (j == C1848C.TIME_UNSET) {
            return false;
        }
        C0212DC c0212dc = c0145cc.f1722p;
        if (c0212dc.f2521m != 0) {
            return false;
        }
        long j2 = c0212dc.f2512d.f20342j;
        return j2 != C1848C.TIME_UNSET && j2 >= j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r0.f2512d.f20334b.m7747b(true) != false) goto L12;
     */
    @Override // p000.UX0, p000.TG1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isReady() {
        /*
            r4 = this;
            boolean r0 = super.isReady()
            r1 = 1
            if (r0 == 0) goto L23
            CC r0 = r4.f44194O0
            if (r0 == 0) goto L21
            boolean r2 = r0.m1124c()
            if (r2 == 0) goto L23
            DC r0 = r0.f1722p
            int r2 = r0.f2521m
            if (r2 != 0) goto L23
            an2 r0 = r0.f2512d
            Vm2 r0 = r0.f20334b
            boolean r0 = r0.m7747b(r1)
            if (r0 == 0) goto L23
        L21:
            r0 = r1
            goto L24
        L23:
            r0 = 0
        L24:
            if (r0 == 0) goto L37
            lo1 r2 = r4.f44198S0
            if (r2 == 0) goto L2e
            android.view.Surface r3 = r4.f44197R0
            if (r3 == r2) goto L36
        L2e:
            JX0 r2 = r4.f15497K
            if (r2 == 0) goto L36
            boolean r2 = r4.f44212g1
            if (r2 == 0) goto L37
        L36:
            return r1
        L37:
            Vm2 r1 = r4.f44189J0
            boolean r0 = r1.m7747b(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10790eY0.isReady():boolean");
    }

    @Override // p000.UX0, p000.TG1
    /* renamed from: j */
    public final void mo2424j(long j, long j2) {
        super.mo2424j(j, j2);
        C0145CC c0145cc = this.f44194O0;
        if (c0145cc != null) {
            try {
                c0145cc.m1126e(j, j2);
            } catch (VideoSink$VideoSinkException e) {
                throw m3666l(e, e.f21262a, false, PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED);
            }
        }
    }

    @Override // p000.UX0
    /* renamed from: k0 */
    public final void mo7345k0() {
        super.mo7345k0();
        this.f44205Z0 = 0;
    }

    @Override // p000.UX0
    /* renamed from: o0 */
    public final boolean mo7349o0(NX0 nx0) {
        return this.f44197R0 != null || m29142E0(nx0);
    }

    @Override // p000.UX0, p000.AbstractC0578Im
    /* renamed from: p */
    public final void mo2425p() {
        C11250hJ1 c11250hJ1 = this.f44186G0;
        this.f44210e1 = null;
        C0145CC c0145cc = this.f44194O0;
        if (c0145cc != null) {
            c0145cc.f1722p.f2511c.m7748c(0);
        } else {
            this.f44189J0.m7748c(0);
        }
        m29138A0();
        this.f44200U0 = false;
        this.f44214i1 = null;
        try {
            super.mo2425p();
            C0552IM c0552im = this.f15547z0;
            c11250hJ1.getClass();
            synchronized (c0552im) {
            }
            Handler handler = (Handler) c11250hJ1.f46215a;
            if (handler != null) {
                handler.post(new RunnableC10672dn2(c11250hJ1, c0552im, 1));
            }
            c11250hJ1.m30033m(VideoSize.UNKNOWN);
        } catch (Throwable th) {
            C0552IM c0552im2 = this.f15547z0;
            c11250hJ1.getClass();
            synchronized (c0552im2) {
                Handler handler2 = (Handler) c11250hJ1.f46215a;
                if (handler2 != null) {
                    handler2.post(new RunnableC10672dn2(c11250hJ1, c0552im2, 1));
                }
                c11250hJ1.m30033m(VideoSize.UNKNOWN);
                throw th;
            }
        }
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: q */
    public final void mo2426q(boolean z, boolean z2) {
        this.f15547z0 = new C0552IM();
        boolean z3 = m3668n().f16176b;
        Assertions.checkState((z3 && this.f44213h1 == 0) ? false : true);
        if (this.f44212g1 != z3) {
            this.f44212g1 = z3;
            m7344i0();
        }
        C0552IM c0552im = this.f15547z0;
        C11250hJ1 c11250hJ1 = this.f44186G0;
        Handler handler = (Handler) c11250hJ1.f46215a;
        if (handler != null) {
            handler.post(new RunnableC10672dn2(c11250hJ1, c0552im, 0));
        }
        boolean z4 = this.f44195P0;
        Vm2 vm2 = this.f44189J0;
        if (!z4) {
            if ((this.f44196Q0 != null || !this.f44185F0) && this.f44194O0 == null) {
                C8287vC c8287vC = new C8287vC(this.f44184E0, vm2);
                c8287vC.f58894e = m3667m();
                Assertions.checkState(!c8287vC.f58895f);
                if (c8287vC.f58893d == null) {
                    if (c8287vC.f58892c == null) {
                        c8287vC.f58892c = new C8554zC();
                    }
                    c8287vC.f58893d = new C0014AC(c8287vC.f58892c);
                }
                C0212DC c0212dc = new C0212DC(c8287vC);
                c8287vC.f58895f = true;
                this.f44194O0 = c0212dc.f2510b;
            }
            this.f44195P0 = true;
        }
        C0145CC c0145cc = this.f44194O0;
        if (c0145cc == null) {
            vm2.f16483k = m3667m();
            vm2.f16476d = z2 ? 1 : 0;
            return;
        }
        c0145cc.f1720n = new Q71(this);
        c0145cc.f1721o = EnumC1490WT.f16950a;
        Um2 um2 = this.f44215j1;
        if (um2 != null) {
            c0145cc.f1722p.f2517i = um2;
        }
        if (this.f44197R0 != null && !this.f44199T0.equals(Size.UNKNOWN)) {
            this.f44194O0.m1127f(this.f44197R0, this.f44199T0);
        }
        C0145CC c0145cc2 = this.f44194O0;
        float f = this.f15495I;
        C10182an2 c10182an2 = c0145cc2.f1722p.f2512d;
        c10182an2.getClass();
        Assertions.checkArgument(f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Vm2 vm22 = c10182an2.f20334b;
        if (f != vm22.f16482j) {
            vm22.f16482j = f;
            Zm2 zm2 = vm22.f16474b;
            zm2.f19586i = f;
            zm2.f19590m = 0L;
            zm2.f19593p = -1L;
            zm2.f19591n = -1L;
            zm2.m9053d(false);
        }
        List list = this.f44196Q0;
        if (list != null) {
            C0145CC c0145cc3 = this.f44194O0;
            ArrayList arrayList = c0145cc3.f1709c;
            if (!arrayList.equals(list)) {
                arrayList.clear();
                arrayList.addAll(list);
                c0145cc3.m1125d();
            }
        }
        this.f44194O0.f1722p.f2511c.f16476d = z2 ? 1 : 0;
    }

    @Override // p000.UX0
    /* renamed from: q0 */
    public final int mo4432q0(VX0 vx0, Format format) {
        boolean z;
        int i = 0;
        if (!MimeTypes.isVideo(format.sampleMimeType)) {
            return UG1.m7298c(0, 0, 0, 0);
        }
        boolean z2 = format.drmInitData != null;
        Context context = this.f44184E0;
        List m29136w0 = m29136w0(context, vx0, format, z2, false);
        if (z2 && m29136w0.isEmpty()) {
            m29136w0 = m29136w0(context, vx0, format, false, false);
        }
        if (m29136w0.isEmpty()) {
            return UG1.m7298c(1, 0, 0, 0);
        }
        int i2 = format.cryptoType;
        if (i2 != 0 && i2 != 2) {
            return UG1.m7298c(2, 0, 0, 0);
        }
        NX0 nx0 = (NX0) m29136w0.get(0);
        boolean m4998d = nx0.m4998d(format);
        if (!m4998d) {
            for (int i3 = 1; i3 < m29136w0.size(); i3++) {
                NX0 nx02 = (NX0) m29136w0.get(i3);
                if (nx02.m4998d(format)) {
                    z = false;
                    m4998d = true;
                    nx0 = nx02;
                    break;
                }
            }
        }
        z = true;
        int i4 = 3;
        int i5 = m4998d ? 4 : 3;
        int i6 = nx0.m4999e(format) ? 16 : 8;
        int i7 = nx0.f10242g ? 64 : 0;
        int i8 = z ? 128 : 0;
        if (Util.SDK_INT >= 26 && MimeTypes.VIDEO_DOLBY_VISION.equals(format.sampleMimeType) && !AbstractC10300bY0.m10663a(context)) {
            i8 = 256;
        }
        if (m4998d) {
            List m29136w02 = m29136w0(context, vx0, format, z2, true);
            if (!m29136w02.isEmpty()) {
                Pattern pattern = AbstractC10137aY0.f20118a;
                ArrayList arrayList = new ArrayList(m29136w02);
                Collections.sort(arrayList, new C0880NA(new WX0(format, i), i4));
                NX0 nx03 = (NX0) arrayList.get(0);
                if (nx03.m4998d(format) && nx03.m4999e(format)) {
                    i = 32;
                }
            }
        }
        return i5 | i6 | i | i7 | i8;
    }

    @Override // p000.UX0, p000.AbstractC0578Im
    /* renamed from: r */
    public final void mo2427r(long j, boolean z) {
        C0145CC c0145cc = this.f44194O0;
        if (c0145cc != null) {
            c0145cc.m1122a(true);
            C0145CC c0145cc2 = this.f44194O0;
            long j2 = this.f15485A0.f14768c;
            c0145cc2.f1715i |= c0145cc2.f1714h != j2;
            c0145cc2.f1714h = j2;
        }
        super.mo2427r(j, z);
        C0145CC c0145cc3 = this.f44194O0;
        Vm2 vm2 = this.f44189J0;
        if (c0145cc3 == null) {
            Zm2 zm2 = vm2.f16474b;
            zm2.f19590m = 0L;
            zm2.f19593p = -1L;
            zm2.f19591n = -1L;
            vm2.f16479g = C1848C.TIME_UNSET;
            vm2.f16477e = C1848C.TIME_UNSET;
            vm2.m7748c(1);
            vm2.f16480h = C1848C.TIME_UNSET;
        }
        if (z) {
            vm2.f16481i = false;
            vm2.f16480h = vm2.f16483k.elapsedRealtime() + C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS;
        }
        m29138A0();
        this.f44204Y0 = 0;
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: s */
    public final void mo2428s() {
        C0145CC c0145cc = this.f44194O0;
        if (c0145cc == null || !this.f44185F0) {
            return;
        }
        C0212DC c0212dc = c0145cc.f1722p;
        if (c0212dc.f2522n == 2) {
            return;
        }
        HandlerWrapper handlerWrapper = c0212dc.f2518j;
        if (handlerWrapper != null) {
            handlerWrapper.removeCallbacksAndMessages(null);
        }
        PreviewingVideoGraph previewingVideoGraph = c0212dc.f2519k;
        if (previewingVideoGraph != null) {
            previewingVideoGraph.release();
        }
        c0212dc.f2520l = null;
        c0212dc.f2522n = 2;
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: t */
    public final void mo2429t() {
        try {
            try {
                m7326D();
                m7344i0();
                InterfaceC7815oX interfaceC7815oX = this.f15491E;
                if (interfaceC7815oX != null) {
                    interfaceC7815oX.mo6569d(null);
                }
                this.f15491E = null;
            } catch (Throwable th) {
                InterfaceC7815oX interfaceC7815oX2 = this.f15491E;
                if (interfaceC7815oX2 != null) {
                    interfaceC7815oX2.mo6569d(null);
                }
                this.f15491E = null;
                throw th;
            }
        } finally {
            this.f44195P0 = false;
            if (this.f44198S0 != null) {
                m29139B0();
            }
        }
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: u */
    public final void mo3670u() {
        this.f44203X0 = 0;
        this.f44202W0 = m3667m().elapsedRealtime();
        this.f44206a1 = 0L;
        this.f44207b1 = 0;
        C0145CC c0145cc = this.f44194O0;
        if (c0145cc != null) {
            c0145cc.f1722p.f2511c.m7749d();
        } else {
            this.f44189J0.m7749d();
        }
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: v */
    public final void mo3671v() {
        m29146y0();
        int i = this.f44207b1;
        if (i != 0) {
            long j = this.f44206a1;
            C11250hJ1 c11250hJ1 = this.f44186G0;
            Handler handler = (Handler) c11250hJ1.f46215a;
            if (handler != null) {
                handler.post(new RunnableC10345bn2(c11250hJ1, i, 1, j));
            }
            this.f44206a1 = 0L;
            this.f44207b1 = 0;
        }
        C0145CC c0145cc = this.f44194O0;
        if (c0145cc != null) {
            c0145cc.f1722p.f2511c.m7750e();
        } else {
            this.f44189J0.m7750e();
        }
    }

    /* renamed from: y0 */
    public final void m29146y0() {
        if (this.f44203X0 > 0) {
            long elapsedRealtime = m3667m().elapsedRealtime();
            long j = elapsedRealtime - this.f44202W0;
            int i = this.f44203X0;
            C11250hJ1 c11250hJ1 = this.f44186G0;
            Handler handler = (Handler) c11250hJ1.f46215a;
            if (handler != null) {
                handler.post(new RunnableC10345bn2(c11250hJ1, i, j));
            }
            this.f44203X0 = 0;
            this.f44202W0 = elapsedRealtime;
        }
    }

    /* renamed from: z0 */
    public final void m29147z0(VideoSize videoSize) {
        if (videoSize.equals(VideoSize.UNKNOWN) || videoSize.equals(this.f44210e1)) {
            return;
        }
        this.f44210e1 = videoSize;
        this.f44186G0.m30033m(videoSize);
    }
}
