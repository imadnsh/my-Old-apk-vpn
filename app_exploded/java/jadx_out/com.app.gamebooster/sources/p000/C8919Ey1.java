package p000;

import android.content.Intent;
import com.facebook.react.bridge.ReactApplicationContext;

/* renamed from: Ey1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8919Ey1 implements InterfaceC11555jA1 {

    /* renamed from: a */
    public final /* synthetic */ C9513Py1 f3876a;

    /* renamed from: b */
    public final /* synthetic */ int f3877b;

    /* renamed from: c */
    public final /* synthetic */ int f3878c;

    /* renamed from: d */
    public final /* synthetic */ Intent f3879d;

    public C8919Ey1(C9513Py1 c9513Py1, int i, int i2, Intent intent) {
        this.f3876a = c9513Py1;
        this.f3877b = i;
        this.f3878c = i2;
        this.f3879d = intent;
    }

    @Override // p000.InterfaceC11555jA1
    /* renamed from: a */
    public final void mo2044a(ReactApplicationContext reactApplicationContext) {
        C9513Py1 c9513Py1 = this.f3876a;
        c9513Py1.f12074g.getReactInstanceManager().f52988r.remove(this);
        c9513Py1.f12074g.onActivityResult(this.f3877b, this.f3878c, this.f3879d);
    }
}
