package p000;

import android.content.Context;
import android.graphics.ColorSpace;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.AdjustThirdPartySharingResult;
import com.adjust.sdk.ILogger;
import com.adjust.sdk.InstallReferrerReadListener;
import com.adjust.sdk.OnThirdPartySharingSettingsReadListener;
import com.adjust.sdk.ReferrerDetails;
import com.facebook.hermes.intl.JSRangeErrorException;
import com.facebook.imagepipeline.decoder.DecodeException;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.ironsource.C3597R5;
import com.ironsource.C5115lf;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.fid.Constants;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q71 implements InstallReferrerReadListener, OnThirdPartySharingSettingsReadListener, InterfaceC0754LE, InterfaceC10355br0, InterfaceC10519cr0, InterfaceC7884pM, E50, InterfaceC0268E4, W01, Callback, Cl2, InterfaceC10998fn2, InterfaceC11899lI0, InterfaceC13688wE1, InterfaceC10905fB0 {

    /* renamed from: b */
    public static final C8880Ef0 f12242b = new C8880Ef0(1);

    /* renamed from: a */
    public Object f12243a;

    public /* synthetic */ Q71(Object obj) {
        this.f12243a = obj;
    }

    /* renamed from: F */
    public static int m5880F(EnumC11488io0 enumC11488io0) {
        int ordinal = enumC11488io0.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        int i = 1;
        if (ordinal != 1) {
            i = 2;
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return 3;
                }
                throw new JSRangeErrorException("Invalid DateStyle: ".concat(enumC11488io0.toString()));
            }
        }
        return i;
    }

    /* renamed from: H */
    public static int m5881H(EnumC12958ro0 enumC12958ro0) {
        int ordinal = enumC12958ro0.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        int i = 1;
        if (ordinal != 1) {
            i = 2;
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return 3;
                }
                throw new JSRangeErrorException("Invalid DateStyle: ".concat(enumC12958ro0.toString()));
            }
        }
        return i;
    }

    /* renamed from: x */
    public static void m5882x(StringBuilder sb, char[] cArr, char c) {
        for (int i = 0; i < sb.length(); i++) {
            int length = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    if (sb.charAt(i) == cArr[i2]) {
                        sb.setCharAt(i, c);
                        break;
                    }
                    i2++;
                }
            }
        }
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: A */
    public Object mo5883A(AbstractC7864p2 abstractC7864p2, Object obj) {
        ((C0095BR) this.f12243a).m570a0(abstractC7864p2, (StringBuilder) obj, true);
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: B */
    public void mo5091B(C12352o41 c12352o41, Object obj) {
        C11075gD1 c11075gD1 = (C11075gD1) this.f12243a;
        String m32911b = c12352o41.m32911b();
        if ("k".equals(m32911b)) {
            if (obj instanceof Integer) {
                EnumC11410iI0.f47030b.getClass();
                EnumC11410iI0 enumC11410iI0 = (EnumC11410iI0) EnumC11410iI0.f47031c.get((Integer) obj);
                if (enumC11410iI0 == null) {
                    enumC11410iI0 = EnumC11410iI0.f47032d;
                }
                c11075gD1.f45445g = enumC11410iI0;
                return;
            }
            return;
        }
        if ("mv".equals(m32911b)) {
            if (obj instanceof int[]) {
                c11075gD1.f45439a = (int[]) obj;
                return;
            }
            return;
        }
        if ("xs".equals(m32911b)) {
            if (obj instanceof String) {
                String str = (String) obj;
                if (str.isEmpty()) {
                    return;
                }
                c11075gD1.f45440b = str;
                return;
            }
            return;
        }
        if ("xi".equals(m32911b)) {
            if (obj instanceof Integer) {
                c11075gD1.f45441c = ((Integer) obj).intValue();
            }
        } else if ("pn".equals(m32911b) && (obj instanceof String)) {
            ((String) obj).isEmpty();
        }
    }

    /* renamed from: C */
    public int m5884C(Format format) {
        String str = format.sampleMimeType;
        return (str == null || !MimeTypes.isImage(str)) ? UG1.m7298c(0, 0, 0, 0) : Util.isBitmapFactorySupportedMimeType(format.sampleMimeType) ? UG1.m7298c(4, 0, 0, 0) : UG1.m7298c(1, 0, 0, 0);
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: D */
    public Object mo5885D(C9125It1 c9125It1, Object obj) {
        m5891M(c9125It1, (StringBuilder) obj, "setter");
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: E */
    public Object mo5886E(BM0 bm0, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        C0095BR c0095br = (C0095BR) this.f12243a;
        c0095br.getClass();
        C9576Rc0 c9576Rc0 = bm0.f1001e;
        sb.append(c0095br.m552I("package"));
        C9630Sc0 c9630Sc0 = c9576Rc0.f13237a;
        AbstractC10379bz0.m10865q(c9630Sc0, "fqName");
        String m590o = c0095br.m590o(AbstractC12602pe0.m33340O(C9630Sc0.m6757e(c9630Sc0)));
        if (m590o.length() > 0) {
            sb.append(" ");
            sb.append(m590o);
        }
        if (c0095br.f1061a.m1888n()) {
            sb.append(" in context of ");
            c0095br.m559P(bm0.f1000d, sb, false);
        }
        return Ti2.f14964a;
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new C8676Al0((T41) this.f12243a);
    }

    /* renamed from: I */
    public void m5887I(float f, float f2) {
        ((C0495HS) this.f12243a).m3155B().mo28753f(f, f2);
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: J */
    public Object mo5888J(C8747Bt1 c8747Bt1, Object obj) {
        AbstractC10379bz0.m10865q(c8747Bt1, "descriptor");
        C0095BR.m541n((C0095BR) this.f12243a, c8747Bt1, (StringBuilder) obj);
        return Ti2.f14964a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (r6.f21620a > r2.f21620a) goto L13;
     */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m5889K(p000.AbstractC10221b02 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "newState"
            p000.AbstractC10379bz0.m10865q(r6, r0)
            java.lang.Object r0 = r5.f12243a
            g02 r0 = (p000.C11037g02) r0
        L9:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            b02 r2 = (p000.AbstractC10221b02) r2
            boolean r3 = r2 instanceof p000.C10586dD1
            if (r3 == 0) goto L16
            r3 = 1
            goto L1c
        L16:
            Gi2 r3 = p000.Gi2.f5196b
            boolean r3 = p000.AbstractC10379bz0.m10859k(r2, r3)
        L1c:
            if (r3 == 0) goto L1f
            goto L29
        L1f:
            boolean r3 = r2 instanceof p000.C8163tJ
            if (r3 == 0) goto L2b
            int r3 = r6.f21620a
            int r4 = r2.f21620a
            if (r3 <= r4) goto L2f
        L29:
            r2 = r6
            goto L2f
        L2b:
            boolean r3 = r2 instanceof p000.V70
            if (r3 == 0) goto L36
        L2f:
            boolean r1 = r0.m29680i(r1, r2)
            if (r1 == 0) goto L9
            return
        L36:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Q71.m5889K(b02):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b1, code lost:
    
        if (((java.lang.Boolean) r2.f3364O.getValue(r2, p000.C0291ER.f3349Y[39])).booleanValue() != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f5, code lost:
    
        if (((java.lang.Boolean) r2.f3364O.getValue(r2, p000.C0291ER.f3349Y[39])).booleanValue() != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01a9, code lost:
    
        if (p000.AbstractC11247hI0.m29996E(r2, p000.FZ1.f4345d) == false) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m5890L(p000.InterfaceC9850We0 r12, java.lang.StringBuilder r13) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Q71.m5890L(We0, java.lang.StringBuilder):void");
    }

    /* renamed from: M */
    public void m5891M(AbstractC13463ut1 abstractC13463ut1, StringBuilder sb, String str) {
        C0095BR c0095br = (C0095BR) this.f12243a;
        C0291ER c0291er = c0095br.f1061a;
        int ordinal = ((EnumC13626vt1) c0291er.f3357H.getValue(c0291er, C0291ER.f3349Y[32])).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                m5890L(abstractC13463ut1, sb);
                return;
            } else {
                if (ordinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
        }
        c0095br.m554K(abstractC13463ut1, sb);
        sb.append(str.concat(" for "));
        InterfaceC14276zt1 m35008H0 = abstractC13463ut1.m35008H0();
        AbstractC10379bz0.m10864p(m35008H0, "getCorrespondingProperty(...)");
        C0095BR.m541n(c0095br, m35008H0, sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012b  */
    @Override // p000.InterfaceC7884pM
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo5892N(p000.C1652Yw r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Q71.mo5892N(Yw, java.lang.Object):java.lang.Object");
    }

    /* renamed from: O */
    public void m5893O(int i, Object obj, InterfaceC12399oM1 interfaceC12399oM1) {
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) this.f12243a;
        abstractC7505jz.mo29671j1(i, 3);
        interfaceC12399oM1.mo16762e((ZZ0) obj, abstractC7505jz.f50512i);
        abstractC7505jz.mo29671j1(i, 4);
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: a */
    public void mo5092a() {
    }

    @Override // p000.InterfaceC10998fn2
    /* renamed from: b */
    public void mo5894b() {
        C10790eY0 c10790eY0 = (C10790eY0) this.f12243a;
        Assertions.checkStateNotNull(c10790eY0.f44197R0);
        C11250hJ1 c11250hJ1 = c10790eY0.f44186G0;
        Surface surface = c10790eY0.f44197R0;
        Handler handler = (Handler) c11250hJ1.f46215a;
        if (handler != null) {
            handler.post(new RunnableC10508cn2(c11250hJ1, surface, SystemClock.elapsedRealtime(), 0));
        }
        c10790eY0.f44200U0 = true;
    }

    @Override // p000.InterfaceC10905fB0
    /* renamed from: c */
    public void mo1163c(F00 f00, int i) {
        DH1 dh1 = (DH1) this.f12243a;
        AbstractC7491jm abstractC7491jm = dh1.f7904b;
        if (f00 == null) {
            abstractC7491jm.m31768g(i, null);
            return;
        }
        InterfaceC9498Pr0 interfaceC9498Pr0 = dh1.f2555d;
        f00.m2053H();
        InterfaceC9444Or0 createImageTranscoder = interfaceC9498Pr0.createImageTranscoder(f00.f3894b, dh1.f2554c);
        createImageTranscoder.getClass();
        InterfaceC13623vs1 interfaceC13623vs1 = dh1.f2556e;
        C0249Dm c0249Dm = (C0249Dm) interfaceC13623vs1;
        c0249Dm.f2889c.mo3617k(interfaceC13623vs1, "ResizeAndRotateProducer");
        C9120Ir0 c9120Ir0 = c0249Dm.f2887a;
        C9076Hw0 c9076Hw0 = dh1.f2559h.f3271b;
        c9076Hw0.getClass();
        AbstractC11281hZ0 abstractC11281hZ0 = (AbstractC11281hZ0) c9076Hw0.f6090b;
        C11770kZ0 c11770kZ0 = new C11770kZ0(abstractC11281hZ0, abstractC11281hZ0.f46363j[0]);
        try {
            try {
                LJ1 lj1 = c9120Ir0.f6643i;
                FH1 fh1 = c9120Ir0.f6642h;
                f00.m2053H();
                C13996y80 mo1209c = createImageTranscoder.mo1209c(f00, c11770kZ0, lj1, fh1, f00.f3902j);
                int i2 = mo1209c.f60941b;
                if (i2 == 2) {
                    throw new RuntimeException("Error while transcoding the image");
                }
                C13133ss0 m1484m = dh1.m1484m(f00, c9120Ir0.f6642h, mo1209c, createImageTranscoder.mo1207a());
                C0025AN m161D = C0025AN.m161D(c11770kZ0.m32010e());
                try {
                    F00 f002 = new F00(m161D);
                    f002.f3894b = AbstractC0225DO.f2634a;
                    try {
                        f002.m2051A();
                        ((C0249Dm) interfaceC13623vs1).f2889c.mo3607a(interfaceC13623vs1, "ResizeAndRotateProducer", m1484m);
                        if (i2 != 1) {
                            i |= 16;
                        }
                        abstractC7491jm.m31768g(i, f002);
                        m161D.close();
                        c11770kZ0.close();
                    } finally {
                        f002.close();
                    }
                } catch (Throwable th) {
                    C0025AN.m164h(m161D);
                    throw th;
                }
            } catch (Exception e) {
                ((C0249Dm) interfaceC13623vs1).f2889c.mo3614h(interfaceC13623vs1, "ResizeAndRotateProducer", e, null);
                if (AbstractC7491jm.m31763a(i)) {
                    abstractC7491jm.m31767e(e);
                }
                c11770kZ0.close();
            }
        } catch (Throwable th2) {
            c11770kZ0.close();
            throw th2;
        }
    }

    @Override // p000.E50
    public Object create() {
        C0983Ok c0983Ok = (C0983Ok) this.f12243a;
        return new W00((ExecutorServiceC14239zh0) c0983Ok.f11080a, (ExecutorServiceC14239zh0) c0983Ok.f11081b, (ExecutorServiceC14239zh0) c0983Ok.f11082c, (ExecutorServiceC14239zh0) c0983Ok.f11083d, (S00) c0983Ok.f11084e, (S00) c0983Ok.f11085f, (C7473jU) c0983Ok.f11086g);
    }

    @Override // p000.InterfaceC10519cr0
    /* renamed from: d */
    public InterfaceC1458Vy mo3201d(F00 f00, int i, InterfaceC9345Mv1 interfaceC9345Mv1, C10192ar0 c10192ar0) {
        ColorSpace colorSpace;
        f00.m2053H();
        C10845er0 c10845er0 = f00.f3894b;
        C8500yQ c8500yQ = (C8500yQ) this.f12243a;
        Boolean bool = Boolean.FALSE;
        if (bool.booleanValue()) {
            c10192ar0.getClass();
            f00.m2053H();
            colorSpace = f00.f3902j;
        } else {
            c10192ar0.getClass();
            colorSpace = null;
        }
        if (c10845er0 == AbstractC0225DO.f2634a) {
            C0025AN mo3180i = ((InterfaceC12304no1) c8500yQ.f61106e).mo3180i(f00, c10192ar0.f21546a, i, colorSpace);
            try {
                mo3180i.getClass();
                f00.m2053H();
                int i2 = f00.f3895c;
                f00.m2053H();
                int i3 = f00.f3896d;
                int i4 = C0091BN.f1010i;
                C0091BN c0091bn = new C0091BN(mo3180i, interfaceC9345Mv1, i2, i3);
                if (AbstractC6779im.f47302c.contains("is_rounded")) {
                    c0091bn.f47303a.put("is_rounded", bool);
                }
                mo3180i.close();
                return c0091bn;
            } catch (Throwable th) {
                C0025AN.m164h(mo3180i);
                throw th;
            }
        }
        if (c10845er0 == AbstractC0225DO.f2636c) {
            f00.m2053H();
            if (f00.f3897e != -1) {
                f00.m2053H();
                if (f00.f3898f != -1) {
                    c10192ar0.getClass();
                    InterfaceC10519cr0 interfaceC10519cr0 = (InterfaceC10519cr0) c8500yQ.f61103b;
                    return interfaceC10519cr0 != null ? interfaceC10519cr0.mo3201d(f00, i, interfaceC9345Mv1, c10192ar0) : c8500yQ.m36085c(f00, c10192ar0);
                }
            }
            throw new DecodeException("image width or height is incorrect", f00);
        }
        if (c10845er0 == AbstractC0225DO.f2643j) {
            c10192ar0.getClass();
            InterfaceC10519cr0 interfaceC10519cr02 = (InterfaceC10519cr0) c8500yQ.f61104c;
            return interfaceC10519cr02 != null ? interfaceC10519cr02.mo3201d(f00, i, interfaceC9345Mv1, c10192ar0) : c8500yQ.m36085c(f00, c10192ar0);
        }
        if (c10845er0 != AbstractC0225DO.f2646m) {
            if (c10845er0 != C10845er0.f44427c) {
                return c8500yQ.m36085c(f00, c10192ar0);
            }
            throw new DecodeException("unknown image format", f00);
        }
        InterfaceC10519cr0 interfaceC10519cr03 = (InterfaceC10519cr0) c8500yQ.f61105d;
        if (interfaceC10519cr03 != null) {
            return interfaceC10519cr03.mo3201d(f00, i, interfaceC9345Mv1, c10192ar0);
        }
        return null;
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: e */
    public Object mo5895e(C8801Ct1 c8801Ct1, Object obj) {
        m5891M(c8801Ct1, (StringBuilder) obj, "getter");
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: f */
    public Object mo5896f(Ml2 ml2, Object obj) {
        ((C0095BR) this.f12243a).m578e0(ml2, true, (StringBuilder) obj, true);
        return Ti2.f14964a;
    }

    @Override // p000.Cl2
    /* renamed from: g */
    public int mo1386g(Object obj) {
        return ((Cl2) this.f12243a).mo1386g(((C1741aH) obj).f19919b.m169p());
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: h */
    public Object mo5897h(C11251hK0 c11251hK0, Object obj) {
        ((StringBuilder) obj).append(c11251hK0.getName());
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC10998fn2
    /* renamed from: i */
    public void mo5898i(VideoSink$VideoSinkException videoSink$VideoSinkException) {
        C10790eY0 c10790eY0 = (C10790eY0) this.f12243a;
        c10790eY0.f15545y0 = c10790eY0.m3666l(videoSink$VideoSinkException, videoSink$VideoSinkException.f21262a, false, PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED);
    }

    @Override // p000.InterfaceC10998fn2
    /* renamed from: j */
    public void mo5899j() {
        ((C10790eY0) this.f12243a).m29144G0(0, 1);
    }

    /* renamed from: k */
    public void m5900k(AbstractC8331vs abstractC8331vs) {
        if (!abstractC8331vs.mo3447k()) {
            if (!(abstractC8331vs instanceof IJ1)) {
                String valueOf = String.valueOf(abstractC8331vs.getClass());
                throw new IllegalArgumentException(AbstractC0804Lz.m4595l("Has a new type of ByteString been created? Found ", valueOf, new StringBuilder(valueOf.length() + 49)));
            }
            IJ1 ij1 = (IJ1) abstractC8331vs;
            m5900k(ij1.f6301c);
            m5900k(ij1.f6302d);
            return;
        }
        int size = abstractC8331vs.size();
        int[] iArr = IJ1.f6299h;
        int binarySearch = Arrays.binarySearch(iArr, size);
        if (binarySearch < 0) {
            binarySearch = (-(binarySearch + 1)) - 1;
        }
        int i = iArr[binarySearch + 1];
        Stack stack = (Stack) this.f12243a;
        if (stack.isEmpty() || ((AbstractC8331vs) stack.peek()).size() >= i) {
            stack.push(abstractC8331vs);
            return;
        }
        int i2 = iArr[binarySearch];
        AbstractC8331vs abstractC8331vs2 = (AbstractC8331vs) stack.pop();
        while (!stack.isEmpty() && ((AbstractC8331vs) stack.peek()).size() < i2) {
            abstractC8331vs2 = new IJ1((AbstractC8331vs) stack.pop(), abstractC8331vs2);
        }
        IJ1 ij12 = new IJ1(abstractC8331vs2, abstractC8331vs);
        while (!stack.isEmpty()) {
            int[] iArr2 = IJ1.f6299h;
            int binarySearch2 = Arrays.binarySearch(iArr2, ij12.f6300b);
            if (binarySearch2 < 0) {
                binarySearch2 = (-(binarySearch2 + 1)) - 1;
            }
            if (((AbstractC8331vs) stack.peek()).size() >= iArr2[binarySearch2 + 1]) {
                break;
            } else {
                ij12 = new IJ1((AbstractC8331vs) stack.pop(), ij12);
            }
        }
        stack.push(ij12);
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: l */
    public Object mo5901l(C7609lS c7609lS, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        C0095BR c0095br = (C0095BR) this.f12243a;
        c0095br.getClass();
        c0095br.m599y(sb, c7609lS, null);
        C0621JR c0621jr = c7609lS.f51567g;
        AbstractC10379bz0.m10864p(c0621jr, "getVisibility(...)");
        c0095br.m582g0(c0621jr, sb);
        c0095br.m554K(c7609lS, sb);
        sb.append(c0095br.m552I("typealias"));
        sb.append(" ");
        c0095br.m559P(c7609lS, sb, true);
        c0095br.m574c0(c7609lS.mo394i(), sb, false);
        c0095br.m544A(c7609lS, sb);
        sb.append(" = ");
        sb.append(c0095br.m566X(c7609lS.m32216J0()));
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: m */
    public void mo5102m(C12352o41 c12352o41, C7773nx c7773nx) {
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: n */
    public Object mo5902n(C13161t11 c13161t11, Object obj) {
        ((C0095BR) this.f12243a).m559P(c13161t11, (StringBuilder) obj, true);
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: o */
    public InterfaceC12062mI0 mo5103o(C12352o41 c12352o41) {
        String m32911b = c12352o41.m32911b();
        if ("d1".equals(m32911b)) {
            return new C10749eD1(this, 0);
        }
        if ("d2".equals(m32911b)) {
            return new C10749eD1(this, 1);
        }
        return null;
    }

    @Override // p000.InterfaceC0268E4
    public void onActivityResult(Object obj) {
        Map map = (Map) obj;
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f12243a;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        C11618jd0 c11618jd0 = (C11618jd0) abstractC1831x.f21033F.pollFirst();
        if (c11618jd0 == null) {
            AbstractC6925S.m30769z("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = c11618jd0.f50155a;
        int i2 = c11618jd0.f50156b;
        AbstractComponentCallbacksC1822o m9784c = abstractC1831x.f21046c.m9784c(str);
        if (m9784c != null) {
            m9784c.onRequestPermissionsResult(i2, strArr, iArr);
            return;
        }
        AbstractC6925S.m30769z("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
    }

    @Override // com.adjust.sdk.InstallReferrerReadListener
    public void onFail(String str) {
        ILogger iLogger;
        iLogger = ((ActivityHandler) this.f12243a).logger;
        iLogger.debug(str, new Object[0]);
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(iOException, "e");
        if (call.getCanceled()) {
            return;
        }
        ((InspectorNetworkRequestListener) this.f12243a).onError(iOException.getMessage());
    }

    @Override // com.adjust.sdk.InstallReferrerReadListener
    public void onInstallReferrerRead(ReferrerDetails referrerDetails, String str) {
        ((ActivityHandler) this.f12243a).sendInstallReferrer(referrerDetails, str);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        InspectorNetworkRequestListener inspectorNetworkRequestListener = (InspectorNetworkRequestListener) this.f12243a;
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(response, C5115lf.f35640n);
        Headers headers = response.getHeaders();
        HashMap hashMap = new HashMap();
        for (String str : headers.names()) {
            hashMap.put(str, headers.get(str));
        }
        inspectorNetworkRequestListener.onHeaders(response.getCode(), hashMap);
        try {
            ResponseBody body = response.getBody();
            if (body != null) {
                try {
                    InputStream byteStream = body.byteStream();
                    byte[] bArr = new byte[1024];
                    while (true) {
                        try {
                            int read = byteStream.read(bArr);
                            if (read == -1) {
                                break;
                            } else {
                                inspectorNetworkRequestListener.onData(new String(bArr, 0, read, AbstractC6595fw.f45310a));
                            }
                        } finally {
                        }
                    }
                    AbstractC8978Ga2.m2713q(byteStream, null);
                } finally {
                }
            }
            inspectorNetworkRequestListener.onCompletion();
            AbstractC8978Ga2.m2713q(body, null);
        } catch (IOException e) {
            inspectorNetworkRequestListener.onError(e.getMessage());
        }
    }

    @Override // com.adjust.sdk.OnThirdPartySharingSettingsReadListener
    public void onThirdPartySharingSettingsRead(AdjustThirdPartySharingResult adjustThirdPartySharingResult) {
        com.facebook.react.bridge.Callback callback = (com.facebook.react.bridge.Callback) this.f12243a;
        if (callback != null) {
            callback.invoke(adjustThirdPartySharingResult != null ? adjustThirdPartySharingResult.getThirdPartySharingSettingsJson() : null);
        }
    }

    /* renamed from: p */
    public OU0 m5903p(Context context, String str, InputStream inputStream, String str2, String str3) {
        OU0 m36321g;
        OU0 ou0;
        W60 w60;
        K71 k71 = (K71) this.f12243a;
        if (str2 == null) {
            str2 = C3597R5.f29669M;
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            AS0.m176a();
            W60 w602 = W60.ZIP;
            if (str3 != null) {
                File m3979B = k71.m3979B(str, inputStream, w602);
                m36321g = AbstractC14206zU0.m36321g(context, new ZipInputStream(AbstractC9327Mm1.m4802i(m3979B, m3979B)), str);
            } else {
                m36321g = AbstractC14206zU0.m36321g(context, new ZipInputStream(inputStream), null);
            }
            ou0 = m36321g;
            w60 = w602;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            AS0.m176a();
            w60 = W60.GZIP;
            if (str3 != null) {
                File m3979B2 = k71.m3979B(str, inputStream, w60);
                ou0 = AbstractC14206zU0.m36318d(new GZIPInputStream(AbstractC9327Mm1.m4802i(m3979B2, m3979B2)), str);
            } else {
                ou0 = AbstractC14206zU0.m36318d(new GZIPInputStream(inputStream), null);
            }
        } else {
            AS0.m176a();
            w60 = W60.JSON;
            if (str3 != null) {
                String absolutePath = k71.m3979B(str, inputStream, w60).getAbsolutePath();
                ou0 = AbstractC14206zU0.m36318d(AbstractC7152a.m31039i(new FileInputStream(absolutePath), absolutePath), str);
            } else {
                ou0 = AbstractC14206zU0.m36318d(inputStream, null);
            }
        }
        if (str3 != null && ou0.f10912a != null) {
            File file = new File(k71.m3994v(), K71.m3977q(str, w60, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean renameTo = file.renameTo(file2);
            file2.toString();
            AS0.m176a();
            if (!renameTo) {
                AS0.m177b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return ou0;
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: q */
    public void mo5104q(C12352o41 c12352o41, C7576kx c7576kx, C12352o41 c12352o412) {
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: r */
    public /* bridge */ /* synthetic */ Object mo5904r(InterfaceC9850We0 interfaceC9850We0, Object obj) {
        m5890L(interfaceC9850We0, (StringBuilder) obj);
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: s */
    public Object mo5905s(AbstractC12343o11 abstractC12343o11, Object obj) {
        C1652Yw mo4962v;
        String str;
        StringBuilder sb = (StringBuilder) obj;
        C0095BR c0095br = (C0095BR) this.f12243a;
        C0291ER c0291er = c0095br.f1061a;
        boolean z = abstractC12343o11.mo4957b() == EnumC7707mx.f52836d;
        if (!c0095br.m593r()) {
            List mo4952Q = abstractC12343o11.mo4952Q();
            AbstractC10379bz0.m10864p(mo4952Q, "getContextReceivers(...)");
            c0095br.m546C(mo4952Q, sb);
            c0095br.m599y(sb, abstractC12343o11, null);
            if (!z) {
                C0621JR visibility = abstractC12343o11.getVisibility();
                AbstractC10379bz0.m10864p(visibility, "getVisibility(...)");
                c0095br.m582g0(visibility, sb);
            }
            if ((abstractC12343o11.mo4957b() != EnumC7707mx.f52834b || abstractC12343o11.mo916k() != N01.f9828e) && (!abstractC12343o11.mo4957b().m32557a() || abstractC12343o11.mo916k() != N01.f9825b)) {
                N01 mo916k = abstractC12343o11.mo916k();
                AbstractC10379bz0.m10864p(mo916k, "getModality(...)");
                c0095br.m555L(mo916k, sb, C0095BR.m542v(abstractC12343o11));
            }
            c0095br.m554K(abstractC12343o11, sb);
            c0095br.m557N(sb, c0095br.m592q().contains(EnumC0161CR.f1878h) && abstractC12343o11.mo395r(), "inner");
            c0095br.m557N(sb, c0095br.m592q().contains(EnumC0161CR.f1880j) && abstractC12343o11.mo4960p0(), "data");
            c0095br.m557N(sb, c0095br.m592q().contains(EnumC0161CR.f1881k) && abstractC12343o11.isInline(), "inline");
            c0095br.m557N(sb, c0095br.m592q().contains(EnumC0161CR.f1887q) && abstractC12343o11.mo4959l(), "value");
            c0095br.m557N(sb, c0095br.m592q().contains(EnumC0161CR.f1886p) && abstractC12343o11.mo4954V(), "fun");
            if (abstractC12343o11 instanceof InterfaceC10161ag2) {
                str = "typealias";
            } else if (abstractC12343o11.mo4953S()) {
                str = "companion object";
            } else {
                int ordinal = abstractC12343o11.mo4957b().ordinal();
                if (ordinal == 0) {
                    str = "class";
                } else if (ordinal == 1) {
                    str = "interface";
                } else if (ordinal == 2) {
                    str = "enum class";
                } else if (ordinal == 3) {
                    str = "enum entry";
                } else if (ordinal == 4) {
                    str = "annotation class";
                } else {
                    if (ordinal != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "object";
                }
            }
            sb.append(c0095br.m552I(str));
        }
        if (AbstractC0420GR.m2610l(abstractC12343o11)) {
            if (((Boolean) c0291er.f3356G.getValue(c0291er, C0291ER.f3349Y[31])).booleanValue()) {
                if (c0095br.m593r()) {
                    sb.append("companion object");
                }
                C0095BR.m539W(sb);
                InterfaceC7602lM mo521f = abstractC12343o11.mo521f();
                if (mo521f != null) {
                    sb.append("of ");
                    C12352o41 name = mo521f.getName();
                    AbstractC10379bz0.m10864p(name, "getName(...)");
                    sb.append(c0095br.m558O(name, false));
                }
            }
            if (c0095br.m596u() || !AbstractC10379bz0.m10859k(abstractC12343o11.getName(), AbstractC10954fY1.f45043b)) {
                if (!c0095br.m593r()) {
                    C0095BR.m539W(sb);
                }
                C12352o41 name2 = abstractC12343o11.getName();
                AbstractC10379bz0.m10864p(name2, "getName(...)");
                sb.append(c0095br.m558O(name2, true));
            }
        } else {
            if (!c0095br.m593r()) {
                C0095BR.m539W(sb);
            }
            c0095br.m559P(abstractC12343o11, sb, true);
        }
        if (!z) {
            List mo394i = abstractC12343o11.mo394i();
            AbstractC10379bz0.m10864p(mo394i, "getDeclaredTypeParameters(...)");
            c0095br.m574c0(mo394i, sb, false);
            c0095br.m544A(abstractC12343o11, sb);
            if (!abstractC12343o11.mo4957b().m32557a() && ((Boolean) c0291er.f3382i.getValue(c0291er, C0291ER.f3349Y[7])).booleanValue() && (mo4962v = abstractC12343o11.mo4962v()) != null) {
                sb.append(" ");
                c0095br.m599y(sb, mo4962v, null);
                C1652Yw c1652Yw = mo4962v;
                C0621JR visibility2 = c1652Yw.getVisibility();
                AbstractC10379bz0.m10864p(visibility2, "getVisibility(...)");
                c0095br.m582g0(visibility2, sb);
                sb.append(c0095br.m552I("constructor"));
                List mo1413z = c1652Yw.mo1413z();
                AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
                c0095br.m580f0(mo1413z, mo4962v.mo4879X(), sb);
            }
            if (!((Boolean) c0291er.f3397x.getValue(c0291er, C0291ER.f3349Y[22])).booleanValue() && !AbstractC11247hI0.m29997F(abstractC12343o11.mo2810h())) {
                Collection mo1042b = abstractC12343o11.mo2811o().mo1042b();
                AbstractC10379bz0.m10864p(mo1042b, "getSupertypes(...)");
                if (!mo1042b.isEmpty() && (mo1042b.size() != 1 || !AbstractC11247hI0.m30006y((AbstractC13206tI0) mo1042b.iterator().next()))) {
                    C0095BR.m539W(sb);
                    sb.append(": ");
                    AbstractC8207tz.m34801W0(mo1042b, sb, ", ", null, null, new C0029AR(c0095br, 1), 60);
                }
            }
            c0095br.m584h0(mo394i, sb);
        }
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: t */
    public Object mo5906t(AbstractC9807Vj1 abstractC9807Vj1, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        C0095BR c0095br = (C0095BR) this.f12243a;
        c0095br.getClass();
        C9576Rc0 c9576Rc0 = abstractC9807Vj1.f16453f;
        sb.append(c0095br.m552I("package-fragment"));
        C9630Sc0 c9630Sc0 = c9576Rc0.f13237a;
        AbstractC10379bz0.m10865q(c9630Sc0, "fqName");
        String m590o = c0095br.m590o(AbstractC12602pe0.m33340O(C9630Sc0.m6757e(c9630Sc0)));
        if (m590o.length() > 0) {
            sb.append(" ");
            sb.append(m590o);
        }
        if (c0095br.f1061a.m1888n()) {
            sb.append(" in ");
            c0095br.m559P(abstractC9807Vj1.mo521f(), sb, false);
        }
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: u */
    public InterfaceC11899lI0 mo5105u(C7576kx c7576kx, C12352o41 c12352o41) {
        return null;
    }

    /* renamed from: v */
    public AbstractC10221b02 m5907v() {
        return (AbstractC10221b02) ((C11037g02) this.f12243a).getValue();
    }

    /* renamed from: w */
    public void m5908w(float f, float f2, float f3, float f4) {
        C0495HS c0495hs = (C0495HS) this.f12243a;
        InterfaceC8202tu m3155B = c0495hs.m3155B();
        float intBitsToFloat = Float.intBitsToFloat((int) (c0495hs.m3158G() >> 32)) - (f3 + f);
        long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (c0495hs.m3158G() & 4294967295L)) - (f4 + f2)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        if (!(Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) {
            AbstractC12982rw0.m34006a("Width and height must be greater than or equal to zero");
        }
        c0495hs.m3172V(floatToRawIntBits);
        m3155B.mo28753f(f, f2);
    }

    /* renamed from: y */
    public void m5909y(float f, float f2, long j) {
        InterfaceC8202tu m3155B = ((C0495HS) this.f12243a).m3155B();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        m3155B.mo28753f(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        m3155B.mo28748a(f, f2);
        m3155B.mo28753f(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    /* renamed from: z */
    public ArrayList m5910z(int i) {
        ArrayList arrayList = new ArrayList();
        HK0 hk0 = (HK0) this.f12243a;
        OW1 m29041J = AbstractC6490eM.m29041J();
        Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
        OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
        try {
            C13699wK0 c13699wK0 = hk0.f5632b ? hk0.f5633c : (C13699wK0) hk0.f5635e.getValue();
            if (c13699wK0 != null) {
                WE1 we1 = new WE1();
                we1.f16818a = 1;
                List list = (List) c13699wK0.f59656k.invoke(Integer.valueOf(i));
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Pair pair = (Pair) list.get(i2);
                    SL0 sl0 = hk0.f5645o;
                    int intValue = ((Number) pair.f51157a).intValue();
                    long j = ((C7945qE) pair.f51158b).f55405a;
                    PH1 ph1 = HK0.f5630w;
                    we1 = we1;
                    arrayList.add(sl0.m6678a(intValue, j, false, new C6748iG((ArrayList) null, we1, list, i, c13699wK0)));
                }
            }
            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
            return arrayList;
        } catch (Throwable th) {
            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
            throw th;
        }
    }

    public Q71(int i) {
        WZ0 wz0;
        switch (i) {
            case 5:
                this.f12243a = new AtomicInteger(0);
                break;
            case 6:
                this.f12243a = new C1058Ps(8);
                break;
            case 10:
                this.f12243a = AbstractC8978Ga2.m2690d(Gi2.f5196b);
                break;
            case 13:
                this.f12243a = new ArrayDeque();
                break;
            case 16:
                this.f12243a = new T41(20);
                break;
            case 18:
                this.f12243a = new HashMap();
                new HashMap();
                break;
            case 24:
                this.f12243a = new C9568Qz0(29);
                break;
            case 28:
                this.f12243a = new Stack();
                break;
            case 29:
                this.f12243a = new LinkedHashMap();
                break;
            default:
                try {
                    wz0 = (WZ0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                } catch (Exception unused) {
                    wz0 = f12242b;
                }
                WZ0[] wz0Arr = {C8880Ef0.f3556b, wz0};
                C13395uV0 c13395uV0 = new C13395uV0();
                c13395uV0.f58486a = wz0Arr;
                Charset charset = AbstractC12333ny0.f53668a;
                this.f12243a = c13395uV0;
                break;
        }
    }

    public Q71(ZU0 zu0, Cl2 cl2) {
        this.f12243a = cl2;
    }
}
