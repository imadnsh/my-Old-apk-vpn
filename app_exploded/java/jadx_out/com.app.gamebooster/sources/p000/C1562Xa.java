package p000;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: Xa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1562Xa extends P32 implements Function1 {

    /* renamed from: f */
    public int f17737f;

    /* renamed from: g */
    public final /* synthetic */ C1627Ya f17738g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC10405c72 f17739h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1562Xa(C1627Ya c1627Ya, InterfaceC10405c72 interfaceC10405c72, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f17738g = c1627Ya;
        this.f17739h = interfaceC10405c72;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C1562Xa(this.f17738g, this.f17739h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C1562Xa) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [nX1] */
    /* JADX WARN: Type inference failed for: r1v8, types: [android.os.Handler] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Handler handler;
        C1428Va c1428Va;
        C1627Ya c1627Ya = this.f17738g;
        C12256nX1 c12256nX1 = c1627Ya.f18673e;
        View view = c1627Ya.f18669a;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f17737f;
        Ti2 ti2 = Ti2.f14964a;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                C1497Wa c1497Wa = new C1497Wa();
                InterfaceC10405c72 interfaceC10405c72 = this.f17739h;
                C1428Va c1428Va2 = new C1428Va(c1497Wa, new C1238Sa(c1627Ya, interfaceC10405c72, 0), new C1238Sa(c1627Ya, interfaceC10405c72, 1), view);
                Function1 function1 = c1627Ya.f18670b;
                if (function1 != null && (c1428Va = (C1428Va) function1.invoke(c1428Va2)) != null) {
                    c1428Va2 = c1428Va;
                }
                Looper myLooper = Looper.myLooper();
                Handler handler2 = view.getHandler();
                if (myLooper != (handler2 != null ? handler2.getLooper() : null)) {
                    RunnableC0400G7 runnableC0400G7 = c1627Ya.f18677i;
                    if (runnableC0400G7 == null) {
                        runnableC0400G7 = new RunnableC0400G7(c1627Ya, c1428Va2, c1497Wa, 1);
                        c1627Ya.f18677i = runnableC0400G7;
                    }
                    view.post(runnableC0400G7);
                } else {
                    ActionMode startActionMode = view.startActionMode(new ActionModeCallbackC13673w90(c1428Va2), 1);
                    if (startActionMode == null) {
                        return ti2;
                    }
                    c1627Ya.f18676h = startActionMode;
                }
                this.f17737f = 1;
                Object mo129d = c1497Wa.f17019a.mo129d(this);
                if (mo129d != enumC1281TG) {
                    mo129d = ti2;
                }
                if (mo129d == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            if (Looper.myLooper() != (handler != 0 ? handler.getLooper() : null)) {
                Runnable runnable = c1627Ya.f18678j;
                if (runnable == null) {
                    runnable = new RunnableC7512k5(c1627Ya, 3);
                    c1627Ya.f18678j = runnable;
                }
                view.post(runnable);
            } else {
                ActionMode actionMode = c1627Ya.f18676h;
                if (actionMode != null) {
                    actionMode.finish();
                }
            }
            RunnableC0400G7 runnableC0400G72 = c1627Ya.f18677i;
            if (runnableC0400G72 != null) {
                view.removeCallbacks(runnableC0400G72);
            }
            c1627Ya.f18676h = null;
            return ti2;
        } finally {
            c12256nX1.m32749a();
            Looper myLooper2 = Looper.myLooper();
            handler = view.getHandler();
            if (myLooper2 != (handler != null ? handler.getLooper() : null)) {
                Runnable runnable2 = c1627Ya.f18678j;
                if (runnable2 == null) {
                    runnable2 = new RunnableC7512k5(c1627Ya, 3);
                    c1627Ya.f18678j = runnable2;
                }
                view.post(runnable2);
            } else {
                ActionMode actionMode2 = c1627Ya.f18676h;
                if (actionMode2 != null) {
                    actionMode2.finish();
                }
            }
            RunnableC0400G7 runnableC0400G73 = c1627Ya.f18677i;
            if (runnableC0400G73 != null) {
                view.removeCallbacks(runnableC0400G73);
            }
            c1627Ya.f18676h = null;
        }
    }
}
