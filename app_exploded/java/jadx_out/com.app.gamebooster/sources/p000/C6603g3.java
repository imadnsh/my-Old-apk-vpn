package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: g3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6603g3 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f45357i;

    /* renamed from: j */
    public final /* synthetic */ Object f45358j;

    /* renamed from: k */
    public final /* synthetic */ int f45359k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6603g3(Object obj, int i, int i2) {
        super(1);
        this.f45357i = i2;
        this.f45358j = obj;
        this.f45359k = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f45357i) {
            case 0:
                ((AbstractC10674do1) obj).m28918k((AbstractC10837eo1) this.f45358j, -this.f45359k, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                return Ti2.f14964a;
            case 1:
                ((AbstractC10674do1) obj).m28918k((AbstractC10837eo1) this.f45358j, 0, -this.f45359k, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                return Ti2.f14964a;
            default:
                YE1 ye1 = (YE1) this.f45358j;
                Boolean valueOf = Boolean.valueOf(((C11612jb0) obj).m31634y0(this.f45359k));
                ye1.f18428a = valueOf;
                return valueOf;
        }
    }
}
