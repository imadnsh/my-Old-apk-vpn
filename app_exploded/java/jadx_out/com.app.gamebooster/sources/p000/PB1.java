package p000;

import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class PB1 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f11404a;

    /* renamed from: b */
    public final /* synthetic */ ZC1 f11405b;

    public /* synthetic */ PB1(ZC1 zc1, int i) {
        this.f11404a = i;
        this.f11405b = zc1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WeakReference weakReference = (WeakReference) obj;
        switch (this.f11404a) {
            case 0:
                return Boolean.valueOf(weakReference.get() == null || AbstractC10379bz0.m10859k(weakReference.get(), this.f11405b));
            default:
                return Boolean.valueOf(weakReference.get() == null || AbstractC10379bz0.m10859k(weakReference.get(), this.f11405b));
        }
    }
}
