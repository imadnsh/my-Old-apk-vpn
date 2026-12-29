package p000;

/* renamed from: Ph */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1047Ph extends AbstractC11424iP0 {

    /* renamed from: b */
    public final /* synthetic */ int f11753b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1047Ph(AQ1 aq1, int i) {
        super(aq1);
        this.f11753b = i;
    }

    @Override // p000.AQ1
    /* renamed from: i */
    public final String mo113i() {
        switch (this.f11753b) {
            case 0:
                return "kotlin.Array";
            case 1:
                return "kotlin.collections.ArrayList";
            case 2:
                return "kotlin.collections.HashSet";
            default:
                return "kotlin.collections.LinkedHashSet";
        }
    }
}
