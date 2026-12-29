package p000;

import android.graphics.Point;
import com.facebook.yoga.YogaNative;

/* renamed from: Mh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9317Mh1 extends YJ0 {
    @Override // p000.C10909fC1, p000.InterfaceC10746eC1
    /* renamed from: i */
    public final void mo4762h(C10909fC1 c10909fC1, int i) {
        super.mo4762h(c10909fC1, i);
        S92 s92 = this.f44796d;
        R81.m6236m(s92);
        Point m3479d0 = IK1.m3479d0(s92);
        YogaNative.jni_YGNodeStyleSetWidthJNI(c10909fC1.f44813u.f26898f, m3479d0.x);
        YogaNative.jni_YGNodeStyleSetHeightJNI(c10909fC1.f44813u.f26898f, m3479d0.y);
    }
}
