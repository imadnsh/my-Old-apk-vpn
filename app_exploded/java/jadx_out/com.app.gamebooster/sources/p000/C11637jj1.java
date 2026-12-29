package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import com.app.gamebooster.features.overlay.OverlayService;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: jj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11637jj1 {

    /* renamed from: p */
    public static final C10021Zi1 f50281p = new C10021Zi1(0);

    /* renamed from: q */
    public static volatile C11637jj1 f50282q;

    /* renamed from: a */
    public WeakReference f50283a;

    /* renamed from: b */
    public final C11037g02 f50284b;

    /* renamed from: c */
    public final C13360uD1 f50285c;

    /* renamed from: d */
    public final C8224uF f50286d;

    /* renamed from: e */
    public final LinkedHashMap f50287e;

    /* renamed from: f */
    public C14217zZ1 f50288f;

    /* renamed from: g */
    public C8326vn f50289g;

    /* renamed from: h */
    public C9869Wn1 f50290h;

    /* renamed from: i */
    public String f50291i;

    /* renamed from: j */
    public volatile long f50292j;

    /* renamed from: k */
    public final C1181Rh f50293k;

    /* renamed from: l */
    public final RQ1 f50294l;

    /* renamed from: m */
    public final Object f50295m;

    /* renamed from: n */
    public final LinkedHashMap f50296n;

    /* renamed from: o */
    public String f50297o;

    public C11637jj1() {
        int i = 0;
        C11037g02 m2690d = AbstractC8978Ga2.m2690d(new C9911Xh1(new C13596vj1(null, null, null, null, null, null, null, 127), new C13596vj1(null, null, null, null, null, null, null, 127), new C13596vj1(null, null, null, null, null, null, null, 127), new C13596vj1(null, null, null, null, null, null, null, 127), new C13596vj1(null, null, null, null, null, null, null, 127), new C13596vj1(null, null, null, null, null, null, null, 127), new C13596vj1(null, null, null, null, null, null, null, 127), false, new C9923Xn1(i, i, null, 127), new C8354wD(null, null, null), C13157t00.f57499a, 0, 0, "00:00:00", "", null, 0));
        this.f50284b = m2690d;
        this.f50285c = new C13360uD1(m2690d);
        C11698k32 m8520b = AbstractC1609YI.m8520b();
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        C8224uF m8923b = AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(m8520b, ExecutorC0554IO.f6345b));
        this.f50286d = m8923b;
        this.f50287e = new LinkedHashMap();
        this.f50291i = "";
        this.f50293k = new C1181Rh(0);
        this.f50294l = new RQ1(m8923b);
        this.f50295m = new Object();
        this.f50296n = new LinkedHashMap();
    }

    /* renamed from: a */
    public static final Integer m31737a(C11637jj1 c11637jj1, C9923Xn1 c9923Xn1) {
        Double d;
        if (c9923Xn1.f17999g > 0 && (d = c9923Xn1.f17998f) != null) {
            return Integer.valueOf(C10987fk0.m29587r(C10987fk0.m29574k0(d.doubleValue()), 0, 100));
        }
        return null;
    }

    /* renamed from: e */
    public static void m31738e() {
        synchronized (C11963lj1.f51764a) {
            C11037g02 c11037g02 = C11963lj1.f51766c;
            C12994s00 c12994s00 = C12994s00.f56619a;
            c11037g02.getClass();
            c11037g02.m29682k(null, c12994s00);
            C11963lj1.f51768e.clear();
            C11963lj1.f51769f = null;
        }
    }

    /* renamed from: f */
    public static float m31739f(String str) {
        if (str != null) {
            String m1731r0 = E12.m1731r0(str, ',', FilenameUtils.EXTENSION_SEPARATOR);
            Pattern compile = Pattern.compile("[^0-9.]");
            AbstractC10379bz0.m10864p(compile, "compile(...)");
            String replaceAll = compile.matcher(m1731r0).replaceAll("");
            AbstractC10379bz0.m10864p(replaceAll, "replaceAll(...)");
            Float f = null;
            try {
                if (D12.m1438g0(replaceAll)) {
                    f = Float.valueOf(Float.parseFloat(replaceAll));
                }
            } catch (NumberFormatException unused) {
            }
            if (f != null) {
                return f.floatValue();
            }
        }
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: b */
    public final void m31740b(EnumC12289nj1 enumC12289nj1, float f) {
        synchronized (this.f50295m) {
            try {
                LinkedHashMap linkedHashMap = this.f50296n;
                Object obj = linkedHashMap.get(enumC12289nj1);
                if (obj == null) {
                    ArrayList arrayList = new ArrayList(40);
                    for (int i = 0; i < 40; i++) {
                        arrayList.add(Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                    }
                    C1181Rh c1181Rh = new C1181Rh(arrayList);
                    linkedHashMap.put(enumC12289nj1, c1181Rh);
                    obj = c1181Rh;
                }
                C1181Rh c1181Rh2 = (C1181Rh) obj;
                if (c1181Rh2.f13290c >= 40) {
                    c1181Rh2.removeFirst();
                }
                if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    f = 0.0f;
                }
                c1181Rh2.addLast(Float.valueOf(f));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0177 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0174  */
    /* JADX WARN: Type inference failed for: r2v17, types: [int] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m31741c(p000.C9923Xn1 r34) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11637jj1.m31741c(Xn1):void");
    }

    /* renamed from: d */
    public final LinkedHashMap m31742d() {
        LinkedHashMap linkedHashMap;
        synchronized (this.f50295m) {
            LinkedHashMap linkedHashMap2 = this.f50296n;
            linkedHashMap = new LinkedHashMap(AbstractC11112gW0.m29786e0(linkedHashMap2.size()));
            for (Object obj : linkedHashMap2.entrySet()) {
                linkedHashMap.put(((Map.Entry) obj).getKey(), AbstractC8207tz.m34825u1((Iterable) ((Map.Entry) obj).getValue()));
            }
        }
        return linkedHashMap;
    }

    /* renamed from: g */
    public final void m31743g(EnumC12289nj1 enumC12289nj1, long j, Function1 function1) {
        Log.d("OverlayMetricsManager", "startJob: type=" + enumC12289nj1 + " interval=" + j + "ms");
        LinkedHashMap linkedHashMap = this.f50287e;
        ZA0 za0 = (ZA0) linkedHashMap.get(enumC12289nj1);
        if (za0 != null) {
            za0.mo8854c(null);
        }
        linkedHashMap.put(enumC12289nj1, AbstractC13263th0.m34687G(this.f50286d, null, null, new C10985fj1(this, j, function1, enumC12289nj1, null), 3));
    }

    /* renamed from: h */
    public final void m31744h(EnumC12289nj1 enumC12289nj1, Context context) {
        AbstractC10379bz0.m10865q(enumC12289nj1, "type");
        AbstractC10379bz0.m10865q(context, "context");
        Log.d("OverlayMetricsManager", "startMetric: type=" + enumC12289nj1);
        this.f50283a = new WeakReference(context.getApplicationContext());
        int ordinal = enumC12289nj1.ordinal();
        if (ordinal == 0) {
            C1181Rh c1181Rh = this.f50293k;
            if (c1181Rh.isEmpty()) {
                c1181Rh.addLast(EnumC8288vD.f58901a);
            }
            m31743g(EnumC12289nj1.f53409a, 1000L, new C10332bj1(null, this, context));
            return;
        }
        if (ordinal == 1) {
            m31743g(EnumC12289nj1.f53410b, 2000L, new C10169aj1(null, this, context));
            return;
        }
        if (ordinal != 2) {
            if (ordinal == 4) {
                m31743g(EnumC12289nj1.f53413e, 2000L, new C11148gj1(context, null));
                return;
            }
            if (ordinal != 5) {
                if (ordinal == 6) {
                    m31743g(EnumC12289nj1.f53415g, 2000L, new C10659dj1(1, null));
                    return;
                } else if (ordinal != 8) {
                    return;
                }
            }
            Context applicationContext = context.getApplicationContext();
            AbstractC10379bz0.m10862n(applicationContext);
            this.f50283a = new WeakReference(applicationContext.getApplicationContext());
            if (this.f50289g == null) {
                this.f50289g = new C8326vn(this);
            }
            C8326vn c8326vn = this.f50289g;
            if (c8326vn == null || c8326vn.f59338b) {
                return;
            }
            applicationContext.registerReceiver(c8326vn, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            c8326vn.f59338b = true;
            return;
        }
        Context applicationContext2 = context.getApplicationContext();
        AbstractC10379bz0.m10862n(applicationContext2);
        this.f50283a = new WeakReference(applicationContext2.getApplicationContext());
        if (this.f50290h == null) {
            C7473jU c7473jU = C8364wN.f59684g;
            if (c7473jU == null) {
                throw new IllegalStateException("KoinApplication has not been started");
            }
            C13052sM1 c13052sM1 = (C13052sM1) ((C1320Ts) c7473jU.f50020b).f15041e;
            XD0 mo3768b = IF1.f6249a.mo3768b(C9869Wn1.class);
            c13052sM1.getClass();
            this.f50290h = (C9869Wn1) c13052sM1.m34219a(mo3768b, new C13765wl1(2, AbstractC7626li.m32279Q0(new Object[]{this})), null);
        }
        C9869Wn1 c9869Wn1 = this.f50290h;
        if (c9869Wn1 != null && c9869Wn1.f17189d == null) {
            c9869Wn1.f17189d = AbstractC13263th0.m34687G(c9869Wn1.f17188c, null, null, new C9815Vn1(c9869Wn1, null), 3);
        }
        EnumC12289nj1 enumC12289nj12 = EnumC12289nj1.f53411c;
        LinkedHashMap linkedHashMap = this.f50287e;
        ZA0 za0 = (ZA0) linkedHashMap.get(enumC12289nj12);
        if (za0 != null) {
            za0.mo8854c(null);
        }
        linkedHashMap.put(enumC12289nj12, AbstractC13263th0.m34687G(this.f50286d, null, null, new C10495cj1(this, null), 3));
    }

    /* renamed from: i */
    public final void m31745i(List list, OverlayService overlayService) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m31744h((EnumC12289nj1) it.next(), overlayService);
        }
    }
}
