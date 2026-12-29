package p000;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.activity.ComponentActivity;

/* renamed from: gB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ViewTreeObserverOnDrawListenerC6612gB implements InterfaceExecutorC6547fB, ViewTreeObserver.OnDrawListener, Runnable {

    /* renamed from: a */
    public final long f45412a = SystemClock.uptimeMillis() + 10000;

    /* renamed from: b */
    public Runnable f45413b;

    /* renamed from: c */
    public boolean f45414c;

    /* renamed from: d */
    public final /* synthetic */ ComponentActivity f45415d;

    public ViewTreeObserverOnDrawListenerC6612gB(ComponentActivity componentActivity) {
        this.f45415d = componentActivity;
    }

    /* renamed from: a */
    public final void m29741a(View view) {
        if (this.f45414c) {
            return;
        }
        this.f45414c = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "runnable");
        this.f45413b = runnable;
        View decorView = this.f45415d.getWindow().getDecorView();
        AbstractC10379bz0.m10864p(decorView, "window.decorView");
        if (!this.f45414c) {
            decorView.postOnAnimation(new RunnableC7512k5(this, 16));
        } else if (AbstractC10379bz0.m10859k(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        Runnable runnable = this.f45413b;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f45412a) {
                this.f45414c = false;
                this.f45415d.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f45413b = null;
        C13091se0 fullyDrawnReporter = this.f45415d.getFullyDrawnReporter();
        synchronized (fullyDrawnReporter.f57114b) {
            z = fullyDrawnReporter.f57115c;
        }
        if (z) {
            this.f45414c = false;
            this.f45415d.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f45415d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
