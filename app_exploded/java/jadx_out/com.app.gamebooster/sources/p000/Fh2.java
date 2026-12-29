package p000;

import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.UIManagerModule;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Fh2 extends GuardedRunnable {

    /* renamed from: a */
    public final /* synthetic */ int f4480a;

    /* renamed from: b */
    public final /* synthetic */ int f4481b;

    /* renamed from: c */
    public final /* synthetic */ int f4482c;

    /* renamed from: d */
    public final /* synthetic */ UIManagerModule f4483d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fh2(UIManagerModule uIManagerModule, ReactApplicationContext reactApplicationContext, int i, int i2, int i3) {
        super(reactApplicationContext);
        this.f4483d = uIManagerModule;
        this.f4480a = i;
        this.f4481b = i2;
        this.f4482c = i3;
    }

    @Override // com.facebook.react.bridge.GuardedRunnable
    public final void runGuarded() {
        Ch2 ch2;
        Ch2 ch22;
        UIManagerModule uIManagerModule = this.f4483d;
        ch2 = uIManagerModule.mUIImplementation;
        C13390uS1 c13390uS1 = ch2.f2158d;
        int i = this.f4480a;
        InterfaceC10746eC1 m34905a = c13390uS1.m34905a(i);
        if (m34905a == null) {
            AbstractC13498v50.m35073s("ReactNative", "Tried to update non-existent root tag: " + i);
        } else {
            C10909fC1 c10909fC1 = (C10909fC1) m34905a;
            c10909fC1.f44814v = Integer.valueOf(this.f4481b);
            c10909fC1.f44815w = Integer.valueOf(this.f4482c);
        }
        ch22 = uIManagerModule.mUIImplementation;
        ch22.m1365e(-1);
    }
}
