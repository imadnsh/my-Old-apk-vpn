package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: N9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0879N9 extends C10319bf0 implements Function1 {

    /* renamed from: b */
    public final /* synthetic */ XM0 f9939b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0879N9(XM0 xm0) {
        super(1, AbstractC10216az0.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.f9939b = xm0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float[] fArr = ((VW0) obj).f16300a;
        YI0 yi0 = (YI0) this.f9939b.f17628d.getValue();
        if (yi0 != null) {
            if (!yi0.mo8553k()) {
                yi0 = null;
            }
            if (yi0 != null) {
                yi0.mo8548K(fArr);
            }
        }
        return Ti2.f14964a;
    }
}
