package p000;

import android.view.ViewGroup;

/* renamed from: ST */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1231ST {

    /* renamed from: a */
    public final C1098QT f13901a;

    /* renamed from: b */
    public final float f13902b;

    /* renamed from: c */
    public C1166RT f13903c;

    public C1231ST(S92 s92, DM1 dm1) {
        AbstractC10379bz0.m10865q(s92, "reactContext");
        AbstractC10379bz0.m10865q(dm1, "screen");
        C1098QT c1098qt = new C1098QT(s92, this.f13902b);
        c1098qt.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        c1098qt.setOnClickListener(new ViewOnClickListenerC7924pv(dm1, 3));
        this.f13901a = c1098qt;
        this.f13902b = 0.3f;
    }
}
