package p000;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: Ta */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1301Ta implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f14809a;

    /* renamed from: b */
    public final /* synthetic */ C1627Ya f14810b;

    public /* synthetic */ C1301Ta(C1627Ya c1627Ya, int i) {
        this.f14809a = i;
        this.f14810b = c1627Ya;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f14809a) {
            case 0:
                InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) obj;
                View view = this.f14810b.f18669a;
                Handler handler = view.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    interfaceC13254te0.invoke();
                } else {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC7441j(interfaceC13254te0, 3));
                    }
                }
                return Ti2.f14964a;
            case 1:
                ActionMode actionMode = this.f14810b.f18676h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return Ti2.f14964a;
            case 2:
                ActionMode actionMode2 = this.f14810b.f18676h;
                if (actionMode2 != null) {
                    actionMode2.invalidateContentRect();
                }
                return Ti2.f14964a;
            default:
                C1627Ya c1627Ya = this.f14810b;
                c1627Ya.f18673e.m32752d();
                return new C0747L8(c1627Ya, 3);
        }
    }
}
