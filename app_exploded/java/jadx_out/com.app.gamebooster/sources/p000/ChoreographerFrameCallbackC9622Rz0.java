package p000;

import android.view.Choreographer;
import android.view.MotionEvent;
import com.facebook.react.uimanager.events.EventDispatcher;

/* renamed from: Rz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ChoreographerFrameCallbackC9622Rz0 implements Choreographer.FrameCallback {

    /* renamed from: a */
    public final /* synthetic */ MotionEvent f13566a;

    /* renamed from: b */
    public final /* synthetic */ EventDispatcher f13567b;

    /* renamed from: c */
    public final /* synthetic */ boolean f13568c;

    /* renamed from: d */
    public final /* synthetic */ C9676Sz0 f13569d;

    public ChoreographerFrameCallbackC9622Rz0(C9676Sz0 c9676Sz0, MotionEvent motionEvent, EventDispatcher eventDispatcher, boolean z) {
        this.f13569d = c9676Sz0;
        this.f13566a = motionEvent;
        this.f13567b = eventDispatcher;
        this.f13568c = z;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.f13569d.f14291i != this.f13566a.getEventTime()) {
            this.f13569d.m6890d(this.f13566a, this.f13567b, this.f13568c);
        }
        this.f13569d.f14292j = true;
    }
}
