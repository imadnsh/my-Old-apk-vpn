package p000;

import android.view.View;

/* renamed from: g52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class ViewOnLayoutChangeListenerC11052g52 implements View.OnLayoutChangeListener {
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        StringBuilder m2533o = GD0.m2533o(i, "BottomNavigationView layout changed {", i2, ", ", "} {");
        m2533o.append(i3 - i);
        m2533o.append(", ");
        m2533o.append(i4 - i2);
        m2533o.append("}");
        AbstractC10379bz0.m10865q(m2533o.toString(), "message");
    }
}
