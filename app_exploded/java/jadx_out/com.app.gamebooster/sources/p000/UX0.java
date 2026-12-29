package p000;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer$InsufficientCapacityException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class UX0 extends AbstractC0578Im {

    /* renamed from: D0 */
    public static final byte[] f15483D0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* renamed from: A */
    public final C8661Ad1 f15484A;

    /* renamed from: A0 */
    public TX0 f15485A0;

    /* renamed from: B */
    public Format f15486B;

    /* renamed from: B0 */
    public long f15487B0;

    /* renamed from: C */
    public Format f15488C;

    /* renamed from: C0 */
    public boolean f15489C0;

    /* renamed from: D */
    public InterfaceC7815oX f15490D;

    /* renamed from: E */
    public InterfaceC7815oX f15491E;

    /* renamed from: F */
    public SG1 f15492F;

    /* renamed from: G */
    public MediaCrypto f15493G;

    /* renamed from: H */
    public final long f15494H;

    /* renamed from: I */
    public float f15495I;

    /* renamed from: J */
    public float f15496J;

    /* renamed from: K */
    public JX0 f15497K;

    /* renamed from: L */
    public Format f15498L;

    /* renamed from: M */
    public MediaFormat f15499M;

    /* renamed from: N */
    public boolean f15500N;

    /* renamed from: O */
    public float f15501O;

    /* renamed from: P */
    public ArrayDeque f15502P;

    /* renamed from: Q */
    public MediaCodecRenderer$DecoderInitializationException f15503Q;

    /* renamed from: R */
    public NX0 f15504R;

    /* renamed from: S */
    public int f15505S;

    /* renamed from: T */
    public boolean f15506T;

    /* renamed from: U */
    public boolean f15507U;

    /* renamed from: V */
    public boolean f15508V;

    /* renamed from: W */
    public boolean f15509W;

    /* renamed from: X */
    public boolean f15510X;

    /* renamed from: Y */
    public boolean f15511Y;

    /* renamed from: Z */
    public boolean f15512Z;

    /* renamed from: a0 */
    public boolean f15513a0;

    /* renamed from: b0 */
    public boolean f15514b0;

    /* renamed from: c0 */
    public long f15515c0;

    /* renamed from: d0 */
    public int f15516d0;

    /* renamed from: e0 */
    public int f15517e0;

    /* renamed from: f0 */
    public ByteBuffer f15518f0;

    /* renamed from: g0 */
    public boolean f15519g0;

    /* renamed from: h0 */
    public boolean f15520h0;

    /* renamed from: i0 */
    public boolean f15521i0;

    /* renamed from: j0 */
    public boolean f15522j0;

    /* renamed from: k0 */
    public boolean f15523k0;

    /* renamed from: l0 */
    public boolean f15524l0;

    /* renamed from: m0 */
    public int f15525m0;

    /* renamed from: n0 */
    public int f15526n0;

    /* renamed from: o0 */
    public int f15527o0;

    /* renamed from: p0 */
    public boolean f15528p0;

    /* renamed from: q0 */
    public boolean f15529q0;

    /* renamed from: r */
    public final IX0 f15530r;

    /* renamed from: r0 */
    public boolean f15531r0;

    /* renamed from: s */
    public final VX0 f15532s;

    /* renamed from: s0 */
    public long f15533s0;

    /* renamed from: t */
    public final float f15534t;

    /* renamed from: t0 */
    public long f15535t0;

    /* renamed from: u */
    public final C0616JM f15536u;

    /* renamed from: u0 */
    public boolean f15537u0;

    /* renamed from: v */
    public final C0616JM f15538v;

    /* renamed from: v0 */
    public boolean f15539v0;

    /* renamed from: w */
    public final C0616JM f15540w;

    /* renamed from: w0 */
    public boolean f15541w0;

    /* renamed from: x */
    public final C7760nn f15542x;

    /* renamed from: x0 */
    public boolean f15543x0;

    /* renamed from: y */
    public final MediaCodec.BufferInfo f15544y;

    /* renamed from: y0 */
    public ExoPlaybackException f15545y0;

    /* renamed from: z */
    public final ArrayDeque f15546z;

    /* renamed from: z0 */
    public C0552IM f15547z0;

    public UX0(int i, IX0 ix0, float f) {
        super(i);
        this.f15530r = ix0;
        this.f15532s = (VX0) Assertions.checkNotNull(VX0.f16312a);
        this.f15534t = f;
        this.f15536u = new C0616JM(0);
        this.f15538v = new C0616JM(0);
        this.f15540w = new C0616JM(2);
        C7760nn c7760nn = new C7760nn(2);
        c7760nn.f53445l = 32;
        this.f15542x = c7760nn;
        this.f15544y = new MediaCodec.BufferInfo();
        this.f15495I = 1.0f;
        this.f15496J = 1.0f;
        this.f15494H = C1848C.TIME_UNSET;
        this.f15546z = new ArrayDeque();
        this.f15485A0 = TX0.f14765e;
        c7760nn.m3792v(0);
        c7760nn.f7065e.order(ByteOrder.nativeOrder());
        C8661Ad1 c8661Ad1 = new C8661Ad1();
        c8661Ad1.f375c = AudioProcessor.EMPTY_BUFFER;
        c8661Ad1.f374b = 0;
        c8661Ad1.f373a = 2;
        this.f15484A = c8661Ad1;
        this.f15501O = -1.0f;
        this.f15505S = 0;
        this.f15525m0 = 0;
        this.f15516d0 = -1;
        this.f15517e0 = -1;
        this.f15515c0 = C1848C.TIME_UNSET;
        this.f15533s0 = C1848C.TIME_UNSET;
        this.f15535t0 = C1848C.TIME_UNSET;
        this.f15487B0 = C1848C.TIME_UNSET;
        this.f15526n0 = 0;
        this.f15527o0 = 0;
        this.f15547z0 = new C0552IM();
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0339, code lost:
    
        r24.f15522j0 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.nio.Buffer, java.nio.ByteBuffer] */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m7324A(long r25, long r27) {
        /*
            Method dump skipped, instructions count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.UX0.m7324A(long, long):boolean");
    }

    /* renamed from: B */
    public abstract C0762LM mo4416B(NX0 nx0, Format format, Format format2);

    /* renamed from: C */
    public MediaCodecDecoderException mo7325C(IllegalStateException illegalStateException, NX0 nx0) {
        return new MediaCodecDecoderException(illegalStateException, nx0);
    }

    /* renamed from: D */
    public final void m7326D() {
        this.f15523k0 = false;
        this.f15542x.mo3790t();
        this.f15540w.mo3790t();
        this.f15522j0 = false;
        this.f15521i0 = false;
        C8661Ad1 c8661Ad1 = this.f15484A;
        c8661Ad1.getClass();
        c8661Ad1.f375c = AudioProcessor.EMPTY_BUFFER;
        c8661Ad1.f374b = 0;
        c8661Ad1.f373a = 2;
    }

    /* renamed from: E */
    public final boolean m7327E() {
        if (!this.f15528p0) {
            m7351s0();
            return true;
        }
        this.f15526n0 = 1;
        if (this.f15507U || this.f15509W) {
            this.f15527o0 = 3;
            return false;
        }
        this.f15527o0 = 2;
        return true;
    }

    /* renamed from: F */
    public final boolean m7328F(long j, long j2) {
        boolean z;
        boolean z2;
        MediaCodec.BufferInfo bufferInfo;
        boolean mo4429g0;
        int mo3815k;
        JX0 jx0 = (JX0) Assertions.checkNotNull(this.f15497K);
        int i = this.f15517e0;
        MediaCodec.BufferInfo bufferInfo2 = this.f15544y;
        if (i < 0) {
            if (this.f15510X && this.f15529q0) {
                try {
                    mo3815k = jx0.mo3815k(bufferInfo2);
                } catch (IllegalStateException unused) {
                    m7342f0();
                    if (this.f15539v0) {
                        m7344i0();
                    }
                }
            } else {
                mo3815k = jx0.mo3815k(bufferInfo2);
            }
            if (mo3815k < 0) {
                if (mo3815k != -2) {
                    if (this.f15514b0 && (this.f15537u0 || this.f15526n0 == 2)) {
                        m7342f0();
                        return false;
                    }
                    return false;
                }
                this.f15531r0 = true;
                MediaFormat mo3809e = ((JX0) Assertions.checkNotNull(this.f15497K)).mo3809e();
                if (this.f15505S != 0 && mo3809e.getInteger("width") == 32 && mo3809e.getInteger("height") == 32) {
                    this.f15513a0 = true;
                    return true;
                }
                this.f15499M = mo3809e;
                this.f15500N = true;
                return true;
            }
            if (this.f15513a0) {
                this.f15513a0 = false;
                jx0.mo3816l(mo3815k, false);
                return true;
            }
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                m7342f0();
                return false;
            }
            this.f15517e0 = mo3815k;
            ByteBuffer mo3817m = jx0.mo3817m(mo3815k);
            this.f15518f0 = mo3817m;
            if (mo3817m != null) {
                mo3817m.position(bufferInfo2.offset);
                this.f15518f0.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f15511Y && bufferInfo2.presentationTimeUs == 0 && (bufferInfo2.flags & 4) != 0 && this.f15533s0 != C1848C.TIME_UNSET) {
                bufferInfo2.presentationTimeUs = this.f15535t0;
            }
            long j3 = bufferInfo2.presentationTimeUs;
            this.f15519g0 = j3 < this.f6592l;
            long j4 = this.f15535t0;
            this.f15520h0 = j4 != C1848C.TIME_UNSET && j4 <= j3;
            m7352t0(j3);
        }
        if (this.f15510X && this.f15529q0) {
            try {
                z = false;
                z2 = true;
                bufferInfo = bufferInfo2;
            } catch (IllegalStateException unused2) {
                z = false;
            }
            try {
                mo4429g0 = mo4429g0(j, j2, jx0, this.f15518f0, this.f15517e0, bufferInfo2.flags, 1, bufferInfo2.presentationTimeUs, this.f15519g0, this.f15520h0, (Format) Assertions.checkNotNull(this.f15488C));
            } catch (IllegalStateException unused3) {
                m7342f0();
                if (!this.f15539v0) {
                    return z;
                }
                m7344i0();
                return z;
            }
        } else {
            z = false;
            z2 = true;
            bufferInfo = bufferInfo2;
            mo4429g0 = mo4429g0(j, j2, jx0, this.f15518f0, this.f15517e0, bufferInfo.flags, 1, bufferInfo.presentationTimeUs, this.f15519g0, this.f15520h0, (Format) Assertions.checkNotNull(this.f15488C));
        }
        if (!mo4429g0) {
            return z;
        }
        mo7339b0(bufferInfo.presentationTimeUs);
        boolean z3 = (bufferInfo.flags & 4) != 0 ? z2 : z;
        this.f15517e0 = -1;
        this.f15518f0 = null;
        if (!z3) {
            return z2;
        }
        m7342f0();
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* renamed from: G */
    public final boolean m7329G() {
        JX0 jx0 = this.f15497K;
        boolean z = 0;
        if (jx0 != null && this.f15526n0 != 2 && !this.f15537u0) {
            JX0 jx02 = (JX0) Assertions.checkNotNull(jx0);
            int i = this.f15516d0;
            C0616JM c0616jm = this.f15538v;
            if (i < 0) {
                int mo3814j = jx02.mo3814j();
                this.f15516d0 = mo3814j;
                if (mo3814j >= 0) {
                    c0616jm.f7065e = jx02.mo3811g(mo3814j);
                    c0616jm.mo3790t();
                }
            }
            if (this.f15526n0 == 1) {
                if (!this.f15514b0) {
                    this.f15529q0 = true;
                    jx02.mo3807c(this.f15516d0, 0, 4, 0L);
                    this.f15516d0 = -1;
                    c0616jm.f7065e = null;
                }
                this.f15526n0 = 2;
                return false;
            }
            if (this.f15512Z) {
                this.f15512Z = false;
                ((ByteBuffer) Assertions.checkNotNull(c0616jm.f7065e)).put(f15483D0);
                jx02.mo3807c(this.f15516d0, 38, 0, 0L);
                this.f15516d0 = -1;
                c0616jm.f7065e = null;
                this.f15528p0 = true;
                return true;
            }
            if (this.f15525m0 == 1) {
                for (int i2 = 0; i2 < ((Format) Assertions.checkNotNull(this.f15498L)).initializationData.size(); i2++) {
                    ((ByteBuffer) Assertions.checkNotNull(c0616jm.f7065e)).put(this.f15498L.initializationData.get(i2));
                }
                this.f15525m0 = 2;
            }
            int position = ((ByteBuffer) Assertions.checkNotNull(c0616jm.f7065e)).position();
            C11197gz2 c11197gz2 = this.f6583c;
            c11197gz2.m29962k();
            try {
                int m3672x = m3672x(c11197gz2, c0616jm, 0);
                if (m3672x != -3) {
                    if (m3672x == -5) {
                        if (this.f15525m0 == 2) {
                            c0616jm.mo3790t();
                            this.f15525m0 = 1;
                        }
                        mo4425Y(c11197gz2);
                        return true;
                    }
                    if (!c0616jm.m7988i(4)) {
                        if (this.f15528p0 || c0616jm.m7988i(1)) {
                            boolean m7988i = c0616jm.m7988i(1073741824);
                            if (m7988i) {
                                C0611JH c0611jh = c0616jm.f7064d;
                                if (position == 0) {
                                    c0611jh.getClass();
                                } else {
                                    if (c0611jh.f7002d == null) {
                                        int[] iArr = new int[1];
                                        c0611jh.f7002d = iArr;
                                        c0611jh.f7007i.numBytesOfClearData = iArr;
                                    }
                                    int[] iArr2 = c0611jh.f7002d;
                                    iArr2[0] = iArr2[0] + position;
                                }
                            }
                            if (this.f15506T && !m7988i) {
                                ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(c0616jm.f7065e);
                                int position2 = byteBuffer.position();
                                int i3 = 0;
                                int i4 = 0;
                                while (true) {
                                    int i5 = i3 + 1;
                                    if (i5 >= position2) {
                                        byteBuffer.clear();
                                        break;
                                    }
                                    int i6 = byteBuffer.get(i3) & 255;
                                    if (i4 == 3) {
                                        if (i6 == 1 && (byteBuffer.get(i5) & 31) == 7) {
                                            ByteBuffer duplicate = byteBuffer.duplicate();
                                            duplicate.position(i3 - 3);
                                            duplicate.limit(position2);
                                            byteBuffer.position(0);
                                            byteBuffer.put(duplicate);
                                            break;
                                        }
                                    } else if (i6 == 0) {
                                        i4++;
                                    }
                                    if (i6 != 0) {
                                        i4 = 0;
                                    }
                                    i3 = i5;
                                }
                                if (((ByteBuffer) Assertions.checkNotNull(c0616jm.f7065e)).position() != 0) {
                                    this.f15506T = false;
                                }
                            }
                            long j = c0616jm.f7067g;
                            if (this.f15541w0) {
                                ArrayDeque arrayDeque = this.f15546z;
                                if (arrayDeque.isEmpty()) {
                                    this.f15485A0.f14769d.add(j, (Format) Assertions.checkNotNull(this.f15486B));
                                } else {
                                    ((TX0) arrayDeque.peekLast()).f14769d.add(j, (Format) Assertions.checkNotNull(this.f15486B));
                                }
                                this.f15541w0 = false;
                            }
                            this.f15533s0 = Math.max(this.f15533s0, j);
                            if (m3669o() || c0616jm.m7988i(C1848C.BUFFER_FLAG_LAST_SAMPLE)) {
                                this.f15535t0 = this.f15533s0;
                            }
                            c0616jm.m3793w();
                            if (c0616jm.m7988i(268435456)) {
                                mo4421Q(c0616jm);
                            }
                            mo7340d0(c0616jm);
                            int mo7333K = mo7333K(c0616jm);
                            try {
                                if (m7988i) {
                                    ((JX0) Assertions.checkNotNull(jx02)).mo3805a(this.f15516d0, c0616jm.f7064d, j, mo7333K);
                                } else {
                                    ((JX0) Assertions.checkNotNull(jx02)).mo3807c(this.f15516d0, ((ByteBuffer) Assertions.checkNotNull(c0616jm.f7065e)).limit(), mo7333K, j);
                                }
                                this.f15516d0 = -1;
                                c0616jm.f7065e = null;
                                this.f15528p0 = true;
                                this.f15525m0 = 0;
                                C0552IM c0552im = this.f15547z0;
                                z = c0552im.f6332c + 1;
                                c0552im.f6332c = z;
                                return true;
                            } catch (MediaCodec.CryptoException e) {
                                throw m3666l(e, this.f15486B, z, Util.getErrorCodeForMediaDrmErrorCode(e.getErrorCode()));
                            }
                        }
                        c0616jm.mo3790t();
                        if (this.f15525m0 == 2) {
                            this.f15525m0 = 1;
                            return true;
                        }
                        return true;
                    }
                    this.f15535t0 = this.f15533s0;
                    if (this.f15525m0 == 2) {
                        c0616jm.mo3790t();
                        this.f15525m0 = 1;
                    }
                    this.f15537u0 = true;
                    if (!this.f15528p0) {
                        m7342f0();
                        return false;
                    }
                    try {
                        if (!this.f15514b0) {
                            this.f15529q0 = true;
                            jx02.mo3807c(this.f15516d0, 0, 4, 0L);
                            this.f15516d0 = -1;
                            c0616jm.f7065e = null;
                            return false;
                        }
                    } catch (MediaCodec.CryptoException e2) {
                        throw m3666l(e2, this.f15486B, false, Util.getErrorCodeForMediaDrmErrorCode(e2.getErrorCode()));
                    }
                } else if (m3669o()) {
                    this.f15535t0 = this.f15533s0;
                    return false;
                }
            } catch (DecoderInputBuffer$InsufficientCapacityException e3) {
                mo4422V(e3);
                m7343h0(0);
                m7330H();
                return true;
            }
        }
        return false;
    }

    /* renamed from: H */
    public final void m7330H() {
        try {
            ((JX0) Assertions.checkStateNotNull(this.f15497K)).flush();
        } finally {
            mo7345k0();
        }
    }

    /* renamed from: I */
    public final boolean m7331I() {
        if (this.f15497K == null) {
            return false;
        }
        int i = this.f15527o0;
        if (i == 3 || this.f15507U || ((this.f15508V && !this.f15531r0) || (this.f15509W && this.f15529q0))) {
            m7344i0();
            return true;
        }
        if (i == 2) {
            int i2 = Util.SDK_INT;
            Assertions.checkState(i2 >= 23);
            if (i2 >= 23) {
                try {
                    m7351s0();
                } catch (ExoPlaybackException e) {
                    Log.m10133w("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
                    m7344i0();
                    return true;
                }
            }
        }
        m7330H();
        return false;
    }

    /* renamed from: J */
    public final List m7332J(boolean z) {
        Format format = (Format) Assertions.checkNotNull(this.f15486B);
        VX0 vx0 = this.f15532s;
        ArrayList mo4418N = mo4418N(vx0, format, z);
        if (!mo4418N.isEmpty() || !z) {
            return mo4418N;
        }
        ArrayList mo4418N2 = mo4418N(vx0, format, false);
        if (!mo4418N2.isEmpty()) {
            Log.m10132w("MediaCodecRenderer", "Drm session requires secure decoder for " + format.sampleMimeType + ", but no secure decoder available. Trying to proceed with " + mo4418N2 + ".");
        }
        return mo4418N2;
    }

    /* renamed from: K */
    public int mo7333K(C0616JM c0616jm) {
        return 0;
    }

    /* renamed from: L */
    public boolean mo7334L() {
        return false;
    }

    /* renamed from: M */
    public abstract float mo4417M(float f, Format[] formatArr);

    /* renamed from: N */
    public abstract ArrayList mo4418N(VX0 vx0, Format format, boolean z);

    /* renamed from: O */
    public long mo4419O(long j, long j2) {
        return 10000L;
    }

    /* renamed from: P */
    public abstract HX0 mo4420P(NX0 nx0, Format format, MediaCrypto mediaCrypto, float f);

    /* renamed from: Q */
    public abstract void mo4421Q(C0616JM c0616jm);

    /* JADX WARN: Code restructure failed: missing block: B:120:0x0181, code lost:
    
        if ("stvm8".equals(r7) == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0191, code lost:
    
        if ("OMX.amlogic.avc.decoder.awesome.secure".equals(r6) == false) goto L90;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0267  */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m7335R(p000.NX0 r18, android.media.MediaCrypto r19) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.UX0.m7335R(NX0, android.media.MediaCrypto):void");
    }

    /* renamed from: S */
    public final boolean m7336S(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        Format format = this.f15488C;
        return format == null || !Objects.equals(format.sampleMimeType, MimeTypes.AUDIO_OPUS) || j - j2 > 80000;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        if (r5 != 4) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0093, code lost:
    
        if (r1.getError() != null) goto L70;
     */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m7337T() {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.UX0.m7337T():void");
    }

    /* renamed from: U */
    public final void m7338U(MediaCrypto mediaCrypto, boolean z) {
        String str;
        Format format = (Format) Assertions.checkNotNull(this.f15486B);
        if (this.f15502P == null) {
            try {
                List m7332J = m7332J(z);
                this.f15502P = new ArrayDeque();
                ArrayList arrayList = (ArrayList) m7332J;
                if (!arrayList.isEmpty()) {
                    this.f15502P.add((NX0) arrayList.get(0));
                }
                this.f15503Q = null;
            } catch (MediaCodecUtil$DecoderQueryException e) {
                throw new MediaCodecRenderer$DecoderInitializationException(format, e, z, -49998);
            }
        }
        if (this.f15502P.isEmpty()) {
            throw new MediaCodecRenderer$DecoderInitializationException(format, null, z, -49999);
        }
        ArrayDeque arrayDeque = (ArrayDeque) Assertions.checkNotNull(this.f15502P);
        while (this.f15497K == null) {
            NX0 nx0 = (NX0) Assertions.checkNotNull((NX0) arrayDeque.peekFirst());
            if (!mo7349o0(nx0)) {
                return;
            }
            try {
                m7335R(nx0, mediaCrypto);
            } catch (Exception e2) {
                Log.m10133w("MediaCodecRenderer", "Failed to initialize decoder: " + nx0, e2);
                arrayDeque.removeFirst();
                String str2 = "Decoder init failed: " + nx0.f10236a + ", " + format;
                String str3 = format.sampleMimeType;
                if (Util.SDK_INT >= 21) {
                    str = e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null;
                } else {
                    str = null;
                }
                MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException = new MediaCodecRenderer$DecoderInitializationException(str2, e2, str3, z, nx0, str);
                mo4422V(mediaCodecRenderer$DecoderInitializationException);
                MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException2 = this.f15503Q;
                if (mediaCodecRenderer$DecoderInitializationException2 == null) {
                    this.f15503Q = mediaCodecRenderer$DecoderInitializationException;
                } else {
                    this.f15503Q = new MediaCodecRenderer$DecoderInitializationException(mediaCodecRenderer$DecoderInitializationException2.getMessage(), mediaCodecRenderer$DecoderInitializationException2.getCause(), mediaCodecRenderer$DecoderInitializationException2.f21240a, mediaCodecRenderer$DecoderInitializationException2.f21241b, mediaCodecRenderer$DecoderInitializationException2.f21242c, mediaCodecRenderer$DecoderInitializationException2.f21243d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.f15503Q;
                }
            }
        }
        this.f15502P = null;
    }

    /* renamed from: V */
    public abstract void mo4422V(Exception exc);

    /* renamed from: W */
    public abstract void mo4423W(long j, long j2, String str);

    /* renamed from: X */
    public abstract void mo4424X(String str);

    /* JADX WARN: Code restructure failed: missing block: B:103:0x015c, code lost:
    
        if (m7327E() == false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00db, code lost:
    
        if (r4.mo6571f((java.lang.String) androidx.media3.common.util.Assertions.checkNotNull(r8.sampleMimeType)) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0117, code lost:
    
        if (m7327E() == false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x014a, code lost:
    
        if (m7327E() == false) goto L122;
     */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.C0762LM mo4425Y(p000.C11197gz2 r13) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.UX0.mo4425Y(gz2):LM");
    }

    /* renamed from: Z */
    public abstract void mo4426Z(Format format, MediaFormat mediaFormat);

    /* renamed from: a0 */
    public void mo4427a0() {
    }

    /* renamed from: b0 */
    public void mo7339b0(long j) {
        this.f15487B0 = j;
        while (true) {
            ArrayDeque arrayDeque = this.f15546z;
            if (arrayDeque.isEmpty() || j < ((TX0) arrayDeque.peek()).f14766a) {
                return;
            }
            m7348n0((TX0) Assertions.checkNotNull((TX0) arrayDeque.poll()));
            mo4428c0();
        }
    }

    /* renamed from: c0 */
    public abstract void mo4428c0();

    /* renamed from: d0 */
    public void mo7340d0(C0616JM c0616jm) {
    }

    @Override // p000.UG1
    /* renamed from: e */
    public final int mo2423e(Format format) {
        try {
            return mo4432q0(this.f15532s, format);
        } catch (MediaCodecUtil$DecoderQueryException e) {
            throw m3666l(e, format, false, PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED);
        }
    }

    /* renamed from: e0 */
    public void mo7341e0(Format format) {
    }

    @Override // p000.TG1
    /* renamed from: f */
    public final long mo6989f(long j, long j2) {
        return mo4419O(j, j2);
    }

    /* renamed from: f0 */
    public final void m7342f0() {
        int i = this.f15527o0;
        if (i == 1) {
            m7330H();
            return;
        }
        if (i == 2) {
            m7330H();
            m7351s0();
        } else if (i != 3) {
            this.f15539v0 = true;
            mo4430j0();
        } else {
            m7344i0();
            m7337T();
        }
    }

    /* renamed from: g0 */
    public abstract boolean mo4429g0(long j, long j2, JX0 jx0, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format);

    @Override // p000.TG1
    /* renamed from: h */
    public void mo6990h(float f, float f2) {
        this.f15495I = f;
        this.f15496J = f2;
        m7350r0(this.f15498L);
    }

    /* renamed from: h0 */
    public final boolean m7343h0(int i) {
        C11197gz2 c11197gz2 = this.f6583c;
        c11197gz2.m29962k();
        C0616JM c0616jm = this.f15536u;
        c0616jm.mo3790t();
        int m3672x = m3672x(c11197gz2, c0616jm, i | 4);
        if (m3672x == -5) {
            mo4425Y(c11197gz2);
            return true;
        }
        if (m3672x != -4 || !c0616jm.m7988i(4)) {
            return false;
        }
        this.f15537u0 = true;
        m7342f0();
        return false;
    }

    @Override // p000.AbstractC0578Im, p000.UG1
    /* renamed from: i */
    public final int mo3664i() {
        return 8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i0 */
    public final void m7344i0() {
        try {
            JX0 jx0 = this.f15497K;
            if (jx0 != null) {
                jx0.release();
                this.f15547z0.f6331b++;
                mo4424X(((NX0) Assertions.checkNotNull(this.f15504R)).f10236a);
            }
            this.f15497K = null;
            try {
                MediaCrypto mediaCrypto = this.f15493G;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.f15497K = null;
            try {
                MediaCrypto mediaCrypto2 = this.f15493G;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    @Override // p000.TG1
    public boolean isReady() {
        if (this.f15486B != null) {
            if (!(m3669o() ? this.f6594n : ((InterfaceC12397oL1) Assertions.checkNotNull(this.f6589i)).isReady())) {
                if ((this.f15517e0 >= 0) || (this.f15515c0 != C1848C.TIME_UNSET && m3667m().elapsedRealtime() < this.f15515c0)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0073 A[LOOP:1: B:33:0x004f->B:42:0x0073, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074 A[EDGE_INSN: B:43:0x0074->B:44:? BREAK  A[LOOP:1: B:33:0x004f->B:42:0x0073], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0093 A[LOOP:2: B:45:0x0074->B:54:0x0093, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094 A[EDGE_INSN: B:55:0x0094->B:56:0x0094 BREAK  A[LOOP:2: B:45:0x0074->B:54:0x0093], SYNTHETIC] */
    @Override // p000.TG1
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo2424j(long r12, long r14) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.UX0.mo2424j(long, long):void");
    }

    /* renamed from: j0 */
    public void mo4430j0() {
    }

    /* renamed from: k0 */
    public void mo7345k0() {
        this.f15516d0 = -1;
        this.f15538v.f7065e = null;
        this.f15517e0 = -1;
        this.f15518f0 = null;
        this.f15515c0 = C1848C.TIME_UNSET;
        this.f15529q0 = false;
        this.f15528p0 = false;
        this.f15512Z = false;
        this.f15513a0 = false;
        this.f15519g0 = false;
        this.f15520h0 = false;
        this.f15533s0 = C1848C.TIME_UNSET;
        this.f15535t0 = C1848C.TIME_UNSET;
        this.f15487B0 = C1848C.TIME_UNSET;
        this.f15526n0 = 0;
        this.f15527o0 = 0;
        this.f15525m0 = this.f15524l0 ? 1 : 0;
    }

    /* renamed from: l0 */
    public final void m7346l0() {
        mo7345k0();
        this.f15545y0 = null;
        this.f15502P = null;
        this.f15504R = null;
        this.f15498L = null;
        this.f15499M = null;
        this.f15500N = false;
        this.f15531r0 = false;
        this.f15501O = -1.0f;
        this.f15505S = 0;
        this.f15506T = false;
        this.f15507U = false;
        this.f15508V = false;
        this.f15509W = false;
        this.f15510X = false;
        this.f15511Y = false;
        this.f15514b0 = false;
        this.f15524l0 = false;
        this.f15525m0 = 0;
    }

    /* renamed from: m0 */
    public final void m7347m0(InterfaceC7815oX interfaceC7815oX) {
        InterfaceC7815oX interfaceC7815oX2 = this.f15490D;
        if (interfaceC7815oX2 != interfaceC7815oX) {
            if (interfaceC7815oX != null) {
                interfaceC7815oX.mo6570e(null);
            }
            if (interfaceC7815oX2 != null) {
                interfaceC7815oX2.mo6569d(null);
            }
        }
        this.f15490D = interfaceC7815oX;
    }

    /* renamed from: n0 */
    public final void m7348n0(TX0 tx0) {
        this.f15485A0 = tx0;
        if (tx0.f14768c != C1848C.TIME_UNSET) {
            this.f15489C0 = true;
            mo4427a0();
        }
    }

    /* renamed from: o0 */
    public boolean mo7349o0(NX0 nx0) {
        return true;
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: p */
    public void mo2425p() {
        this.f15486B = null;
        m7348n0(TX0.f14765e);
        this.f15546z.clear();
        m7331I();
    }

    /* renamed from: p0 */
    public boolean mo4431p0(Format format) {
        return false;
    }

    /* renamed from: q0 */
    public abstract int mo4432q0(VX0 vx0, Format format);

    @Override // p000.AbstractC0578Im
    /* renamed from: r */
    public void mo2427r(long j, boolean z) {
        this.f15537u0 = false;
        this.f15539v0 = false;
        this.f15543x0 = false;
        if (this.f15521i0) {
            this.f15542x.mo3790t();
            this.f15540w.mo3790t();
            this.f15522j0 = false;
            C8661Ad1 c8661Ad1 = this.f15484A;
            c8661Ad1.getClass();
            c8661Ad1.f375c = AudioProcessor.EMPTY_BUFFER;
            c8661Ad1.f374b = 0;
            c8661Ad1.f373a = 2;
        } else if (m7331I()) {
            m7337T();
        }
        if (this.f15485A0.f14769d.size() > 0) {
            this.f15541w0 = true;
        }
        this.f15485A0.f14769d.clear();
        this.f15546z.clear();
    }

    /* renamed from: r0 */
    public final boolean m7350r0(Format format) {
        if (Util.SDK_INT >= 23 && this.f15497K != null && this.f15527o0 != 3 && this.f6588h != 0) {
            float f = this.f15496J;
            float mo4417M = mo4417M(f, (Format[]) Assertions.checkNotNull(this.f6590j));
            float f2 = this.f15501O;
            if (f2 != mo4417M) {
                if (mo4417M == -1.0f) {
                    if (this.f15528p0) {
                        this.f15526n0 = 1;
                        this.f15527o0 = 3;
                        return false;
                    }
                    m7344i0();
                    m7337T();
                    return false;
                }
                if (f2 != -1.0f || mo4417M > this.f15534t) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", mo4417M);
                    ((JX0) Assertions.checkNotNull(this.f15497K)).mo3806b(bundle);
                    this.f15501O = mo4417M;
                }
            }
        }
        return true;
    }

    /* renamed from: s0 */
    public final void m7351s0() {
        InterfaceC0410GH mo6568c = ((InterfaceC7815oX) Assertions.checkNotNull(this.f15491E)).mo6568c();
        if (mo6568c instanceof C9794Vd0) {
            try {
                ((MediaCrypto) Assertions.checkNotNull(this.f15493G)).setMediaDrmSession(((C9794Vd0) mo6568c).f16383b);
            } catch (MediaCryptoException e) {
                throw m3666l(e, this.f15486B, false, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
            }
        }
        m7347m0(this.f15491E);
        this.f15526n0 = 0;
        this.f15527o0 = 0;
    }

    /* renamed from: t0 */
    public final void m7352t0(long j) {
        Format format = (Format) this.f15485A0.f14769d.pollFloor(j);
        if (format == null && this.f15489C0 && this.f15499M != null) {
            format = (Format) this.f15485A0.f14769d.pollFirst();
        }
        if (format != null) {
            this.f15488C = format;
        } else if (!this.f15500N || this.f15488C == null) {
            return;
        }
        mo4426Z((Format) Assertions.checkNotNull(this.f15488C), this.f15499M);
        this.f15500N = false;
        this.f15489C0 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4 >= r0) goto L14;
     */
    @Override // p000.AbstractC0578Im
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo2430w(androidx.media3.common.Format[] r13, long r14, long r16) {
        /*
            r12 = this;
            TX0 r13 = r12.f15485A0
            long r0 = r13.f14768c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L1e
            TX0 r4 = new TX0
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r14
            r9 = r16
            r4.<init>(r5, r7, r9)
            r12.m7348n0(r4)
            return
        L1e:
            java.util.ArrayDeque r13 = r12.f15546z
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L52
            long r0 = r12.f15533s0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L36
            long r4 = r12.f15487B0
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L52
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L52
        L36:
            TX0 r5 = new TX0
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.m7348n0(r5)
            TX0 r13 = r12.f15485A0
            long r13 = r13.f14768c
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L51
            r12.mo4428c0()
        L51:
            return
        L52:
            TX0 r5 = new TX0
            long r6 = r12.f15533s0
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r13.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.UX0.mo2430w(androidx.media3.common.Format[], long, long):void");
    }
}
