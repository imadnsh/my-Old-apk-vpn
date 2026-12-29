package p000;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: dX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ViewOnApplyWindowInsetsListenerC6438dX implements View.OnApplyWindowInsetsListener {
    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        AbstractC7541kX abstractC7541kX = (AbstractC7541kX) view;
        boolean z = false;
        boolean z2 = windowInsets.getSystemWindowInsetTop() > 0;
        abstractC7541kX.f50927x = windowInsets;
        abstractC7541kX.f50928y = z2;
        if (!z2 && abstractC7541kX.getBackground() == null) {
            z = true;
        }
        abstractC7541kX.setWillNotDraw(z);
        abstractC7541kX.requestLayout();
        return windowInsets.consumeSystemWindowInsets();
    }
}
