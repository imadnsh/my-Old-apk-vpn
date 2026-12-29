package p000;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlin.jvm.functions.Function1;

/* renamed from: Qd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9525Qd1 implements OnBackAnimationCallback {

    /* renamed from: a */
    public final /* synthetic */ Function1 f12563a;

    /* renamed from: b */
    public final /* synthetic */ Function1 f12564b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC13254te0 f12565c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC13254te0 f12566d;

    public C9525Qd1(Function1 function1, Function1 function12, InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02) {
        this.f12563a = function1;
        this.f12564b = function12;
        this.f12565c = interfaceC13254te0;
        this.f12566d = interfaceC13254te02;
    }

    public final void onBackCancelled() {
        this.f12566d.invoke();
    }

    public final void onBackInvoked() {
        this.f12565c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractC10379bz0.m10865q(backEvent, "backEvent");
        this.f12564b.invoke(new C8192tl(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractC10379bz0.m10865q(backEvent, "backEvent");
        this.f12563a.invoke(new C8192tl(backEvent));
    }
}
