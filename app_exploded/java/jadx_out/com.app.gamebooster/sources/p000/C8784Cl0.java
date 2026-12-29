package p000;

import android.os.Looper;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.Future;
import okhttp3.Call;

/* renamed from: Cl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8784Cl0 extends AbstractC0313Em {

    /* renamed from: a */
    public final /* synthetic */ int f2208a;

    /* renamed from: b */
    public final /* synthetic */ Object f2209b;

    /* renamed from: c */
    public final /* synthetic */ Object f2210c;

    public /* synthetic */ C8784Cl0(int i, Object obj, Object obj2) {
        this.f2208a = i;
        this.f2209b = obj;
        this.f2210c = obj2;
    }

    @Override // p000.AbstractC0313Em
    /* renamed from: a */
    public final void mo1382a() {
        boolean remove;
        ArrayList arrayList;
        C0249Dm c0249Dm;
        ArrayList arrayList2;
        ArrayList arrayList3;
        F00 f00;
        switch (this.f2208a) {
            case 0:
                if (((Future) this.f2209b).cancel(false)) {
                    AbstractC0535I5 abstractC0535I5 = (AbstractC0535I5) ((C9568Qz0) this.f2210c).f12837a;
                    abstractC0535I5.m3421g().mo3612f((InterfaceC13623vs1) abstractC0535I5.f6184e, "NetworkFetchProducer");
                    ((AbstractC7491jm) abstractC0535I5.f6181b).m31766c();
                    return;
                }
                return;
            case 1:
                synchronized (((C10556d31) this.f2210c)) {
                    try {
                        remove = ((C10556d31) this.f2210c).f43041b.remove((Pair) this.f2209b);
                        arrayList = null;
                        if (!remove) {
                            c0249Dm = null;
                            arrayList2 = null;
                        } else if (((C10556d31) this.f2210c).f43041b.isEmpty()) {
                            c0249Dm = ((C10556d31) this.f2210c).f43045f;
                            arrayList2 = null;
                        } else {
                            ArrayList m28691k = ((C10556d31) this.f2210c).m28691k();
                            arrayList2 = ((C10556d31) this.f2210c).m28692l();
                            arrayList3 = ((C10556d31) this.f2210c).m28690j();
                            c0249Dm = null;
                            arrayList = m28691k;
                        }
                        arrayList3 = arrayList2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C0249Dm.m1587c(arrayList);
                C0249Dm.m1588d(arrayList2);
                C0249Dm.m1586b(arrayList3);
                if (c0249Dm != null) {
                    c0249Dm.m1590e();
                }
                if (remove) {
                    ((AbstractC7491jm) ((Pair) this.f2209b).first).m31766c();
                    return;
                }
                return;
            case 2:
                Call call = (Call) this.f2209b;
                if (AbstractC10379bz0.m10859k(Looper.myLooper(), Looper.getMainLooper())) {
                    ((C9039Hd1) this.f2210c).f5915h.execute(new RunnableC12416oV0(call, 13));
                    return;
                } else {
                    call.cancel();
                    return;
                }
            case 3:
                DH1 dh1 = (DH1) this.f2210c;
                C11068gB0 c11068gB0 = dh1.f2558g;
                synchronized (c11068gB0) {
                    f00 = c11068gB0.f45420e;
                    c11068gB0.f45420e = null;
                    c11068gB0.f45421f = 0;
                }
                F00.m2050e(f00);
                dh1.f2557f = true;
                ((AbstractC7491jm) this.f2209b).m31766c();
                return;
            default:
                ((C14036yQ0) this.f2209b).m34833a();
                HU1 hu1 = (HU1) ((W92) this.f2210c).f16775c;
                C14036yQ0 c14036yQ0 = (C14036yQ0) this.f2209b;
                synchronized (hu1) {
                    ((ArrayDeque) hu1.f5807b).remove(c14036yQ0);
                }
                return;
        }
    }

    @Override // p000.AbstractC0313Em
    /* renamed from: b */
    public void mo1383b() {
        switch (this.f2208a) {
            case 1:
                C0249Dm.m1586b(((C10556d31) this.f2210c).m28690j());
                break;
            case 3:
                DH1 dh1 = (DH1) this.f2210c;
                if (((C0249Dm) dh1.f2556e).m1591f()) {
                    dh1.f2558g.m29745c();
                    break;
                }
                break;
        }
    }

    @Override // p000.AbstractC0313Em
    /* renamed from: c */
    public void mo1384c() {
        switch (this.f2208a) {
            case 1:
                C0249Dm.m1587c(((C10556d31) this.f2210c).m28691k());
                break;
        }
    }

    @Override // p000.AbstractC0313Em
    /* renamed from: d */
    public void mo1385d() {
        switch (this.f2208a) {
            case 1:
                C0249Dm.m1588d(((C10556d31) this.f2210c).m28692l());
                break;
        }
    }

    public /* synthetic */ C8784Cl0(Object obj, boolean z, Object obj2, int i) {
        this.f2208a = i;
        this.f2210c = obj;
        this.f2209b = obj2;
    }
}
