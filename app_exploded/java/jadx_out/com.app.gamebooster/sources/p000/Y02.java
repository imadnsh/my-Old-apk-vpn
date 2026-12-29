package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.android.gms.tasks.Task;
import expo.modules.kotlin.exception.Exceptions$ReactContextLost;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Y02 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f18195a;

    /* renamed from: b */
    public final /* synthetic */ Z02 f18196b;

    public /* synthetic */ Y02(Z02 z02, int i) {
        this.f18195a = i;
        this.f18196b = z02;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ReactApplicationContext m30095b;
        switch (this.f18195a) {
            case 0:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                boolean z = false;
                try {
                    m30095b = this.f18196b.m32571b().m30095b();
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (m30095b == null) {
                    throw new Exceptions$ReactContextLost();
                }
                m30095b.getPackageManager().getPackageInfo("com.android.vending", 0);
                z = true;
                return Boolean.valueOf(z);
            default:
                Object[] objArr = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr, "<destruct>");
                InterfaceC11830kt1 interfaceC11830kt1 = (InterfaceC11830kt1) objArr[0];
                Z02 z02 = this.f18196b;
                Context m30095b2 = z02.m32571b().m30095b();
                if (m30095b2 == null) {
                    throw new Exceptions$ReactContextLost();
                }
                Context applicationContext = m30095b2.getApplicationContext();
                if (applicationContext != null) {
                    m30095b2 = applicationContext;
                }
                HU1 hu1 = new HU1(new C10910fC2(m30095b2));
                Task m3211n = hu1.m3211n();
                AbstractC10379bz0.m10864p(m3211n, "requestReviewFlow(...)");
                m3211n.addOnCompleteListener(new C1531X5(interfaceC11830kt1, hu1, z02, 14));
                return Ti2.f14964a;
        }
    }
}
