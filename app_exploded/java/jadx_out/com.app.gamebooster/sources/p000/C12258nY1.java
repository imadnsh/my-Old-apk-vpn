package p000;

import android.R;
import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.SplashScreen;
import android.window.SplashScreenView;
import com.app.gamebooster.MainActivity;

/* renamed from: nY1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12258nY1 extends C11569jG0 {

    /* renamed from: g */
    public boolean f53310g;

    /* renamed from: h */
    public final ViewGroupOnHierarchyChangeListenerC12095mY1 f53311h;

    public C12258nY1(MainActivity mainActivity) {
        super(mainActivity);
        this.f53310g = true;
        this.f53311h = new ViewGroupOnHierarchyChangeListenerC12095mY1(this, mainActivity);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [lY1] */
    @Override // p000.C11569jG0
    /* renamed from: D */
    public final void mo31461D(final C12742qU1 c12742qU1) {
        SplashScreen splashScreen;
        splashScreen = ((MainActivity) this.f49897b).getSplashScreen();
        splashScreen.setOnExitAnimationListener(new SplashScreen.OnExitAnimationListener() { // from class: lY1
            @Override // android.window.SplashScreen.OnExitAnimationListener
            public final void onSplashScreenExit(SplashScreenView splashScreenView) {
                C12258nY1 c12258nY1 = C12258nY1.this;
                C12742qU1 c12742qU12 = c12742qU1;
                MainActivity mainActivity = (MainActivity) c12258nY1.f49897b;
                AbstractC10379bz0.m10865q(splashScreenView, "splashScreenView");
                if (Build.VERSION.SDK_INT < 33) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = mainActivity.getTheme();
                    Window window = mainActivity.getWindow();
                    if (theme.resolveAttribute(R.attr.statusBarColor, typedValue, true)) {
                        window.setStatusBarColor(typedValue.data);
                    }
                    if (theme.resolveAttribute(R.attr.navigationBarColor, typedValue, true)) {
                        window.setNavigationBarColor(typedValue.data);
                    }
                    if (theme.resolveAttribute(R.attr.windowDrawsSystemBarBackgrounds, typedValue, true)) {
                        if (typedValue.data != 0) {
                            window.addFlags(Integer.MIN_VALUE);
                        } else {
                            window.clearFlags(Integer.MIN_VALUE);
                        }
                    }
                    View decorView = window.getDecorView();
                    AbstractC10379bz0.m10863o(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) decorView;
                    AbstractC0677K8.m4040p(theme, viewGroup, typedValue);
                    viewGroup.setOnHierarchyChangeListener(null);
                    window.setDecorFitsSystemWindows(c12258nY1.f53310g);
                }
                QU1 qu1 = new QU1(mainActivity);
                C11250hJ1 c11250hJ1 = (C11250hJ1) qu1.f12499a;
                AbstractC10379bz0.m10863o(c11250hJ1, "null cannot be cast to non-null type androidx.core.splashscreen.SplashScreenViewProvider.ViewImpl31");
                ((C13239tY1) c11250hJ1).f57798c = splashScreenView;
                c12742qU12.m33537c(qu1);
            }
        });
    }

    @Override // p000.C11569jG0
    /* renamed from: w */
    public final void mo31474w() {
        MainActivity mainActivity = (MainActivity) this.f49897b;
        Resources.Theme theme = mainActivity.getTheme();
        AbstractC10379bz0.m10864p(theme, "activity.theme");
        m31462E(theme, new TypedValue());
        if (Build.VERSION.SDK_INT < 33) {
            View decorView = mainActivity.getWindow().getDecorView();
            AbstractC10379bz0.m10863o(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) decorView).setOnHierarchyChangeListener(this.f53311h);
        }
    }
}
