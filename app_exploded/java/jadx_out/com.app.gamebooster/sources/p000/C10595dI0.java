package p000;

import android.app.Application;
import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: dI0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C10595dI0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f43303a;

    /* renamed from: b */
    public final /* synthetic */ Context f43304b;

    public /* synthetic */ C10595dI0(Context context, int i) {
        this.f43303a = i;
        this.f43304b = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f43303a) {
            case 0:
                C12017m11 c12017m11 = (C12017m11) obj;
                AbstractC10379bz0.m10865q(c12017m11, "$this$module");
                final Context context = this.f43304b;
                if (context instanceof Application) {
                    final int i = 0;
                    Function2 function2 = new Function2() { // from class: eI0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            C13052sM1 c13052sM1 = (C13052sM1) obj2;
                            C13765wl1 c13765wl1 = (C13765wl1) obj3;
                            switch (i) {
                                case 0:
                                    AbstractC10379bz0.m10865q(c13052sM1, "$this$single");
                                    AbstractC10379bz0.m10865q(c13765wl1, "it");
                                    return (Application) context;
                                default:
                                    AbstractC10379bz0.m10865q(c13052sM1, "$this$single");
                                    AbstractC10379bz0.m10865q(c13765wl1, "it");
                                    return context;
                            }
                        }
                    };
                    C13325u12 c13325u12 = C1320Ts.f15036i;
                    EnumC10266bH0 enumC10266bH0 = EnumC10266bH0.f21730a;
                    JF1 jf1 = IF1.f6249a;
                    C8459xn c8459xn = new C8459xn(c13325u12, jf1.mo3768b(Application.class), null, function2, enumC10266bH0);
                    PU1 pu1 = new PU1(c8459xn);
                    c12017m11.m32351a(pu1);
                    XD0 mo3768b = jf1.mo3768b(Context.class);
                    c8459xn.f60603f = AbstractC8207tz.m34811g1((Collection) c8459xn.f60603f, mo3768b);
                    String str = YD0.m8480a(mo3768b) + "::" + c13325u12;
                    AbstractC10379bz0.m10864p(str, "toString(...)");
                    c12017m11.f52027c.put(str, pu1);
                } else {
                    final int i2 = 1;
                    c12017m11.m32351a(new PU1(new C8459xn(C1320Ts.f15036i, IF1.f6249a.mo3768b(Context.class), null, new Function2() { // from class: eI0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            C13052sM1 c13052sM1 = (C13052sM1) obj2;
                            C13765wl1 c13765wl1 = (C13765wl1) obj3;
                            switch (i2) {
                                case 0:
                                    AbstractC10379bz0.m10865q(c13052sM1, "$this$single");
                                    AbstractC10379bz0.m10865q(c13765wl1, "it");
                                    return (Application) context;
                                default:
                                    AbstractC10379bz0.m10865q(c13052sM1, "$this$single");
                                    AbstractC10379bz0.m10865q(c13765wl1, "it");
                                    return context;
                            }
                        }
                    }, EnumC10266bH0.f21730a)));
                }
                return Ti2.f14964a;
            default:
                AbstractC10379bz0.m10865q((Context) obj, "it");
                ImageView imageView = new ImageView(this.f43304b);
                imageView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                return imageView;
        }
    }
}
