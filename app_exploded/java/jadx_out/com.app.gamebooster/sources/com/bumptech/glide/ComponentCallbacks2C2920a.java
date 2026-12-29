package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.AbstractC10992fl2;
import p000.AbstractC13100sh0;
import p000.C10294bV0;
import p000.C11437iV1;
import p000.C13210tK0;
import p000.C13531vH1;
import p000.C13589vh0;
import p000.C1969bi;
import p000.C8668Ah0;
import p000.ComponentCallbacks2C13368uH1;
import p000.H02;
import p000.InterfaceC0655Jo;
import p000.S00;
import p000.TA1;
import p000.U81;

/* renamed from: com.bumptech.glide.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ComponentCallbacks2C2920a implements ComponentCallbacks2 {

    /* renamed from: h */
    public static volatile ComponentCallbacks2C2920a f26583h;

    /* renamed from: i */
    public static volatile boolean f26584i;

    /* renamed from: a */
    public final InterfaceC0655Jo f26585a;

    /* renamed from: b */
    public final C10294bV0 f26586b;

    /* renamed from: c */
    public final C13589vh0 f26587c;

    /* renamed from: d */
    public final C13210tK0 f26588d;

    /* renamed from: e */
    public final C13531vH1 f26589e;

    /* renamed from: f */
    public final U81 f26590f;

    /* renamed from: g */
    public final ArrayList f26591g = new ArrayList();

    public ComponentCallbacks2C2920a(Context context, S00 s00, C10294bV0 c10294bV0, InterfaceC0655Jo interfaceC0655Jo, C13210tK0 c13210tK0, C13531vH1 c13531vH1, U81 u81, U81 u812, C1969bi c1969bi, List list, ArrayList arrayList, AbstractC13100sh0 abstractC13100sh0, C8668Ah0 c8668Ah0) {
        this.f26585a = interfaceC0655Jo;
        this.f26588d = c13210tK0;
        this.f26586b = c10294bV0;
        this.f26589e = c13531vH1;
        this.f26590f = u81;
        this.f26587c = new C13589vh0(context, c13210tK0, new C11437iV1(this, arrayList, abstractC13100sh0), new TA1(25), u812, c1969bi, list, s00, c8668Ah0);
    }

    /* renamed from: a */
    public static ComponentCallbacks2C2920a m16008a(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (f26583h == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    AbstractC6925S.m30769z("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
                generatedAppGlideModule = null;
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e);
            } catch (InstantiationException e2) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e2);
            } catch (NoSuchMethodException e3) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e3);
            } catch (InvocationTargetException e4) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
            }
            synchronized (ComponentCallbacks2C2920a.class) {
                if (f26583h == null) {
                    if (f26584i) {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                    f26584i = true;
                    try {
                        m16009b(context, generatedAppGlideModule);
                        f26584i = false;
                    } catch (Throwable th) {
                        f26584i = false;
                        throw th;
                    }
                }
            }
        }
        return f26583h;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x032e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m16009b(android.content.Context r27, com.bumptech.glide.GeneratedAppGlideModule r28) {
        /*
            Method dump skipped, instructions count: 819
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ComponentCallbacks2C2920a.m16009b(android.content.Context, com.bumptech.glide.GeneratedAppGlideModule):void");
    }

    /* renamed from: c */
    public static ComponentCallbacks2C13368uH1 m16010c(Context context) {
        H02.m2941p(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m16008a(context).f26589e.m35108b(context);
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        AbstractC10992fl2.m29623a();
        this.f26586b.m8219j(0L);
        this.f26585a.mo3907g();
        C13210tK0 c13210tK0 = this.f26588d;
        synchronized (c13210tK0) {
            c13210tK0.m34630e(0);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        long j;
        AbstractC10992fl2.m29623a();
        synchronized (this.f26591g) {
            try {
                Iterator it = this.f26591g.iterator();
                while (it.hasNext()) {
                    ((ComponentCallbacks2C13368uH1) it.next()).getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C10294bV0 c10294bV0 = this.f26586b;
        c10294bV0.getClass();
        if (i >= 40) {
            c10294bV0.m8219j(0L);
        } else if (i >= 20 || i == 15) {
            synchronized (c10294bV0) {
                j = c10294bV0.f17696a;
            }
            c10294bV0.m8219j(j / 2);
        }
        this.f26585a.mo3906f(i);
        C13210tK0 c13210tK0 = this.f26588d;
        synchronized (c13210tK0) {
            if (i >= 40) {
                synchronized (c13210tK0) {
                    c13210tK0.m34630e(0);
                }
            } else if (i >= 20 || i == 15) {
                c13210tK0.m34630e(c13210tK0.f57657a / 2);
            }
        }
    }
}
