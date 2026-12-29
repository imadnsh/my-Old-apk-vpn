package p000;

import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.uimanager.UIManagerModule;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class GB1 extends GuardedRunnable {

    /* renamed from: a */
    public final /* synthetic */ HB1 f4822a;

    /* renamed from: b */
    public final /* synthetic */ C9670Sw0 f4823b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GB1(HB1 hb1, C9670Sw0 c9670Sw0, S92 s92) {
        super(s92);
        this.f4822a = hb1;
        this.f4823b = c9670Sw0;
    }

    @Override // com.facebook.react.bridge.GuardedRunnable
    public final void runGuarded() {
        HB1 hb1 = this.f4822a;
        UIManagerModule uIManagerModule = (UIManagerModule) hb1.getReactContext().f13719a.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            int id = hb1.getId();
            C9670Sw0 c9670Sw0 = this.f4823b;
            uIManagerModule.updateInsetsPadding(id, c9670Sw0.f14253b, c9670Sw0.f14252a, c9670Sw0.f14255d, c9670Sw0.f14254c);
        }
    }
}
