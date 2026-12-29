package p000;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.window.SplashScreenView;
import com.app.gamebooster.MainActivity;

/* renamed from: mY1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ViewGroupOnHierarchyChangeListenerC12095mY1 implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: a */
    public final /* synthetic */ C12258nY1 f52557a;

    /* renamed from: b */
    public final /* synthetic */ MainActivity f52558b;

    public ViewGroupOnHierarchyChangeListenerC12095mY1(C12258nY1 c12258nY1, MainActivity mainActivity) {
        this.f52557a = c12258nY1;
        this.f52558b = mainActivity;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        WindowInsets build;
        View rootView;
        if (AbstractC9277Lo1.m4518C(view2)) {
            SplashScreenView m4538s = AbstractC9277Lo1.m4538s(view2);
            AbstractC10379bz0.m10865q(m4538s, "child");
            build = BB1.m476m().build();
            AbstractC10379bz0.m10864p(build, "Builder().build()");
            Rect rect = new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
            rootView = m4538s.getRootView();
            this.f52557a.f53310g = (build == rootView.computeSystemWindowInsets(build, rect) && rect.isEmpty()) ? false : true;
            View decorView = this.f52558b.getWindow().getDecorView();
            AbstractC10379bz0.m10863o(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) decorView).setOnHierarchyChangeListener(null);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
    }
}
