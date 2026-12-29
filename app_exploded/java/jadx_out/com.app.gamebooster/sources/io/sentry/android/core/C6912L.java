package io.sentry.android.core;

import android.content.Context;
import io.sentry.C6826L;
import io.sentry.C6864U2;
import io.sentry.C6871W1;
import io.sentry.C7230k2;
import io.sentry.C7235l2;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC6802F;
import io.sentry.cache.AbstractC7130a;
import io.sentry.cache.C7136g;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7282a;
import io.sentry.protocol.C7286e;
import java.util.Collections;
import java.util.List;

/* renamed from: io.sentry.android.core.L */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6912L implements InterfaceC6802F {

    /* renamed from: a */
    public final Context f47733a;

    /* renamed from: b */
    public final SentryAndroidOptions f47734b;

    /* renamed from: c */
    public final C6926T f47735c;

    /* renamed from: d */
    public final C7235l2 f47736d;

    /* renamed from: e */
    public final C7136g f47737e;

    /* renamed from: f */
    public final List f47738f = Collections.singletonList(new C6908J(this));

    public C6912L(Context context, C6926T c6926t, SentryAndroidOptions sentryAndroidOptions) {
        Context applicationContext = context.getApplicationContext();
        this.f47733a = applicationContext != null ? applicationContext : context;
        this.f47734b = sentryAndroidOptions;
        this.f47735c = c6926t;
        this.f47737e = sentryAndroidOptions.findPersistingScopeObserver();
        this.f47736d = new C7235l2(new C6871W1(sentryAndroidOptions, 1));
    }

    /* renamed from: a */
    public final Object m30721a(String str, Class cls, Object obj, EnumC6910K enumC6910K) {
        if (enumC6910K == EnumC6910K.CURRENT || enumC6910K == EnumC6910K.PERSISTED_WITH_CURRENT_FALLBACK) {
            return obj;
        }
        if (enumC6910K == EnumC6910K.NONE) {
            return null;
        }
        return AbstractC7130a.m30966c(this.f47734b, ".options-cache", str, cls);
    }

    /* renamed from: b */
    public final Object m30722b(String str, Class cls, Object obj, EnumC6910K enumC6910K) {
        if (enumC6910K != EnumC6910K.CURRENT) {
            if (enumC6910K == EnumC6910K.NONE) {
                return null;
            }
            Object m30966c = AbstractC7130a.m30966c(this.f47734b, ".options-cache", str, cls);
            if (m30966c != null || enumC6910K == EnumC6910K.PERSISTED) {
                return m30966c;
            }
        }
        return obj;
    }

    /* renamed from: d */
    public final Object m30723d(C6864U2 c6864u2, String str, Class cls) {
        C7136g c7136g = this.f47737e;
        if (c7136g == null) {
            return null;
        }
        return c7136g.m30981p(c6864u2, str, cls);
    }

    /* renamed from: f */
    public final void m30724f(C7230k2 c7230k2) {
        String str = c7230k2.f47588f;
        C7286e c7286e = c7230k2.f47584b;
        if (str != null) {
            try {
                C7282a mo31160e = c7286e.mo31160e();
                if (mo31160e == null) {
                    mo31160e = new C7282a();
                }
                String substring = str.substring(str.indexOf(64) + 1, str.indexOf(43));
                String substring2 = str.substring(str.indexOf(43) + 1);
                mo31160e.f48996f = substring;
                mo31160e.f48997g = substring2;
                c7286e.mo31170o(mo31160e);
            } catch (Throwable unused) {
                this.f47734b.getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to parse release from scope cache: %s", str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0c49  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0c55  */
    /* JADX WARN: Removed duplicated region for block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0b9f  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0221 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0254  */
    /* JADX WARN: Type inference failed for: r0v99, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r17v30 */
    /* JADX WARN: Type inference failed for: r17v31 */
    /* JADX WARN: Type inference failed for: r17v32 */
    /* JADX WARN: Type inference failed for: r17v33 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v16 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r42v0, types: [io.sentry.android.core.L] */
    /* JADX WARN: Type inference failed for: r4v14, types: [io.sentry.protocol.e] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [io.sentry.protocol.e] */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r8v0, types: [io.sentry.protocol.e] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // io.sentry.InterfaceC6802F
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.C7230k2 mo30450g(io.sentry.C7230k2 r43, io.sentry.C6826L r44) {
        /*
            Method dump skipped, instructions count: 3166
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.C6912L.mo30450g(io.sentry.k2, io.sentry.L):io.sentry.k2");
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: h */
    public final C7276F mo30451h(C7276F c7276f, C6826L c6826l) {
        return c7276f;
    }

    /* renamed from: i */
    public final void m30725i(C7230k2 c7230k2, EnumC6910K enumC6910K) {
        String str;
        String str2 = c7230k2.f47594l;
        SentryAndroidOptions sentryAndroidOptions = this.f47734b;
        if (str2 == null) {
            c7230k2.f47594l = (String) m30722b("dist.json", String.class, sentryAndroidOptions.getDist(), enumC6910K);
        }
        if (c7230k2.f47594l != null || (str = c7230k2.f47588f) == null) {
            return;
        }
        try {
            c7230k2.f47594l = str.substring(str.indexOf(43) + 1);
        } catch (Throwable unused) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to parse release from scope cache: %s", str);
        }
    }
}
