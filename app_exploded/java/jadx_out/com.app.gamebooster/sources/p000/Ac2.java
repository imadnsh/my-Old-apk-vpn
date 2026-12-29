package p000;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Ac2 {

    /* renamed from: a */
    public final Cc2 f367a;

    public Ac2(Cc2 cc2) {
        this.f367a = cc2;
    }

    /* renamed from: a */
    public static final Ac2 m233a(Context context) {
        Cc2 cc2;
        Object obj;
        Object obj2;
        AbstractC10379bz0.m10865q(context, "context");
        int i = Build.VERSION.SDK_INT;
        C0073B5 c0073b5 = C0073B5.f818a;
        if ((i >= 33 ? c0073b5.m444a() : 0) >= 11) {
            Object systemService = context.getSystemService((Class<Object>) AbstractC14050yX0.m36126n());
            AbstractC10379bz0.m10864p(systemService, "context.getSystemService…opicsManager::class.java)");
            cc2 = new C14064yc2(AbstractC14050yX0.m36118f(systemService), 2);
        } else {
            if ((i >= 33 ? c0073b5.m444a() : 0) >= 5) {
                Object systemService2 = context.getSystemService((Class<Object>) AbstractC14050yX0.m36126n());
                AbstractC10379bz0.m10864p(systemService2, "context.getSystemService…opicsManager::class.java)");
                cc2 = new C14064yc2(AbstractC14050yX0.m36118f(systemService2), 4);
            } else {
                if ((i >= 33 ? c0073b5.m444a() : 0) == 4) {
                    Object systemService3 = context.getSystemService((Class<Object>) AbstractC14050yX0.m36126n());
                    AbstractC10379bz0.m10864p(systemService3, "context.getSystemService…opicsManager::class.java)");
                    cc2 = new C14064yc2(AbstractC14050yX0.m36118f(systemService3), 3);
                } else {
                    C0007A5 c0007a5 = C0007A5.f49a;
                    if (((i == 31 || i == 32) ? c0007a5.m80a() : 0) >= 11) {
                        try {
                            obj2 = new C12910rX0(context, 1).invoke(context);
                        } catch (NoClassDefFoundError unused) {
                            StringBuilder sb = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                            int i2 = Build.VERSION.SDK_INT;
                            sb.append((i2 == 31 || i2 == 32) ? c0007a5.m80a() : 0);
                            Log.d("TopicsManager", sb.toString());
                            obj2 = null;
                        }
                        cc2 = (Cc2) obj2;
                    } else {
                        if (((i == 31 || i == 32) ? c0007a5.m80a() : 0) >= 9) {
                            try {
                                obj = new C12910rX0(context, 2).invoke(context);
                            } catch (NoClassDefFoundError unused2) {
                                StringBuilder sb2 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                                int i3 = Build.VERSION.SDK_INT;
                                sb2.append((i3 == 31 || i3 == 32) ? c0007a5.m80a() : 0);
                                Log.d("TopicsManager", sb2.toString());
                                obj = null;
                            }
                            cc2 = (Cc2) obj;
                        } else {
                            cc2 = null;
                        }
                    }
                }
            }
        }
        if (cc2 != null) {
            return new Ac2(cc2);
        }
        return null;
    }

    /* renamed from: b */
    public ListenableFuture m234b(C12608pg0 c12608pg0) {
        AbstractC10379bz0.m10865q(c12608pg0, "request");
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        return AbstractC11188gw2.m29904h(AbstractC13263th0.m34710c(AbstractC1676ZI.m8923b(AbstractC11925lV0.f51611a), new C14226zc2(this, c12608pg0, null)));
    }
}
