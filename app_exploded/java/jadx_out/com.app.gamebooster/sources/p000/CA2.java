package p000;

import com.ironsource.C5219oc;
import com.ironsource.sdk.controller.C5311e;
import com.ironsource.sdk.controller.InterfaceC5312f;
import com.ironsource.sdk.controller.InterfaceC5318l;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class CA2 implements InterfaceC5318l.a {

    /* renamed from: a */
    public final /* synthetic */ int f1688a;

    /* renamed from: b */
    public final /* synthetic */ Object f1689b;

    public /* synthetic */ CA2(Object obj, int i) {
        this.f1688a = i;
        this.f1689b = obj;
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l.a
    /* renamed from: a */
    public final void mo1120a(InterfaceC5312f.a aVar) {
        switch (this.f1688a) {
            case 0:
                C5219oc.m23326b((C5219oc) this.f1689b, aVar);
                break;
            case 1:
                C5219oc.m23323a((C5219oc) this.f1689b, aVar);
                break;
            default:
                ((C5311e) this.f1689b).m23804a(aVar);
                break;
        }
    }
}
