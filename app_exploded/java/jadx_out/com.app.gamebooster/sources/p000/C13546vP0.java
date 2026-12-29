package p000;

import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.functions.Function1;

/* renamed from: vP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13546vP0 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f59046i;

    /* renamed from: j */
    public final /* synthetic */ ListenableFuture f59047j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C13546vP0(int i, ListenableFuture listenableFuture) {
        super(1);
        this.f59046i = i;
        this.f59047j = listenableFuture;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f59046i) {
            case 0:
                this.f59047j.cancel(false);
                break;
            default:
                this.f59047j.cancel(false);
                break;
        }
        return Ti2.f14964a;
    }
}
