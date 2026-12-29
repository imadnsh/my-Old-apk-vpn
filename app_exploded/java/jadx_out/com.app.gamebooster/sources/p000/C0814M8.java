package p000;

import android.content.Context;
import android.view.View;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: M8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0814M8 implements InterfaceC0966OU {

    /* renamed from: a */
    public final /* synthetic */ int f9186a;

    /* renamed from: b */
    public final /* synthetic */ Object f9187b;

    /* renamed from: c */
    public final /* synthetic */ Object f9188c;

    public /* synthetic */ C0814M8(int i, Object obj, Object obj2) {
        this.f9186a = i;
        this.f9187b = obj;
        this.f9188c = obj2;
    }

    @Override // p000.InterfaceC0966OU
    public final void dispose() {
        int i = this.f9186a;
        Object obj = this.f9188c;
        Object obj2 = this.f9187b;
        switch (i) {
            case 0:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C0878N8) obj);
                break;
            case 1:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C0944O8) obj);
                break;
            case 2:
                ((C11183gv0) obj2).f45918a.m8115k((C10694dv0) obj);
                break;
            case 3:
                ((CM0) obj2).f1817c.m5529k(obj);
                break;
            case 4:
                V31 v31 = (V31) obj2;
                C8959Fr1 c8959Fr1 = (C8959Fr1) v31.getValue();
                if (c8959Fr1 != null) {
                    C8905Er1 c8905Er1 = new C8905Er1(c8959Fr1);
                    InterfaceC13004s31 interfaceC13004s31 = (InterfaceC13004s31) obj;
                    if (interfaceC13004s31 != null) {
                        ((C13167t31) interfaceC13004s31).m34550b(c8905Er1);
                    }
                    v31.setValue(null);
                    break;
                }
                break;
            case 5:
                ((C11716k92) obj2).f50667c.remove((Function1) obj);
                break;
            case 6:
                ((C10645de2) obj2).f43510j.remove((C10645de2) obj);
                break;
            case 7:
                C10645de2 c10645de2 = (C10645de2) obj2;
                Ud2 ud2 = (Ud2) ((Vd2) obj).f16385b.getValue();
                if (ud2 != null) {
                    c10645de2.f43509i.remove(ud2.f15607a);
                    break;
                }
                break;
            case 8:
                ((C10645de2) obj2).f43509i.remove((Zd2) obj);
                break;
            default:
                Xt2 xt2 = (Xt2) obj2;
                View view = (View) obj;
                int i2 = xt2.f18094u - 1;
                xt2.f18094u = i2;
                if (i2 == 0) {
                    WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                    AbstractC12631pn2.m33424m(view, null);
                    AbstractC13935xn2.m35859s(view, null);
                    view.removeOnAttachStateChangeListener(xt2.f18095v);
                    break;
                }
                break;
        }
    }
}
