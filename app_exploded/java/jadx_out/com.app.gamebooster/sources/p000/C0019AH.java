package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: AH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0019AH extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f135i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC10548d02 f136j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0019AH(InterfaceC10548d02 interfaceC10548d02, int i) {
        super(1);
        this.f135i = i;
        this.f136j = interfaceC10548d02;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f135i) {
            case 0:
                ((BI1) ((InterfaceC13592vi0) obj)).m497c(((Number) this.f136j.getValue()).floatValue());
                break;
            default:
                ((BI1) ((InterfaceC13592vi0) obj)).m497c(((Number) this.f136j.getValue()).floatValue());
                break;
        }
        return Ti2.f14964a;
    }
}
