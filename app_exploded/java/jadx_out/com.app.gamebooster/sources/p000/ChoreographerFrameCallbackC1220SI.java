package p000;

import android.view.Choreographer;
import android.view.View;
import com.facebook.react.modules.core.JavaTimerManager;

/* renamed from: SI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ChoreographerFrameCallbackC1220SI implements Choreographer.FrameCallback {

    /* renamed from: a */
    public final /* synthetic */ int f13772a;

    /* renamed from: b */
    public final /* synthetic */ Object f13773b;

    public /* synthetic */ ChoreographerFrameCallbackC1220SI(Object obj, int i) {
        this.f13772a = i;
        this.f13773b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.f13772a) {
            case 0:
                C1283TI c1283ti = (C1283TI) this.f13773b;
                c1283ti.f14617d0 = false;
                c1283ti.measure(View.MeasureSpec.makeMeasureSpec(c1283ti.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(c1283ti.getHeight(), Integer.MIN_VALUE));
                c1283ti.layout(c1283ti.getLeft(), c1283ti.getTop(), c1283ti.getRight(), c1283ti.getBottom());
                break;
            case 1:
                if (!((JavaTimerManager) this.f13773b).f26793h.get() || ((JavaTimerManager) this.f13773b).f26794i.get()) {
                    GA0 ga0 = ((JavaTimerManager) this.f13773b).f26797l;
                    if (ga0 != null) {
                        ga0.f4813b = true;
                    }
                    JavaTimerManager javaTimerManager = (JavaTimerManager) this.f13773b;
                    GA0 ga02 = new GA0(javaTimerManager, j);
                    javaTimerManager.f26797l = ga02;
                    javaTimerManager.f26786a.runOnJSQueueThread(ga02);
                    ((JavaTimerManager) this.f13773b).f26788c.m8776b(EnumC9945Xy1.f18158e, this);
                    break;
                }
                break;
            default:
                HM1 hm1 = (HM1) this.f13773b;
                hm1.f5674e = false;
                hm1.measure(View.MeasureSpec.makeMeasureSpec(hm1.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(hm1.getHeight(), 1073741824));
                hm1.layout(hm1.getLeft(), hm1.getTop(), hm1.getRight(), hm1.getBottom());
                break;
        }
    }
}
