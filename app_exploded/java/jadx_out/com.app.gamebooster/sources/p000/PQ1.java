package p000;

import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class PQ1 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f11560a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f11561b;

    public /* synthetic */ PQ1(int i, ArrayList arrayList) {
        this.f11560a = i;
        this.f11561b = arrayList;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f11560a) {
            case 0:
                break;
            case 1:
                Iterator it = this.f11561b.iterator();
                while (it.hasNext()) {
                    ((ViewManager) it.next()).invalidate();
                }
                break;
            default:
                Iterator it2 = this.f11561b.iterator();
                while (it2.hasNext()) {
                    ((ViewManager) it2.next()).trimMemory();
                }
                break;
        }
        return Ti2.f14964a;
    }
}
