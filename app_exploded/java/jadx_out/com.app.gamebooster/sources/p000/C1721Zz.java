package p000;

import com.facebook.react.bridge.Callback;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* renamed from: Zz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1721Zz implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f19733a;

    /* renamed from: b */
    public final /* synthetic */ int f19734b;

    /* renamed from: c */
    public final /* synthetic */ Object f19735c;

    /* renamed from: d */
    public final /* synthetic */ Object f19736d;

    /* renamed from: e */
    public final /* synthetic */ Object f19737e;

    /* renamed from: f */
    public final /* synthetic */ Object f19738f;

    public /* synthetic */ C1721Zz(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f19733a = i2;
        this.f19735c = obj;
        this.f19736d = obj2;
        this.f19734b = i;
        this.f19737e = obj3;
        this.f19738f = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f19733a;
        Ti2 ti2 = Ti2.f14964a;
        int i2 = 0;
        Object obj2 = this.f19738f;
        Object obj3 = this.f19737e;
        int i3 = this.f19734b;
        Object obj4 = this.f19736d;
        Object obj5 = this.f19735c;
        switch (i) {
            case 0:
                AbstractC10837eo1[] abstractC10837eo1Arr = (AbstractC10837eo1[]) obj5;
                C1734aA c1734aA = (C1734aA) obj4;
                InterfaceC12584pX0 interfaceC12584pX0 = (InterfaceC12584pX0) obj3;
                int[] iArr = (int[]) obj2;
                AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
                int length = abstractC10837eo1Arr.length;
                int i4 = 0;
                while (i2 < length) {
                    AbstractC10837eo1 abstractC10837eo1 = abstractC10837eo1Arr[i2];
                    int i5 = i4 + 1;
                    AbstractC10379bz0.m10862n(abstractC10837eo1);
                    Object mo3081t = abstractC10837eo1.mo3081t();
                    C10763eK1 c10763eK1 = mo3081t instanceof C10763eK1 ? (C10763eK1) mo3081t : null;
                    EnumC10270bJ0 layoutDirection = interfaceC12584pX0.getLayoutDirection();
                    AbstractC0492HP abstractC0492HP = c10763eK1 != null ? c10763eK1.f44021c : null;
                    abstractC10674do1.m28918k(abstractC10837eo1, abstractC0492HP != null ? abstractC0492HP.mo3143h(i3, abstractC10837eo1.f44409a, layoutDirection) : c1734aA.f19866b.mo849a(abstractC10837eo1.f44409a, i3, layoutDirection), iArr[i4], UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    i2++;
                    i4 = i5;
                }
                break;
            default:
                ReactInstance reactInstance = (ReactInstance) obj;
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(reactInstance, "reactInstance");
                ((ReactHostImpl) obj5).m16225h((String) obj4, "Execute");
                reactInstance.m16239g(i3, (String) obj3);
                ((Callback) obj2).invoke(new Object[0]);
                break;
        }
        return ti2;
    }
}
