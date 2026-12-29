package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: Zw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C10048Zw0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f19712a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC10837eo1 f19713b;

    /* renamed from: c */
    public final /* synthetic */ int f19714c;

    /* renamed from: d */
    public final /* synthetic */ int f19715d;

    public /* synthetic */ C10048Zw0(AbstractC10837eo1 abstractC10837eo1, int i, int i2, int i3) {
        this.f19712a = i3;
        this.f19713b = abstractC10837eo1;
        this.f19714c = i;
        this.f19715d = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f19712a) {
            case 0:
                ((AbstractC10674do1) obj).m28918k(this.f19713b, this.f19714c, this.f19715d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                break;
            default:
                ((AbstractC10674do1) obj).m28918k(this.f19713b, this.f19714c, this.f19715d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                break;
        }
        return Ti2.f14964a;
    }
}
