package p000;

import android.view.ActionMode;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: Ya */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1627Ya implements InterfaceC12199n72 {

    /* renamed from: a */
    public final View f18669a;

    /* renamed from: b */
    public final Function1 f18670b;

    /* renamed from: c */
    public final InterfaceC13254te0 f18671c;

    /* renamed from: d */
    public final C11048g41 f18672d = new C11048g41();

    /* renamed from: e */
    public final C12256nX1 f18673e = new C12256nX1(new C1301Ta(this, 0));

    /* renamed from: f */
    public final C1301Ta f18674f = new C1301Ta(this, 1);

    /* renamed from: g */
    public final C1301Ta f18675g = new C1301Ta(this, 2);

    /* renamed from: h */
    public ActionMode f18676h;

    /* renamed from: i */
    public RunnableC0400G7 f18677i;

    /* renamed from: j */
    public Runnable f18678j;

    public C1627Ya(View view, Function1 function1, InterfaceC13254te0 interfaceC13254te0) {
        this.f18669a = view;
        this.f18670b = function1;
        this.f18671c = interfaceC13254te0;
    }

    @Override // p000.InterfaceC12199n72
    /* renamed from: a */
    public final Object mo8640a(InterfaceC10405c72 interfaceC10405c72, P32 p32) {
        C1562Xa c1562Xa = new C1562Xa(this, interfaceC10405c72, null);
        Z31 z31 = Z31.f18970a;
        C11048g41 c11048g41 = this.f18672d;
        c11048g41.getClass();
        Object m8934m = AbstractC1676ZI.m8934m(new C10559d41(z31, c11048g41, c1562Xa, null), p32);
        return m8934m == EnumC1281TG.f14601a ? m8934m : Ti2.f14964a;
    }
}
