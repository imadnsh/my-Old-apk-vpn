package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import java.util.LinkedHashMap;
import p000.AbstractC12937rh0;
import p000.AbstractC8161tH;
import p000.C11697k31;
import p000.C12797qo2;
import p000.C13286to2;
import p000.C6552fG;
import p000.EL1;
import p000.EN0;
import p000.FL1;
import p000.GL1;
import p000.HL1;
import p000.HN0;
import p000.IL1;
import p000.InterfaceC12960ro2;
import p000.InterfaceC13449uo2;
import p000.InterfaceC13921xj0;
import p000.ZN0;

/* renamed from: androidx.fragment.app.C */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1804C implements InterfaceC13921xj0, HL1, InterfaceC13449uo2 {

    /* renamed from: a */
    public final AbstractComponentCallbacksC1822o f20940a;

    /* renamed from: b */
    public final C13286to2 f20941b;

    /* renamed from: c */
    public final RunnableC1817j f20942c;

    /* renamed from: d */
    public InterfaceC12960ro2 f20943d;

    /* renamed from: e */
    public ZN0 f20944e = null;

    /* renamed from: f */
    public FL1 f20945f = null;

    public C1804C(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, C13286to2 c13286to2, RunnableC1817j runnableC1817j) {
        this.f20940a = abstractComponentCallbacksC1822o;
        this.f20941b = c13286to2;
        this.f20942c = runnableC1817j;
    }

    /* renamed from: a */
    public final void m9791a(EN0 en0) {
        this.f20944e.m8953e(en0);
    }

    /* renamed from: b */
    public final void m9792b() {
        if (this.f20944e == null) {
            this.f20944e = new ZN0(this, true);
            GL1 gl1 = new GL1(this, new C6552fG(this, 29));
            this.f20945f = new FL1(gl1);
            gl1.m2559c();
            this.f20942c.run();
        }
    }

    @Override // p000.InterfaceC13921xj0
    public final AbstractC8161tH getDefaultViewModelCreationExtras() {
        Application application;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20940a;
        Context applicationContext = abstractComponentCallbacksC1822o.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C11697k31 c11697k31 = new C11697k31(0);
        LinkedHashMap linkedHashMap = c11697k31.f57637a;
        if (application != null) {
            linkedHashMap.put(C12797qo2.f55781d, application);
        }
        linkedHashMap.put(AbstractC12937rh0.f56334j, abstractComponentCallbacksC1822o);
        linkedHashMap.put(AbstractC12937rh0.f56335k, this);
        if (abstractComponentCallbacksC1822o.getArguments() != null) {
            linkedHashMap.put(AbstractC12937rh0.f56336l, abstractComponentCallbacksC1822o.getArguments());
        }
        return c11697k31;
    }

    @Override // p000.InterfaceC13921xj0
    public final InterfaceC12960ro2 getDefaultViewModelProviderFactory() {
        Application application;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20940a;
        InterfaceC12960ro2 defaultViewModelProviderFactory = abstractComponentCallbacksC1822o.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(abstractComponentCallbacksC1822o.mDefaultFactory)) {
            this.f20943d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f20943d == null) {
            Context applicationContext = abstractComponentCallbacksC1822o.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.f20943d = new IL1(application, abstractComponentCallbacksC1822o, abstractComponentCallbacksC1822o.getArguments());
        }
        return this.f20943d;
    }

    @Override // p000.XN0
    public final HN0 getLifecycle() {
        m9792b();
        return this.f20944e;
    }

    @Override // p000.HL1
    public final EL1 getSavedStateRegistry() {
        m9792b();
        return this.f20945f.f4171b;
    }

    @Override // p000.InterfaceC13449uo2
    public final C13286to2 getViewModelStore() {
        m9792b();
        return this.f20941b;
    }
}
