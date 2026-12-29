package p000;

import android.view.Choreographer;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.Iterator;

/* renamed from: e20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ChoreographerFrameCallbackC10715e20 implements Choreographer.FrameCallback {

    /* renamed from: a */
    public final /* synthetic */ int f43765a;

    /* renamed from: b */
    public volatile boolean f43766b;

    /* renamed from: c */
    public boolean f43767c;

    /* renamed from: d */
    public final /* synthetic */ Object f43768d;

    public /* synthetic */ ChoreographerFrameCallbackC10715e20(Object obj, int i) {
        this.f43765a = i;
        this.f43768d = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.f43765a) {
            case 0:
                UiThreadUtil.assertOnUiThread();
                if (this.f43767c) {
                    this.f43766b = false;
                } else {
                    C9999Yy1 c9999Yy1 = C9999Yy1.f18936f;
                    if (c9999Yy1 == null) {
                        throw new IllegalStateException("ReactChoreographer needs to be initialized.");
                    }
                    c9999Yy1.m8776b(EnumC9945Xy1.f18157d, ((C10878f20) this.f43768d).f44589j);
                }
                AbstractC13263th0.m34717h("ScheduleDispatchFrameCallback");
                try {
                    C10878f20.m29278a((C10878f20) this.f43768d);
                    if (!((C10878f20) this.f43768d).f44595p) {
                        ((C10878f20) this.f43768d).f44595p = true;
                        AbstractC13263th0.m34716g("ScheduleDispatchFrameCallback", ((C10878f20) this.f43768d).f44590k.get());
                        C10878f20 c10878f20 = (C10878f20) this.f43768d;
                        c10878f20.f44580a.runOnJSQueueThread(c10878f20.f44585f);
                    }
                    return;
                } finally {
                }
            default:
                UiThreadUtil.assertOnUiThread();
                if (this.f43767c) {
                    this.f43766b = false;
                } else {
                    C9999Yy1 c9999Yy12 = C9999Yy1.f18936f;
                    if (c9999Yy12 == null) {
                        throw new IllegalStateException("ReactChoreographer needs to be initialized.");
                    }
                    c9999Yy12.m8776b(EnumC9945Xy1.f18157d, ((A50) this.f43768d).f55e);
                }
                AbstractC13263th0.m34717h("BatchEventDispatchedListeners");
                try {
                    Iterator it = ((A50) this.f43768d).f54d.iterator();
                    AbstractC10379bz0.m10864p(it, "iterator(...)");
                    while (it.hasNext()) {
                        ((InterfaceC7837on) it.next()).onBatchEventDispatched();
                    }
                    return;
                } finally {
                }
        }
    }
}
