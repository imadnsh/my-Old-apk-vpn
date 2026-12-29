package p000;

import com.applovin.sdk.AppLovinMediationProvider;
import kotlin.jvm.functions.Function2;

/* renamed from: r7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C8004r7 extends C10319bf0 implements Function2 {

    /* renamed from: b */
    public static final C8004r7 f55961b = new C8004r7(2, C10987fk0.class, AppLovinMediationProvider.MAX, "max(II)I", 1);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(Math.max(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
