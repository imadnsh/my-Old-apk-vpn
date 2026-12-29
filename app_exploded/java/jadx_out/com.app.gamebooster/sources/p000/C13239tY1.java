package p000;

import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.window.SplashScreenView;
import com.app.gamebooster.MainActivity;

/* renamed from: tY1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13239tY1 extends C11250hJ1 {

    /* renamed from: c */
    public SplashScreenView f57798c;

    @Override // p000.C11250hJ1
    /* renamed from: d */
    public final void mo30026d() {
    }

    @Override // p000.C11250hJ1
    /* renamed from: i */
    public final ViewGroup mo30029i() {
        SplashScreenView splashScreenView = this.f57798c;
        if (splashScreenView != null) {
            return splashScreenView;
        }
        AbstractC10379bz0.m10851d0("platformView");
        throw null;
    }

    @Override // p000.C11250hJ1
    /* renamed from: k */
    public final void mo30031k() {
        MainActivity mainActivity = (MainActivity) this.f46215a;
        SplashScreenView splashScreenView = this.f57798c;
        if (splashScreenView == null) {
            AbstractC10379bz0.m10851d0("platformView");
            throw null;
        }
        splashScreenView.remove();
        if (Build.VERSION.SDK_INT < 33) {
            Resources.Theme theme = mainActivity.getTheme();
            AbstractC10379bz0.m10864p(theme, "activity.theme");
            View decorView = mainActivity.getWindow().getDecorView();
            AbstractC10379bz0.m10864p(decorView, "activity.window.decorView");
            AbstractC0677K8.m4040p(theme, decorView, new TypedValue());
        }
    }
}
