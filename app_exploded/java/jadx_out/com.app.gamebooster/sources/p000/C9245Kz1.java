package p000;

import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Kz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C9245Kz1 implements InterfaceC8425xF {

    /* renamed from: a */
    public final /* synthetic */ int f8354a;

    /* renamed from: b */
    public final /* synthetic */ C2041cn f8355b;

    /* renamed from: c */
    public final /* synthetic */ ReactHostImpl f8356c;

    public /* synthetic */ C9245Kz1(C2041cn c2041cn, ReactHostImpl reactHostImpl, int i) {
        this.f8354a = i;
        this.f8355b = c2041cn;
        this.f8356c = reactHostImpl;
    }

    @Override // p000.InterfaceC8425xF
    /* renamed from: a */
    public final Object mo3716a(C12851r62 c12851r62) {
        switch (this.f8354a) {
            case 0:
                C2041cn c2041cn = this.f8355b;
                ReactHostImpl reactHostImpl = this.f8356c;
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                ReactInstance reactInstance = (ReactInstance) c2041cn.invoke(c12851r62, "2: Surface shutdown");
                if (reactInstance == null) {
                    reactHostImpl.m16226i("getOrCreateReloadTask()", "Skipping surface shutdown: ReactInstance null", null);
                } else {
                    reactHostImpl.m16230m("getOrCreateReloadTask()", reactInstance);
                }
                return c12851r62;
            case 1:
                C2041cn c2041cn2 = this.f8355b;
                ReactHostImpl reactHostImpl2 = this.f8356c;
                AtomicInteger atomicInteger2 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                c2041cn2.invoke(c12851r62, "3: Destroying ReactContext");
                CopyOnWriteArrayList copyOnWriteArrayList = reactHostImpl2.f26824v;
                C7840oq c7840oq = reactHostImpl2.f26815m;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC13254te0) it.next()).invoke();
                }
                C9623Rz1 c9623Rz1 = reactHostImpl2.f26821s;
                if (c9623Rz1 != null) {
                    reactHostImpl2.m16225h("getOrCreateReloadTask()", "Removing memory pressure listener");
                    ComponentCallbacks2C0209D9 componentCallbacks2C0209D9 = reactHostImpl2.f26811i;
                    componentCallbacks2C0209D9.getClass();
                    ((CopyOnWriteArrayList) componentCallbacks2C0209D9.f2470b).remove(c9623Rz1);
                }
                C8127sq c8127sq = (C8127sq) c7840oq.m33084b();
                if (c8127sq != null) {
                    reactHostImpl2.m16225h("getOrCreateReloadTask()", "Resetting ReactContext ref");
                    c7840oq.m33086d();
                    reactHostImpl2.m16225h("getOrCreateReloadTask()", "Destroying ReactContext");
                }
                if (reactHostImpl2.f26809g && c8127sq != null) {
                    reactHostImpl2.m16225h("getOrCreateReloadTask()", "Calling DevSupportManager.onReactInstanceDestroyed(reactContext)");
                    reactHostImpl2.f26810h.mo627z(c8127sq);
                }
                return c12851r62;
            case 2:
                C2041cn c2041cn3 = this.f8355b;
                ReactHostImpl reactHostImpl3 = this.f8356c;
                AtomicInteger atomicInteger3 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                ReactInstance reactInstance2 = (ReactInstance) c2041cn3.invoke(c12851r62, "4: Destroying ReactInstance");
                if (reactInstance2 == null) {
                    reactHostImpl3.m16226i("getOrCreateReloadTask()", "Skipping ReactInstance.destroy(): ReactInstance null", null);
                } else {
                    reactHostImpl3.m16225h("getOrCreateReloadTask()", "Resetting ReactInstance ptr");
                    reactHostImpl3.f26814l = null;
                    reactHostImpl3.m16225h("getOrCreateReloadTask()", "Destroying ReactInstance");
                    reactInstance2.m16236d();
                }
                reactHostImpl3.m16225h("getOrCreateReloadTask()", "Resetting start task ref");
                reactHostImpl3.f26826x = null;
                reactHostImpl3.m16224g("getOrCreateReactInstanceTask()");
                return (C12851r62) reactHostImpl3.f26813k.m33085c(new C9461Oz1(reactHostImpl3, 0));
            case 3:
                C2041cn c2041cn4 = this.f8355b;
                ReactHostImpl reactHostImpl4 = this.f8356c;
                AtomicInteger atomicInteger4 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                ReactInstance reactInstance3 = (ReactInstance) c2041cn4.invoke(c12851r62, "5: Restarting surfaces");
                if (reactInstance3 == null) {
                    reactHostImpl4.m16226i("getOrCreateReloadTask()", "Skipping surface restart: ReactInstance null", null);
                } else {
                    reactHostImpl4.m16225h("getOrCreateReloadTask()", "Restarting previously running React Native Surfaces");
                    synchronized (reactHostImpl4.f26812j) {
                        Iterator it2 = reactHostImpl4.f26812j.iterator();
                        while (it2.hasNext()) {
                            reactInstance3.m16240h((C11887lC1) it2.next());
                        }
                    }
                }
                return c12851r62;
            case 4:
                C2041cn c2041cn5 = this.f8355b;
                ReactHostImpl reactHostImpl5 = this.f8356c;
                AtomicInteger atomicInteger5 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                ReactInstance reactInstance4 = (ReactInstance) c2041cn5.invoke(c12851r62, "2: Stopping surfaces");
                if (reactInstance4 == null) {
                    reactHostImpl5.m16226i("getOrCreateDestroyTask()", "Skipping surface shutdown: ReactInstance null", null);
                } else {
                    reactHostImpl5.m16230m("getOrCreateDestroyTask()", reactInstance4);
                    synchronized (reactHostImpl5.f26812j) {
                        reactHostImpl5.f26812j.clear();
                    }
                }
                return c12851r62;
            default:
                C2041cn c2041cn6 = this.f8355b;
                ReactHostImpl reactHostImpl6 = this.f8356c;
                AtomicInteger atomicInteger6 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                ReactInstance reactInstance5 = (ReactInstance) c2041cn6.invoke(c12851r62, "4: Destroying ReactInstance");
                if (reactInstance5 == null) {
                    reactHostImpl6.m16226i("getOrCreateDestroyTask()", "Skipping ReactInstance.destroy(): ReactInstance null", null);
                } else {
                    reactHostImpl6.m16225h("getOrCreateDestroyTask()", "Resetting ReactInstance ptr");
                    reactHostImpl6.f26814l = null;
                    reactHostImpl6.m16225h("getOrCreateDestroyTask()", "Destroying ReactInstance");
                    reactInstance5.m16236d();
                }
                reactHostImpl6.m16225h("getOrCreateDestroyTask()", "Resetting start task ref");
                reactHostImpl6.f26826x = null;
                reactHostImpl6.m16225h("getOrCreateDestroyTask()", "Resetting destroy task ref");
                reactHostImpl6.f26828z = null;
                return c12851r62;
        }
    }
}
