package p000;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* renamed from: Kd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C9200Kd0 extends AbstractC8930Fd0 {
    @Override // p000.AbstractC8930Fd0
    /* renamed from: a */
    public final void mo1552a(View view, Object obj) {
        ((AbstractC10481ce2) obj).mo11104b(view);
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: b */
    public final void mo1553b(Object obj, ArrayList arrayList) {
        AbstractC10481ce2 abstractC10481ce2 = (AbstractC10481ce2) obj;
        if (abstractC10481ce2 == null) {
            return;
        }
        int i = 0;
        if (abstractC10481ce2 instanceof C11949le2) {
            C11949le2 c11949le2 = (C11949le2) abstractC10481ce2;
            int size = c11949le2.f51690G.size();
            while (i < size) {
                mo1553b(c11949le2.m32246P(i), arrayList);
                i++;
            }
            return;
        }
        if (AbstractC8930Fd0.m2312k(abstractC10481ce2.f22671e) && AbstractC8930Fd0.m2312k(abstractC10481ce2.f22672f)) {
            int size2 = arrayList.size();
            while (i < size2) {
                abstractC10481ce2.mo11104b((View) arrayList.get(i));
                i++;
            }
        }
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: c */
    public final void mo2313c(Object obj) {
        ((Wd2) obj).m7974h();
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: d */
    public final void mo2314d(Object obj, RunnableC1614YN runnableC1614YN) {
        Wd2 wd2 = (Wd2) obj;
        wd2.f17078g = runnableC1614YN;
        if (!wd2.f17073b) {
            wd2.f17075d = 2;
        } else {
            wd2.m7975i();
            wd2.f17076e.m3826a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: e */
    public final void mo1554e(ViewGroup viewGroup, Object obj) {
        AbstractC11623je2.m31698a(viewGroup, (AbstractC10481ce2) obj);
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: g */
    public final boolean mo1555g(Object obj) {
        return obj instanceof AbstractC10481ce2;
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: h */
    public final Object mo1556h(Object obj) {
        if (obj != null) {
            return ((AbstractC10481ce2) obj).clone();
        }
        return null;
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: i */
    public final Object mo2315i(ViewGroup viewGroup, Object obj) {
        AbstractC10481ce2 abstractC10481ce2 = (AbstractC10481ce2) obj;
        ArrayList arrayList = AbstractC11623je2.f50176c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (!abstractC10481ce2.mo3428u()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        arrayList.add(viewGroup);
        AbstractC10481ce2 clone = abstractC10481ce2.clone();
        C11949le2 c11949le2 = new C11949le2();
        c11949le2.m32245O(clone);
        AbstractC11623je2.m31700c(viewGroup, c11949le2);
        viewGroup.setTag(2131362629, null);
        ViewTreeObserverOnPreDrawListenerC11460ie2 viewTreeObserverOnPreDrawListenerC11460ie2 = new ViewTreeObserverOnPreDrawListenerC11460ie2();
        viewTreeObserverOnPreDrawListenerC11460ie2.f47224a = c11949le2;
        viewTreeObserverOnPreDrawListenerC11460ie2.f47225b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC11460ie2);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC11460ie2);
        viewGroup.invalidate();
        Wd2 wd2 = new Wd2(c11949le2);
        c11949le2.f22665A = wd2;
        c11949le2.m11103a(wd2);
        return c11949le2.f22665A;
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: l */
    public final boolean mo1557l() {
        return true;
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: m */
    public final boolean mo1558m(Object obj) {
        boolean mo3428u = ((AbstractC10481ce2) obj).mo3428u();
        if (!mo3428u) {
            Log.v("FragmentManager", "Predictive back not available for AndroidX Transition " + obj + ". Please enable seeking support for the designated transition by overriding isSeekingSupported().");
        }
        return mo3428u;
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: n */
    public final Object mo1559n(Object obj, Object obj2, Object obj3) {
        AbstractC10481ce2 abstractC10481ce2 = (AbstractC10481ce2) obj;
        AbstractC10481ce2 abstractC10481ce22 = (AbstractC10481ce2) obj2;
        AbstractC10481ce2 abstractC10481ce23 = (AbstractC10481ce2) obj3;
        if (abstractC10481ce2 != null && abstractC10481ce22 != null) {
            C11949le2 c11949le2 = new C11949le2();
            c11949le2.m32245O(abstractC10481ce2);
            c11949le2.m32245O(abstractC10481ce22);
            c11949le2.m32249S(1);
            abstractC10481ce2 = c11949le2;
        } else if (abstractC10481ce2 == null) {
            abstractC10481ce2 = abstractC10481ce22 != null ? abstractC10481ce22 : null;
        }
        if (abstractC10481ce23 == null) {
            return abstractC10481ce2;
        }
        C11949le2 c11949le22 = new C11949le2();
        if (abstractC10481ce2 != null) {
            c11949le22.m32245O(abstractC10481ce2);
        }
        c11949le22.m32245O(abstractC10481ce23);
        return c11949le22;
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: o */
    public final Object mo1560o(Object obj, Object obj2) {
        C11949le2 c11949le2 = new C11949le2();
        if (obj != null) {
            c11949le2.m32245O((AbstractC10481ce2) obj);
        }
        c11949le2.m32245O((AbstractC10481ce2) obj2);
        return c11949le2;
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: p */
    public final void mo1561p(Object obj, View view, ArrayList arrayList) {
        ((AbstractC10481ce2) obj).m11103a(new C9038Hd0(view, arrayList));
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: q */
    public final void mo1562q(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((AbstractC10481ce2) obj).m11103a(new C9092Id0(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: r */
    public final void mo2316r(Object obj, float f) {
        Wd2 wd2 = (Wd2) obj;
        boolean z = wd2.f17073b;
        if (z) {
            C11949le2 c11949le2 = wd2.f17079h;
            long j = c11949le2.f22692z;
            long j2 = (long) (f * j);
            if (j2 == 0) {
                j2 = 1;
            }
            if (j2 == j) {
                j2 = j - 1;
            }
            if (wd2.f17076e != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            long j3 = wd2.f17072a;
            if (j2 == j3 || !z) {
                return;
            }
            if (!wd2.f17074c) {
                if (j2 == 0 && j3 > 0) {
                    j2 = -1;
                } else if (j2 == j && j3 < j) {
                    j2 = j + 1;
                }
                if (j2 != j3) {
                    c11949le2.mo11094F(j2, j3);
                    wd2.f17072a = j2;
                }
            }
            C0473H9 c0473h9 = wd2.f17077f;
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            int i = (c0473h9.f5503b + 1) % 20;
            c0473h9.f5503b = i;
            ((long[]) c0473h9.f5504c)[i] = currentAnimationTimeMillis;
            ((float[]) c0473h9.f5505d)[i] = j2;
        }
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: s */
    public final void mo1563s(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            AbstractC8930Fd0.m2311j(view, rect);
            ((AbstractC10481ce2) obj).mo11096H(new C8984Gd0(0, rect));
        }
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: t */
    public final void mo1564t(Object obj, Rect rect) {
        ((AbstractC10481ce2) obj).mo11096H(new C8984Gd0(1, rect));
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: u */
    public final void mo1565u(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, Object obj, C7923pu c7923pu, Runnable runnable) {
        mo2317v(obj, c7923pu, null, runnable);
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: v */
    public final void mo2317v(Object obj, C7923pu c7923pu, RunnableC7512k5 runnableC7512k5, Runnable runnable) {
        AbstractC10481ce2 abstractC10481ce2 = (AbstractC10481ce2) obj;
        C1531X5 c1531x5 = new C1531X5(runnableC7512k5, abstractC10481ce2, runnable, 6);
        synchronized (c7923pu) {
            while (c7923pu.f55171b) {
                try {
                    try {
                        c7923pu.wait();
                    } catch (InterruptedException unused) {
                    }
                } finally {
                }
            }
            if (((C1531X5) c7923pu.f55172c) != c1531x5) {
                c7923pu.f55172c = c1531x5;
                if (c7923pu.f55170a) {
                    Runnable runnable2 = (Runnable) c1531x5.f17393b;
                    AbstractC10481ce2 abstractC10481ce22 = (AbstractC10481ce2) c1531x5.f17394c;
                    Runnable runnable3 = (Runnable) c1531x5.f17395d;
                    if (runnable2 == null) {
                        abstractC10481ce22.cancel();
                        runnable3.run();
                    } else {
                        runnable2.run();
                    }
                }
            }
        }
        abstractC10481ce2.m11103a(new C9146Jd0(runnable));
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: w */
    public final void mo1566w(Object obj, View view, ArrayList arrayList) {
        C11949le2 c11949le2 = (C11949le2) obj;
        ArrayList arrayList2 = c11949le2.f22672f;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC8930Fd0.m2310f((View) arrayList.get(i), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        mo1553b(c11949le2, arrayList);
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: x */
    public final void mo1567x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        C11949le2 c11949le2 = (C11949le2) obj;
        if (c11949le2 != null) {
            ArrayList arrayList3 = c11949le2.f22672f;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            m4154z(c11949le2, arrayList, arrayList2);
        }
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: y */
    public final Object mo1568y(Object obj) {
        if (obj == null) {
            return null;
        }
        C11949le2 c11949le2 = new C11949le2();
        c11949le2.m32245O((AbstractC10481ce2) obj);
        return c11949le2;
    }

    /* renamed from: z */
    public final void m4154z(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        AbstractC10481ce2 abstractC10481ce2 = (AbstractC10481ce2) obj;
        int i = 0;
        if (abstractC10481ce2 instanceof C11949le2) {
            C11949le2 c11949le2 = (C11949le2) abstractC10481ce2;
            int size = c11949le2.f51690G.size();
            while (i < size) {
                m4154z(c11949le2.m32246P(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (AbstractC8930Fd0.m2312k(abstractC10481ce2.f22671e)) {
            ArrayList arrayList3 = abstractC10481ce2.f22672f;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size2) {
                    abstractC10481ce2.mo11104b((View) arrayList2.get(i));
                    i++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    abstractC10481ce2.mo11091C((View) arrayList.get(size3));
                }
            }
        }
    }
}
