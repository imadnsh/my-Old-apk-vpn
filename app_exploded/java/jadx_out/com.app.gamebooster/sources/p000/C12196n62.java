package p000;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: n62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C12196n62 implements InterfaceC8425xF {

    /* renamed from: a */
    public final /* synthetic */ int f52945a;

    /* renamed from: b */
    public final /* synthetic */ Object f52946b;

    public /* synthetic */ C12196n62(Object obj, int i) {
        this.f52945a = i;
        this.f52946b = obj;
    }

    @Override // p000.InterfaceC8425xF
    /* renamed from: a */
    public final Object mo3716a(C12851r62 c12851r62) {
        int i = this.f52945a;
        Object obj = this.f52946b;
        switch (i) {
            case 0:
                InterfaceC8425xF interfaceC8425xF = (InterfaceC8425xF) obj;
                C12851r62 c12851r622 = C12851r62.f55951g;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                if (!c12851r62.m33765e()) {
                    return c12851r62.m33766f() ? C10084a91.m9221i(c12851r62.m33763c()) : C12851r62.m33761a(c12851r62, interfaceC8425xF);
                }
                C12851r62 c12851r623 = C12851r62.f55954j;
                AbstractC10379bz0.m10863o(c12851r623, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<TResult of com.facebook.react.runtime.internal.bolts.Task.Companion.cancelled>");
                return c12851r623;
            case 1:
                InterfaceC8425xF interfaceC8425xF2 = (InterfaceC8425xF) obj;
                C12851r62 c12851r624 = C12851r62.f55951g;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                if (!c12851r62.m33765e()) {
                    return c12851r62.m33766f() ? C10084a91.m9221i(c12851r62.m33763c()) : c12851r62.m33762b(interfaceC8425xF2, U51.f15182d);
                }
                C12851r62 c12851r625 = C12851r62.f55954j;
                AbstractC10379bz0.m10863o(c12851r625, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<TResult of com.facebook.react.runtime.internal.bolts.Task.Companion.cancelled>");
                return c12851r625;
            default:
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "it");
                C12851r62 c12851r626 = C12851r62.f55951g;
                return C10084a91.m9221i((Exception) obj);
        }
    }
}
