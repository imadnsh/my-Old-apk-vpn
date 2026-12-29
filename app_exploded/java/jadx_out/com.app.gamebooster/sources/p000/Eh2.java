package p000;

import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.UIManagerModule;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Eh2 extends GuardedRunnable {

    /* renamed from: a */
    public final /* synthetic */ int f3583a;

    /* renamed from: b */
    public final /* synthetic */ Object f3584b;

    /* renamed from: c */
    public final /* synthetic */ UIManagerModule f3585c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Eh2(UIManagerModule uIManagerModule, ReactApplicationContext reactApplicationContext, int i, Object obj) {
        super(reactApplicationContext);
        this.f3585c = uIManagerModule;
        this.f3583a = i;
        this.f3584b = obj;
    }

    @Override // com.facebook.react.bridge.GuardedRunnable
    public final void runGuarded() {
        Ch2 ch2;
        ch2 = this.f3585c.mUIImplementation;
        C13390uS1 c13390uS1 = ch2.f2158d;
        int i = this.f3583a;
        InterfaceC10746eC1 m34905a = c13390uS1.m34905a(i);
        if (m34905a != null) {
            m34905a.mo116b(this.f3584b);
            ch2.m1366f();
        } else {
            AbstractC13498v50.m35073s("ReactNative", "Attempt to set local data for view with unknown tag: " + i);
        }
    }
}
