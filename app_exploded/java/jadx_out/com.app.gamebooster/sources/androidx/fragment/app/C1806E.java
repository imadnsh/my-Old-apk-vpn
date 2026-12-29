package androidx.fragment.app;

import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.p027io.FilenameUtils;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8432xM;
import p000.AbstractC9327Mm1;
import p000.XX1;

/* renamed from: androidx.fragment.app.E */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1806E {

    /* renamed from: a */
    public int f20948a;

    /* renamed from: b */
    public int f20949b;

    /* renamed from: c */
    public final AbstractComponentCallbacksC1822o f20950c;

    /* renamed from: d */
    public final ArrayList f20951d;

    /* renamed from: e */
    public boolean f20952e;

    /* renamed from: f */
    public boolean f20953f;

    /* renamed from: g */
    public boolean f20954g;

    /* renamed from: h */
    public boolean f20955h;

    /* renamed from: i */
    public boolean f20956i;

    /* renamed from: j */
    public final ArrayList f20957j;

    /* renamed from: k */
    public final ArrayList f20958k;

    /* renamed from: l */
    public final C1802A f20959l;

    public C1806E(int i, int i2, C1802A c1802a) {
        AbstractC8432xM.m35732r(i, "finalState");
        AbstractC8432xM.m35732r(i2, "lifecycleImpact");
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1802a.f20933c;
        AbstractC10379bz0.m10864p(abstractComponentCallbacksC1822o, "fragmentStateManager.fragment");
        AbstractC8432xM.m35732r(i, "finalState");
        AbstractC8432xM.m35732r(i2, "lifecycleImpact");
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, "fragment");
        this.f20948a = i;
        this.f20949b = i2;
        this.f20950c = abstractComponentCallbacksC1822o;
        this.f20951d = new ArrayList();
        this.f20956i = true;
        ArrayList arrayList = new ArrayList();
        this.f20957j = arrayList;
        this.f20958k = arrayList;
        this.f20959l = c1802a;
    }

    /* renamed from: a */
    public final void m9793a(ViewGroup viewGroup) {
        AbstractC10379bz0.m10865q(viewGroup, "container");
        this.f20955h = false;
        if (this.f20952e) {
            return;
        }
        this.f20952e = true;
        if (this.f20957j.isEmpty()) {
            m9794b();
            return;
        }
        for (XX1 xx1 : AbstractC8207tz.m34825u1(this.f20958k)) {
            xx1.getClass();
            if (!xx1.f17719b) {
                xx1.mo8222b(viewGroup);
            }
            xx1.f17719b = true;
        }
    }

    /* renamed from: b */
    public final void m9794b() {
        this.f20955h = false;
        if (!this.f20953f) {
            if (AbstractC1831x.m9841M(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f20953f = true;
            Iterator it = this.f20951d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f20950c.mTransitioning = false;
        this.f20959l.m9777k();
    }

    /* renamed from: c */
    public final void m9795c(XX1 xx1) {
        AbstractC10379bz0.m10865q(xx1, "effect");
        ArrayList arrayList = this.f20957j;
        if (arrayList.remove(xx1) && arrayList.isEmpty()) {
            m9794b();
        }
    }

    /* renamed from: d */
    public final void m9796d(int i, int i2) {
        AbstractC8432xM.m35732r(i, "finalState");
        AbstractC8432xM.m35732r(i2, "lifecycleImpact");
        int m4582A = AbstractC0804Lz.m4582A(i2);
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20950c;
        if (m4582A == 0) {
            if (this.f20948a != 1) {
                if (AbstractC1831x.m9841M(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + abstractComponentCallbacksC1822o + " mFinalState = " + AbstractC9327Mm1.m4793A(this.f20948a) + " -> " + AbstractC9327Mm1.m4793A(i) + FilenameUtils.EXTENSION_SEPARATOR);
                }
                this.f20948a = i;
                return;
            }
            return;
        }
        if (m4582A == 1) {
            if (this.f20948a == 1) {
                if (AbstractC1831x.m9841M(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + abstractComponentCallbacksC1822o + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + AbstractC9327Mm1.m4819z(this.f20949b) + " to ADDING.");
                }
                this.f20948a = 2;
                this.f20949b = 2;
                this.f20956i = true;
                return;
            }
            return;
        }
        if (m4582A != 2) {
            return;
        }
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + abstractComponentCallbacksC1822o + " mFinalState = " + AbstractC9327Mm1.m4793A(this.f20948a) + " -> REMOVED. mLifecycleImpact  = " + AbstractC9327Mm1.m4819z(this.f20949b) + " to REMOVING.");
        }
        this.f20948a = 1;
        this.f20949b = 3;
        this.f20956i = true;
    }

    public final String toString() {
        StringBuilder m4597n = AbstractC0804Lz.m4597n("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        m4597n.append(AbstractC9327Mm1.m4793A(this.f20948a));
        m4597n.append(" lifecycleImpact = ");
        m4597n.append(AbstractC9327Mm1.m4819z(this.f20949b));
        m4597n.append(" fragment = ");
        m4597n.append(this.f20950c);
        m4597n.append('}');
        return m4597n.toString();
    }
}
