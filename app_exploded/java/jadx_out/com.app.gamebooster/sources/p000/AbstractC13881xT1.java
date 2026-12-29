package p000;

import android.content.Context;
import java.util.LinkedHashSet;

/* renamed from: xT1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13881xT1 {

    /* renamed from: a */
    public static final LinkedHashSet f60398a = new LinkedHashSet();

    /* renamed from: a */
    public static C13392uT1 m35752a(Context context, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "sharedPreferencesName");
        LinkedHashSet linkedHashSet = f60398a;
        AbstractC10379bz0.m10865q(linkedHashSet, "keysToMigrate");
        return new C13392uT1(context, str, AbstractC14043yT1.f61167a, new C13718wT1(linkedHashSet, null), new C13555vT1(3, null));
    }
}
