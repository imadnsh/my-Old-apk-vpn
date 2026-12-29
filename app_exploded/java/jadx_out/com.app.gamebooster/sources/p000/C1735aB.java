package p000;

import android.window.OnBackInvokedDispatcher;
import androidx.activity.ComponentActivity;

/* renamed from: aB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C1735aB implements PN0 {

    /* renamed from: a */
    public final /* synthetic */ int f19874a;

    /* renamed from: b */
    public final /* synthetic */ Object f19875b;

    /* renamed from: c */
    public final /* synthetic */ Object f19876c;

    public /* synthetic */ C1735aB(int i, Object obj, Object obj2) {
        this.f19874a = i;
        this.f19875b = obj;
        this.f19876c = obj2;
    }

    @Override // p000.PN0
    public final void onStateChanged(XN0 xn0, EN0 en0) {
        int i = this.f19874a;
        Object obj = this.f19876c;
        Object obj2 = this.f19875b;
        switch (i) {
            case 0:
                C9741Ud1 c9741Ud1 = (C9741Ud1) obj2;
                ComponentActivity componentActivity = (ComponentActivity) obj;
                int i2 = ComponentActivity.f20382a;
                AbstractC10379bz0.m10865q(c9741Ud1, "$dispatcher");
                if (en0 == EN0.ON_CREATE) {
                    OnBackInvokedDispatcher m10615a = C1935bB.f21693a.m10615a(componentActivity);
                    AbstractC10379bz0.m10865q(m10615a, "invoker");
                    c9741Ud1.f15604e = m10615a;
                    c9741Ud1.m7373e(c9741Ud1.f15606g);
                    break;
                }
                break;
            default:
                C13240tZ0 c13240tZ0 = (C13240tZ0) obj2;
                JZ0 jz0 = (JZ0) obj;
                c13240tZ0.getClass();
                if (en0 == EN0.ON_DESTROY) {
                    c13240tZ0.m34653b(jz0);
                    break;
                }
                break;
        }
    }
}
