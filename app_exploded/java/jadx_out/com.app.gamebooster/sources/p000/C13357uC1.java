package p000;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;

/* renamed from: uC1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13357uC1 implements InterfaceC6483eF, IN1, IP1 {

    /* renamed from: a */
    public final C13155sz1 f58278a;

    /* renamed from: b */
    public final EventDispatcher f58279b;

    /* renamed from: c */
    public final int f58280c;

    /* renamed from: d */
    public int f58281d;

    /* renamed from: e */
    public int f58282e;

    public C13357uC1(C13155sz1 c13155sz1, int i) {
        switch (i) {
            case 1:
                this.f58278a = c13155sz1;
                ReactContext m4347C = LV1.m4347C(c13155sz1);
                this.f58279b = LV1.m4412z(m4347C, c13155sz1.getId());
                this.f58280c = LV1.m4349E(m4347C);
                break;
            case 2:
                this.f58278a = c13155sz1;
                ReactContext m4347C2 = LV1.m4347C(c13155sz1);
                this.f58279b = LV1.m4412z(m4347C2, c13155sz1.getId());
                this.f58280c = LV1.m4349E(m4347C2);
                break;
            default:
                this.f58278a = c13155sz1;
                ReactContext m4347C3 = LV1.m4347C(c13155sz1);
                this.f58279b = LV1.m4412z(m4347C3, c13155sz1.getId());
                this.f58280c = LV1.m4349E(m4347C3);
                break;
        }
    }

    /* renamed from: a */
    public void m34854a(int i, int i2) {
        double d = i;
        double d2 = i2;
        int min = (int) Math.min(d, d2);
        int max = (int) Math.max(d, d2);
        if (this.f58281d == min && this.f58282e == max) {
            return;
        }
        EventDispatcher eventDispatcher = this.f58279b;
        if (eventDispatcher != null) {
            eventDispatcher.mo85g(new C6420dF(this.f58280c, this.f58278a.getId(), min, max, 1));
        }
        this.f58281d = min;
        this.f58282e = max;
    }
}
