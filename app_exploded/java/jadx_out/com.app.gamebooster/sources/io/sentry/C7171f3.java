package io.sentry;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import io.sentry.util.C7385a;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: io.sentry.f3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7171f3 implements InterfaceC6831M0 {

    /* renamed from: a */
    public final Date f48699a;

    /* renamed from: b */
    public Date f48700b;

    /* renamed from: c */
    public final AtomicInteger f48701c;

    /* renamed from: d */
    public final String f48702d;

    /* renamed from: e */
    public final String f48703e;

    /* renamed from: f */
    public Boolean f48704f;

    /* renamed from: g */
    public EnumC7166e3 f48705g;

    /* renamed from: h */
    public Long f48706h;

    /* renamed from: i */
    public Double f48707i;

    /* renamed from: j */
    public final String f48708j;

    /* renamed from: k */
    public String f48709k;

    /* renamed from: l */
    public final String f48710l;

    /* renamed from: m */
    public final String f48711m;

    /* renamed from: n */
    public String f48712n;

    /* renamed from: o */
    public boolean f48713o;

    /* renamed from: p */
    public final C7385a f48714p = new C7385a();

    /* renamed from: q */
    public ConcurrentHashMap f48715q;

    public C7171f3(EnumC7166e3 enumC7166e3, Date date, Date date2, int i, String str, String str2, Boolean bool, Long l, Double d, String str3, String str4, String str5, String str6, String str7) {
        this.f48705g = enumC7166e3;
        this.f48699a = date;
        this.f48700b = date2;
        this.f48701c = new AtomicInteger(i);
        this.f48702d = str;
        this.f48703e = str2;
        this.f48704f = bool;
        this.f48706h = l;
        this.f48707i = d;
        this.f48708j = str3;
        this.f48709k = str4;
        this.f48710l = str5;
        this.f48711m = str6;
        this.f48712n = str7;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C7171f3 clone() {
        C7171f3 c7171f3 = new C7171f3(this.f48705g, this.f48699a, this.f48700b, this.f48701c.get(), this.f48702d, this.f48703e, this.f48704f, this.f48706h, this.f48707i, this.f48708j, this.f48709k, this.f48710l, this.f48711m, this.f48712n);
        c7171f3.f48713o = this.f48713o;
        return c7171f3;
    }

    /* renamed from: b */
    public final void m31116b(Date date) {
        C7385a c7385a = this.f48714p;
        c7385a.m31259c();
        try {
            this.f48704f = null;
            if (this.f48705g == EnumC7166e3.Ok) {
                this.f48705g = this.f48713o ? EnumC7166e3.Unhandled : EnumC7166e3.Exited;
            }
            if (date != null) {
                this.f48700b = date;
            } else {
                this.f48700b = new Date();
            }
            if (this.f48700b != null) {
                this.f48707i = Double.valueOf(Math.abs(r6.getTime() - this.f48699a.getTime()) / 1000.0d);
                long time = this.f48700b.getTime();
                if (time < 0) {
                    time = Math.abs(time);
                }
                this.f48706h = Long.valueOf(time);
            }
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: c */
    public final boolean m31117c(EnumC7166e3 enumC7166e3, String str, boolean z, String str2) {
        C7385a c7385a = this.f48714p;
        c7385a.m31259c();
        boolean z2 = true;
        boolean z3 = false;
        if (enumC7166e3 != null) {
            try {
                this.f48705g = enumC7166e3;
                if (enumC7166e3 != EnumC7166e3.Ok) {
                    this.f48713o = false;
                }
                z3 = true;
            } catch (Throwable th) {
                try {
                    c7385a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (str != null) {
            this.f48709k = str;
            z3 = true;
        }
        if (z) {
            this.f48701c.addAndGet(1);
            z3 = true;
        }
        if (str2 != null) {
            this.f48712n = str2;
        } else {
            z2 = z3;
        }
        if (z2) {
            this.f48704f = null;
            Date date = new Date();
            this.f48700b = date;
            long time = date.getTime();
            if (time < 0) {
                time = Math.abs(time);
            }
            this.f48706h = Long.valueOf(time);
        }
        c7385a.close();
        return z2;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        String str = this.f48703e;
        if (str != null) {
            interfaceC7263p1.mo30639l(C4933c7.f34731s1).mo30640n(str);
        }
        String str2 = this.f48702d;
        if (str2 != null) {
            interfaceC7263p1.mo30639l("did").mo30640n(str2);
        }
        if (this.f48704f != null) {
            interfaceC7263p1.mo30639l("init").mo30648v(this.f48704f);
        }
        interfaceC7263p1.mo30639l(C5126m4.i.f35966g0).mo30647u(iLogger, this.f48699a);
        interfaceC7263p1.mo30639l("status").mo30647u(iLogger, this.f48705g.name().toLowerCase(Locale.ROOT));
        if (this.f48706h != null) {
            interfaceC7263p1.mo30639l("seq").mo30645s(this.f48706h);
        }
        interfaceC7263p1.mo30639l(BackendInternalErrorDeserializer.ERRORS).mo30631b(this.f48701c.intValue());
        if (this.f48707i != null) {
            interfaceC7263p1.mo30639l("duration").mo30645s(this.f48707i);
        }
        if (this.f48700b != null) {
            interfaceC7263p1.mo30639l("timestamp").mo30647u(iLogger, this.f48700b);
        }
        if (this.f48712n != null) {
            interfaceC7263p1.mo30639l("abnormal_mechanism").mo30647u(iLogger, this.f48712n);
        }
        if (this.f48713o) {
            interfaceC7263p1.mo30639l("non_terminating_unhandled_error").mo30634e(this.f48713o);
        }
        interfaceC7263p1.mo30639l("attrs");
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("release").mo30647u(iLogger, this.f48711m);
        String str3 = this.f48710l;
        if (str3 != null) {
            interfaceC7263p1.mo30639l("environment").mo30647u(iLogger, str3);
        }
        String str4 = this.f48708j;
        if (str4 != null) {
            interfaceC7263p1.mo30639l("ip_address").mo30647u(iLogger, str4);
        }
        if (this.f48709k != null) {
            interfaceC7263p1.mo30639l("user_agent").mo30647u(iLogger, this.f48709k);
        }
        interfaceC7263p1.endObject();
        ConcurrentHashMap concurrentHashMap = this.f48715q;
        if (concurrentHashMap != null) {
            for (String str5 : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f48715q, str5, interfaceC7263p1, str5, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
