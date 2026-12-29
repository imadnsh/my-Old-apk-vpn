package p000;

import android.content.Context;
import android.util.TypedValue;

/* renamed from: pZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7898pZ {

    /* renamed from: f */
    public static final int f54879f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a */
    public final boolean f54880a;

    /* renamed from: b */
    public final int f54881b;

    /* renamed from: c */
    public final int f54882c;

    /* renamed from: d */
    public final int f54883d;

    /* renamed from: e */
    public final float f54884e;

    public C7898pZ(Context context) {
        boolean m4029h0 = AbstractC0677K8.m4029h0(context, 2130969077, false);
        TypedValue m4026f0 = AbstractC0677K8.m4026f0(2130969076, context);
        Integer valueOf = m4026f0 != null ? Integer.valueOf(LV1.m4369Y(context, m4026f0)) : null;
        int intValue = valueOf != null ? valueOf.intValue() : 0;
        TypedValue m4026f02 = AbstractC0677K8.m4026f0(2130969075, context);
        Integer valueOf2 = m4026f02 != null ? Integer.valueOf(LV1.m4369Y(context, m4026f02)) : null;
        int intValue2 = valueOf2 != null ? valueOf2.intValue() : 0;
        TypedValue m4026f03 = AbstractC0677K8.m4026f0(2130968922, context);
        Integer valueOf3 = m4026f03 != null ? Integer.valueOf(LV1.m4369Y(context, m4026f03)) : null;
        int intValue3 = valueOf3 != null ? valueOf3.intValue() : 0;
        float f = context.getResources().getDisplayMetrics().density;
        this.f54880a = m4029h0;
        this.f54881b = intValue;
        this.f54882c = intValue2;
        this.f54883d = intValue3;
        this.f54884e = f;
    }
}
