package p000;

import android.view.View;
import android.view.WindowInsets;
import com.facebook.react.views.view.WindowUtilKt;
import com.ironsource.C3373Ee;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;

/* renamed from: iZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class ViewOnApplyWindowInsetsListenerC6767iZ implements View.OnApplyWindowInsetsListener {

    /* renamed from: a */
    public final /* synthetic */ int f47174a;

    public /* synthetic */ ViewOnApplyWindowInsetsListenerC6767iZ(int i) {
        this.f47174a = i;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        WindowInsets m18233a;
        WindowInsets m22985a;
        WindowInsets statusBarTranslucency$lambda$0;
        switch (this.f47174a) {
            case 0:
                m18233a = C3373Ee.m18233a(view, windowInsets);
                return m18233a;
            case 1:
                m22985a = TestSuiteActivity.m22985a(view, windowInsets);
                return m22985a;
            default:
                statusBarTranslucency$lambda$0 = WindowUtilKt.setStatusBarTranslucency$lambda$0(view, windowInsets);
                return statusBarTranslucency$lambda$0;
        }
    }
}
