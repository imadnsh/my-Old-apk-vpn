package p000;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.Objects;

/* renamed from: x92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13838x92 extends AbstractC0578Im implements Handler.Callback {

    /* renamed from: A */
    public C1918av f60175A;

    /* renamed from: B */
    public int f60176B;

    /* renamed from: C */
    public final Handler f60177C;

    /* renamed from: D */
    public final InterfaceC12368o92 f60178D;

    /* renamed from: E */
    public final C11197gz2 f60179E;

    /* renamed from: F */
    public boolean f60180F;

    /* renamed from: G */
    public boolean f60181G;

    /* renamed from: H */
    public Format f60182H;

    /* renamed from: I */
    public long f60183I;

    /* renamed from: J */
    public long f60184J;

    /* renamed from: K */
    public long f60185K;

    /* renamed from: r */
    public final Y81 f60186r;

    /* renamed from: s */
    public final C0616JM f60187s;

    /* renamed from: t */
    public InterfaceC1282TH f60188t;

    /* renamed from: u */
    public final R22 f60189u;

    /* renamed from: v */
    public boolean f60190v;

    /* renamed from: w */
    public int f60191w;

    /* renamed from: x */
    public P22 f60192x;

    /* renamed from: y */
    public U22 f60193y;

    /* renamed from: z */
    public C1918av f60194z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13838x92(InterfaceC12368o92 interfaceC12368o92, Looper looper) {
        super(3);
        Q22 q22 = R22.f12873k9;
        this.f60178D = (InterfaceC12368o92) Assertions.checkNotNull(interfaceC12368o92);
        this.f60177C = looper == null ? null : Util.createHandler(looper, this);
        this.f60189u = q22;
        this.f60186r = new Y81(17);
        this.f60187s = new C0616JM(1);
        this.f60179E = new C11197gz2(14, (char) 0);
        this.f60185K = C1848C.TIME_UNSET;
        this.f60183I = C1848C.TIME_UNSET;
        this.f60184J = C1848C.TIME_UNSET;
    }

    /* renamed from: A */
    public final void m35663A() {
        Assertions.checkState(Objects.equals(this.f60182H.sampleMimeType, MimeTypes.APPLICATION_CEA608) || Objects.equals(this.f60182H.sampleMimeType, MimeTypes.APPLICATION_MP4CEA608) || Objects.equals(this.f60182H.sampleMimeType, MimeTypes.APPLICATION_CEA708), "Legacy decoding is disabled, can't handle " + this.f60182H.sampleMimeType + " samples (expected application/x-media3-cues).");
    }

    /* renamed from: B */
    public final long m35664B() {
        if (this.f60176B == -1) {
            return Long.MAX_VALUE;
        }
        Assertions.checkNotNull(this.f60194z);
        if (this.f60176B >= this.f60194z.mo1409d()) {
            return Long.MAX_VALUE;
        }
        return this.f60194z.mo1408c(this.f60176B);
    }

    /* renamed from: C */
    public final long m35665C(long j) {
        Assertions.checkState(j != C1848C.TIME_UNSET);
        Assertions.checkState(this.f60183I != C1848C.TIME_UNSET);
        return j - this.f60183I;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r3.equals(androidx.media3.common.MimeTypes.APPLICATION_CEA608) == false) goto L6;
     */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m35666D() {
        /*
            r6 = this;
            r0 = 1
            r6.f60190v = r0
            androidx.media3.common.Format r1 = r6.f60182H
            java.lang.Object r1 = androidx.media3.common.util.Assertions.checkNotNull(r1)
            androidx.media3.common.Format r1 = (androidx.media3.common.Format) r1
            R22 r2 = r6.f60189u
            Q22 r2 = (p000.Q22) r2
            java.lang.Object r2 = r2.f12171a
            RP r2 = (p000.C1162RP) r2
            java.lang.String r3 = r1.sampleMimeType
            if (r3 == 0) goto L55
            int r4 = r3.hashCode()
            r5 = -1
            switch(r4) {
                case 930165504: goto L35;
                case 1566015601: goto L2c;
                case 1566016562: goto L21;
                default: goto L1f;
            }
        L1f:
            r0 = r5
            goto L3f
        L21:
            java.lang.String r0 = "application/cea-708"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L2a
            goto L1f
        L2a:
            r0 = 2
            goto L3f
        L2c:
            java.lang.String r4 = "application/cea-608"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L3f
            goto L1f
        L35:
            java.lang.String r0 = "application/x-mp4-cea-608"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L3e
            goto L1f
        L3e:
            r0 = 0
        L3f:
            switch(r0) {
                case 0: goto L4d;
                case 1: goto L4d;
                case 2: goto L43;
                default: goto L42;
            }
        L42:
            goto L55
        L43:
            Yu r0 = new Yu
            int r2 = r1.accessibilityChannel
            java.util.List<byte[]> r1 = r1.initializationData
            r0.<init>(r2, r1)
            goto L72
        L4d:
            Uu r0 = new Uu
            int r1 = r1.accessibilityChannel
            r0.<init>(r3, r1)
            goto L72
        L55:
            boolean r0 = r2.m6378c(r1)
            if (r0 == 0) goto L7a
            X22 r0 = r2.m6376a(r1)
            QQ r1 = new QQ
            java.lang.Class r2 = r0.getClass()
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r3 = "Decoder"
            r2.concat(r3)
            r1.<init>(r0)
            r0 = r1
        L72:
            r6.f60192x = r0
            long r1 = r6.f6592l
            r0.mo3063d(r1)
            return
        L7a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Attempted to create decoder for unsupported MIME type: "
            java.lang.String r1 = p000.AbstractC8323vk.m35202m(r1, r3)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13838x92.m35666D():void");
    }

    /* renamed from: E */
    public final void m35667E() {
        this.f60193y = null;
        this.f60176B = -1;
        C1918av c1918av = this.f60194z;
        if (c1918av != null) {
            c1918av.mo4114u();
            this.f60194z = null;
        }
        C1918av c1918av2 = this.f60175A;
        if (c1918av2 != null) {
            c1918av2.mo4114u();
            this.f60175A = null;
        }
    }

    @Override // p000.UG1
    /* renamed from: e */
    public final int mo2423e(Format format) {
        if (!Objects.equals(format.sampleMimeType, MimeTypes.APPLICATION_MEDIA3_CUES)) {
            Q22 q22 = (Q22) this.f60189u;
            q22.getClass();
            String str = format.sampleMimeType;
            if (!((C1162RP) q22.f12171a).m6378c(format) && !Objects.equals(str, MimeTypes.APPLICATION_CEA608) && !Objects.equals(str, MimeTypes.APPLICATION_MP4CEA608) && !Objects.equals(str, MimeTypes.APPLICATION_CEA708)) {
                return MimeTypes.isText(format.sampleMimeType) ? UG1.m7298c(1, 0, 0, 0) : UG1.m7298c(0, 0, 0, 0);
            }
        }
        return UG1.m7298c(format.cryptoType == 0 ? 4 : 2, 0, 0, 0);
    }

    @Override // p000.TG1, p000.UG1
    public final String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        CueGroup cueGroup = (CueGroup) message.obj;
        AbstractC12315ns0 abstractC12315ns0 = cueGroup.cues;
        InterfaceC12368o92 interfaceC12368o92 = this.f60178D;
        interfaceC12368o92.onCues(abstractC12315ns0);
        interfaceC12368o92.onCues(cueGroup);
        return true;
    }

    @Override // p000.AbstractC0578Im, p000.TG1
    public final boolean isEnded() {
        return this.f60181G;
    }

    @Override // p000.TG1
    public final boolean isReady() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0248 A[EXC_TOP_SPLITTER, LOOP:1: B:94:0x0248->B:116:0x02bf, LOOP_START, PHI: r7 r16
      0x0248: PHI (r7v1 int) = (r7v0 int), (r7v4 int) binds: [B:93:0x0244, B:116:0x02bf] A[DONT_GENERATE, DONT_INLINE]
      0x0248: PHI (r16v2 gz2) = (r16v1 gz2), (r16v3 gz2) binds: [B:93:0x0244, B:116:0x02bf] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // p000.TG1
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo2424j(long r20, long r22) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13838x92.mo2424j(long, long):void");
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: p */
    public final void mo2425p() {
        this.f60182H = null;
        this.f60185K = C1848C.TIME_UNSET;
        CueGroup cueGroup = new CueGroup(C11081gG1.f45491e, m35665C(this.f60184J));
        Handler handler = this.f60177C;
        if (handler != null) {
            handler.obtainMessage(1, cueGroup).sendToTarget();
        } else {
            AbstractC12315ns0 abstractC12315ns0 = cueGroup.cues;
            InterfaceC12368o92 interfaceC12368o92 = this.f60178D;
            interfaceC12368o92.onCues(abstractC12315ns0);
            interfaceC12368o92.onCues(cueGroup);
        }
        this.f60183I = C1848C.TIME_UNSET;
        this.f60184J = C1848C.TIME_UNSET;
        if (this.f60192x != null) {
            m35667E();
            ((P22) Assertions.checkNotNull(this.f60192x)).release();
            this.f60192x = null;
            this.f60191w = 0;
        }
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: r */
    public final void mo2427r(long j, boolean z) {
        this.f60184J = j;
        InterfaceC1282TH interfaceC1282TH = this.f60188t;
        if (interfaceC1282TH != null) {
            interfaceC1282TH.clear();
        }
        CueGroup cueGroup = new CueGroup(C11081gG1.f45491e, m35665C(this.f60184J));
        Handler handler = this.f60177C;
        if (handler != null) {
            handler.obtainMessage(1, cueGroup).sendToTarget();
        } else {
            AbstractC12315ns0 abstractC12315ns0 = cueGroup.cues;
            InterfaceC12368o92 interfaceC12368o92 = this.f60178D;
            interfaceC12368o92.onCues(abstractC12315ns0);
            interfaceC12368o92.onCues(cueGroup);
        }
        this.f60180F = false;
        this.f60181G = false;
        this.f60185K = C1848C.TIME_UNSET;
        Format format = this.f60182H;
        if (format == null || Objects.equals(format.sampleMimeType, MimeTypes.APPLICATION_MEDIA3_CUES)) {
            return;
        }
        if (this.f60191w == 0) {
            m35667E();
            P22 p22 = (P22) Assertions.checkNotNull(this.f60192x);
            p22.flush();
            p22.mo3063d(this.f6592l);
            return;
        }
        m35667E();
        ((P22) Assertions.checkNotNull(this.f60192x)).release();
        this.f60192x = null;
        this.f60191w = 0;
        m35666D();
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: w */
    public final void mo2430w(Format[] formatArr, long j, long j2) {
        this.f60183I = j2;
        Format format = formatArr[0];
        this.f60182H = format;
        if (Objects.equals(format.sampleMimeType, MimeTypes.APPLICATION_MEDIA3_CUES)) {
            this.f60188t = this.f60182H.cueReplacementBehavior == 1 ? new QZ0() : new K71(27);
            return;
        }
        m35663A();
        if (this.f60192x != null) {
            this.f60191w = 1;
        } else {
            m35666D();
        }
    }
}
