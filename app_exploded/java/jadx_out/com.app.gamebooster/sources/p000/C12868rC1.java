package p000;

import android.view.View;
import com.facebook.yoga.YogaNodeJNIBase;

/* renamed from: rC1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12868rC1 extends YJ0 implements InterfaceC10209aw2 {

    /* renamed from: A */
    public int f56000A;

    /* renamed from: B */
    public boolean f56001B;

    /* renamed from: z */
    public int f56002z;

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    @Override // p000.InterfaceC10209aw2
    /* renamed from: g */
    public final long mo118g(YogaNodeJNIBase yogaNodeJNIBase, float f, EnumC10372bw2 enumC10372bw2, float f2, EnumC10372bw2 enumC10372bw22) {
        if (!this.f56001B) {
            S92 s92 = this.f44796d;
            R81.m6236m(s92);
            C12376oC1 c12376oC1 = new C12376oC1(s92);
            c12376oC1.setShowText(false);
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            c12376oC1.measure(makeMeasureSpec, makeMeasureSpec);
            this.f56002z = c12376oC1.getMeasuredWidth();
            this.f56000A = c12376oC1.getMeasuredHeight();
            this.f56001B = true;
        }
        return AbstractC11330hp2.m30129b(this.f56002z, this.f56000A);
    }
}
