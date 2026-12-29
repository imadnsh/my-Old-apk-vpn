package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: ki1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C11797ki1 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f51076a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC13254te0 f51077b;

    /* renamed from: c */
    public final /* synthetic */ V31 f51078c;

    public /* synthetic */ C11797ki1(InterfaceC13254te0 interfaceC13254te0, V31 v31, int i) {
        this.f51076a = i;
        this.f51077b = interfaceC13254te0;
        this.f51078c = v31;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f51076a) {
            case 0:
                C9024Gx0 c9024Gx0 = (C9024Gx0) obj;
                if (!(c9024Gx0 == null ? false : C9024Gx0.m2832a(c9024Gx0.f5379a, 0L))) {
                    V31 v31 = this.f51078c;
                    if (!(c9024Gx0 != null ? C9024Gx0.m2832a(c9024Gx0.f5379a, ((C9024Gx0) v31.getValue()).f5379a) : false)) {
                        v31.setValue(new C9024Gx0(c9024Gx0.f5379a));
                        this.f51077b.invoke();
                    }
                }
                break;
            default:
                this.f51078c.setValue(Boolean.FALSE);
                this.f51077b.invoke();
                break;
        }
        return Ti2.f14964a;
    }
}
