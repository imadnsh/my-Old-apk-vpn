package p000;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.view.View;
import androidx.media3.common.PlaybackException;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.io.Closeable;
import java.io.IOException;
import java.util.TreeMap;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class X81 implements Configurator, X80, InterfaceC12633po1, InterfaceC1446Vp, ZH1, InterfaceC8655Ab0, InterfaceC12421oX1, InterfaceC10841ep2, InterfaceC7853os, YH1, InterfaceC9469Pc1, InterfaceC13169t40, YX0 {

    /* renamed from: b */
    public static X81 f17436b;

    /* renamed from: g */
    public static volatile X81 f17441g;

    /* renamed from: a */
    public final /* synthetic */ int f17447a;

    /* renamed from: c */
    public static final X81 f17437c = new X81(1);

    /* renamed from: d */
    public static final X81 f17438d = new X81(2);

    /* renamed from: e */
    public static final X81 f17439e = new X81(3);

    /* renamed from: f */
    public static final X81 f17440f = new X81(4);

    /* renamed from: h */
    public static final X81 f17442h = new X81(6);

    /* renamed from: i */
    public static final X81 f17443i = new X81(7);

    /* renamed from: j */
    public static final X81 f17444j = new X81(8);

    /* renamed from: k */
    public static final X81 f17445k = new X81(9);

    /* renamed from: l */
    public static final X81 f17446l = new X81(10);

    public /* synthetic */ X81(int i) {
        this.f17447a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x021e  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C8073s m8134l(p000.KU1 r18, p000.C6405d2 r19, int r20, p000.EnumC11303hg2 r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.X81.m8134l(KU1, d2, int, hg2, boolean, boolean):s");
    }

    /* renamed from: m */
    public static C6454dm m8135m(AbstractC11967lk2 abstractC11967lk2, C6405d2 c6405d2, int i, boolean z) {
        AbstractC13206tI0 abstractC13206tI0;
        Object obj = null;
        if (AbstractC12602pe0.m33328C(abstractC11967lk2)) {
            return new C6454dm(obj, 1, 5);
        }
        if (!(abstractC11967lk2 instanceof W80)) {
            if (!(abstractC11967lk2 instanceof KU1)) {
                throw new NoWhenBranchMatchedException();
            }
            C8073s m8134l = m8134l((KU1) abstractC11967lk2, c6405d2, i, EnumC11303hg2.f46468c, false, z);
            AbstractC11967lk2 abstractC11967lk22 = (KU1) m8134l.f56614c;
            if (m8134l.f56613b) {
                abstractC11967lk22 = AbstractC11188gw2.m29907i0(abstractC11967lk2, abstractC11967lk22);
            }
            return new C6454dm(abstractC11967lk22, m8134l.f56612a, 5);
        }
        boolean z2 = abstractC11967lk2 instanceof C12334ny1;
        W80 w80 = (W80) abstractC11967lk2;
        KU1 ku1 = w80.f16749c;
        KU1 ku12 = w80.f16748b;
        C8073s m8134l2 = m8134l(w80.f16748b, c6405d2, i, EnumC11303hg2.f46466a, z2, z);
        C8073s m8134l3 = m8134l(w80.f16749c, c6405d2, i, EnumC11303hg2.f46467b, z2, z);
        KU1 ku13 = (KU1) m8134l3.f56614c;
        KU1 ku14 = (KU1) m8134l2.f56614c;
        if (ku14 != null || ku13 != null) {
            if (m8134l2.f56613b || m8134l3.f56613b) {
                if (ku13 != null) {
                    if (ku14 == null) {
                        ku14 = ku13;
                    }
                    abstractC13206tI0 = AbstractC11621je0.m31696y(ku14, ku13);
                } else {
                    AbstractC10379bz0.m10862n(ku14);
                    abstractC13206tI0 = ku14;
                }
                obj = AbstractC11188gw2.m29907i0(abstractC11967lk2, abstractC13206tI0);
            } else if (z2) {
                if (ku14 != null) {
                    ku12 = ku14;
                }
                if (ku13 != null) {
                    ku1 = ku13;
                }
                obj = new C12334ny1(ku12, ku1);
            } else {
                if (ku14 != null) {
                    ku12 = ku14;
                }
                if (ku13 != null) {
                    ku1 = ku13;
                }
                obj = AbstractC11621je0.m31696y(ku12, ku1);
            }
        }
        return new C6454dm(obj, m8134l2.f56612a, 5);
    }

    /* renamed from: n */
    public static int m8136n(int i) {
        if (i == 20) {
            return 63750;
        }
        if (i == 30) {
            return 2250000;
        }
        switch (i) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED;
            default:
                switch (i) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0075, code lost:
    
        if (r11 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00a2, code lost:
    
        if (r10 != (-1)) goto L70;
     */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m8137o(p000.C1427VZ r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.X81.m8137o(VZ, android.text.Editable, int, int, boolean):boolean");
    }

    @Override // p000.YH1
    /* renamed from: a */
    public void mo836a(Object obj) {
        try {
            AbstractC1922az.m10492a((Closeable) obj);
        } catch (IOException unused) {
        }
    }

    @Override // p000.InterfaceC7853os
    /* renamed from: b */
    public byte[] mo7578b(int i, byte[] bArr, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // p000.YX0
    /* renamed from: c */
    public MediaCodecInfo mo8138c(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        C7757nk c7757nk = C7757nk.f53419a;
        encoderConfig.registerEncoder(AbstractC7913pn.class, c7757nk);
        encoderConfig.registerEncoder(C0576Ik.class, c7757nk);
        C7977qk c7977qk = C7977qk.f55733a;
        encoderConfig.registerEncoder(AbstractC11593jS0.class, c7977qk);
        encoderConfig.registerEncoder(C1121Qk.class, c7977qk);
        C7828ok c7828ok = C7828ok.f54242a;
        encoderConfig.registerEncoder(AbstractC1134Qx.class, c7828ok);
        encoderConfig.registerEncoder(C0651Jk.class, c7828ok);
        C7694mk c7694mk = C7694mk.f52658a;
        encoderConfig.registerEncoder(AbstractC6544f8.class, c7694mk);
        encoderConfig.registerEncoder(C0447Gk.class, c7694mk);
        C7909pk c7909pk = C7909pk.f55008a;
        encoderConfig.registerEncoder(UR0.class, c7909pk);
        encoderConfig.registerEncoder(C1050Pk.class, c7909pk);
        C8057rk c8057rk = C8057rk.f56398a;
        encoderConfig.registerEncoder(P71.class, c8057rk);
        encoderConfig.registerEncoder(C1248Sk.class, c8057rk);
    }

    /* renamed from: d */
    public WritableArray m8139d() {
        WritableArray createArray = Arguments.createArray();
        AbstractC10379bz0.m10864p(createArray, "createArray(...)");
        return createArray;
    }

    @Override // p000.YX0
    /* renamed from: e */
    public boolean mo8140e(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // p000.YX0
    /* renamed from: f */
    public boolean mo8141f(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // p000.YX0
    /* renamed from: g */
    public int mo8142g() {
        return MediaCodecList.getCodecCount();
    }

    @Override // p000.InterfaceC12633po1
    /* renamed from: h */
    public boolean mo6968h(InterfaceC6464dx interfaceC6464dx, C7535kS c7535kS) {
        AbstractC10379bz0.m10865q(interfaceC6464dx, "classDescriptor");
        return !c7535kS.getAnnotations().mo4981M(AbstractC12796qo1.f55779a);
    }

    @Override // p000.InterfaceC10841ep2
    /* renamed from: i */
    public Qt2 mo5394i(View view, Qt2 qt2, C11004fp2 c11004fp2) {
        c11004fp2.f45223d = qt2.m6114a() + c11004fp2.f45223d;
        boolean z = view.getLayoutDirection() == 1;
        int m6115b = qt2.m6115b();
        int m6116c = qt2.m6116c();
        int i = c11004fp2.f45220a + (z ? m6116c : m6115b);
        c11004fp2.f45220a = i;
        int i2 = c11004fp2.f45222c;
        if (!z) {
            m6115b = m6116c;
        }
        int i3 = i2 + m6115b;
        c11004fp2.f45222c = i3;
        view.setPaddingRelative(i, c11004fp2.f45221b, i3, c11004fp2.f45223d);
        return qt2;
    }

    @Override // p000.InterfaceC1446Vp
    /* renamed from: j */
    public long mo7753j(C0997Ow c0997Ow, int i) {
        String str = ((C10738e92) c0997Ow.f11263e).f43865a.f19049a.f59823b;
        return AbstractC10369bv2.m10785g(Cg2.m1298M(i, str), Cg2.m1297L(i, str));
    }

    @Override // p000.ZH1
    /* renamed from: k */
    public JH1 mo3984k(JH1 jh1, C8721Bg1 c8721Bg1) {
        return jh1;
    }

    @Override // p000.InterfaceC13169t40
    /* renamed from: q */
    public Object mo6961q(Object obj) {
        switch (this.f17447a) {
            case 21:
                return Y81.m8445p(2, obj);
            default:
                int[] iArr = (int[]) obj;
                if (iArr != null) {
                    return AbstractC1609YI.m8510S(iArr, f17440f);
                }
                return null;
        }
    }

    @Override // p000.YX0
    /* renamed from: r */
    public boolean mo8143r() {
        return false;
    }

    @Override // p000.X80
    /* renamed from: s */
    public AbstractC13206tI0 mo8133s(C8803Cu1 c8803Cu1, String str, KU1 ku1, KU1 ku12) {
        AbstractC10379bz0.m10865q(c8803Cu1, "proto");
        AbstractC10379bz0.m10865q(str, "flexibleId");
        AbstractC10379bz0.m10865q(ku1, "lowerBound");
        AbstractC10379bz0.m10865q(ku12, "upperBound");
        throw new IllegalArgumentException("This method should not be used.");
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        return new TreeMap();
    }

    public X81(C13316ty2 c13316ty2) {
        this.f17447a = 19;
    }
}
