package p000;

import android.view.View;
import android.view.ViewParent;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.google.android.material.sidesheet.SideSheetBehavior;
import io.sentry.instrumentation.file.C7207e;
import io.sentry.instrumentation.file.InterfaceC7203a;
import java.lang.ref.WeakReference;

/* renamed from: bl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C10338bl1 implements Co2, InterfaceC8000r3, ListenerSet.Event, InterfaceC7203a {

    /* renamed from: a */
    public final /* synthetic */ int f22023a;

    /* renamed from: b */
    public final /* synthetic */ int f22024b;

    /* renamed from: c */
    public final /* synthetic */ Object f22025c;

    public /* synthetic */ C10338bl1(int i, Go2 go2) {
        this.f22023a = 0;
        this.f22024b = i;
        this.f22025c = go2;
    }

    @Override // io.sentry.instrumentation.file.InterfaceC7203a
    public Object call() {
        C7207e c7207e = (C7207e) this.f22025c;
        c7207e.f48797a.write(this.f22024b);
        return 1;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f22023a) {
            case 2:
                ((Player.Listener) obj).onMediaItemTransition((MediaItem) this.f22025c, this.f22024b);
                break;
            default:
                SimpleBasePlayer.lambda$updateStateAndInformListeners$32((SimpleBasePlayer.State) this.f22025c, this.f22024b, (Player.Listener) obj);
                break;
        }
    }

    @Override // p000.InterfaceC8000r3
    /* renamed from: n */
    public boolean mo2634n(View view) {
        SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f22025c;
        int i = this.f22024b;
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4595l(i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally.", new StringBuilder("STATE_")));
        }
        WeakReference weakReference = sideSheetBehavior.f27158p;
        if (weakReference == null || weakReference.get() == null) {
            sideSheetBehavior.m16448s(i);
            return true;
        }
        View view2 = (View) sideSheetBehavior.f27158p.get();
        RunnableC0042Ae runnableC0042Ae = new RunnableC0042Ae(sideSheetBehavior, i, 13);
        ViewParent parent = view2.getParent();
        if (parent != null && parent.isLayoutRequested() && view2.isAttachedToWindow()) {
            view2.post(runnableC0042Ae);
            return true;
        }
        runnableC0042Ae.run();
        return true;
    }

    public /* synthetic */ C10338bl1(Object obj, int i, int i2) {
        this.f22023a = i2;
        this.f22025c = obj;
        this.f22024b = i;
    }
}
