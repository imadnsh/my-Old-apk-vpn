package p000;

import android.graphics.Rect;
import android.transition.Transition;

/* renamed from: zd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14227zd0 extends Transition.EpicenterCallback {

    /* renamed from: a */
    public final /* synthetic */ int f61913a;

    /* renamed from: b */
    public final /* synthetic */ Rect f61914b;

    public /* synthetic */ C14227zd0(int i, Rect rect) {
        this.f61913a = i;
        this.f61914b = rect;
    }

    @Override // android.transition.Transition.EpicenterCallback
    public final Rect onGetEpicenter(Transition transition) {
        switch (this.f61913a) {
            case 0:
                return this.f61914b;
            default:
                Rect rect = this.f61914b;
                if (rect == null || rect.isEmpty()) {
                    return null;
                }
                return rect;
        }
    }
}
