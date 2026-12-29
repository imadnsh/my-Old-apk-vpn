package p000;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.BaseJavaModule;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* renamed from: Bs */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0122Bs implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f1330a;

    /* renamed from: b */
    public final Object f1331b;

    /* renamed from: c */
    public final Object f1332c;

    public /* synthetic */ C0122Bs(int i, Object obj, Object obj2) {
        this.f1330a = i;
        this.f1331b = obj;
        this.f1332c = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1330a) {
            case 0:
                View view = (View) obj;
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                ((C11950lf0) this.f1331b).invoke(view, this.f1332c, obj2);
                return Ti2.f14964a;
            case 1:
                return Boolean.valueOf(AbstractC10379bz0.m10859k((InterfaceC7602lM) obj, (InterfaceC7564kt) this.f1331b) && AbstractC10379bz0.m10859k((InterfaceC7602lM) obj2, (InterfaceC7564kt) this.f1332c));
            default:
                Object obj3 = (InterfaceC11830kt1) obj2;
                AbstractC10379bz0.m10865q((Object[]) obj, "<unused var>");
                AbstractC10379bz0.m10865q(obj3, BaseJavaModule.METHOD_TYPE_PROMISE);
                String str = (String) obj3;
                Iterator it = ((C1585Xw) this.f1331b).f18124j.iterator();
                while (it.hasNext()) {
                    ((C20) it.next()).m996a((B20) this.f1332c, str);
                }
                return Ti2.f14964a;
        }
    }
}
