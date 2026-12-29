package p000;

import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* renamed from: Nz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C9407Nz1 implements InterfaceC8425xF {

    /* renamed from: a */
    public final /* synthetic */ int f10563a;

    /* renamed from: b */
    public final /* synthetic */ ReactHostImpl f10564b;

    /* renamed from: c */
    public final /* synthetic */ String f10565c;

    /* renamed from: d */
    public final /* synthetic */ Object f10566d;

    public /* synthetic */ C9407Nz1(ReactHostImpl reactHostImpl, String str, Object obj, int i) {
        this.f10563a = i;
        this.f10564b = reactHostImpl;
        this.f10565c = str;
        this.f10566d = obj;
    }

    @Override // p000.InterfaceC8425xF
    /* renamed from: a */
    public final Object mo3716a(C12851r62 c12851r62) {
        boolean z;
        int i = this.f10563a;
        Object obj = this.f10566d;
        String str = this.f10565c;
        ReactHostImpl reactHostImpl = this.f10564b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj;
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                ReactInstance reactInstance = (ReactInstance) c12851r62.m33764d();
                if (reactInstance == null) {
                    reactHostImpl.m16226i(AbstractC8323vk.m35203n("callWithExistingReactInstance(", str, ")"), "Execute: reactInstance is null. Dropping work.", null);
                    z = false;
                } else {
                    function1.invoke(reactInstance);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                AtomicInteger atomicInteger2 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "it");
                return reactHostImpl.m16221d(str, (Exception) obj);
            default:
                C9353Mz1 c9353Mz1 = (C9353Mz1) obj;
                AtomicInteger atomicInteger3 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                ReactInstance reactInstance2 = (ReactInstance) c12851r62.m33764d();
                if (reactInstance2 == null) {
                    reactHostImpl.m16226i(AbstractC8323vk.m35203n("callAfterGetOrCreateReactInstance(", str, ")"), "Execute: reactInstance is null. Dropping work.", null);
                } else {
                    c9353Mz1.invoke(reactInstance2);
                }
                return null;
        }
    }
}
