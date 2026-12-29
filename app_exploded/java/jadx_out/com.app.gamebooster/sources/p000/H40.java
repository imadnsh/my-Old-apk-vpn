package p000;

import com.facebook.react.bridge.ReactApplicationContext;
import io.sentry.react.expo.C7326a;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class H40 implements InterfaceC11555jA1 {

    /* renamed from: a */
    public final /* synthetic */ int f5453a;

    /* renamed from: b */
    public final /* synthetic */ UA1 f5454b;

    public /* synthetic */ H40(VA1 va1, boolean z, int i) {
        this.f5453a = i;
        this.f5454b = va1;
    }

    @Override // p000.InterfaceC11555jA1
    /* renamed from: a */
    public final void mo2044a(ReactApplicationContext reactApplicationContext) {
        switch (this.f5453a) {
            case 0:
                Iterator it = ((VA1) this.f5454b).f16112d.iterator();
                while (it.hasNext()) {
                    ((C7326a) it.next()).getClass();
                }
                break;
            default:
                Iterator it2 = ((VA1) this.f5454b).f16112d.iterator();
                while (it2.hasNext()) {
                    ((C7326a) it2.next()).getClass();
                }
                break;
        }
    }
}
