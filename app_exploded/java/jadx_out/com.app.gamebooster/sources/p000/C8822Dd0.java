package p000;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Dd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8822Dd0 extends AbstractC8930Fd0 {
    /* renamed from: z */
    public static boolean m1550z(Transition transition) {
        return (AbstractC8930Fd0.m2312k(transition.getTargetIds()) && AbstractC8930Fd0.m2312k(transition.getTargetNames()) && AbstractC8930Fd0.m2312k(transition.getTargetTypes())) ? false : true;
    }

    /* renamed from: A */
    public final void m1551A(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                m1551A(transitionSet.getTransitionAt(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (m1550z(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i < size) {
            transition.addTarget((View) arrayList2.get(i));
            i++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transition.removeTarget((View) arrayList.get(size2));
        }
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: a */
    public final void mo1552a(View view, Object obj) {
        ((Transition) obj).addTarget(view);
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: b */
    public final void mo1553b(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                mo1553b(transitionSet.getTransitionAt(i), arrayList);
                i++;
            }
            return;
        }
        if (m1550z(transition) || !AbstractC8930Fd0.m2312k(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            transition.addTarget((View) arrayList.get(i));
            i++;
        }
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: e */
    public final void mo1554e(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: g */
    public final boolean mo1555g(Object obj) {
        return obj instanceof Transition;
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: h */
    public final Object mo1556h(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: l */
    public final boolean mo1557l() {
        if (!AbstractC1831x.m9841M(4)) {
            return false;
        }
        Log.i("FragmentManager", "Predictive back not available using Framework Transitions. Please switch to AndroidX Transition 1.5.0 or higher to enable seeking.");
        return false;
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: m */
    public final boolean mo1558m(Object obj) {
        if (!AbstractC1831x.m9841M(2)) {
            return false;
        }
        Log.v("FragmentManager", "Predictive back not available for framework transition " + obj + ". Please switch to AndroidX Transition 1.5.0 or higher to enable seeking.");
        return false;
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: n */
    public final Object mo1559n(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            transition = new TransitionSet().addTransition(transition).addTransition(transition2).setOrdering(1);
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transition != null) {
            transitionSet.addTransition(transition);
        }
        transitionSet.addTransition(transition3);
        return transitionSet;
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: o */
    public final Object mo1560o(Object obj, Object obj2) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        transitionSet.addTransition((Transition) obj2);
        return transitionSet;
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: p */
    public final void mo1561p(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).addListener(new C8660Ad0(view, arrayList));
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: q */
    public final void mo1562q(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((Transition) obj).addListener(new C8714Bd0(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: s */
    public final void mo1563s(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            AbstractC8930Fd0.m2311j(view, rect);
            ((Transition) obj).setEpicenterCallback(new C14227zd0(0, rect));
        }
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: t */
    public final void mo1564t(Object obj, Rect rect) {
        ((Transition) obj).setEpicenterCallback(new C14227zd0(1, rect));
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: u */
    public final void mo1565u(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, Object obj, C7923pu c7923pu, Runnable runnable) {
        ((Transition) obj).addListener(new C8768Cd0(runnable));
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: w */
    public final void mo1566w(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC8930Fd0.m2310f((View) arrayList.get(i), targets);
        }
        targets.add(view);
        arrayList.add(view);
        mo1553b(transitionSet, arrayList);
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: x */
    public final void mo1567x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            m1551A(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // p000.AbstractC8930Fd0
    /* renamed from: y */
    public final Object mo1568y(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }
}
