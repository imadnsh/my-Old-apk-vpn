package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WI1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f16837i;

    /* renamed from: j */
    public final /* synthetic */ XI1 f16838j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WI1(XI1 xi1, int i) {
        super(1);
        this.f16837i = i;
        this.f16838j = xi1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f16837i) {
            case 0:
                double doubleValue = ((Number) obj).doubleValue();
                return Double.valueOf(this.f16838j.f17576n.mo5718c(C10987fk0.m29583p(doubleValue, r10.f17567e, r10.f17568f)));
            default:
                return Double.valueOf(C10987fk0.m29583p(this.f16838j.f17573k.mo5718c(((Number) obj).doubleValue()), r10.f17567e, r10.f17568f));
        }
    }
}
