package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.glance.appwidget.UnmanagedSessionReceiver;
import com.facebook.react.runtime.internal.bolts.ExecutorException;
import com.google.android.gms.tasks.OnFailureListener;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* renamed from: a91, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10084a91 implements InterfaceC8853Ds1, InterfaceC8091sH, YH1, InterfaceC13170t41, InterfaceC0968OW, OnFailureListener {

    /* renamed from: a */
    public static C10084a91 f19859a;

    /* renamed from: c */
    public static final void m9218c(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        AbstractC10379bz0.m10862n(velocityTracker);
        velocityTracker.addMovement(motionEvent);
        motionEvent.offsetLocation(-rawX, -rawY);
    }

    /* renamed from: d */
    public static final void m9219d(C13340u62 c13340u62, InterfaceC8425xF interfaceC8425xF, C12851r62 c12851r62, Executor executor) {
        C12851r62 c12851r622 = C12851r62.f55951g;
        try {
            executor.execute(new RunnableC12688q62(interfaceC8425xF, c12851r62, c13340u62, 1));
        } catch (Exception e) {
            c13340u62.m34851d(new ExecutorException(e));
        }
    }

    /* renamed from: g */
    public static C12851r62 m9220g(Callable callable, Executor executor) {
        AbstractC10379bz0.m10865q(executor, "executor");
        C13340u62 c13340u62 = new C13340u62();
        try {
            executor.execute(new QI1(19, callable, c13340u62));
        } catch (Exception e) {
            c13340u62.m34851d(new ExecutorException(e));
        }
        return (C12851r62) c13340u62.f58202a;
    }

    /* renamed from: i */
    public static C12851r62 m9221i(Exception exc) {
        C12851r62 c12851r62 = new C12851r62();
        synchronized (c12851r62.f55955a) {
            if (c12851r62.f55956b) {
                throw new IllegalStateException("Cannot set the error on a completed task.");
            }
            c12851r62.f55956b = true;
            c12851r62.f55959e = exc;
            c12851r62.f55955a.notifyAll();
            c12851r62.m33768h();
            return c12851r62;
        }
    }

    /* renamed from: k */
    public static C12851r62 m9222k(Object obj) {
        if (obj == null) {
            C12851r62 c12851r62 = C12851r62.f55951g;
            AbstractC10379bz0.m10863o(c12851r62, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<TResult of com.facebook.react.runtime.internal.bolts.Task.Companion.forResult>");
            return c12851r62;
        }
        if (obj instanceof Boolean) {
            C12851r62 c12851r622 = ((Boolean) obj).booleanValue() ? C12851r62.f55952h : C12851r62.f55953i;
            AbstractC10379bz0.m10863o(c12851r622, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<TResult of com.facebook.react.runtime.internal.bolts.Task.Companion.forResult>");
            return c12851r622;
        }
        C12851r62 c12851r623 = new C12851r62();
        if (c12851r623.m33770j(obj)) {
            return c12851r623;
        }
        throw new IllegalStateException("Cannot set the result of a completed task.");
    }

    /* renamed from: l */
    public static C10084a91 m9223l() {
        if (f19859a == null) {
            f19859a = new C10084a91();
        }
        return f19859a;
    }

    /* renamed from: m */
    public static void m9224m(int i) {
        synchronized (UnmanagedSessionReceiver.f21093a) {
            if (UnmanagedSessionReceiver.f21094b.get(Integer.valueOf(i)) != null) {
                throw new ClassCastException();
            }
        }
    }

    @Override // p000.YH1
    /* renamed from: a */
    public void mo836a(Object obj) {
        ((Bitmap) obj).recycle();
    }

    @Override // p000.InterfaceC0968OW
    /* renamed from: b */
    public Drawable mo3179b(InterfaceC1458Vy interfaceC1458Vy) {
        Drawable drawable;
        Drawable.ConstantState constantState;
        InterfaceC1720Zy interfaceC1720Zy = interfaceC1458Vy instanceof InterfaceC1720Zy ? (InterfaceC1720Zy) interfaceC1458Vy : null;
        if (interfaceC1720Zy == null || (drawable = ((C0157CN) interfaceC1720Zy).f1823d) == null || (constantState = drawable.getConstantState()) == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    @Override // p000.InterfaceC8853Ds1
    /* renamed from: e */
    public void mo1666e() {
    }

    @Override // p000.InterfaceC8853Ds1
    /* renamed from: f */
    public void mo1667f(int i, Object obj) {
    }

    @Override // p000.InterfaceC13170t41
    public String getEventName() {
        return "topNativeDismissPrevented";
    }

    @Override // p000.InterfaceC13170t41
    /* renamed from: h */
    public String mo7068h() {
        return "onNativeDismissPrevented";
    }

    @Override // p000.InterfaceC0968OW
    /* renamed from: j */
    public boolean mo3181j(InterfaceC1458Vy interfaceC1458Vy) {
        return interfaceC1458Vy instanceof InterfaceC1720Zy;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        EDebug.m27038l("@ GeofenceHelper::registerGeofence::onFailure");
        EDebug.m27040l(exc);
    }
}
