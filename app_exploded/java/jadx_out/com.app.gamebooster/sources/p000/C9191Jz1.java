package p000;

import android.content.Context;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Jz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C9191Jz1 implements InterfaceC8425xF {

    /* renamed from: a */
    public final /* synthetic */ int f7543a;

    /* renamed from: b */
    public final /* synthetic */ ReactHostImpl f7544b;

    /* renamed from: c */
    public final /* synthetic */ C2041cn f7545c;

    /* renamed from: d */
    public final /* synthetic */ String f7546d;

    public /* synthetic */ C9191Jz1(C2041cn c2041cn, ReactHostImpl reactHostImpl, String str) {
        this.f7543a = 2;
        this.f7545c = c2041cn;
        this.f7544b = reactHostImpl;
        this.f7546d = str;
    }

    @Override // p000.InterfaceC8425xF
    /* renamed from: a */
    public final Object mo3716a(C12851r62 c12851r62) {
        switch (this.f7543a) {
            case 0:
                ReactHostImpl reactHostImpl = this.f7544b;
                C2041cn c2041cn = this.f7545c;
                String str = this.f7546d;
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                reactHostImpl.m16225h("getOrCreateReloadTask()", "Starting React Native reload");
                ReactInstance reactInstance = (ReactInstance) c2041cn.invoke(c12851r62, "1: Starting reload");
                reactHostImpl.m16231n(reactInstance);
                C8127sq c8127sq = (C8127sq) reactHostImpl.f26815m.m33084b();
                if (c8127sq == null) {
                    reactHostImpl.m16226i("getOrCreateReloadTask()", "ReactContext is null. Reload reason: ".concat(str), null);
                }
                if (c8127sq != null && ((LifecycleState) reactHostImpl.f26819q.f21692b) == LifecycleState.f26755c) {
                    reactHostImpl.m16225h("getOrCreateReloadTask()", "Calling ReactContext.onHostPause()");
                    c8127sq.onHostPause();
                }
                C12851r62 c12851r622 = C12851r62.f55951g;
                return C10084a91.m9222k(reactInstance);
            case 1:
                ReactHostImpl reactHostImpl2 = this.f7544b;
                C2041cn c2041cn2 = this.f7545c;
                String str2 = this.f7546d;
                AtomicInteger atomicInteger2 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                reactHostImpl2.m16225h("getOrCreateDestroyTask()", "Starting React Native destruction");
                ReactInstance reactInstance2 = (ReactInstance) c2041cn2.invoke(c12851r62, "1: Starting destroy");
                reactHostImpl2.m16231n(reactInstance2);
                if (reactHostImpl2.f26809g) {
                    reactHostImpl2.m16225h("getOrCreateDestroyTask()", "DevSupportManager cleanup");
                    reactHostImpl2.f26810h.mo604c();
                }
                C8127sq c8127sq2 = (C8127sq) reactHostImpl2.f26815m.m33084b();
                if (c8127sq2 == null) {
                    reactHostImpl2.m16226i("getOrCreateDestroyTask()", "ReactContext is null. Destroy reason: " + str2, null);
                }
                reactHostImpl2.m16225h("getOrCreateDestroyTask()", "Move ReactHost to onHostDestroy()");
                reactHostImpl2.f26819q.m10603O(c8127sq2);
                C12851r62 c12851r623 = C12851r62.f55951g;
                return C10084a91.m9222k(reactInstance2);
            default:
                C2041cn c2041cn3 = this.f7545c;
                ReactHostImpl reactHostImpl3 = this.f7544b;
                String str3 = this.f7546d;
                AtomicInteger atomicInteger3 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                c2041cn3.invoke(c12851r62, "3: Destroying ReactContext");
                Iterator it = reactHostImpl3.f26824v.iterator();
                while (it.hasNext()) {
                    ((InterfaceC13254te0) it.next()).invoke();
                }
                C8127sq c8127sq3 = (C8127sq) reactHostImpl3.f26815m.m33084b();
                if (c8127sq3 == null) {
                    reactHostImpl3.m16226i("getOrCreateDestroyTask()", "ReactContext is null. Destroy reason: " + str3, null);
                }
                reactHostImpl3.m16225h("getOrCreateDestroyTask()", "Destroying MemoryPressureRouter");
                ComponentCallbacks2C0209D9 componentCallbacks2C0209D9 = reactHostImpl3.f26811i;
                Context context = reactHostImpl3.f26803a;
                componentCallbacks2C0209D9.getClass();
                AbstractC10379bz0.m10865q(context, "context");
                context.getApplicationContext().unregisterComponentCallbacks(componentCallbacks2C0209D9);
                if (c8127sq3 != null) {
                    reactHostImpl3.m16225h("getOrCreateDestroyTask()", "Resetting ReactContext ref");
                    reactHostImpl3.f26815m.m33086d();
                    reactHostImpl3.m16225h("getOrCreateDestroyTask()", "Destroying ReactContext");
                }
                reactHostImpl3.m16229l(null);
                RH1 rh1 = RH1.f13019a;
                synchronized (RH1.class) {
                    RH1.f13020b.clear();
                }
                return c12851r62;
        }
    }

    public /* synthetic */ C9191Jz1(ReactHostImpl reactHostImpl, C2041cn c2041cn, String str, int i) {
        this.f7543a = i;
        this.f7544b = reactHostImpl;
        this.f7545c = c2041cn;
        this.f7546d = str;
    }
}
