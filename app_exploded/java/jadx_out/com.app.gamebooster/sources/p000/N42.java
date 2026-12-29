package p000;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class N42 {

    /* renamed from: c */
    public static final String f9863c = C13996y80.m35990l("SystemJobInfoConverter");

    /* renamed from: a */
    public final ComponentName f9864a;

    /* renamed from: b */
    public final InterfaceC0195Cy f9865b;

    public N42(Context context, C13252td1 c13252td1) {
        this.f9865b = c13252td1;
        this.f9864a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }
}
