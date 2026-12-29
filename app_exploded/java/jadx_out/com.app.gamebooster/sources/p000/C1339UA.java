package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: UA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C1339UA {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f15265b = AtomicIntegerFieldUpdater.newUpdater(C1339UA.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a */
    public final Throwable f15266a;

    public C1339UA(boolean z, Throwable th) {
        this.f15266a = th;
        this._handled$volatile = z ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f15266a + ']';
    }
}
