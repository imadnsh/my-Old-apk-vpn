package p000;

import android.app.Activity;
import com.ironsource.C3636T8;
import com.ironsource.C5219oc;
import com.ironsource.sdk.controller.InterfaceC5312f;
import com.ironsource.sdk.controller.InterfaceC5318l;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class DA2 implements InterfaceC5318l.a {

    /* renamed from: a */
    public final /* synthetic */ int f2501a;

    /* renamed from: b */
    public final /* synthetic */ C5219oc f2502b;

    /* renamed from: c */
    public final /* synthetic */ Object f2503c;

    public /* synthetic */ DA2(C5219oc c5219oc, Object obj, int i) {
        this.f2501a = i;
        this.f2502b = c5219oc;
        this.f2503c = obj;
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l.a
    /* renamed from: a */
    public final void mo1120a(InterfaceC5312f.a aVar) {
        switch (this.f2501a) {
            case 0:
                C5219oc.m23320a(this.f2502b, (Activity) this.f2503c, aVar);
                break;
            default:
                C5219oc.m23321a(this.f2502b, (C3636T8) this.f2503c, aVar);
                break;
        }
    }
}
