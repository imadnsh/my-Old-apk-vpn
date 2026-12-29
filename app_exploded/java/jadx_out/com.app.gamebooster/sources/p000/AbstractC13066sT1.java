package p000;

import android.content.Context;

/* renamed from: sT1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC13066sT1 {
    /* renamed from: a */
    public static final boolean m34239a(Context context, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "name");
        return context.deleteSharedPreferences(str);
    }
}
