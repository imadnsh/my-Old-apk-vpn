package io.sentry;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.util.AbstractC7386b;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* renamed from: io.sentry.j2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7225j2 implements InterfaceC6831M0 {

    /* renamed from: a */
    public final String f48829a;

    /* renamed from: b */
    public final Integer f48830b;

    /* renamed from: c */
    public final String f48831c;

    /* renamed from: d */
    public final String f48832d;

    /* renamed from: e */
    public final EnumC7356s2 f48833e;

    /* renamed from: f */
    public final int f48834f;

    /* renamed from: g */
    public final Callable f48835g;

    /* renamed from: h */
    public final String f48836h;

    /* renamed from: i */
    public final Callable f48837i;

    /* renamed from: j */
    public HashMap f48838j;

    public C7225j2(EnumC7356s2 enumC7356s2, int i, Callable callable, String str, String str2, String str3, String str4, Integer num, Callable callable2) {
        AbstractC7386b.m31279t(enumC7356s2, "type is required");
        this.f48833e = enumC7356s2;
        this.f48829a = str;
        this.f48834f = i;
        this.f48831c = str2;
        this.f48835g = callable;
        this.f48836h = str3;
        this.f48832d = str4;
        this.f48830b = num;
        this.f48837i = callable2;
    }

    /* renamed from: a */
    public final int m31147a() {
        Callable callable = this.f48835g;
        if (callable == null) {
            return this.f48834f;
        }
        try {
            return ((Integer) callable.call()).intValue();
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        String str = this.f48829a;
        if (str != null) {
            interfaceC7263p1.mo30639l(FirebaseAnalytics.Param.CONTENT_TYPE).mo30640n(str);
        }
        String str2 = this.f48831c;
        if (str2 != null) {
            interfaceC7263p1.mo30639l("filename").mo30640n(str2);
        }
        interfaceC7263p1.mo30639l("type").mo30647u(iLogger, this.f48833e);
        String str3 = this.f48836h;
        if (str3 != null) {
            interfaceC7263p1.mo30639l("attachment_type").mo30640n(str3);
        }
        String str4 = this.f48832d;
        if (str4 != null) {
            interfaceC7263p1.mo30639l("platform").mo30640n(str4);
        }
        Integer num = this.f48830b;
        if (num != null) {
            interfaceC7263p1.mo30639l("item_count").mo30645s(num);
        }
        interfaceC7263p1.mo30639l("length").mo30631b(m31147a());
        Integer num2 = null;
        Callable callable = this.f48837i;
        if (callable != null) {
            try {
                num2 = (Integer) callable.call();
            } catch (Throwable unused) {
            }
        }
        if (num2 != null) {
            interfaceC7263p1.mo30639l("meta_length").mo30645s(num2);
        }
        HashMap hashMap = this.f48838j;
        if (hashMap != null) {
            for (String str5 : hashMap.keySet()) {
                Object obj = this.f48838j.get(str5);
                interfaceC7263p1.mo30639l(str5);
                interfaceC7263p1.mo30647u(iLogger, obj);
            }
        }
        interfaceC7263p1.endObject();
    }

    public C7225j2(EnumC7356s2 enumC7356s2, Callable callable, String str, String str2, String str3, String str4, Integer num) {
        this(enumC7356s2, -1, callable, str, str2, str3, str4, num, null);
    }

    public C7225j2(EnumC7356s2 enumC7356s2, Callable callable, String str, String str2, String str3) {
        this(enumC7356s2, callable, str, str2, str3, null, null);
    }
}
