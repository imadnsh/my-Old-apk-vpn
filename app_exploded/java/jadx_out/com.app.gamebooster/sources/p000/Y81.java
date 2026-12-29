package p000;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.foundation.layout.AbstractC1783b;
import com.facebook.react.bridge.WritableArray;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.vungle.ads.internal.executor.FutureC5932b;
import expo.modules.kotlin.types.folly.FollyDynamicExtensionConverter;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class Y81 implements InterfaceC11933lZ0, Configurator, Nl2, InterfaceC6424dJ, InterfaceC10299bX1, InterfaceC1446Vp, InterfaceC0409GG, InterfaceC13016s71, InterfaceC1587Xy, InterfaceC9469Pc1, InterfaceC8944Fk0, InterfaceC13169t40, G50 {

    /* renamed from: b */
    public static Y81 f18277b;

    /* renamed from: c */
    public static final Y81 f18278c = new Y81(1);

    /* renamed from: d */
    public static final Y81 f18279d = new Y81(2);

    /* renamed from: e */
    public static final Y81 f18280e = new Y81(3);

    /* renamed from: f */
    public static final Y81 f18281f = new Y81(5);

    /* renamed from: g */
    public static final Y81 f18282g = new Y81(6);

    /* renamed from: h */
    public static final Y81 f18283h = new Y81(7);

    /* renamed from: i */
    public static final Y81 f18284i = new Y81(8);

    /* renamed from: j */
    public static final Y81 f18285j = new Y81(9);

    /* renamed from: k */
    public static final Y81 f18286k = new Y81(10);

    /* renamed from: a */
    public final /* synthetic */ int f18287a;

    public /* synthetic */ Y81(int i) {
        this.f18287a = i;
    }

    /* renamed from: f */
    public static final int m8444f(C9120Ir0 c9120Ir0) {
        String path = c9120Ir0.f6636b.getPath();
        if (path == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String substring = path.substring(1);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return Integer.parseInt(substring);
    }

    /* renamed from: p */
    public static Object m8445p(int i, Object obj) {
        X81 x81 = X81.f17440f;
        boolean z = (i & 4) == 0;
        if (obj == null || (obj instanceof Ti2)) {
            return null;
        }
        if (obj instanceof Bundle) {
            return AbstractC1609YI.m8514W((Bundle) obj, x81);
        }
        if (obj instanceof Object[]) {
            return AbstractC1609YI.m8511T((Object[]) obj, x81);
        }
        if ((obj instanceof int[]) || (obj instanceof float[]) || (obj instanceof double[]) || (obj instanceof boolean[]) || (obj instanceof long[])) {
            return obj;
        }
        if (obj instanceof byte[]) {
            return FollyDynamicExtensionConverter.f44530a.put(obj);
        }
        if (obj instanceof Map) {
            return z ? AbstractC1609YI.m8519a0((Map) obj) : AbstractC1609YI.m8515X((Map) obj, x81);
        }
        if (obj instanceof Enum) {
            return AbstractC1609YI.m8516Y((Enum) obj);
        }
        if (obj instanceof XD1) {
            return AbstractC1609YI.m8513V((XD1) obj, x81);
        }
        if (obj instanceof URI) {
            String uri = ((URI) obj).toString();
            AbstractC10379bz0.m10864p(uri, "toString(...)");
            return uri;
        }
        if (obj instanceof URL) {
            String url = ((URL) obj).toString();
            AbstractC10379bz0.m10864p(url, "toString(...)");
            return url;
        }
        if (obj instanceof Uri) {
            String uri2 = ((Uri) obj).toString();
            AbstractC10379bz0.m10864p(uri2, "toString(...)");
            return uri2;
        }
        if (obj instanceof File) {
            String absolutePath = ((File) obj).getAbsolutePath();
            AbstractC10379bz0.m10864p(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }
        if (obj instanceof Pair) {
            return AbstractC1609YI.m8507P((Pair) obj, x81);
        }
        if (obj instanceof Long) {
            return Double.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof C1691ZX) {
            return Double.valueOf(C1691ZX.m9004j(((C1691ZX) obj).f19394a, EnumC6439dY.f43422e));
        }
        if (obj instanceof InterfaceC12500oy1) {
            return ((InterfaceC12500oy1) obj).mo271b();
        }
        if (obj instanceof Collection) {
            return z ? AbstractC1609YI.m8517Z((Collection) obj) : AbstractC1609YI.m8506O((Collection) obj, x81);
        }
        return obj;
    }

    /* renamed from: r */
    public static synchronized Y81 m8446r() {
        Y81 y81;
        synchronized (Y81.class) {
            try {
                if (f18277b == null) {
                    f18277b = new Y81(0);
                }
                y81 = f18277b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y81;
    }

    /* renamed from: s */
    public static Object m8447s(Object obj, X81 x81) {
        if (obj == null || (obj instanceof Ti2)) {
            return null;
        }
        if (obj instanceof Bundle) {
            return AbstractC1609YI.m8514W((Bundle) obj, x81);
        }
        if (obj instanceof Object[]) {
            return AbstractC1609YI.m8511T((Object[]) obj, x81);
        }
        if (obj instanceof int[]) {
            return AbstractC1609YI.m8510S((int[]) obj, x81);
        }
        if (obj instanceof long[]) {
            WritableArray m8139d = x81.m8139d();
            for (long j : (long[]) obj) {
                m8139d.pushLong(j);
            }
            return m8139d;
        }
        if (obj instanceof float[]) {
            return AbstractC1609YI.m8509R((float[]) obj, x81);
        }
        if (obj instanceof double[]) {
            return AbstractC1609YI.m8508Q((double[]) obj, x81);
        }
        if (obj instanceof boolean[]) {
            return AbstractC1609YI.m8512U((boolean[]) obj, x81);
        }
        if (obj instanceof byte[]) {
            return FollyDynamicExtensionConverter.f44530a.put(obj);
        }
        if (obj instanceof Map) {
            return AbstractC1609YI.m8515X((Map) obj, x81);
        }
        if (obj instanceof Enum) {
            return AbstractC1609YI.m8516Y((Enum) obj);
        }
        if (obj instanceof XD1) {
            return AbstractC1609YI.m8513V((XD1) obj, x81);
        }
        if (obj instanceof URI) {
            String uri = ((URI) obj).toString();
            AbstractC10379bz0.m10864p(uri, "toString(...)");
            return uri;
        }
        if (obj instanceof URL) {
            String url = ((URL) obj).toString();
            AbstractC10379bz0.m10864p(url, "toString(...)");
            return url;
        }
        if (obj instanceof Uri) {
            String uri2 = ((Uri) obj).toString();
            AbstractC10379bz0.m10864p(uri2, "toString(...)");
            return uri2;
        }
        if (!(obj instanceof File)) {
            return obj instanceof Pair ? AbstractC1609YI.m8507P((Pair) obj, x81) : obj instanceof Long ? Double.valueOf(((Number) obj).longValue()) : obj instanceof C1691ZX ? Double.valueOf(C1691ZX.m9004j(((C1691ZX) obj).f19394a, EnumC6439dY.f43422e)) : obj instanceof InterfaceC12500oy1 ? ((InterfaceC12500oy1) obj).mo271b() : obj instanceof Collection ? AbstractC1609YI.m8506O((Collection) obj, x81) : obj;
        }
        String absolutePath = ((File) obj).getAbsolutePath();
        AbstractC10379bz0.m10864p(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    /* renamed from: t */
    public static IX1 m8448t(InterfaceC7564kt interfaceC7564kt) {
        while (interfaceC7564kt instanceof InterfaceC7703mt) {
            InterfaceC7703mt interfaceC7703mt = (InterfaceC7703mt) interfaceC7564kt;
            if (interfaceC7703mt.mo908b() != 2) {
                break;
            }
            Collection mo913g = interfaceC7703mt.mo913g();
            AbstractC10379bz0.m10864p(mo913g, "getOverriddenDescriptors(...)");
            interfaceC7564kt = (InterfaceC7703mt) AbstractC8207tz.m34815k1(mo913g);
            if (interfaceC7564kt == null) {
                return null;
            }
        }
        return interfaceC7564kt.getSource();
    }

    @Override // p000.InterfaceC8944Fk0
    /* renamed from: a */
    public InterfaceC10027Zl1 mo2367a(C8782Ck0 c8782Ck0, C14086yk0 c14086yk0) {
        return new C8890Ek0(c8782Ck0, c14086yk0);
    }

    @Override // p000.G50
    /* renamed from: b */
    public void mo2487b(Object obj) {
    }

    /* renamed from: c */
    public void m8449c(Drawable drawable, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(257732500);
        int i2 = (c6548fC.m29353h(drawable) ? 4 : 2) | i;
        if (c6548fC.m29327O(i2 & 1, (i2 & 3) != 2)) {
            InterfaceC11202h11 m9433l = AbstractC1783b.m9433l(C10713e11.f43760a, AbstractC7877pF.f54673j);
            boolean m29353h = c6548fC.m29353h(drawable);
            Object m29325L = c6548fC.m29325L();
            if (m29353h || m29325L == C1472WB.f16785a) {
                m29325L = new C11441iX1(drawable, 3);
                c6548fC.m29358j0(m29325L);
            }
            AbstractC1977bq.m10732a(AbstractC13426uh0.m34974r(m9433l, (Function1) m29325L), c6548fC, 0);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C6719hq(this, drawable, i, 15);
        }
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        encoderConfig.registerEncoder(AbstractC9721Tu1.class, C0050Ak.f479a);
        encoderConfig.registerEncoder(C1522Wx.class, C8387wk.f59912a);
        encoderConfig.registerEncoder(C8981Gb2.class, C0181Ck.f2176a);
        encoderConfig.registerEncoder(C11919lS0.class, C8589zk.f61982a);
        encoderConfig.registerEncoder(WR0.class, C8524yk.f61349a);
        encoderConfig.registerEncoder(C8884Eh0.class, C8456xk.f60557a);
        encoderConfig.registerEncoder(W02.class, C0114Bk.f1257a);
    }

    @Override // p000.InterfaceC1587Xy
    /* renamed from: d */
    public void mo5152d(BT1 bt1, Throwable th) {
        Object m642a = bt1.m642a();
        AbstractC13498v50.m35071q(C0025AN.class, "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(bt1)), m642a == null ? null : m642a.getClass().getName());
    }

    /* renamed from: e */
    public void m8450e(final Icon icon, InterfaceC1537XB interfaceC1537XB, final int i) {
        ND1 m29369r;
        Function2 function2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(2116504409);
        int i2 = (c6548fC.m29353h(icon) ? 4 : 2) | i;
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) c6548fC.m29357j(AbstractC1010P8.f11357b);
            boolean m29349f = c6548fC.m29349f(icon) | c6548fC.m29349f(context);
            Object m29325L = c6548fC.m29325L();
            if (m29349f || m29325L == C1472WB.f16785a) {
                m29325L = icon.loadDrawable(context);
                c6548fC.m29358j0(m29325L);
            }
            Drawable drawable = (Drawable) m29325L;
            if (drawable == null) {
                m29369r = c6548fC.m29369r();
                if (m29369r != null) {
                    final int i3 = 0;
                    function2 = new Function2(this, icon, i, i3) { // from class: k72

                        /* renamed from: a */
                        public final /* synthetic */ int f50617a;

                        /* renamed from: b */
                        public final /* synthetic */ Y81 f50618b;

                        /* renamed from: c */
                        public final /* synthetic */ Icon f50619c;

                        {
                            this.f50617a = i3;
                            this.f50618b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i4 = this.f50617a;
                            InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                            ((Integer) obj2).getClass();
                            switch (i4) {
                                case 0:
                                    this.f50618b.m8450e(this.f50619c, interfaceC1537XB2, Cg2.m1345r0(49));
                                    break;
                                default:
                                    this.f50618b.m8450e(this.f50619c, interfaceC1537XB2, Cg2.m1345r0(49));
                                    break;
                            }
                            return Ti2.f14964a;
                        }
                    };
                    m29369r.f9985d = function2;
                }
                return;
            }
            m8449c(drawable, c6548fC, 48);
        } else {
            c6548fC.m29330R();
        }
        m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            final int i4 = 1;
            function2 = new Function2(this, icon, i, i4) { // from class: k72

                /* renamed from: a */
                public final /* synthetic */ int f50617a;

                /* renamed from: b */
                public final /* synthetic */ Y81 f50618b;

                /* renamed from: c */
                public final /* synthetic */ Icon f50619c;

                {
                    this.f50617a = i4;
                    this.f50618b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i42 = this.f50617a;
                    InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                    ((Integer) obj2).getClass();
                    switch (i42) {
                        case 0:
                            this.f50618b.m8450e(this.f50619c, interfaceC1537XB2, Cg2.m1345r0(49));
                            break;
                        default:
                            this.f50618b.m8450e(this.f50619c, interfaceC1537XB2, Cg2.m1345r0(49));
                            break;
                    }
                    return Ti2.f14964a;
                }
            };
            m29369r.f9985d = function2;
        }
    }

    /* renamed from: g */
    public boolean m8451g(InterfaceC7602lM interfaceC7602lM, InterfaceC7602lM interfaceC7602lM2, boolean z) {
        if ((interfaceC7602lM instanceof InterfaceC6464dx) && (interfaceC7602lM2 instanceof InterfaceC6464dx)) {
            return AbstractC10379bz0.m10859k(((InterfaceC6464dx) interfaceC7602lM).mo2811o(), ((InterfaceC6464dx) interfaceC7602lM2).mo2811o());
        }
        if ((interfaceC7602lM instanceof Eg2) && (interfaceC7602lM2 instanceof Eg2)) {
            return m8452k((Eg2) interfaceC7602lM, (Eg2) interfaceC7602lM2, z, C0529I.f6130d);
        }
        if (!(interfaceC7602lM instanceof InterfaceC7564kt) || !(interfaceC7602lM2 instanceof InterfaceC7564kt)) {
            return ((interfaceC7602lM instanceof InterfaceC9753Uj1) && (interfaceC7602lM2 instanceof InterfaceC9753Uj1)) ? AbstractC10379bz0.m10859k(((AbstractC9807Vj1) ((InterfaceC9753Uj1) interfaceC7602lM)).f16453f, ((AbstractC9807Vj1) ((InterfaceC9753Uj1) interfaceC7602lM2)).f16453f) : AbstractC10379bz0.m10859k(interfaceC7602lM, interfaceC7602lM2);
        }
        InterfaceC7564kt interfaceC7564kt = (InterfaceC7564kt) interfaceC7602lM;
        InterfaceC7564kt interfaceC7564kt2 = (InterfaceC7564kt) interfaceC7602lM2;
        AbstractC10379bz0.m10865q(interfaceC7564kt, "a");
        AbstractC10379bz0.m10865q(interfaceC7564kt2, FutureC5932b.f41786b);
        if (!interfaceC7564kt.equals(interfaceC7564kt2)) {
            if (AbstractC10379bz0.m10859k(interfaceC7564kt.getName(), interfaceC7564kt2.getName()) && ((!(interfaceC7564kt instanceof QY0) || !(interfaceC7564kt2 instanceof QY0) || ((QY0) interfaceC7564kt).mo907Z() == ((QY0) interfaceC7564kt2).mo907Z()) && ((!AbstractC10379bz0.m10859k(interfaceC7564kt.mo521f(), interfaceC7564kt2.mo521f()) || (z && AbstractC10379bz0.m10859k(m8448t(interfaceC7564kt), m8448t(interfaceC7564kt2)))) && !AbstractC0420GR.m2612n(interfaceC7564kt) && !AbstractC0420GR.m2612n(interfaceC7564kt2)))) {
                InterfaceC7602lM mo521f = interfaceC7564kt.mo521f();
                InterfaceC7602lM mo521f2 = interfaceC7564kt2.mo521f();
                if (((mo521f instanceof InterfaceC7703mt) || (mo521f2 instanceof InterfaceC7703mt)) ? false : m8451g(mo521f, mo521f2, z)) {
                    C8673Aj1 c8673Aj1 = new C8673Aj1(new C11437iV1(z, interfaceC7564kt, interfaceC7564kt2, 3));
                    if (c8673Aj1.m292m(interfaceC7564kt, interfaceC7564kt2, null, true).m36350b() != 1 || c8673Aj1.m292m(interfaceC7564kt2, interfaceC7564kt, null, true).m36350b() != 1) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000.InterfaceC1587Xy
    /* renamed from: h */
    public void mo5156h() {
    }

    @Override // p000.Nl2
    /* renamed from: i */
    public Object mo3552i(AbstractC12704qC0 abstractC12704qC0, float f) {
        switch (this.f18287a) {
            case 3:
                return Float.valueOf(GC0.m2511d(abstractC12704qC0) * f);
            default:
                int mo2240g = abstractC12704qC0.mo2240g();
                if (mo2240g != 1 && mo2240g != 3) {
                    if (mo2240g != 7) {
                        throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(AbstractC8432xM.m35739y(mo2240g)));
                    }
                    PointF pointF = new PointF(((float) abstractC12704qC0.nextDouble()) * f, ((float) abstractC12704qC0.nextDouble()) * f);
                    while (abstractC12704qC0.hasNext()) {
                        abstractC12704qC0.skipValue();
                    }
                    return pointF;
                }
                return GC0.m2509b(abstractC12704qC0, f);
        }
    }

    @Override // p000.InterfaceC1446Vp
    /* renamed from: j */
    public long mo7753j(C0997Ow c0997Ow, int i) {
        return ((C10738e92) c0997Ow.f11263e).m29019j(i);
    }

    /* renamed from: k */
    public boolean m8452k(Eg2 eg2, Eg2 eg22, boolean z, Function2 function2) {
        AbstractC10379bz0.m10865q(eg2, "a");
        AbstractC10379bz0.m10865q(eg22, FutureC5932b.f41786b);
        if (eg2.equals(eg22)) {
            return true;
        }
        if (AbstractC10379bz0.m10859k(eg2.mo521f(), eg22.mo521f())) {
            return false;
        }
        InterfaceC7602lM mo521f = eg2.mo521f();
        InterfaceC7602lM mo521f2 = eg22.mo521f();
        return (((mo521f instanceof InterfaceC7703mt) || (mo521f2 instanceof InterfaceC7703mt)) ? ((Boolean) function2.invoke(mo521f, mo521f2)).booleanValue() : m8451g(mo521f, mo521f2, z)) && eg2.getIndex() == eg22.getIndex();
    }

    @Override // p000.InterfaceC10299bX1
    /* renamed from: l */
    public boolean mo7277l(Object obj, Object obj2) {
        return false;
    }

    /* renamed from: m */
    public float mo8453m(float f) {
        return 1.0f;
    }

    @Override // p000.InterfaceC8944Fk0
    /* renamed from: n */
    public InterfaceC10027Zl1 mo2368n() {
        return new C8890Ek0(C8782Ck0.f2179n, null);
    }

    @Override // p000.InterfaceC6424dJ
    /* renamed from: o */
    public Iterable mo5464o(Object obj) {
        InterfaceC12711qF0[] interfaceC12711qF0Arr = TC0.f14567h;
        return ((InterfaceC7703mt) obj).mo191a().mo913g();
    }

    @Override // p000.InterfaceC13169t40
    /* renamed from: q */
    public Object mo6961q(Object obj) {
        switch (this.f18287a) {
            case 21:
                Object[] objArr = (Object[]) obj;
                if (objArr != null) {
                    return AbstractC1609YI.m8511T(objArr, X81.f17440f);
                }
                return null;
            default:
                if (((Long) obj) != null) {
                    return Double.valueOf(r3.longValue());
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f18287a) {
            case 6:
                return "NeverEqualPolicy";
            default:
                return super.toString();
        }
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        return new LinkedHashMap();
    }

    public Y81() {
        this.f18287a = 13;
        new LinkedHashSet(20);
    }
}
