package p000;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;

/* renamed from: lf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11950lf0 implements InterfaceC9040He0 {

    /* renamed from: b */
    public static final C11950lf0 f51698b = new C11950lf0(0);

    /* renamed from: c */
    public static final C11950lf0 f51699c = new C11950lf0(1);

    /* renamed from: a */
    public final /* synthetic */ int f51700a;

    public /* synthetic */ C11950lf0(int i) {
        this.f51700a = i;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f51700a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                View view = (View) obj;
                int intValue = ((Number) obj2).intValue();
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                EnumC10453cT0.f22515a.getClass();
                AbstractC8978Ga2.m2701j0(view, C8364wN.m35358C(intValue), (Integer) obj3);
                break;
            case 3:
                View view2 = (View) obj;
                int intValue2 = ((Number) obj2).intValue();
                Float f = (Float) obj3;
                AbstractC10379bz0.m10865q(view2, AdaptyUiEventListener.VIEW);
                AbstractC8978Ga2.m2703k0(view2, (EnumC0252Dp) EnumC0252Dp.f2944g.get(intValue2), f != null ? new C11257hN0(f.floatValue(), EnumC11420iN0.f47086a) : null);
                break;
            default:
                View view3 = (View) obj;
                int intValue3 = ((Number) obj2).intValue();
                Float f2 = (Float) obj3;
                AbstractC10379bz0.m10865q(view3, AdaptyUiEventListener.VIEW);
                AbstractC8978Ga2.m2707m0(view3, (EnumC10453cT0) EnumC10453cT0.f22529o.get(intValue3), Float.valueOf(f2 != null ? f2.floatValue() : Float.NaN));
                break;
        }
        return Ti2.f14964a;
    }
}
