package p000;

/* renamed from: Yh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C9965Yh1 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f18773a;

    /* renamed from: b */
    public final /* synthetic */ V31 f18774b;

    /* renamed from: c */
    public final /* synthetic */ V31 f18775c;

    /* renamed from: d */
    public final /* synthetic */ V31 f18776d;

    public /* synthetic */ C9965Yh1(V31 v31, V31 v312, V31 v313, int i) {
        this.f18773a = i;
        this.f18774b = v31;
        this.f18775c = v312;
        this.f18776d = v313;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f18773a) {
            case 0:
                V31 v31 = this.f18774b;
                if (!((Boolean) v31.getValue()).booleanValue()) {
                    V31 v312 = this.f18775c;
                    if (((EnumC10884f40) v312.getValue()) != null) {
                        v312.setValue(null);
                        AbstractC13019s81.m34092e(v31, false);
                        this.f18776d.setValue(null);
                    }
                }
                return Ti2.f14964a;
            case 1:
                V31 v313 = this.f18774b;
                AbstractC13019s81.m34092e(v313, false);
                this.f18775c.setValue(null);
                AbstractC13019s81.m34092e(v313, false);
                this.f18776d.setValue(null);
                break;
            case 2:
                this.f18774b.setValue(null);
                AbstractC13019s81.m34092e(this.f18775c, false);
                this.f18776d.setValue(EnumC10884f40.f44631a);
                break;
            case 3:
                this.f18774b.setValue(null);
                AbstractC13019s81.m34092e(this.f18775c, false);
                this.f18776d.setValue(EnumC10884f40.f44632b);
                break;
            default:
                V31 v314 = this.f18774b;
                if (!((Boolean) v314.getValue()).booleanValue()) {
                    V31 v315 = this.f18775c;
                    if (((EnumC10884f40) v315.getValue()) != null) {
                        v315.setValue(null);
                        AbstractC13019s81.m34092e(v314, false);
                        this.f18776d.setValue(null);
                    }
                }
                return Ti2.f14964a;
        }
        return Ti2.f14964a;
    }
}
