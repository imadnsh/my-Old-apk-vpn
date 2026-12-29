package p000;

import java.util.HashMap;

/* renamed from: aO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10117aO0 implements VN0 {

    /* renamed from: a */
    public final /* synthetic */ HN0 f20030a;

    /* renamed from: b */
    public final /* synthetic */ C9076Hw0 f20031b;

    public C10117aO0(C9076Hw0 c9076Hw0, HN0 hn0) {
        this.f20031b = c9076Hw0;
        this.f20030a = hn0;
    }

    @Override // p000.VN0
    public final void onDestroy() {
        ((HashMap) this.f20031b.f6090b).remove(this.f20030a);
    }

    @Override // p000.VN0
    public final void onStart() {
    }

    @Override // p000.VN0
    public final void onStop() {
    }
}
