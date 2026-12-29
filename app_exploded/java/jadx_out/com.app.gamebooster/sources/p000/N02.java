package p000;

import android.app.Activity;
import android.view.Window;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.views.view.WindowUtilKt;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class N02 extends GuardedRunnable {

    /* renamed from: a */
    public final /* synthetic */ Activity f9830a;

    /* renamed from: b */
    public final /* synthetic */ boolean f9831b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N02(Activity activity, boolean z, ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.f9830a = activity;
        this.f9831b = z;
        AbstractC10379bz0.m10862n(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.GuardedRunnable
    public final void runGuarded() {
        Window window = this.f9830a.getWindow();
        if (window != null) {
            WindowUtilKt.setStatusBarTranslucency(window, this.f9831b);
        }
    }
}
