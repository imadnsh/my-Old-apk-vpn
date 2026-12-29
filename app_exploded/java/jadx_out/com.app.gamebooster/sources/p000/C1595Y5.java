package p000;

import com.adapty.react.AdaptyFlowViewManager;
import com.adapty.react.AdaptyOnboardingViewManager;

/* renamed from: Y5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1595Y5 implements InterfaceC9040He0 {

    /* renamed from: a */
    public final /* synthetic */ int f18232a;

    /* renamed from: b */
    public final /* synthetic */ String f18233b;

    /* renamed from: c */
    public final /* synthetic */ S92 f18234c;

    public /* synthetic */ C1595Y5(String str, S92 s92, int i) {
        this.f18232a = i;
        this.f18233b = str;
        this.f18234c = s92;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Ti2 ti2;
        Ti2 ti22;
        String str = (String) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        switch (this.f18232a) {
            case 0:
                ti2 = AdaptyFlowViewManager.setupView$lambda$2(this.f18233b, this.f18234c, str, str2, str3);
                return ti2;
            default:
                ti22 = AdaptyOnboardingViewManager.setupView$lambda$2(this.f18233b, this.f18234c, str, str2, str3);
                return ti22;
        }
    }
}
