package p000;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Qz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C9569Qz1 implements InterfaceC8425xF {

    /* renamed from: a */
    public final /* synthetic */ int f12839a;

    public /* synthetic */ C9569Qz1(int i) {
        this.f12839a = i;
    }

    @Override // p000.InterfaceC8425xF
    /* renamed from: a */
    public final Object mo3716a(C12851r62 c12851r62) {
        switch (this.f12839a) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                Object m33764d = c12851r62.m33764d();
                if (m33764d != null) {
                    return ((C9731Tz1) m33764d).f15106a;
                }
                throw new IllegalStateException("Required value was null.");
            default:
                C12851r62 c12851r622 = C12851r62.f55951g;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                if (!c12851r62.m33765e()) {
                    return c12851r62.m33766f() ? C10084a91.m9221i(c12851r62.m33763c()) : C12851r62.f55951g;
                }
                C12851r62 c12851r623 = C12851r62.f55954j;
                AbstractC10379bz0.m10863o(c12851r623, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<TResult of com.facebook.react.runtime.internal.bolts.Task.Companion.cancelled>");
                return c12851r623;
        }
    }
}
