package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.audio.AudioProcessingPipeline;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.ToInt16PcmAudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.AudioSink$ConfigurationException;
import com.unity3d.services.UnityAdsConstants;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;

/* renamed from: mN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7671mN implements InterfaceC1571Xj {

    /* renamed from: m0 */
    public static final Object f52373m0 = new Object();

    /* renamed from: n0 */
    public static ExecutorService f52374n0;

    /* renamed from: o0 */
    public static int f52375o0;

    /* renamed from: A */
    public AudioAttributes f52376A;

    /* renamed from: B */
    public C6624gN f52377B;

    /* renamed from: C */
    public C6624gN f52378C;

    /* renamed from: D */
    public PlaybackParameters f52379D;

    /* renamed from: E */
    public boolean f52380E;

    /* renamed from: F */
    public ByteBuffer f52381F;

    /* renamed from: G */
    public int f52382G;

    /* renamed from: H */
    public long f52383H;

    /* renamed from: I */
    public long f52384I;

    /* renamed from: J */
    public long f52385J;

    /* renamed from: K */
    public long f52386K;

    /* renamed from: L */
    public int f52387L;

    /* renamed from: M */
    public boolean f52388M;

    /* renamed from: N */
    public boolean f52389N;

    /* renamed from: O */
    public long f52390O;

    /* renamed from: P */
    public float f52391P;

    /* renamed from: Q */
    public ByteBuffer f52392Q;

    /* renamed from: R */
    public int f52393R;

    /* renamed from: S */
    public ByteBuffer f52394S;

    /* renamed from: T */
    public byte[] f52395T;

    /* renamed from: U */
    public int f52396U;

    /* renamed from: V */
    public boolean f52397V;

    /* renamed from: W */
    public boolean f52398W;

    /* renamed from: X */
    public boolean f52399X;

    /* renamed from: Y */
    public boolean f52400Y;

    /* renamed from: Z */
    public boolean f52401Z;

    /* renamed from: a */
    public final Context f52402a;

    /* renamed from: a0 */
    public int f52403a0;

    /* renamed from: b */
    public final C0495HS f52404b;

    /* renamed from: b0 */
    public AuxEffectInfo f52405b0;

    /* renamed from: c */
    public final boolean f52406c;

    /* renamed from: c0 */
    public C0650Jj f52407c0;

    /* renamed from: d */
    public final C0733Kv f52408d;

    /* renamed from: d0 */
    public boolean f52409d0;

    /* renamed from: e */
    public final Te2 f52410e;

    /* renamed from: e0 */
    public long f52411e0;

    /* renamed from: f */
    public final C11081gG1 f52412f;

    /* renamed from: f0 */
    public long f52413f0;

    /* renamed from: g */
    public final C11081gG1 f52414g;

    /* renamed from: g0 */
    public boolean f52415g0;

    /* renamed from: h */
    public final ConditionVariable f52416h;

    /* renamed from: h0 */
    public boolean f52417h0;

    /* renamed from: i */
    public final C1971bk f52418i;

    /* renamed from: i0 */
    public Looper f52419i0;

    /* renamed from: j */
    public final ArrayDeque f52420j;

    /* renamed from: j0 */
    public long f52421j0;

    /* renamed from: k */
    public final boolean f52422k;

    /* renamed from: k0 */
    public long f52423k0;

    /* renamed from: l */
    public int f52424l;

    /* renamed from: l0 */
    public Handler f52425l0;

    /* renamed from: m */
    public C7603lN f52426m;

    /* renamed from: n */
    public final C8069rw f52427n;

    /* renamed from: o */
    public final C8069rw f52428o;

    /* renamed from: p */
    public final X81 f52429p;

    /* renamed from: q */
    public final InterfaceC6428dN f52430q;

    /* renamed from: r */
    public C13451up1 f52431r;

    /* renamed from: s */
    public K71 f52432s;

    /* renamed from: t */
    public C6559fN f52433t;

    /* renamed from: u */
    public C6559fN f52434u;

    /* renamed from: v */
    public AudioProcessingPipeline f52435v;

    /* renamed from: w */
    public AudioTrack f52436w;

    /* renamed from: x */
    public C0310Ej f52437x;

    /* renamed from: y */
    public C0575Ij f52438y;

    /* renamed from: z */
    public C6755iN f52439z;

    public C7671mN(C6491eN c6491eN) {
        C0310Ej c0310Ej;
        Context context = c6491eN.f44039a;
        this.f52402a = context;
        AudioAttributes audioAttributes = AudioAttributes.DEFAULT;
        this.f52376A = audioAttributes;
        if (context != null) {
            C0310Ej c0310Ej2 = C0310Ej.f3606c;
            int i = Util.SDK_INT;
            c0310Ej = C0310Ej.m1952c(context, audioAttributes, null);
        } else {
            c0310Ej = c6491eN.f44040b;
        }
        this.f52437x = c0310Ej;
        this.f52404b = c6491eN.f44041c;
        int i2 = Util.SDK_INT;
        this.f52406c = false;
        this.f52422k = false;
        this.f52424l = 0;
        this.f52429p = c6491eN.f44043e;
        this.f52430q = (InterfaceC6428dN) Assertions.checkNotNull(c6491eN.f44044f);
        ConditionVariable conditionVariable = new ConditionVariable(Clock.DEFAULT);
        this.f52416h = conditionVariable;
        conditionVariable.open();
        this.f52418i = new C1971bk(new C7466jN(this));
        C0733Kv c0733Kv = new C0733Kv();
        this.f52408d = c0733Kv;
        Te2 te2 = new Te2();
        te2.f14886e = Util.EMPTY_BYTE_ARRAY;
        this.f52410e = te2;
        ToInt16PcmAudioProcessor toInt16PcmAudioProcessor = new ToInt16PcmAudioProcessor();
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        Object[] objArr = {toInt16PcmAudioProcessor, c0733Kv, te2};
        AbstractC6490eM.m29074m(3, objArr);
        this.f52412f = AbstractC12315ns0.m32840m(3, objArr);
        this.f52414g = AbstractC12315ns0.m32846u(new C10149ac2());
        this.f52391P = 1.0f;
        this.f52403a0 = 0;
        this.f52405b0 = new AuxEffectInfo(0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        PlaybackParameters playbackParameters = PlaybackParameters.DEFAULT;
        this.f52378C = new C6624gN(playbackParameters, 0L, 0L);
        this.f52379D = playbackParameters;
        this.f52380E = false;
        this.f52420j = new ArrayDeque();
        this.f52427n = new C8069rw(1);
        this.f52428o = new C8069rw(1);
    }

    /* renamed from: m */
    public static boolean m32454m(AudioTrack audioTrack) {
        boolean isOffloadedPlayback;
        if (Util.SDK_INT < 29) {
            return false;
        }
        isOffloadedPlayback = audioTrack.isOffloadedPlayback();
        return isOffloadedPlayback;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m32455a(long r10) {
        /*
            r9 = this;
            boolean r0 = r9.m32473t()
            boolean r1 = r9.f52406c
            HS r2 = r9.f52404b
            if (r0 != 0) goto L2d
            boolean r0 = r9.f52409d0
            if (r0 != 0) goto L27
            fN r0 = r9.f52434u
            int r3 = r0.f44921c
            if (r3 != 0) goto L27
            androidx.media3.common.Format r0 = r0.f44919a
            int r0 = r0.pcmEncoding
            if (r1 == 0) goto L21
            boolean r0 = androidx.media3.common.util.Util.isEncodingHighResolutionPcm(r0)
            if (r0 == 0) goto L21
            goto L27
        L21:
            androidx.media3.common.PlaybackParameters r0 = r9.f52379D
            r2.applyPlaybackParameters(r0)
            goto L29
        L27:
            androidx.media3.common.PlaybackParameters r0 = androidx.media3.common.PlaybackParameters.DEFAULT
        L29:
            r9.f52379D = r0
        L2b:
            r4 = r0
            goto L30
        L2d:
            androidx.media3.common.PlaybackParameters r0 = androidx.media3.common.PlaybackParameters.DEFAULT
            goto L2b
        L30:
            boolean r0 = r9.f52409d0
            if (r0 != 0) goto L50
            fN r0 = r9.f52434u
            int r3 = r0.f44921c
            if (r3 != 0) goto L50
            androidx.media3.common.Format r0 = r0.f44919a
            int r0 = r0.pcmEncoding
            if (r1 == 0) goto L47
            boolean r0 = androidx.media3.common.util.Util.isEncodingHighResolutionPcm(r0)
            if (r0 == 0) goto L47
            goto L50
        L47:
            boolean r0 = r9.f52380E
            java.lang.Object r1 = r2.f5794b
            aU1 r1 = (p000.C10130aU1) r1
            r1.f20081g = r0
            goto L51
        L50:
            r0 = 0
        L51:
            r9.f52380E = r0
            gN r3 = new gN
            r0 = 0
            long r5 = java.lang.Math.max(r0, r10)
            fN r10 = r9.f52434u
            long r0 = r9.m32462h()
            int r10 = r10.f44923e
            long r7 = androidx.media3.common.util.Util.sampleCountToDurationUs(r0, r10)
            r3.<init>(r4, r5, r7)
            java.util.ArrayDeque r10 = r9.f52420j
            r10.add(r3)
            fN r10 = r9.f52434u
            androidx.media3.common.audio.AudioProcessingPipeline r10 = r10.f44927i
            r9.f52435v = r10
            r10.flush()
            K71 r10 = r9.f52432s
            if (r10 == 0) goto L93
            boolean r11 = r9.f52380E
            java.lang.Object r10 = r10.f7670b
            LX0 r10 = (p000.LX0) r10
            bA2 r10 = r10.f8729F0
            java.lang.Object r0 = r10.f21691a
            android.os.Handler r0 = (android.os.Handler) r0
            if (r0 == 0) goto L93
            n r1 = new n
            r2 = 1
            r1.<init>(r10, r11, r2)
            r0.post(r1)
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7671mN.m32455a(long):void");
    }

    /* renamed from: b */
    public final void m32456b(Format format, int[] iArr) {
        int i;
        int i2;
        int i3;
        boolean z;
        int i4;
        AudioProcessingPipeline audioProcessingPipeline;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int i8;
        int constrainValue;
        int m8136n;
        int[] iArr2;
        m32467n();
        boolean equals = MimeTypes.AUDIO_RAW.equals(format.sampleMimeType);
        boolean z3 = this.f52422k;
        if (equals) {
            Assertions.checkArgument(Util.isEncodingLinearPcm(format.pcmEncoding));
            int pcmFrameSize = Util.getPcmFrameSize(format.pcmEncoding, format.channelCount);
            C11500is0 c11500is0 = new C11500is0(4);
            int i9 = format.pcmEncoding;
            if (this.f52406c && Util.isEncodingHighResolutionPcm(i9)) {
                c11500is0.m29211d(this.f52414g);
            } else {
                c11500is0.m29211d(this.f52412f);
                c11500is0.m29209b((AudioProcessor[]) this.f52404b.f5793a);
            }
            AudioProcessingPipeline audioProcessingPipeline2 = new AudioProcessingPipeline(c11500is0.m31341g());
            if (audioProcessingPipeline2.equals(this.f52435v)) {
                audioProcessingPipeline2 = this.f52435v;
            }
            int i10 = format.encoderDelay;
            int i11 = format.encoderPadding;
            Te2 te2 = this.f52410e;
            te2.f14882a = i10;
            te2.f14883b = i11;
            if (Util.SDK_INT < 21 && format.channelCount == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i12 = 0; i12 < 6; i12++) {
                    iArr2[i12] = i12;
                }
            } else {
                iArr2 = iArr;
            }
            this.f52408d.f8275a = iArr2;
            try {
                AudioProcessor.AudioFormat configure = audioProcessingPipeline2.configure(new AudioProcessor.AudioFormat(format));
                int i13 = configure.encoding;
                int i14 = configure.sampleRate;
                int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(configure.channelCount);
                i = Util.getPcmFrameSize(i13, configure.channelCount);
                i6 = pcmFrameSize;
                i2 = i13;
                audioProcessingPipeline = audioProcessingPipeline2;
                i5 = i14;
                z2 = z3;
                i3 = audioTrackChannelConfig;
                z = false;
                i4 = 0;
            } catch (AudioProcessor.UnhandledAudioFormatException e) {
                throw new AudioSink$ConfigurationException(e, format);
            }
        } else {
            C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
            AudioProcessingPipeline audioProcessingPipeline3 = new AudioProcessingPipeline(C11081gG1.f45491e);
            int i15 = format.sampleRate;
            C0982Oj m32459e = this.f52424l != 0 ? m32459e(format) : C0982Oj.f11069d;
            if (this.f52424l == 0 || !m32459e.f11070a) {
                Pair m1953d = this.f52437x.m1953d(this.f52376A, format);
                if (m1953d == null) {
                    throw new AudioSink$ConfigurationException("Unable to configure passthrough for: " + format, format);
                }
                int intValue = ((Integer) m1953d.first).intValue();
                int intValue2 = ((Integer) m1953d.second).intValue();
                i = -1;
                i2 = intValue;
                i3 = intValue2;
                z = false;
                i4 = 2;
                audioProcessingPipeline = audioProcessingPipeline3;
                i5 = i15;
                z2 = z3;
                i6 = -1;
            } else {
                int encoding = MimeTypes.getEncoding((String) Assertions.checkNotNull(format.sampleMimeType), format.codecs);
                i6 = -1;
                i = -1;
                i4 = 1;
                i3 = Util.getAudioTrackChannelConfig(format.channelCount);
                z = m32459e.f11071b;
                i2 = encoding;
                audioProcessingPipeline = audioProcessingPipeline3;
                i5 = i15;
                z2 = true;
            }
        }
        if (i2 == 0) {
            throw new AudioSink$ConfigurationException("Invalid output encoding (mode=" + i4 + ") for: " + format, format);
        }
        if (i3 == 0) {
            throw new AudioSink$ConfigurationException("Invalid output channel config (mode=" + i4 + ") for: " + format, format);
        }
        int i16 = format.bitrate;
        if (MimeTypes.AUDIO_DTS_EXPRESS.equals(format.sampleMimeType) && i16 == -1) {
            i16 = 768000;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i5, i3, i2);
        Assertions.checkState(minBufferSize != -2);
        int i17 = i != -1 ? i : 1;
        double d = z2 ? 8.0d : 1.0d;
        this.f52429p.getClass();
        int i18 = 250000;
        if (i4 != 0) {
            if (i4 == 1) {
                i7 = i6;
                constrainValue = Uv2.m7524q((50000000 * X81.m8136n(i2)) / C1848C.MICROS_PER_SECOND);
            } else {
                if (i4 != 2) {
                    throw new IllegalArgumentException();
                }
                if (i2 == 5) {
                    i18 = 500000;
                } else if (i2 == 8) {
                    i18 = PlaybackException.CUSTOM_ERROR_CODE_BASE;
                }
                if (i16 != -1) {
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    m8136n = R81.m6244u(i16, 8);
                } else {
                    m8136n = X81.m8136n(i2);
                }
                i7 = i6;
                constrainValue = Uv2.m7524q((i18 * m8136n) / C1848C.MICROS_PER_SECOND);
            }
            i8 = i17;
        } else {
            i7 = i6;
            long j = i5;
            long j2 = 250000 * j;
            long j3 = i17;
            int m7524q = Uv2.m7524q((j2 * j3) / C1848C.MICROS_PER_SECOND);
            i8 = i17;
            constrainValue = Util.constrainValue(minBufferSize * 4, m7524q, Uv2.m7524q(((750000 * j) * j3) / C1848C.MICROS_PER_SECOND));
        }
        this.f52415g0 = false;
        C6559fN c6559fN = new C6559fN(format, i7, i4, i, i5, i3, i2, (((Math.max(minBufferSize, (int) (constrainValue * d)) + i8) - 1) / i8) * i8, audioProcessingPipeline, z2, z, this.f52409d0);
        if (m32466l()) {
            this.f52433t = c6559fN;
        } else {
            this.f52434u = c6559fN;
        }
    }

    /* renamed from: c */
    public final boolean m32457c() {
        ByteBuffer byteBuffer;
        if (this.f52435v.isOperational()) {
            this.f52435v.queueEndOfStream();
            m32470q(Long.MIN_VALUE);
            return this.f52435v.isEnded() && ((byteBuffer = this.f52394S) == null || !byteBuffer.hasRemaining());
        }
        ByteBuffer byteBuffer2 = this.f52394S;
        if (byteBuffer2 == null) {
            return true;
        }
        m32474u(byteBuffer2, Long.MIN_VALUE);
        return this.f52394S == null;
    }

    /* renamed from: d */
    public final void m32458d() {
        C6755iN c6755iN;
        if (m32466l()) {
            this.f52383H = 0L;
            this.f52384I = 0L;
            this.f52385J = 0L;
            this.f52386K = 0L;
            this.f52417h0 = false;
            this.f52387L = 0;
            this.f52378C = new C6624gN(this.f52379D, 0L, 0L);
            this.f52390O = 0L;
            this.f52377B = null;
            this.f52420j.clear();
            this.f52392Q = null;
            this.f52393R = 0;
            this.f52394S = null;
            this.f52398W = false;
            this.f52397V = false;
            this.f52399X = false;
            this.f52381F = null;
            this.f52382G = 0;
            this.f52410e.f14888g = 0L;
            AudioProcessingPipeline audioProcessingPipeline = this.f52434u.f44927i;
            this.f52435v = audioProcessingPipeline;
            audioProcessingPipeline.flush();
            if (((AudioTrack) Assertions.checkNotNull(this.f52418i.f21993c)).getPlayState() == 3) {
                this.f52436w.pause();
            }
            if (m32454m(this.f52436w)) {
                ((C7603lN) Assertions.checkNotNull(this.f52426m)).m32201b(this.f52436w);
            }
            int i = Util.SDK_INT;
            if (i < 21 && !this.f52401Z) {
                this.f52403a0 = 0;
            }
            this.f52434u.getClass();
            C1507Wj c1507Wj = new C1507Wj();
            C6559fN c6559fN = this.f52433t;
            if (c6559fN != null) {
                this.f52434u = c6559fN;
                this.f52433t = null;
            }
            C1971bk c1971bk = this.f52418i;
            c1971bk.m10715d();
            c1971bk.f21993c = null;
            c1971bk.f21996f = null;
            if (i >= 24 && (c6755iN = this.f52439z) != null) {
                c6755iN.m30284c();
                this.f52439z = null;
            }
            AudioTrack audioTrack = this.f52436w;
            ConditionVariable conditionVariable = this.f52416h;
            K71 k71 = this.f52432s;
            conditionVariable.close();
            Handler handler = new Handler(Looper.myLooper());
            synchronized (f52373m0) {
                try {
                    if (f52374n0 == null) {
                        f52374n0 = Util.newSingleThreadExecutor("ExoPlayer:AudioTrackReleaseThread");
                    }
                    f52375o0++;
                    f52374n0.execute(new RunnableC8319vg(audioTrack, k71, handler, c1507Wj, conditionVariable, 4));
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f52436w = null;
        }
        this.f52428o.f56560c = null;
        this.f52427n.f56560c = null;
        this.f52421j0 = 0L;
        this.f52423k0 = 0L;
        Handler handler2 = this.f52425l0;
        if (handler2 != null) {
            ((Handler) Assertions.checkNotNull(handler2)).removeCallbacksAndMessages(null);
        }
    }

    /* renamed from: e */
    public final C0982Oj m32459e(Format format) {
        boolean booleanValue;
        if (this.f52415g0) {
            return C0982Oj.f11069d;
        }
        AudioAttributes audioAttributes = this.f52376A;
        C1680ZM c1680zm = (C1680ZM) this.f52430q;
        c1680zm.getClass();
        Assertions.checkNotNull(format);
        Assertions.checkNotNull(audioAttributes);
        int i = Util.SDK_INT;
        if (i < 29 || format.sampleRate == -1) {
            return C0982Oj.f11069d;
        }
        Context context = c1680zm.f19206a;
        Boolean bool = c1680zm.f19207b;
        if (bool != null) {
            booleanValue = bool.booleanValue();
        } else {
            if (context != null) {
                AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                if (audioManager != null) {
                    String parameters = audioManager.getParameters("offloadVariableRateSupported");
                    c1680zm.f19207b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                } else {
                    c1680zm.f19207b = Boolean.FALSE;
                }
            } else {
                c1680zm.f19207b = Boolean.FALSE;
            }
            booleanValue = c1680zm.f19207b.booleanValue();
        }
        int encoding = MimeTypes.getEncoding((String) Assertions.checkNotNull(format.sampleMimeType), format.codecs);
        if (encoding == 0 || i < Util.getApiLevelThatAudioFormatIntroducedAudioEncoding(encoding)) {
            return C0982Oj.f11069d;
        }
        int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(format.channelCount);
        if (audioTrackChannelConfig == 0) {
            return C0982Oj.f11069d;
        }
        try {
            AudioFormat audioFormat = Util.getAudioFormat(format.sampleRate, audioTrackChannelConfig, encoding);
            return i >= 31 ? AbstractC1613YM.m8594a(audioFormat, audioAttributes.getAudioAttributesV21().audioAttributes, booleanValue) : AbstractC1548XM.m8198a(audioFormat, audioAttributes.getAudioAttributesV21().audioAttributes, booleanValue);
        } catch (IllegalArgumentException unused) {
            return C0982Oj.f11069d;
        }
    }

    /* renamed from: f */
    public final int m32460f(Format format) {
        m32467n();
        if (!MimeTypes.AUDIO_RAW.equals(format.sampleMimeType)) {
            return this.f52437x.m1953d(this.f52376A, format) != null ? 2 : 0;
        }
        if (Util.isEncodingLinearPcm(format.pcmEncoding)) {
            int i = format.pcmEncoding;
            return (i == 2 || (this.f52406c && i == 4)) ? 2 : 1;
        }
        Log.m10132w("DefaultAudioSink", "Invalid PCM encoding: " + format.pcmEncoding);
        return 0;
    }

    /* renamed from: g */
    public final long m32461g() {
        return this.f52434u.f44921c == 0 ? this.f52383H / r0.f44920b : this.f52384I;
    }

    /* renamed from: h */
    public final long m32462h() {
        return this.f52434u.f44921c == 0 ? Util.ceilDivide(this.f52385J, r0.f44922d) : this.f52386K;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x00b4, code lost:
    
        if (m32465k() == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010b, code lost:
    
        if (r9.m10713b() == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0385, code lost:
    
        if (r13 == 0) goto L202;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0264  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m32463i(java.nio.ByteBuffer r28, int r29, long r30) {
        /*
            Method dump skipped, instructions count: 1160
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7671mN.m32463i(java.nio.ByteBuffer, int, long):boolean");
    }

    /* renamed from: j */
    public final boolean m32464j() {
        boolean isOffloadedPlayback;
        if (!m32466l()) {
            return false;
        }
        if (Util.SDK_INT >= 29) {
            isOffloadedPlayback = this.f52436w.isOffloadedPlayback();
            if (isOffloadedPlayback && this.f52399X) {
                return false;
            }
        }
        return this.f52418i.m10714c(m32462h());
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m32465k() {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7671mN.m32465k():boolean");
    }

    /* renamed from: l */
    public final boolean m32466l() {
        return this.f52436w != null;
    }

    /* renamed from: n */
    public final void m32467n() {
        Context context;
        C0310Ej m1951b;
        C0446Gj c0446Gj;
        if (this.f52438y != null || (context = this.f52402a) == null) {
            return;
        }
        this.f52419i0 = Looper.myLooper();
        C0575Ij c0575Ij = new C0575Ij(context, new C1747aN(this), this.f52376A, this.f52407c0);
        this.f52438y = c0575Ij;
        C7623lf c7623lf = (C7623lf) c0575Ij.f6554f;
        Handler handler = (Handler) c0575Ij.f6552d;
        Context context2 = (Context) c0575Ij.f6550b;
        if (c0575Ij.f6549a) {
            m1951b = (C0310Ej) Assertions.checkNotNull((C0310Ej) c0575Ij.f6556h);
        } else {
            c0575Ij.f6549a = true;
            C0512Hj c0512Hj = (C0512Hj) c0575Ij.f6555g;
            if (c0512Hj != null) {
                c0512Hj.f5945a.registerContentObserver(c0512Hj.f5946b, false, c0512Hj);
            }
            if (Util.SDK_INT >= 23 && (c0446Gj = (C0446Gj) c0575Ij.f6553e) != null) {
                AbstractC0375Fj.m2339a(context2, c0446Gj, handler);
            }
            m1951b = C0310Ej.m1951b(context2, c7623lf != null ? context2.registerReceiver(c7623lf, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler) : null, (AudioAttributes) c0575Ij.f6558j, (C0650Jj) c0575Ij.f6557i);
            c0575Ij.f6556h = m1951b;
        }
        this.f52437x = m1951b;
    }

    /* renamed from: o */
    public final void m32468o() {
        this.f52400Y = true;
        if (m32466l()) {
            C1971bk c1971bk = this.f52418i;
            if (c1971bk.f22015y != C1848C.TIME_UNSET) {
                c1971bk.f22015y = Util.msToUs(c1971bk.f21990J.elapsedRealtime());
            }
            ((C1775ak) Assertions.checkNotNull(c1971bk.f21996f)).m9351a();
            this.f52436w.play();
        }
    }

    /* renamed from: p */
    public final void m32469p() {
        if (this.f52398W) {
            return;
        }
        this.f52398W = true;
        long m32462h = m32462h();
        C1971bk c1971bk = this.f52418i;
        c1971bk.f21981A = c1971bk.m10713b();
        c1971bk.f22015y = Util.msToUs(c1971bk.f21990J.elapsedRealtime());
        c1971bk.f21982B = m32462h;
        if (m32454m(this.f52436w)) {
            this.f52399X = false;
        }
        this.f52436w.stop();
        this.f52382G = 0;
    }

    /* renamed from: q */
    public final void m32470q(long j) {
        ByteBuffer output;
        if (!this.f52435v.isOperational()) {
            ByteBuffer byteBuffer = this.f52392Q;
            if (byteBuffer == null) {
                byteBuffer = AudioProcessor.EMPTY_BUFFER;
            }
            m32474u(byteBuffer, j);
            return;
        }
        while (!this.f52435v.isEnded()) {
            do {
                output = this.f52435v.getOutput();
                if (output.hasRemaining()) {
                    m32474u(output, j);
                } else {
                    ByteBuffer byteBuffer2 = this.f52392Q;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f52435v.queueInput(this.f52392Q);
                    }
                }
            } while (!output.hasRemaining());
            return;
        }
    }

    /* renamed from: r */
    public final void m32471r() {
        m32458d();
        C11663js0 listIterator = this.f52412f.listIterator(0);
        while (listIterator.hasNext()) {
            ((AudioProcessor) listIterator.next()).reset();
        }
        C11663js0 listIterator2 = this.f52414g.listIterator(0);
        while (listIterator2.hasNext()) {
            ((AudioProcessor) listIterator2.next()).reset();
        }
        AudioProcessingPipeline audioProcessingPipeline = this.f52435v;
        if (audioProcessingPipeline != null) {
            audioProcessingPipeline.reset();
        }
        this.f52400Y = false;
        this.f52415g0 = false;
    }

    /* renamed from: s */
    public final void m32472s() {
        if (m32466l()) {
            try {
                this.f52436w.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.f52379D.speed).setPitch(this.f52379D.pitch).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                Log.m10133w("DefaultAudioSink", "Failed to set playback params", e);
            }
            PlaybackParameters playbackParameters = new PlaybackParameters(this.f52436w.getPlaybackParams().getSpeed(), this.f52436w.getPlaybackParams().getPitch());
            this.f52379D = playbackParameters;
            float f = playbackParameters.speed;
            C1971bk c1971bk = this.f52418i;
            c1971bk.f22000j = f;
            C1775ak c1775ak = c1971bk.f21996f;
            if (c1775ak != null) {
                c1775ak.m9351a();
            }
            c1971bk.m10715d();
        }
    }

    /* renamed from: t */
    public final boolean m32473t() {
        C6559fN c6559fN = this.f52434u;
        return c6559fN != null && c6559fN.f44928j && Util.SDK_INT >= 23;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0153  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m32474u(java.nio.ByteBuffer r13, long r14) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7671mN.m32474u(java.nio.ByteBuffer, long):void");
    }
}
