package p000;

import androidx.lifecycle.DefaultLifecycleObserver;
import java.util.HashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: TO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1289TO implements PN0 {

    /* renamed from: a */
    public final /* synthetic */ int f14678a = 1;

    /* renamed from: b */
    public final Object f14679b;

    /* renamed from: c */
    public final Object f14680c;

    public C1289TO(DefaultLifecycleObserver defaultLifecycleObserver, PN0 pn0) {
        AbstractC10379bz0.m10865q(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f14679b = defaultLifecycleObserver;
        this.f14680c = pn0;
    }

    @Override // p000.PN0
    public final void onStateChanged(XN0 xn0, EN0 en0) {
        switch (this.f14678a) {
            case 0:
                DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) this.f14679b;
                switch (AbstractC1226SO.f13852a[en0.ordinal()]) {
                    case 1:
                        defaultLifecycleObserver.onCreate(xn0);
                        break;
                    case 2:
                        defaultLifecycleObserver.onStart(xn0);
                        break;
                    case 3:
                        defaultLifecycleObserver.onResume(xn0);
                        break;
                    case 4:
                        defaultLifecycleObserver.onPause(xn0);
                        break;
                    case 5:
                        defaultLifecycleObserver.onStop(xn0);
                        break;
                    case 6:
                        defaultLifecycleObserver.onDestroy(xn0);
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                PN0 pn0 = (PN0) this.f14680c;
                if (pn0 != null) {
                    pn0.onStateChanged(xn0, en0);
                    return;
                }
                return;
            case 1:
                if (en0 == EN0.ON_START) {
                    ((HN0) this.f14679b).mo3079b(this);
                    ((EL1) this.f14680c).m1860d();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((C8270ux) this.f14680c).f58729a;
                List list = (List) hashMap.get(en0);
                Object obj = this.f14679b;
                C8270ux.m35012a(list, xn0, en0, obj);
                C8270ux.m35012a((List) hashMap.get(EN0.ON_ANY), xn0, en0, obj);
                return;
        }
    }

    public C1289TO(WN0 wn0) {
        this.f14679b = wn0;
        C8400wx c8400wx = C8400wx.f60028c;
        Class<?> cls = wn0.getClass();
        C8270ux c8270ux = (C8270ux) c8400wx.f60029a.get(cls);
        this.f14680c = c8270ux == null ? c8400wx.m35546a(cls, null) : c8270ux;
    }

    public C1289TO(HN0 hn0, EL1 el1) {
        this.f14679b = hn0;
        this.f14680c = el1;
    }
}
