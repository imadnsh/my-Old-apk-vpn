package p000;

import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* renamed from: Mz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C9353Mz1 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f9809a;

    /* renamed from: b */
    public final /* synthetic */ ReactHostImpl f9810b;

    /* renamed from: c */
    public final /* synthetic */ String f9811c;

    /* renamed from: d */
    public final /* synthetic */ C11887lC1 f9812d;

    public /* synthetic */ C9353Mz1(ReactHostImpl reactHostImpl, String str, C11887lC1 c11887lC1, int i) {
        this.f9809a = i;
        this.f9810b = reactHostImpl;
        this.f9811c = str;
        this.f9812d = c11887lC1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f9809a;
        Ti2 ti2 = Ti2.f14964a;
        C11887lC1 c11887lC1 = this.f9812d;
        String str = this.f9811c;
        ReactHostImpl reactHostImpl = this.f9810b;
        ReactInstance reactInstance = (ReactInstance) obj;
        switch (i) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(reactInstance, "reactInstance");
                reactHostImpl.m16225h(str, "Execute");
                reactInstance.m16240h(c11887lC1);
                break;
            default:
                AtomicInteger atomicInteger2 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(reactInstance, "reactInstance");
                reactHostImpl.m16225h(str, "Execute");
                reactInstance.m16241i(c11887lC1);
                break;
        }
        return ti2;
    }
}
