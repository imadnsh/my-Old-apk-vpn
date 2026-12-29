package p000;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Lz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C9299Lz1 implements InterfaceC8425xF {

    /* renamed from: a */
    public final /* synthetic */ int f9066a;

    /* renamed from: b */
    public final /* synthetic */ ReactHostImpl f9067b;

    /* renamed from: c */
    public final /* synthetic */ String f9068c;

    public /* synthetic */ C9299Lz1(ReactHostImpl reactHostImpl, String str, int i) {
        this.f9066a = i;
        this.f9067b = reactHostImpl;
        this.f9068c = str;
    }

    @Override // p000.InterfaceC8425xF
    /* renamed from: a */
    public final Object mo3716a(C12851r62 c12851r62) {
        int i = this.f9066a;
        String str = this.f9068c;
        ReactHostImpl reactHostImpl = this.f9067b;
        switch (i) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                if (c12851r62.m33766f()) {
                    Exception m33763c = c12851r62.m33763c();
                    if (m33763c == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    reactHostImpl.m16226i("getOrCreateReloadTask()", AbstractC9327Mm1.m4812s("Error during reload. ReactInstance task faulted. Fault reason: ", m33763c.getMessage(), ". Reload reason: ", str), c12851r62.m33763c());
                }
                if (c12851r62.m33765e()) {
                    reactHostImpl.m16226i("getOrCreateReloadTask()", "Error during reload. ReactInstance task cancelled. Reload reason: ".concat(str), null);
                }
                reactHostImpl.m16225h("getOrCreateReloadTask()", "Resetting reload task ref");
                reactHostImpl.f26827y = null;
                return c12851r62;
            case 1:
                AtomicInteger atomicInteger2 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                if (c12851r62.m33766f()) {
                    Exception m33763c2 = c12851r62.m33763c();
                    if (m33763c2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    reactHostImpl.m16226i("getOrCreateDestroyTask()", AbstractC9327Mm1.m4812s("React destruction failed. ReactInstance task faulted. Fault reason: ", m33763c2.getMessage(), ". Destroy reason: ", str), c12851r62.m33763c());
                }
                if (c12851r62.m33765e()) {
                    reactHostImpl.m16226i("getOrCreateDestroyTask()", "React destruction failed. ReactInstance task cancelled. Destroy reason: " + str, null);
                }
                return null;
            default:
                AtomicInteger atomicInteger3 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "it");
                return reactHostImpl.m16222e(str);
        }
    }
}
