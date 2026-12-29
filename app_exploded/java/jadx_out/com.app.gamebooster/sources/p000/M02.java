package p000;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.Window;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.ReactApplicationContext;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class M02 extends GuardedRunnable {

    /* renamed from: a */
    public final /* synthetic */ Activity f9104a;

    /* renamed from: b */
    public final /* synthetic */ boolean f9105b;

    /* renamed from: c */
    public final /* synthetic */ int f9106c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M02(Activity activity, boolean z, int i, ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.f9104a = activity;
        this.f9105b = z;
        this.f9106c = i;
        AbstractC10379bz0.m10862n(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.GuardedRunnable
    public final void runGuarded() {
        Activity activity = this.f9104a;
        Window window = activity.getWindow();
        if (window == null) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        boolean z = this.f9105b;
        int i = this.f9106c;
        if (!z) {
            window.setStatusBarColor(i);
            return;
        }
        ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(window.getStatusBarColor()), Integer.valueOf(i));
        ofObject.addUpdateListener(new C1551XP(activity, 6));
        ofObject.setDuration(300L).setStartDelay(0L);
        ofObject.start();
    }
}
