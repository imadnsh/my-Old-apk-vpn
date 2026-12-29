package p000;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import kotlin.jvm.functions.Function2;

/* renamed from: Cs */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0189Cs implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f2247a;

    /* renamed from: b */
    public final /* synthetic */ int f2248b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC9040He0 f2249c;

    public /* synthetic */ C0189Cs(InterfaceC9040He0 interfaceC9040He0, int i, int i2) {
        this.f2247a = i2;
        this.f2249c = interfaceC9040He0;
        this.f2248b = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2247a) {
            case 0:
                View view = (View) obj;
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                ((C11950lf0) this.f2249c).invoke(view, Integer.valueOf(this.f2248b), obj2);
                break;
            default:
                View view2 = (View) obj;
                AbstractC10379bz0.m10865q(view2, AdaptyUiEventListener.VIEW);
                ((C11950lf0) this.f2249c).invoke(view2, Integer.valueOf(this.f2248b), obj2);
                break;
        }
        return Ti2.f14964a;
    }
}
