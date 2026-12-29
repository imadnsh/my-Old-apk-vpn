package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BW1 extends AbstractC0017AF {

    /* renamed from: f */
    public Function1 f1122f;

    /* renamed from: g */
    public /* synthetic */ Object f1123g;

    /* renamed from: h */
    public final /* synthetic */ GW1 f1124h;

    /* renamed from: i */
    public int f1125i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BW1(GW1 gw1, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f1124h = gw1;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f1123g = obj;
        this.f1125i |= Integer.MIN_VALUE;
        return this.f1124h.m2652b(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, this);
    }
}
