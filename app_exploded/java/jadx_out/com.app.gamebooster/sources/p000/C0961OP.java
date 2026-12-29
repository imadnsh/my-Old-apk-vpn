package p000;

import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.C1814g;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: OP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0961OP extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f10878i;

    /* renamed from: j */
    public final /* synthetic */ Object f10879j;

    /* renamed from: k */
    public final /* synthetic */ Object f10880k;

    /* renamed from: l */
    public final /* synthetic */ Object f10881l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0961OP(C1814g c1814g, Object obj, ViewGroup viewGroup) {
        super(0);
        this.f10878i = 1;
        this.f10879j = c1814g;
        this.f10880k = obj;
        this.f10881l = viewGroup;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f10878i) {
            case 0:
                ((C1814g) this.f10879j).f20991f.mo1554e((ViewGroup) this.f10881l, this.f10880k);
                break;
            case 1:
                C1814g c1814g = (C1814g) this.f10879j;
                ArrayList arrayList = c1814g.f20988c;
                AbstractC8930Fd0 abstractC8930Fd0 = c1814g.f20991f;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!((C1094QP) it.next()).f20987a.f20954g) {
                            if (AbstractC1831x.m9841M(2)) {
                                Log.v("FragmentManager", "Completing animating immediately");
                            }
                            C7923pu c7923pu = new C7923pu();
                            abstractC8930Fd0.mo1565u(((C1094QP) arrayList.get(0)).f20987a.f20950c, this.f10880k, c7923pu, new RunnableC1027PP(c1814g, 0));
                            c7923pu.m33439a();
                            break;
                        }
                    }
                }
                if (AbstractC1831x.m9841M(2)) {
                    Log.v("FragmentManager", "Animating to start");
                }
                Object obj = c1814g.f21002q;
                AbstractC10379bz0.m10862n(obj);
                abstractC8930Fd0.mo2314d(obj, new RunnableC1614YN(3, c1814g, (ViewGroup) this.f10881l));
            default:
                AbstractC7777o0 abstractC7777o0 = (AbstractC7777o0) this.f10879j;
                abstractC7777o0.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC14097yn2) this.f10881l);
                C14259zn2 c14259zn2 = (C14259zn2) this.f10880k;
                AbstractC10379bz0.m10865q(c14259zn2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                FB1.m2161k0(abstractC7777o0).f57269a.remove(c14259zn2);
                break;
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0961OP(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.f10878i = i;
        this.f10879j = obj;
        this.f10881l = obj2;
        this.f10880k = obj3;
    }
}
