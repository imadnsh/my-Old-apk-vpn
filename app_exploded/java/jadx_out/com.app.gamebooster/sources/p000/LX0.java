package p000;

import android.content.Context;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.AudioSink$ConfigurationException;
import androidx.media3.exoplayer.audio.AudioSink$InitializationException;
import androidx.media3.exoplayer.audio.AudioSink$WriteException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class LX0 extends UX0 implements GX0 {

    /* renamed from: E0 */
    public final Context f8728E0;

    /* renamed from: F0 */
    public final C10251bA2 f8729F0;

    /* renamed from: G0 */
    public final C7671mN f8730G0;

    /* renamed from: H0 */
    public int f8731H0;

    /* renamed from: I0 */
    public boolean f8732I0;

    /* renamed from: J0 */
    public boolean f8733J0;

    /* renamed from: K0 */
    public Format f8734K0;

    /* renamed from: L0 */
    public Format f8735L0;

    /* renamed from: M0 */
    public long f8736M0;

    /* renamed from: N0 */
    public boolean f8737N0;

    /* renamed from: O0 */
    public boolean f8738O0;

    /* renamed from: P0 */
    public boolean f8739P0;

    /* renamed from: Q0 */
    public int f8740Q0;

    /* renamed from: R0 */
    public boolean f8741R0;

    /* renamed from: S0 */
    public long f8742S0;

    public LX0(Context context, IX0 ix0, Handler handler, InterfaceC1440Vj interfaceC1440Vj, C7671mN c7671mN) {
        super(1, ix0, 44100.0f);
        this.f8728E0 = context.getApplicationContext();
        this.f8730G0 = c7671mN;
        this.f8740Q0 = -1000;
        C10251bA2 c10251bA2 = new C10251bA2();
        c10251bA2.f21691a = (Handler) Assertions.checkNotNull(handler);
        c10251bA2.f21692b = interfaceC1440Vj;
        this.f8729F0 = c10251bA2;
        this.f8742S0 = C1848C.TIME_UNSET;
        c7671mN.f52432s = new K71(this, 21);
    }

    /* renamed from: w0 */
    public static C11081gG1 m4415w0(VX0 vx0, Format format, boolean z, C7671mN c7671mN) {
        if (format.sampleMimeType == null) {
            C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
            return C11081gG1.f45491e;
        }
        if (c7671mN.m32460f(format) != 0) {
            List m9281e = AbstractC10137aY0.m9281e(MimeTypes.AUDIO_RAW, false, false);
            NX0 nx0 = m9281e.isEmpty() ? null : (NX0) m9281e.get(0);
            if (nx0 != null) {
                return AbstractC12315ns0.m32846u(nx0);
            }
        }
        return AbstractC10137aY0.m9283g(vx0, format, z, false);
    }

    @Override // p000.UX0
    /* renamed from: B */
    public final C0762LM mo4416B(NX0 nx0, Format format, Format format2) {
        C0762LM m4996b = nx0.m4996b(format, format2);
        int i = m4996b.f8654e;
        if (this.f15491E == null && mo4431p0(format2)) {
            i |= 32768;
        }
        if (m4434v0(nx0, format2) > this.f8731H0) {
            i |= 64;
        }
        int i2 = i;
        return new C0762LM(nx0.f10236a, format, format2, i2 != 0 ? 0 : m4996b.f8653d, i2);
    }

    @Override // p000.UX0
    /* renamed from: M */
    public final float mo4417M(float f, Format[] formatArr) {
        int i = -1;
        for (Format format : formatArr) {
            int i2 = format.sampleRate;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1) {
            return -1.0f;
        }
        return i * f;
    }

    @Override // p000.UX0
    /* renamed from: N */
    public final ArrayList mo4418N(VX0 vx0, Format format, boolean z) {
        C11081gG1 m4415w0 = m4415w0(vx0, format, z, this.f8730G0);
        Pattern pattern = AbstractC10137aY0.f20118a;
        ArrayList arrayList = new ArrayList(m4415w0);
        Collections.sort(arrayList, new C0880NA(new WX0(format, 0), 3));
        return arrayList;
    }

    @Override // p000.UX0
    /* renamed from: O */
    public final long mo4419O(long j, long j2) {
        long j3 = this.f8742S0;
        if (j3 == C1848C.TIME_UNSET) {
            return 10000L;
        }
        float f = j3 - j;
        PlaybackParameters playbackParameters = this.f8730G0.f52379D;
        long j4 = (long) ((f / (playbackParameters != null ? playbackParameters.speed : 1.0f)) / 2.0f);
        if (this.f8741R0) {
            j4 -= Util.msToUs(m3667m().elapsedRealtime()) - j2;
        }
        return Math.max(10000L, j4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d5, code lost:
    
        if ("AXON 7 mini".equals(r5) == false) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0118  */
    @Override // p000.UX0
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.HX0 mo4420P(p000.NX0 r13, androidx.media3.common.Format r14, android.media.MediaCrypto r15, float r16) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.LX0.mo4420P(NX0, androidx.media3.common.Format, android.media.MediaCrypto, float):HX0");
    }

    @Override // p000.UX0
    /* renamed from: Q */
    public final void mo4421Q(C0616JM c0616jm) {
        Format format;
        C6559fN c6559fN;
        if (Util.SDK_INT < 29 || (format = c0616jm.f7063c) == null || !Objects.equals(format.sampleMimeType, MimeTypes.AUDIO_OPUS) || !this.f15521i0) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(c0616jm.f7068h);
        int i = ((Format) Assertions.checkNotNull(c0616jm.f7063c)).encoderDelay;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / C1848C.NANOS_PER_SECOND);
            C7671mN c7671mN = this.f8730G0;
            AudioTrack audioTrack = c7671mN.f52436w;
            if (audioTrack == null || !C7671mN.m32454m(audioTrack) || (c6559fN = c7671mN.f52434u) == null || !c6559fN.f44929k) {
                return;
            }
            c7671mN.f52436w.setOffloadDelayPadding(i, i2);
        }
    }

    @Override // p000.UX0
    /* renamed from: V */
    public final void mo4422V(Exception exc) {
        Log.m10129e("MediaCodecAudioRenderer", "Audio codec error", exc);
        C10251bA2 c10251bA2 = this.f8729F0;
        Handler handler = (Handler) c10251bA2.f21691a;
        if (handler != null) {
            handler.post(new RunnableC1184Rj(c10251bA2, exc, 0));
        }
    }

    @Override // p000.UX0
    /* renamed from: W */
    public final void mo4423W(long j, long j2, String str) {
        C10251bA2 c10251bA2 = this.f8729F0;
        Handler handler = (Handler) c10251bA2.f21691a;
        if (handler != null) {
            handler.post(new RunnableC1247Sj(j, str, 0, j2, c10251bA2));
        }
    }

    @Override // p000.UX0
    /* renamed from: X */
    public final void mo4424X(String str) {
        C10251bA2 c10251bA2 = this.f8729F0;
        Handler handler = (Handler) c10251bA2.f21691a;
        if (handler != null) {
            handler.post(new RunnableC7579l(16, c10251bA2, str));
        }
    }

    @Override // p000.UX0
    /* renamed from: Y */
    public final C0762LM mo4425Y(C11197gz2 c11197gz2) {
        Format format = (Format) Assertions.checkNotNull((Format) c11197gz2.f45980c);
        this.f8734K0 = format;
        C0762LM mo4425Y = super.mo4425Y(c11197gz2);
        C10251bA2 c10251bA2 = this.f8729F0;
        Handler handler = (Handler) c10251bA2.f21691a;
        if (handler != null) {
            handler.post(new RunnableC0400G7(c10251bA2, format, mo4425Y, 6));
        }
        return mo4425Y;
    }

    @Override // p000.UX0
    /* renamed from: Z */
    public final void mo4426Z(Format format, MediaFormat mediaFormat) {
        int i;
        Format format2 = this.f8735L0;
        boolean z = true;
        int[] iArr = null;
        if (format2 != null) {
            format = format2;
        } else if (this.f15497K != null) {
            Assertions.checkNotNull(mediaFormat);
            Format build = new Format.Builder().setSampleMimeType(MimeTypes.AUDIO_RAW).setPcmEncoding(MimeTypes.AUDIO_RAW.equals(format.sampleMimeType) ? format.pcmEncoding : (Util.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? Util.getPcmEncoding(mediaFormat.getInteger("v-bits-per-sample")) : 2 : mediaFormat.getInteger("pcm-encoding")).setEncoderDelay(format.encoderDelay).setEncoderPadding(format.encoderPadding).setMetadata(format.metadata).setCustomData(format.customData).setId(format.f21171id).setLabel(format.label).setLabels(format.labels).setLanguage(format.language).setSelectionFlags(format.selectionFlags).setRoleFlags(format.roleFlags).setChannelCount(mediaFormat.getInteger("channel-count")).setSampleRate(mediaFormat.getInteger("sample-rate")).build();
            if (this.f8732I0 && build.channelCount == 6 && (i = format.channelCount) < 6) {
                iArr = new int[i];
                for (int i2 = 0; i2 < format.channelCount; i2++) {
                    iArr[i2] = i2;
                }
            } else if (this.f8733J0) {
                int i3 = build.channelCount;
                if (i3 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i3 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i3 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i3 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i3 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
            format = build;
        }
        try {
            int i4 = Util.SDK_INT;
            C7671mN c7671mN = this.f8730G0;
            if (i4 >= 29) {
                if (!this.f15521i0 || m3668n().f16175a == 0) {
                    c7671mN.getClass();
                    if (i4 < 29) {
                        z = false;
                    }
                    Assertions.checkState(z);
                    c7671mN.f52424l = 0;
                } else {
                    int i5 = m3668n().f16175a;
                    c7671mN.getClass();
                    if (i4 < 29) {
                        z = false;
                    }
                    Assertions.checkState(z);
                    c7671mN.f52424l = i5;
                }
            }
            c7671mN.m32456b(format, iArr);
        } catch (AudioSink$ConfigurationException e) {
            throw m3666l(e, e.f21199a, false, 5001);
        }
    }

    @Override // p000.UX0
    /* renamed from: a0 */
    public final void mo4427a0() {
        this.f8730G0.getClass();
    }

    @Override // p000.UX0
    /* renamed from: c0 */
    public final void mo4428c0() {
        this.f8730G0.f52388M = true;
    }

    @Override // p000.GX0
    /* renamed from: d */
    public final boolean mo2656d() {
        boolean z = this.f8739P0;
        this.f8739P0 = false;
        return z;
    }

    @Override // p000.GX0
    /* renamed from: g */
    public final long mo689g() {
        if (this.f6588h == 2) {
            m4435x0();
        }
        return this.f8736M0;
    }

    @Override // p000.UX0
    /* renamed from: g0 */
    public final boolean mo4429g0(long j, long j2, JX0 jx0, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format) {
        Assertions.checkNotNull(byteBuffer);
        this.f8742S0 = C1848C.TIME_UNSET;
        if (this.f8735L0 != null && (i2 & 2) != 0) {
            ((JX0) Assertions.checkNotNull(jx0)).mo3816l(i, false);
            return true;
        }
        C7671mN c7671mN = this.f8730G0;
        if (z) {
            if (jx0 != null) {
                jx0.mo3816l(i, false);
            }
            this.f15547z0.f6335f += i3;
            c7671mN.f52388M = true;
            return true;
        }
        try {
            if (!c7671mN.m32463i(byteBuffer, i3, j3)) {
                this.f8742S0 = j3;
                return false;
            }
            if (jx0 != null) {
                jx0.mo3816l(i, false);
            }
            this.f15547z0.f6334e += i3;
            return true;
        } catch (AudioSink$InitializationException e) {
            throw m3666l(e, this.f8734K0, e.f21201b, (!this.f15521i0 || m3668n().f16175a == 0) ? 5001 : 5004);
        } catch (AudioSink$WriteException e2) {
            throw m3666l(e2, format, e2.f21203b, (!this.f15521i0 || m3668n().f16175a == 0) ? 5002 : 5003);
        }
    }

    @Override // p000.TG1, p000.UG1
    public final String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // p000.GX0
    public final PlaybackParameters getPlaybackParameters() {
        return this.f8730G0.f52379D;
    }

    @Override // p000.AbstractC0578Im, p000.InterfaceC13777wp1
    public final void handleMessage(int i, Object obj) {
        C7671mN c7671mN = this.f8730G0;
        if (i == 2) {
            float floatValue = ((Float) Assertions.checkNotNull(obj)).floatValue();
            if (c7671mN.f52391P != floatValue) {
                c7671mN.f52391P = floatValue;
                if (c7671mN.m32466l()) {
                    if (Util.SDK_INT >= 21) {
                        c7671mN.f52436w.setVolume(c7671mN.f52391P);
                        return;
                    }
                    AudioTrack audioTrack = c7671mN.f52436w;
                    float f = c7671mN.f52391P;
                    audioTrack.setStereoVolume(f, f);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            AudioAttributes audioAttributes = (AudioAttributes) Assertions.checkNotNull((AudioAttributes) obj);
            if (c7671mN.f52376A.equals(audioAttributes)) {
                return;
            }
            c7671mN.f52376A = audioAttributes;
            if (c7671mN.f52409d0) {
                return;
            }
            C0575Ij c0575Ij = c7671mN.f52438y;
            if (c0575Ij != null) {
                c0575Ij.f6558j = audioAttributes;
                c0575Ij.m3656a(C0310Ej.m1952c((Context) c0575Ij.f6550b, audioAttributes, (C0650Jj) c0575Ij.f6557i));
            }
            c7671mN.m32458d();
            return;
        }
        if (i == 6) {
            AuxEffectInfo auxEffectInfo = (AuxEffectInfo) Assertions.checkNotNull((AuxEffectInfo) obj);
            if (c7671mN.f52405b0.equals(auxEffectInfo)) {
                return;
            }
            int i2 = auxEffectInfo.effectId;
            float f2 = auxEffectInfo.sendLevel;
            AudioTrack audioTrack2 = c7671mN.f52436w;
            if (audioTrack2 != null) {
                if (c7671mN.f52405b0.effectId != i2) {
                    audioTrack2.attachAuxEffect(i2);
                }
                if (i2 != 0) {
                    c7671mN.f52436w.setAuxEffectSendLevel(f2);
                }
            }
            c7671mN.f52405b0 = auxEffectInfo;
            return;
        }
        if (i == 12) {
            if (Util.SDK_INT >= 23) {
                KX0.m4147a(c7671mN, obj);
                return;
            }
            return;
        }
        if (i == 16) {
            this.f8740Q0 = ((Integer) Assertions.checkNotNull(obj)).intValue();
            JX0 jx0 = this.f15497K;
            if (jx0 != null && Util.SDK_INT >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.f8740Q0));
                jx0.mo3806b(bundle);
                return;
            }
            return;
        }
        if (i == 9) {
            c7671mN.f52380E = ((Boolean) Assertions.checkNotNull(obj)).booleanValue();
            C6624gN c6624gN = new C6624gN(c7671mN.m32473t() ? PlaybackParameters.DEFAULT : c7671mN.f52379D, C1848C.TIME_UNSET, C1848C.TIME_UNSET);
            if (c7671mN.m32466l()) {
                c7671mN.f52377B = c6624gN;
                return;
            } else {
                c7671mN.f52378C = c6624gN;
                return;
            }
        }
        if (i != 10) {
            if (i == 11) {
                this.f15492F = (SG1) obj;
            }
        } else {
            int intValue = ((Integer) Assertions.checkNotNull(obj)).intValue();
            if (c7671mN.f52403a0 != intValue) {
                c7671mN.f52403a0 = intValue;
                c7671mN.f52401Z = intValue != 0;
                c7671mN.m32458d();
            }
        }
    }

    @Override // p000.AbstractC0578Im, p000.TG1
    public final boolean isEnded() {
        if (!this.f15539v0) {
            return false;
        }
        C7671mN c7671mN = this.f8730G0;
        if (c7671mN.m32466l()) {
            return c7671mN.f52397V && !c7671mN.m32464j();
        }
        return true;
    }

    @Override // p000.UX0, p000.TG1
    public final boolean isReady() {
        return this.f8730G0.m32464j() || super.isReady();
    }

    @Override // p000.UX0
    /* renamed from: j0 */
    public final void mo4430j0() {
        try {
            C7671mN c7671mN = this.f8730G0;
            if (!c7671mN.f52397V && c7671mN.m32466l() && c7671mN.m32457c()) {
                c7671mN.m32469p();
                c7671mN.f52397V = true;
            }
            long j = this.f15535t0;
            if (j != C1848C.TIME_UNSET) {
                this.f8742S0 = j;
            }
        } catch (AudioSink$WriteException e) {
            throw m3666l(e, e.f21204c, e.f21203b, this.f15521i0 ? 5003 : 5002);
        }
    }

    @Override // p000.AbstractC0578Im, p000.TG1
    /* renamed from: k */
    public final GX0 mo3665k() {
        return this;
    }

    @Override // p000.UX0, p000.AbstractC0578Im
    /* renamed from: p */
    public final void mo2425p() {
        C10251bA2 c10251bA2 = this.f8729F0;
        this.f8738O0 = true;
        this.f8734K0 = null;
        try {
            this.f8730G0.m32458d();
            try {
                super.mo2425p();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.mo2425p();
                throw th;
            } finally {
            }
        }
    }

    @Override // p000.UX0
    /* renamed from: p0 */
    public final boolean mo4431p0(Format format) {
        if (m3668n().f16175a != 0) {
            int m4433u0 = m4433u0(format);
            if ((m4433u0 & 512) != 0 && (m3668n().f16175a == 2 || (m4433u0 & 1024) != 0 || (format.encoderDelay == 0 && format.encoderPadding == 0))) {
                return true;
            }
        }
        return this.f8730G0.m32460f(format) != 0;
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: q */
    public final void mo2426q(boolean z, boolean z2) {
        C0552IM c0552im = new C0552IM();
        this.f15547z0 = c0552im;
        C10251bA2 c10251bA2 = this.f8729F0;
        Handler handler = (Handler) c10251bA2.f21691a;
        if (handler != null) {
            handler.post(new RunnableC1049Pj(c10251bA2, c0552im, 0));
        }
        boolean z3 = m3668n().f16176b;
        C7671mN c7671mN = this.f8730G0;
        if (z3) {
            c7671mN.getClass();
            Assertions.checkState(Util.SDK_INT >= 21);
            Assertions.checkState(c7671mN.f52401Z);
            if (!c7671mN.f52409d0) {
                c7671mN.f52409d0 = true;
                c7671mN.m32458d();
            }
        } else if (c7671mN.f52409d0) {
            c7671mN.f52409d0 = false;
            c7671mN.m32458d();
        }
        c7671mN.f52431r = (C13451up1) Assertions.checkNotNull(this.f6586f);
        c7671mN.f52418i.f21990J = m3667m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        if ((r5.isEmpty() ? null : (p000.NX0) r5.get(0)) != null) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
    @Override // p000.UX0
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo4432q0(p000.VX0 r13, androidx.media3.common.Format r14) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.LX0.mo4432q0(VX0, androidx.media3.common.Format):int");
    }

    @Override // p000.UX0, p000.AbstractC0578Im
    /* renamed from: r */
    public final void mo2427r(long j, boolean z) {
        super.mo2427r(j, z);
        this.f8730G0.m32458d();
        this.f8736M0 = j;
        this.f8739P0 = false;
        this.f8737N0 = true;
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: s */
    public final void mo2428s() {
        C0446Gj c0446Gj;
        C0575Ij c0575Ij = this.f8730G0.f52438y;
        if (c0575Ij != null) {
            Context context = (Context) c0575Ij.f6550b;
            if (c0575Ij.f6549a) {
                c0575Ij.f6556h = null;
                if (Util.SDK_INT >= 23 && (c0446Gj = (C0446Gj) c0575Ij.f6553e) != null) {
                    AbstractC0375Fj.m2340b(context, c0446Gj);
                }
                C7623lf c7623lf = (C7623lf) c0575Ij.f6554f;
                if (c7623lf != null) {
                    context.unregisterReceiver(c7623lf);
                }
                C0512Hj c0512Hj = (C0512Hj) c0575Ij.f6555g;
                if (c0512Hj != null) {
                    c0512Hj.f5945a.unregisterContentObserver(c0512Hj);
                }
                c0575Ij.f6549a = false;
            }
        }
    }

    @Override // p000.GX0
    public final void setPlaybackParameters(PlaybackParameters playbackParameters) {
        C7671mN c7671mN = this.f8730G0;
        c7671mN.getClass();
        c7671mN.f52379D = new PlaybackParameters(Util.constrainValue(playbackParameters.speed, 0.1f, 8.0f), Util.constrainValue(playbackParameters.pitch, 0.1f, 8.0f));
        if (c7671mN.m32473t()) {
            c7671mN.m32472s();
            return;
        }
        C6624gN c6624gN = new C6624gN(playbackParameters, C1848C.TIME_UNSET, C1848C.TIME_UNSET);
        if (c7671mN.m32466l()) {
            c7671mN.f52377B = c6624gN;
        } else {
            c7671mN.f52378C = c6624gN;
        }
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: t */
    public final void mo2429t() {
        C7671mN c7671mN = this.f8730G0;
        this.f8739P0 = false;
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
            if (this.f8738O0) {
                this.f8738O0 = false;
                c7671mN.m32471r();
            }
        }
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: u */
    public final void mo3670u() {
        this.f8730G0.m32468o();
        this.f8741R0 = true;
    }

    /* renamed from: u0 */
    public final int m4433u0(Format format) {
        C0982Oj m32459e = this.f8730G0.m32459e(format);
        if (!m32459e.f11070a) {
            return 0;
        }
        int i = m32459e.f11071b ? 1536 : 512;
        return m32459e.f11072c ? i | 2048 : i;
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: v */
    public final void mo3671v() {
        m4435x0();
        this.f8741R0 = false;
        C7671mN c7671mN = this.f8730G0;
        c7671mN.f52400Y = false;
        if (c7671mN.m32466l()) {
            C1971bk c1971bk = c7671mN.f52418i;
            c1971bk.m10715d();
            if (c1971bk.f22015y == C1848C.TIME_UNSET) {
                ((C1775ak) Assertions.checkNotNull(c1971bk.f21996f)).m9351a();
            } else {
                c1971bk.f21981A = c1971bk.m10713b();
                if (!C7671mN.m32454m(c7671mN.f52436w)) {
                    return;
                }
            }
            c7671mN.f52436w.pause();
        }
    }

    /* renamed from: v0 */
    public final int m4434v0(NX0 nx0, Format format) {
        int i;
        if (!"OMX.google.raw.decoder".equals(nx0.f10236a) || (i = Util.SDK_INT) >= 24 || (i == 23 && Util.isTv(this.f8728E0))) {
            return format.maxInputSize;
        }
        return -1;
    }

    /* renamed from: x0 */
    public final void m4435x0() {
        long j;
        long mediaDurationForPlayoutDuration;
        boolean isEnded = isEnded();
        C7671mN c7671mN = this.f8730G0;
        C0495HS c0495hs = c7671mN.f52404b;
        if (!c7671mN.m32466l() || c7671mN.f52389N) {
            j = Long.MIN_VALUE;
        } else {
            long min = Math.min(c7671mN.f52418i.m10712a(isEnded), Util.sampleCountToDurationUs(c7671mN.m32462h(), c7671mN.f52434u.f44923e));
            ArrayDeque arrayDeque = c7671mN.f52420j;
            while (!arrayDeque.isEmpty() && min >= ((C6624gN) arrayDeque.getFirst()).f45562c) {
                c7671mN.f52378C = (C6624gN) arrayDeque.remove();
            }
            long j2 = min - c7671mN.f52378C.f45562c;
            if (arrayDeque.isEmpty()) {
                mediaDurationForPlayoutDuration = c7671mN.f52378C.f45561b + c0495hs.getMediaDuration(j2);
            } else {
                C6624gN c6624gN = (C6624gN) arrayDeque.getFirst();
                mediaDurationForPlayoutDuration = c6624gN.f45561b - Util.getMediaDurationForPlayoutDuration(c6624gN.f45562c - min, c7671mN.f52378C.f45560a.speed);
            }
            long j3 = ((C10130aU1) c0495hs.f5794b).f20083i;
            j = Util.sampleCountToDurationUs(j3, c7671mN.f52434u.f44923e) + mediaDurationForPlayoutDuration;
            long j4 = c7671mN.f52421j0;
            if (j3 > j4) {
                long sampleCountToDurationUs = Util.sampleCountToDurationUs(j3 - j4, c7671mN.f52434u.f44923e);
                c7671mN.f52421j0 = j3;
                c7671mN.f52423k0 += sampleCountToDurationUs;
                if (c7671mN.f52425l0 == null) {
                    c7671mN.f52425l0 = new Handler(Looper.myLooper());
                }
                c7671mN.f52425l0.removeCallbacksAndMessages(null);
                c7671mN.f52425l0.postDelayed(new RunnableC7512k5(c7671mN, 24), 100L);
            }
        }
        if (j != Long.MIN_VALUE) {
            if (!this.f8737N0) {
                j = Math.max(this.f8736M0, j);
            }
            this.f8736M0 = j;
            this.f8737N0 = false;
        }
    }
}
