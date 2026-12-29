package p000;

import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;
import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Oz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C9461Oz1 implements QueueThreadExceptionHandler {

    /* renamed from: a */
    public final /* synthetic */ int f11298a;

    /* renamed from: b */
    public final /* synthetic */ ReactHostImpl f11299b;

    public /* synthetic */ C9461Oz1(ReactHostImpl reactHostImpl, int i) {
        this.f11298a = i;
        this.f11299b = reactHostImpl;
    }

    /* renamed from: a */
    public Object m5473a() {
        C12851r62 m9221i;
        int i = this.f11298a;
        ReactHostImpl reactHostImpl = this.f11299b;
        switch (i) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                reactHostImpl.m16225h("getOrCreateReactInstanceTask()", "Start");
                Executor executor = reactHostImpl.f26806d;
                int i2 = 1;
                ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_START, 1);
                reactHostImpl.m16224g("getJSBundleLoader()");
                if (reactHostImpl.f26809g && reactHostImpl.f26808f) {
                    reactHostImpl.m16224g("isMetroRunning()");
                    C13340u62 c13340u62 = new C13340u62();
                    reactHostImpl.f26810h.mo601B(new C8585zg(17, reactHostImpl, c13340u62));
                    C12851r62 c12851r62 = (C12851r62) c13340u62.f58202a;
                    C9515Pz1 c9515Pz1 = new C9515Pz1(reactHostImpl, i2);
                    c12851r62.getClass();
                    AbstractC10379bz0.m10865q(executor, "executor");
                    m9221i = c12851r62.m33762b(new C12196n62(c9515Pz1, i2), executor);
                } else {
                    try {
                        C12851r62 c12851r622 = C12851r62.f55951g;
                        m9221i = C10084a91.m9222k(reactHostImpl.f26804b.m2484a());
                    } catch (Exception e) {
                        C12851r62 c12851r623 = C12851r62.f55951g;
                        m9221i = C10084a91.m9221i(e);
                    }
                }
                int i3 = 0;
                C12851r62 m33767g = m9221i.m33767g(new C9515Pz1(reactHostImpl, i3), executor);
                m33767g.m33767g(new C9839Vz1(new C11599jV0(reactHostImpl, 19)), reactHostImpl.f26807e);
                C9569Qz1 c9569Qz1 = new C9569Qz1(i3);
                C12851r62 c12851r624 = C12851r62.f55951g;
                return m33767g.m33767g(c9569Qz1, U51.f15182d);
            default:
                AtomicInteger atomicInteger2 = ReactHostImpl.f26802A;
                reactHostImpl.m16225h("getOrCreateReactContext()", "Creating BridgelessReactContext");
                return new C8127sq(reactHostImpl.f26803a, reactHostImpl);
        }
    }

    @Override // com.facebook.react.bridge.queue.QueueThreadExceptionHandler
    public void handleException(Exception exc) {
        AtomicInteger atomicInteger = ReactHostImpl.f26802A;
        AbstractC10379bz0.m10865q(exc, "e");
        this.f11299b.m16223f(exc);
    }
}
