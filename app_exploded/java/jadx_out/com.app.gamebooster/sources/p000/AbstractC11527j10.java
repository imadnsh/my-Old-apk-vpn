package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: j10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC11527j10 {

    /* renamed from: a */
    public static final C12278nf2 f49708a = new C12278nf2(C7952qL.f55471r, C7952qL.f55472s);

    /* renamed from: b */
    public static final MY1 f49709b = AbstractC0677K8.m4049x0(400.0f, 5, null);

    /* renamed from: c */
    public static final MY1 f49710c;

    /* renamed from: d */
    public static final MY1 f49711d;

    static {
        AbstractC0677K8.m4049x0(400.0f, 5, null);
        long j = 1;
        long j2 = (j & 4294967295L) | (j << 32);
        f49710c = AbstractC0677K8.m4049x0(400.0f, 1, new C14125yx0(j2));
        f49711d = AbstractC0677K8.m4049x0(400.0f, 1, new C9024Gx0(j2));
    }

    /* renamed from: a */
    public static C12342o10 m31405a(C11952lf2 c11952lf2, int i) {
        C0117Bn c0117Bn = C14046yV0.f61205p;
        C0117Bn c0117Bn2 = C14046yV0.f61203n;
        InterfaceC10896f80 interfaceC10896f80 = c11952lf2;
        if ((i & 1) != 0) {
            long j = 1;
            interfaceC10896f80 = AbstractC0677K8.m4049x0(400.0f, 1, new C9024Gx0((j & 4294967295L) | (j << 32)));
        }
        C0117Bn c0117Bn3 = (i & 2) != 0 ? c0117Bn : c0117Bn2;
        return m31406b(AbstractC10379bz0.m10859k(c0117Bn3, c0117Bn2) ? C14046yV0.f61194e : AbstractC10379bz0.m10859k(c0117Bn3, c0117Bn) ? C14046yV0.f61196g : C14046yV0.f61195f, interfaceC10896f80, new C9267Lj1(1, 27));
    }

    /* renamed from: b */
    public static final C12342o10 m31406b(InterfaceC7869p7 interfaceC7869p7, InterfaceC10896f80 interfaceC10896f80, Function1 function1) {
        return new C12342o10(new C10808ee2((J50) null, (OV1) null, new C8068rv(interfaceC7869p7, interfaceC10896f80, function1), (AbstractC12776qh2) null, (LinkedHashMap) null, 123));
    }

    /* renamed from: c */
    public static C12342o10 m31407c(C11952lf2 c11952lf2, int i) {
        C0184Cn c0184Cn = C14046yV0.f61202m;
        C0184Cn c0184Cn2 = C14046yV0.f61200k;
        InterfaceC10896f80 interfaceC10896f80 = c11952lf2;
        if ((i & 1) != 0) {
            long j = 1;
            interfaceC10896f80 = AbstractC0677K8.m4049x0(400.0f, 1, new C9024Gx0((j & 4294967295L) | (j << 32)));
        }
        C0184Cn c0184Cn3 = (i & 2) != 0 ? c0184Cn : c0184Cn2;
        return m31406b(AbstractC10379bz0.m10859k(c0184Cn3, c0184Cn2) ? C14046yV0.f61192c : AbstractC10379bz0.m10859k(c0184Cn3, c0184Cn) ? C14046yV0.f61198i : C14046yV0.f61195f, interfaceC10896f80, new C9267Lj1(1, 28));
    }

    /* renamed from: d */
    public static C12342o10 m31408d(C11952lf2 c11952lf2, int i) {
        InterfaceC10896f80 interfaceC10896f80 = c11952lf2;
        if ((i & 1) != 0) {
            interfaceC10896f80 = AbstractC0677K8.m4049x0(400.0f, 5, null);
        }
        return new C12342o10(new C10808ee2(new J50((i & 2) != 0 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : 0.6f, interfaceC10896f80), (OV1) null, (C8068rv) null, (AbstractC12776qh2) null, (LinkedHashMap) null, 126));
    }

    /* renamed from: e */
    public static P30 m31409e(C11952lf2 c11952lf2, int i) {
        InterfaceC10896f80 interfaceC10896f80 = c11952lf2;
        if ((i & 1) != 0) {
            interfaceC10896f80 = AbstractC0677K8.m4049x0(400.0f, 5, null);
        }
        return new P30(new C10808ee2(new J50(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, interfaceC10896f80), (OV1) null, (C8068rv) null, (AbstractC12776qh2) null, (LinkedHashMap) null, 126));
    }

    /* renamed from: f */
    public static final P30 m31410f(InterfaceC7869p7 interfaceC7869p7, InterfaceC10896f80 interfaceC10896f80, Function1 function1) {
        return new P30(new C10808ee2((J50) null, (OV1) null, new C8068rv(interfaceC7869p7, interfaceC10896f80, function1), (AbstractC12776qh2) null, (LinkedHashMap) null, 123));
    }

    /* renamed from: g */
    public static P30 m31411g(C11952lf2 c11952lf2, int i) {
        C0184Cn c0184Cn = C14046yV0.f61202m;
        C0184Cn c0184Cn2 = C14046yV0.f61200k;
        InterfaceC10896f80 interfaceC10896f80 = c11952lf2;
        if ((i & 1) != 0) {
            long j = 1;
            interfaceC10896f80 = AbstractC0677K8.m4049x0(400.0f, 1, new C9024Gx0((j & 4294967295L) | (j << 32)));
        }
        C0184Cn c0184Cn3 = (i & 2) != 0 ? c0184Cn : c0184Cn2;
        return m31410f(AbstractC10379bz0.m10859k(c0184Cn3, c0184Cn2) ? C14046yV0.f61192c : AbstractC10379bz0.m10859k(c0184Cn3, c0184Cn) ? C14046yV0.f61198i : C14046yV0.f61195f, interfaceC10896f80, new C11364i10(1, 0));
    }

    /* renamed from: h */
    public static final C12342o10 m31412h(InterfaceC10896f80 interfaceC10896f80, Function1 function1) {
        return new C12342o10(new C10808ee2((J50) null, new OV1(interfaceC10896f80, new C8150t7(function1, 20)), (C8068rv) null, (AbstractC12776qh2) null, (LinkedHashMap) null, 125));
    }

    /* renamed from: i */
    public static P30 m31413i(Function1 function1) {
        long j = 1;
        return new P30(new C10808ee2((J50) null, new OV1(AbstractC0677K8.m4049x0(400.0f, 1, new C14125yx0((j & 4294967295L) | (j << 32))), new C8150t7(function1)), (C8068rv) null, (AbstractC12776qh2) null, (LinkedHashMap) null, 125));
    }
}
