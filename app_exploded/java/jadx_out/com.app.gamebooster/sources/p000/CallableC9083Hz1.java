package p000;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Hz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class CallableC9083Hz1 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f6122a;

    /* renamed from: b */
    public final /* synthetic */ ReactHostImpl f6123b;

    public /* synthetic */ CallableC9083Hz1(ReactHostImpl reactHostImpl, int i) {
        this.f6122a = i;
        this.f6123b = reactHostImpl;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f6122a;
        ReactHostImpl reactHostImpl = this.f6123b;
        switch (i) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                return reactHostImpl.m16232o(0);
            default:
                C12851r62 c12851r62 = reactHostImpl.f26826x;
                if (c12851r62 != null) {
                    return c12851r62;
                }
                reactHostImpl.m16225h("getOrCreateStartTask()", "Schedule");
                C12851r62 m33762b = reactHostImpl.m16232o(0).m33762b(new C9515Pz1(reactHostImpl, 4), reactHostImpl.f26806d);
                reactHostImpl.f26826x = m33762b;
                return m33762b;
        }
    }
}
