package p000;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* renamed from: ce2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC10481ce2 implements Cloneable {

    /* renamed from: C */
    public static final Animator[] f22661C = new Animator[0];

    /* renamed from: D */
    public static final int[] f22662D = {2, 1, 3, 4};

    /* renamed from: E */
    public static final C13916xh1 f22663E = new C13916xh1();

    /* renamed from: F */
    public static final ThreadLocal f22664F = new ThreadLocal();

    /* renamed from: A */
    public Wd2 f22665A;

    /* renamed from: B */
    public long f22666B;

    /* renamed from: l */
    public ArrayList f22678l;

    /* renamed from: m */
    public ArrayList f22679m;

    /* renamed from: n */
    public InterfaceC10155ae2[] f22680n;

    /* renamed from: w */
    public C13996y80 f22689w;

    /* renamed from: x */
    public AbstractC10216az0 f22690x;

    /* renamed from: z */
    public long f22692z;

    /* renamed from: a */
    public final String f22667a = getClass().getName();

    /* renamed from: b */
    public long f22668b = -1;

    /* renamed from: c */
    public long f22669c = -1;

    /* renamed from: d */
    public TimeInterpolator f22670d = null;

    /* renamed from: e */
    public final ArrayList f22671e = new ArrayList();

    /* renamed from: f */
    public final ArrayList f22672f = new ArrayList();

    /* renamed from: g */
    public ArrayList f22673g = null;

    /* renamed from: h */
    public RQ1 f22674h = new RQ1();

    /* renamed from: i */
    public RQ1 f22675i = new RQ1();

    /* renamed from: j */
    public C11949le2 f22676j = null;

    /* renamed from: k */
    public final int[] f22677k = f22662D;

    /* renamed from: o */
    public final ArrayList f22681o = new ArrayList();

    /* renamed from: p */
    public Animator[] f22682p = f22661C;

    /* renamed from: q */
    public int f22683q = 0;

    /* renamed from: r */
    public boolean f22684r = false;

    /* renamed from: s */
    public boolean f22685s = false;

    /* renamed from: t */
    public AbstractC10481ce2 f22686t = null;

    /* renamed from: u */
    public ArrayList f22687u = null;

    /* renamed from: v */
    public ArrayList f22688v = new ArrayList();

    /* renamed from: y */
    public C13916xh1 f22691y = f22663E;

    /* renamed from: c */
    public static void m11086c(RQ1 rq1, View view, C12275ne2 c12275ne2) {
        C1969bi c1969bi = (C1969bi) rq1.f13109a;
        C1969bi c1969bi2 = (C1969bi) rq1.f13112d;
        SparseArray sparseArray = (SparseArray) rq1.f13110b;
        ST0 st0 = (ST0) rq1.f13111c;
        c1969bi.put(view, c12275ne2);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        String m33417f = AbstractC12631pn2.m33417f(view);
        if (m33417f != null) {
            if (c1969bi2.containsKey(m33417f)) {
                c1969bi2.put(m33417f, null);
            } else {
                c1969bi2.put(m33417f, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (st0.m6721c(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    st0.m6723e(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) st0.m6720b(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    st0.m6723e(itemIdAtPosition, null);
                }
            }
        }
    }

    /* renamed from: q */
    public static C1969bi m11087q() {
        ThreadLocal threadLocal = f22664F;
        C1969bi c1969bi = (C1969bi) threadLocal.get();
        if (c1969bi != null) {
            return c1969bi;
        }
        C1969bi c1969bi2 = new C1969bi(0);
        threadLocal.set(c1969bi2);
        return c1969bi2;
    }

    /* renamed from: x */
    public static boolean m11088x(C12275ne2 c12275ne2, C12275ne2 c12275ne22, String str) {
        Object obj = c12275ne2.f53354a.get(str);
        Object obj2 = c12275ne22.f53354a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* renamed from: A */
    public void mo11089A() {
        C1969bi m11087q = m11087q();
        this.f22692z = 0L;
        for (int i = 0; i < this.f22688v.size(); i++) {
            Animator animator = (Animator) this.f22688v.get(i);
            Td2 td2 = (Td2) m11087q.get(animator);
            if (animator != null && td2 != null) {
                Animator animator2 = td2.f14872f;
                long j = this.f22669c;
                if (j >= 0) {
                    animator2.setDuration(j);
                }
                long j2 = this.f22668b;
                if (j2 >= 0) {
                    animator2.setStartDelay(animator2.getStartDelay() + j2);
                }
                TimeInterpolator timeInterpolator = this.f22670d;
                if (timeInterpolator != null) {
                    animator2.setInterpolator(timeInterpolator);
                }
                this.f22681o.add(animator);
                this.f22692z = Math.max(this.f22692z, animator.getTotalDuration());
            }
        }
        this.f22688v.clear();
    }

    /* renamed from: B */
    public AbstractC10481ce2 mo11090B(InterfaceC10155ae2 interfaceC10155ae2) {
        AbstractC10481ce2 abstractC10481ce2;
        ArrayList arrayList = this.f22687u;
        if (arrayList != null) {
            if (!arrayList.remove(interfaceC10155ae2) && (abstractC10481ce2 = this.f22686t) != null) {
                abstractC10481ce2.mo11090B(interfaceC10155ae2);
            }
            if (this.f22687u.size() == 0) {
                this.f22687u = null;
            }
        }
        return this;
    }

    /* renamed from: C */
    public void mo11091C(View view) {
        this.f22672f.remove(view);
    }

    /* renamed from: D */
    public void mo11092D(View view) {
        if (this.f22684r) {
            if (!this.f22685s) {
                ArrayList arrayList = this.f22681o;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f22682p);
                this.f22682p = f22661C;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.f22682p = animatorArr;
                m11118y(this, C12732qP1.f55508f, false);
            }
            this.f22684r = false;
        }
    }

    /* renamed from: E */
    public void mo11093E() {
        m11101M();
        C1969bi m11087q = m11087q();
        Iterator it = this.f22688v.iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (m11087q.containsKey(animator)) {
                m11101M();
                if (animator != null) {
                    animator.addListener(new Sd2(this, m11087q));
                    long j = this.f22669c;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.f22668b;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.f22670d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new C8277v3(this, 6));
                    animator.start();
                }
            }
        }
        this.f22688v.clear();
        m11111m();
    }

    /* renamed from: F */
    public void mo11094F(long j, long j2) {
        long j3 = this.f22692z;
        int i = 0;
        boolean z = j < j2;
        if ((j2 < 0 && j >= 0) || (j2 > j3 && j <= j3)) {
            this.f22685s = false;
            m11118y(this, C12732qP1.f55504b, z);
        }
        ArrayList arrayList = this.f22681o;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f22682p);
        this.f22682p = f22661C;
        while (i < size) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            ((AnimatorSet) animator).setCurrentPlayTime(Math.min(Math.max(0L, j), animator.getTotalDuration()));
            i++;
            j3 = j3;
        }
        long j4 = j3;
        this.f22682p = animatorArr;
        if ((j <= j4 || j2 > j4) && (j >= 0 || j2 < 0)) {
            return;
        }
        if (j > j4) {
            this.f22685s = true;
        }
        m11118y(this, C12732qP1.f55505c, z);
    }

    /* renamed from: G */
    public void mo11095G(long j) {
        this.f22669c = j;
    }

    /* renamed from: H */
    public void mo11096H(AbstractC10216az0 abstractC10216az0) {
        this.f22690x = abstractC10216az0;
    }

    /* renamed from: I */
    public void mo11097I(TimeInterpolator timeInterpolator) {
        this.f22670d = timeInterpolator;
    }

    /* renamed from: J */
    public void mo11098J(C13916xh1 c13916xh1) {
        if (c13916xh1 == null) {
            this.f22691y = f22663E;
        } else {
            this.f22691y = c13916xh1;
        }
    }

    /* renamed from: K */
    public void mo11099K(C13996y80 c13996y80) {
        this.f22689w = c13996y80;
    }

    /* renamed from: L */
    public void mo11100L(long j) {
        this.f22668b = j;
    }

    /* renamed from: M */
    public final void m11101M() {
        if (this.f22683q == 0) {
            m11118y(this, C12732qP1.f55504b, false);
            this.f22685s = false;
        }
        this.f22683q++;
    }

    /* renamed from: N */
    public String mo11102N(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f22669c != -1) {
            sb.append("dur(");
            sb.append(this.f22669c);
            sb.append(") ");
        }
        if (this.f22668b != -1) {
            sb.append("dly(");
            sb.append(this.f22668b);
            sb.append(") ");
        }
        if (this.f22670d != null) {
            sb.append("interp(");
            sb.append(this.f22670d);
            sb.append(") ");
        }
        ArrayList arrayList = this.f22671e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f22672f;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    /* renamed from: a */
    public void m11103a(InterfaceC10155ae2 interfaceC10155ae2) {
        if (this.f22687u == null) {
            this.f22687u = new ArrayList();
        }
        this.f22687u.add(interfaceC10155ae2);
    }

    /* renamed from: b */
    public void mo11104b(View view) {
        this.f22672f.add(view);
    }

    public void cancel() {
        ArrayList arrayList = this.f22681o;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f22682p);
        this.f22682p = f22661C;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.f22682p = animatorArr;
        m11118y(this, C12732qP1.f55506d, false);
    }

    /* renamed from: d */
    public abstract void mo4551d(C12275ne2 c12275ne2);

    /* renamed from: e */
    public final void m11105e(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        ArrayList arrayList = this.f22673g;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.f22673g.get(i)).isInstance(view)) {
                    return;
                }
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            C12275ne2 c12275ne2 = new C12275ne2(view);
            if (z) {
                mo3427g(c12275ne2);
            } else {
                mo4551d(c12275ne2);
            }
            c12275ne2.f53356c.add(this);
            mo11106f(c12275ne2);
            if (z) {
                m11086c(this.f22674h, view, c12275ne2);
            } else {
                m11086c(this.f22675i, view, c12275ne2);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                m11105e(viewGroup.getChildAt(i2), z);
            }
        }
    }

    /* renamed from: f */
    public void mo11106f(C12275ne2 c12275ne2) {
        if (this.f22689w != null) {
            HashMap hashMap = c12275ne2.f53354a;
            if (hashMap.isEmpty()) {
                return;
            }
            this.f22689w.getClass();
            String[] strArr = C13996y80.f60939e;
            for (int i = 0; i < 2; i++) {
                if (!hashMap.containsKey(strArr[i])) {
                    this.f22689w.getClass();
                    View view = c12275ne2.f53355b;
                    Integer num = (Integer) hashMap.get("android:visibility:visibility");
                    if (num == null) {
                        num = Integer.valueOf(view.getVisibility());
                    }
                    hashMap.put("android:visibilityPropagation:visibility", num);
                    int[] iArr = {r5, 0};
                    view.getLocationOnScreen(iArr);
                    int round = Math.round(view.getTranslationX()) + iArr[0];
                    iArr[0] = (view.getWidth() / 2) + round;
                    int round2 = Math.round(view.getTranslationY()) + iArr[1];
                    iArr[1] = round2;
                    iArr[1] = (view.getHeight() / 2) + round2;
                    hashMap.put("android:visibilityPropagation:center", iArr);
                    return;
                }
            }
        }
    }

    /* renamed from: g */
    public abstract void mo3427g(C12275ne2 c12275ne2);

    /* renamed from: h */
    public final void m11107h(ViewGroup viewGroup, boolean z) {
        m11108i(z);
        ArrayList arrayList = this.f22671e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f22672f;
        if (size <= 0 && arrayList2.size() <= 0) {
            m11105e(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View findViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (findViewById != null) {
                C12275ne2 c12275ne2 = new C12275ne2(findViewById);
                if (z) {
                    mo3427g(c12275ne2);
                } else {
                    mo4551d(c12275ne2);
                }
                c12275ne2.f53356c.add(this);
                mo11106f(c12275ne2);
                if (z) {
                    m11086c(this.f22674h, findViewById, c12275ne2);
                } else {
                    m11086c(this.f22675i, findViewById, c12275ne2);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            C12275ne2 c12275ne22 = new C12275ne2(view);
            if (z) {
                mo3427g(c12275ne22);
            } else {
                mo4551d(c12275ne22);
            }
            c12275ne22.f53356c.add(this);
            mo11106f(c12275ne22);
            if (z) {
                m11086c(this.f22674h, view, c12275ne22);
            } else {
                m11086c(this.f22675i, view, c12275ne22);
            }
        }
    }

    /* renamed from: i */
    public final void m11108i(boolean z) {
        if (z) {
            ((C1969bi) this.f22674h.f13109a).clear();
            ((SparseArray) this.f22674h.f13110b).clear();
            ((ST0) this.f22674h.f13111c).m6719a();
        } else {
            ((C1969bi) this.f22675i.f13109a).clear();
            ((SparseArray) this.f22675i.f13110b).clear();
            ((ST0) this.f22675i.f13111c).m6719a();
        }
    }

    @Override // 
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public AbstractC10481ce2 clone() {
        try {
            AbstractC10481ce2 abstractC10481ce2 = (AbstractC10481ce2) super.clone();
            abstractC10481ce2.f22688v = new ArrayList();
            abstractC10481ce2.f22674h = new RQ1();
            abstractC10481ce2.f22675i = new RQ1();
            abstractC10481ce2.f22678l = null;
            abstractC10481ce2.f22679m = null;
            abstractC10481ce2.f22665A = null;
            abstractC10481ce2.f22686t = this;
            abstractC10481ce2.f22687u = null;
            return abstractC10481ce2;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: k */
    public Animator mo4552k(ViewGroup viewGroup, C12275ne2 c12275ne2, C12275ne2 c12275ne22) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x01b3, code lost:
    
        r1 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01c1, code lost:
    
        if (r31.getLayoutDirection() == r11) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01af, code lost:
    
        if (r31.getLayoutDirection() == r17) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01b1, code lost:
    
        r1 = 5;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0203  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo11110l(android.view.ViewGroup r31, p000.RQ1 r32, p000.RQ1 r33, java.util.ArrayList r34, java.util.ArrayList r35) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10481ce2.mo11110l(android.view.ViewGroup, RQ1, RQ1, java.util.ArrayList, java.util.ArrayList):void");
    }

    /* renamed from: m */
    public final void m11111m() {
        int i = this.f22683q - 1;
        this.f22683q = i;
        if (i == 0) {
            m11118y(this, C12732qP1.f55505c, false);
            for (int i2 = 0; i2 < ((ST0) this.f22674h.f13111c).m6725g(); i2++) {
                View view = (View) ((ST0) this.f22674h.f13111c).m6726h(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((ST0) this.f22675i.f13111c).m6725g(); i3++) {
                View view2 = (View) ((ST0) this.f22675i.f13111c).m6726h(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f22685s = true;
        }
    }

    /* renamed from: n */
    public void mo11112n() {
        ArrayList arrayList = this.f22673g;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(TextView.class)) {
            arrayList.add(TextView.class);
        }
        this.f22673g = arrayList;
    }

    /* renamed from: o */
    public final C12275ne2 m11113o(View view, boolean z) {
        C11949le2 c11949le2 = this.f22676j;
        if (c11949le2 != null) {
            return c11949le2.m11113o(view, z);
        }
        ArrayList arrayList = z ? this.f22678l : this.f22679m;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            C12275ne2 c12275ne2 = (C12275ne2) arrayList.get(i);
            if (c12275ne2 == null) {
                return null;
            }
            if (c12275ne2.f53355b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (C12275ne2) (z ? this.f22679m : this.f22678l).get(i);
        }
        return null;
    }

    /* renamed from: p */
    public final AbstractC10481ce2 m11114p() {
        C11949le2 c11949le2 = this.f22676j;
        return c11949le2 != null ? c11949le2.m11114p() : this;
    }

    /* renamed from: r */
    public String[] mo4553r() {
        return null;
    }

    /* renamed from: s */
    public final C12275ne2 m11115s(View view, boolean z) {
        C11949le2 c11949le2 = this.f22676j;
        if (c11949le2 != null) {
            return c11949le2.m11115s(view, z);
        }
        return (C12275ne2) ((C1969bi) (z ? this.f22674h : this.f22675i).f13109a).get(view);
    }

    /* renamed from: t */
    public boolean mo11116t() {
        return !this.f22681o.isEmpty();
    }

    public final String toString() {
        return mo11102N("");
    }

    /* renamed from: u */
    public boolean mo3428u() {
        return this instanceof C7705mv;
    }

    /* renamed from: v */
    public boolean mo4554v(C12275ne2 c12275ne2, C12275ne2 c12275ne22) {
        if (c12275ne2 != null && c12275ne22 != null) {
            String[] mo4553r = mo4553r();
            if (mo4553r != null) {
                for (String str : mo4553r) {
                    if (m11088x(c12275ne2, c12275ne22, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = c12275ne2.f53354a.keySet().iterator();
                while (it.hasNext()) {
                    if (m11088x(c12275ne2, c12275ne22, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: w */
    public final boolean m11117w(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f22673g;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.f22673g.get(i)).isInstance(view)) {
                    return false;
                }
            }
        }
        ArrayList arrayList2 = this.f22671e;
        int size2 = arrayList2.size();
        ArrayList arrayList3 = this.f22672f;
        return (size2 == 0 && arrayList3.size() == 0) || arrayList2.contains(Integer.valueOf(id)) || arrayList3.contains(view);
    }

    /* renamed from: y */
    public final void m11118y(AbstractC10481ce2 abstractC10481ce2, C12732qP1 c12732qP1, boolean z) {
        AbstractC10481ce2 abstractC10481ce22 = this.f22686t;
        if (abstractC10481ce22 != null) {
            abstractC10481ce22.m11118y(abstractC10481ce2, c12732qP1, z);
        }
        ArrayList arrayList = this.f22687u;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f22687u.size();
        InterfaceC10155ae2[] interfaceC10155ae2Arr = this.f22680n;
        if (interfaceC10155ae2Arr == null) {
            interfaceC10155ae2Arr = new InterfaceC10155ae2[size];
        }
        this.f22680n = null;
        InterfaceC10155ae2[] interfaceC10155ae2Arr2 = (InterfaceC10155ae2[]) this.f22687u.toArray(interfaceC10155ae2Arr);
        for (int i = 0; i < size; i++) {
            InterfaceC10155ae2 interfaceC10155ae2 = interfaceC10155ae2Arr2[i];
            switch (c12732qP1.f55509a) {
                case 10:
                    interfaceC10155ae2.mo2962b(abstractC10481ce2);
                    break;
                case 11:
                    interfaceC10155ae2.mo9305g(abstractC10481ce2);
                    break;
                case 12:
                    interfaceC10155ae2.mo2964d(abstractC10481ce2);
                    break;
                case 13:
                    interfaceC10155ae2.mo2961a();
                    break;
                default:
                    interfaceC10155ae2.mo2963c();
                    break;
            }
            interfaceC10155ae2Arr2[i] = null;
        }
        this.f22680n = interfaceC10155ae2Arr2;
    }

    /* renamed from: z */
    public void mo11119z(View view) {
        if (this.f22685s) {
            return;
        }
        ArrayList arrayList = this.f22681o;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f22682p);
        this.f22682p = f22661C;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.f22682p = animatorArr;
        m11118y(this, C12732qP1.f55507e, false);
        this.f22684r = true;
    }
}
