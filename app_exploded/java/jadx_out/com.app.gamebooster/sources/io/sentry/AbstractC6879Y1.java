package io.sentry;

import io.sentry.exception.ExceptionMechanismException;
import io.sentry.protocol.C7279I;
import io.sentry.protocol.C7286e;
import io.sentry.protocol.C7287f;
import io.sentry.protocol.C7302r;
import io.sentry.protocol.C7305u;
import io.sentry.protocol.C7307w;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: io.sentry.Y1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC6879Y1 {

    /* renamed from: a */
    public C7307w f47583a;

    /* renamed from: b */
    public final C7286e f47584b;

    /* renamed from: c */
    public C7305u f47585c;

    /* renamed from: d */
    public C7302r f47586d;

    /* renamed from: e */
    public AbstractMap f47587e;

    /* renamed from: f */
    public String f47588f;

    /* renamed from: g */
    public String f47589g;

    /* renamed from: h */
    public String f47590h;

    /* renamed from: i */
    public C7279I f47591i;

    /* renamed from: j */
    public transient Throwable f47592j;

    /* renamed from: k */
    public String f47593k;

    /* renamed from: l */
    public String f47594l;

    /* renamed from: m */
    public List f47595m;

    /* renamed from: n */
    public C7287f f47596n;

    /* renamed from: o */
    public AbstractMap f47597o;

    public AbstractC6879Y1(C7307w c7307w) {
        this.f47584b = new C7286e();
        this.f47583a = c7307w;
    }

    /* renamed from: a */
    public final Throwable m30653a() {
        Throwable th = this.f47592j;
        return th instanceof ExceptionMechanismException ? ((ExceptionMechanismException) th).f48689b : th;
    }

    /* renamed from: b */
    public final void m30654b(String str, String str2) {
        if (this.f47587e == null) {
            this.f47587e = new HashMap();
        }
        if (str == null) {
            return;
        }
        if (str2 != null) {
            this.f47587e.put(str, str2);
            return;
        }
        AbstractMap abstractMap = this.f47587e;
        if (abstractMap != null) {
            abstractMap.remove(str);
        }
    }

    /* renamed from: c */
    public final void m30655c(Map map) {
        this.f47587e = map != null ? new HashMap(map) : null;
    }

    public AbstractC6879Y1() {
        this(new C7307w());
    }
}
