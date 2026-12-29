package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.WeakHashMap;
import p000.AbstractC10379bz0;
import p000.AbstractC12631pn2;
import p000.AbstractC13935xn2;
import p000.AbstractC8207tz;
import p000.AbstractC8539yz;
import p000.AbstractC9327Mm1;
import p000.C1969bi;
import p000.RunnableC0555IP;
import p000.XX1;

/* renamed from: androidx.fragment.app.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1815h {

    /* renamed from: a */
    public final ViewGroup f21004a;

    /* renamed from: b */
    public final ArrayList f21005b;

    /* renamed from: c */
    public final ArrayList f21006c;

    /* renamed from: d */
    public boolean f21007d;

    /* renamed from: e */
    public boolean f21008e;

    /* renamed from: f */
    public boolean f21009f;

    public C1815h(ViewGroup viewGroup) {
        AbstractC10379bz0.m10865q(viewGroup, "container");
        this.f21004a = viewGroup;
        this.f21005b = new ArrayList();
        this.f21006c = new ArrayList();
    }

    /* renamed from: f */
    public static void m9817f(C1969bi c1969bi, View view) {
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        String m33417f = AbstractC12631pn2.m33417f(view);
        if (m33417f != null) {
            c1969bi.put(m33417f, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    m9817f(c1969bi, childAt);
                }
            }
        }
    }

    /* renamed from: j */
    public static final C1815h m9818j(ViewGroup viewGroup, AbstractC1831x abstractC1831x) {
        AbstractC10379bz0.m10865q(viewGroup, "container");
        AbstractC10379bz0.m10865q(abstractC1831x, "fragmentManager");
        AbstractC10379bz0.m10864p(abstractC1831x.m9852K(), "fragmentManager.specialEffectsControllerFactory");
        Object tag = viewGroup.getTag(2131362548);
        if (tag instanceof C1815h) {
            return (C1815h) tag;
        }
        C1815h c1815h = new C1815h(viewGroup);
        viewGroup.setTag(2131362548, c1815h);
        return c1815h;
    }

    /* renamed from: k */
    public static boolean m9819k(ArrayList arrayList) {
        boolean z;
        Iterator it = arrayList.iterator();
        loop0: while (true) {
            z = true;
            while (it.hasNext()) {
                C1806E c1806e = (C1806E) it.next();
                if (!c1806e.f20958k.isEmpty()) {
                    ArrayList arrayList2 = c1806e.f20958k;
                    if (arrayList2 == null || !arrayList2.isEmpty()) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            if (!((XX1) it2.next()).mo8221a()) {
                                break;
                            }
                        }
                    }
                }
                z = false;
            }
            break loop0;
        }
        if (z) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                AbstractC8539yz.m36252x0(((C1806E) it3.next()).f20958k, arrayList3);
            }
            if (!arrayList3.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m9820a(C1806E c1806e) {
        AbstractC10379bz0.m10865q(c1806e, "operation");
        if (c1806e.f20956i) {
            int i = c1806e.f20948a;
            View requireView = c1806e.f20950c.requireView();
            AbstractC10379bz0.m10864p(requireView, "operation.fragment.requireView()");
            AbstractC9327Mm1.m4794a(i, requireView, this.f21004a);
            c1806e.f20956i = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0490, code lost:
    
        if (((android.animation.AnimatorSet) r5.f21692b) != null) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0496, code lost:
    
        r5 = r6.f20950c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x049e, code lost:
    
        if (r6.f20958k.isEmpty() != false) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x04c0, code lost:
    
        if (r6.f20948a != 3) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x04c2, code lost:
    
        r6.f20956i = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x04c7, code lost:
    
        r6.f20957j.add(new androidx.fragment.app.C1812e(r4));
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x04a4, code lost:
    
        if (androidx.fragment.app.AbstractC1831x.m9841M(r22) == false) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x04a6, code lost:
    
        android.util.Log.v(r15, "Ignoring Animator set on " + r5 + " as this Fragment was involved in a Transition.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0492, code lost:
    
        r1.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x04d4, code lost:
    
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x04dc, code lost:
    
        if (r1.hasNext() == false) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x04de, code lost:
    
        r3 = (androidx.fragment.app.C1811d) r1.next();
        r4 = r3.f20987a;
        r5 = r4.f20950c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x04ea, code lost:
    
        if (r2 != false) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0507, code lost:
    
        if (r8 == false) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0524, code lost:
    
        r4.f20957j.add(new androidx.fragment.app.C1810c(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x050d, code lost:
    
        if (androidx.fragment.app.AbstractC1831x.m9841M(r22) == false) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x050f, code lost:
    
        android.util.Log.v(r15, "Ignoring Animation set on " + r5 + " as Animations cannot run alongside Animators.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x04f0, code lost:
    
        if (androidx.fragment.app.AbstractC1831x.m9841M(r22) == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x04f2, code lost:
    
        android.util.Log.v(r15, "Ignoring Animation set on " + r5 + " as Animations cannot run alongside Transitions.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x052f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01cb, code lost:
    
        r7 = new java.util.ArrayList();
        r10 = new java.util.ArrayList();
        r11 = new p000.C1969bi(0);
        r12 = new java.util.ArrayList<>();
        r13 = new java.util.ArrayList<>();
        r17 = r12;
        r12 = new p000.C1969bi(0);
        r18 = r13;
        r13 = new p000.C1969bi(0);
        r19 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01f9, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01fe, code lost:
    
        if (r19.hasNext() == false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0200, code lost:
    
        r22 = r15;
        r15 = ((p000.C1094QP) r19.next()).f12453d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x020c, code lost:
    
        if (r15 == null) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x020e, code lost:
    
        if (r3 == null) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0210, code lost:
    
        r8 = r3.f20950c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0212, code lost:
    
        if (r4 == null) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0214, code lost:
    
        r6 = r4.f20950c;
        r15 = r5.mo1568y(r5.mo1556h(r15));
        r9 = r6.getSharedElementSourceNames();
        r23 = r1;
        p000.AbstractC10379bz0.m10864p(r9, "lastIn.fragment.sharedElementSourceNames");
        r1 = r8.getSharedElementSourceNames();
        r24 = r5;
        p000.AbstractC10379bz0.m10864p(r1, "firstOut.fragment.sharedElementSourceNames");
        r5 = r8.getSharedElementTargetNames();
        r25 = r7;
        p000.AbstractC10379bz0.m10864p(r5, "firstOut.fragment.sharedElementTargetNames");
        r7 = r5.size();
        r26 = r10;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0247, code lost:
    
        if (r10 >= r7) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0249, code lost:
    
        r17 = r7;
        r7 = r9.indexOf(r5.get(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0253, code lost:
    
        if (r7 == (-1)) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0255, code lost:
    
        r9.set(r7, r1.get(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x025c, code lost:
    
        r10 = r10 + 1;
        r7 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0261, code lost:
    
        r1 = r6.getSharedElementTargetNames();
        p000.AbstractC10379bz0.m10864p(r1, "lastIn.fragment.sharedElementTargetNames");
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x026a, code lost:
    
        if (r29 != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x026c, code lost:
    
        r8.getExitTransitionCallback();
        r6.getEnterTransitionCallback();
        r5 = new kotlin.Pair(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0287, code lost:
    
        if (r5.f51157a != null) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x028b, code lost:
    
        if (r5.f51158b != null) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x028d, code lost:
    
        r5 = r9.size();
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0292, code lost:
    
        if (r10 >= r5) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0294, code lost:
    
        r7 = r9.get(r10);
        p000.AbstractC10379bz0.m10864p(r7, "exitingNames[i]");
        r14 = r1.get(r10);
        p000.AbstractC10379bz0.m10864p(r14, "enteringNames[i]");
        r11.put(r7, r14);
        r10 = r10 + 1;
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x02ba, code lost:
    
        if (androidx.fragment.app.AbstractC1831x.m9841M(r22) == false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x02bc, code lost:
    
        android.util.Log.v("FragmentManager", ">>> entering view names <<<");
        r5 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x02cb, code lost:
    
        if (r5.hasNext() == false) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x02cd, code lost:
    
        android.util.Log.v("FragmentManager", "Name: " + r5.next());
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x02e3, code lost:
    
        android.util.Log.v("FragmentManager", ">>> exiting view names <<<");
        r5 = r9.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02f0, code lost:
    
        if (r5.hasNext() == false) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x02f2, code lost:
    
        android.util.Log.v("FragmentManager", "Name: " + r5.next());
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0308, code lost:
    
        r5 = r8.mView;
        p000.AbstractC10379bz0.m10864p(r5, "firstOut.fragment.mView");
        m9817f(r12, r5);
        r12.m10699n(r9);
        r11.m10699n(r12.keySet());
        r5 = r6.mView;
        p000.AbstractC10379bz0.m10864p(r5, "lastIn.fragment.mView");
        m9817f(r13, r5);
        r13.m10699n(r1);
        r13.m10699n(r11.values());
        r5 = p000.AbstractC14065yd0.f61304a;
        r5 = r11.f22544c - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0337, code lost:
    
        if ((-1) >= r5) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0343, code lost:
    
        if (r13.containsKey((java.lang.String) r11.m11055j(r5)) != false) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0345, code lost:
    
        r11.mo7767h(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0348, code lost:
    
        r5 = r5 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x034b, code lost:
    
        r8 = 18;
        p000.AbstractC8539yz.m36254z0(r12.entrySet(), new p000.C8150t7(r11.keySet(), r8), false);
        p000.AbstractC8539yz.m36254z0(r13.entrySet(), new p000.C8150t7(r11.values(), r8), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0372, code lost:
    
        if (r11.isEmpty() == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x03b3, code lost:
    
        r17 = r1;
        r8 = 0;
        r18 = r9;
        r6 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x03bb, code lost:
    
        r15 = r22;
        r1 = r23;
        r5 = r24;
        r7 = r25;
        r10 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0374, code lost:
    
        android.util.Log.i("FragmentManager", "Ignoring shared elements transition " + r15 + " between " + r3 + " and " + r4 + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
        r25.clear();
        r26.clear();
        r17 = r1;
        r8 = 0;
        r18 = r9;
        r15 = r22;
        r1 = r23;
        r5 = r24;
        r7 = r25;
        r10 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x03cc, code lost:
    
        throw new java.lang.ClassCastException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x03d2, code lost:
    
        throw new java.lang.ClassCastException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0279, code lost:
    
        r8.getEnterTransitionCallback();
        r6.getExitTransitionCallback();
        r5 = new kotlin.Pair(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x03d3, code lost:
    
        r23 = r1;
        r24 = r5;
        r25 = r7;
        r26 = r10;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e6, code lost:
    
        r8 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x03dd, code lost:
    
        r23 = r1;
        r24 = r5;
        r25 = r7;
        r5 = r8;
        r26 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x03ea, code lost:
    
        r23 = r1;
        r24 = r5;
        r25 = r7;
        r26 = r10;
        r22 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x03f5, code lost:
    
        if (r6 != null) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x03fb, code lost:
    
        if (r5.isEmpty() == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x03ff, code lost:
    
        r1 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0407, code lost:
    
        if (r1.hasNext() == false) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0411, code lost:
    
        if (((p000.C1094QP) r1.next()).f12451b != null) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0414, code lost:
    
        r15 = "FragmentManager";
        r1 = new androidx.fragment.app.C1814g(r5, r3, r4, r24, r6, r25, r26, r11, r17, r18, r12, r13, r29);
        r2 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0431, code lost:
    
        if (r2.hasNext() == false) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0433, code lost:
    
        ((p000.C1094QP) r2.next()).f20987a.f20957j.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a6, code lost:
    
        r4 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ad, code lost:
    
        if (androidx.fragment.app.AbstractC1831x.m9841M(2) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00af, code lost:
    
        android.util.Log.v("FragmentManager", "Executing operations from " + r3 + " to " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        r1 = new java.util.ArrayList();
        r5 = new java.util.ArrayList();
        r6 = ((androidx.fragment.app.C1806E) p000.AbstractC8207tz.m34804Z0(r28)).f20950c;
        r7 = r28.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e2, code lost:
    
        if (r7.hasNext() == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e4, code lost:
    
        r8 = ((androidx.fragment.app.C1806E) r7.next()).f20950c.mAnimationInfo;
        r11 = r6.mAnimationInfo;
        r8.f17048b = r11.f17048b;
        r8.f17049c = r11.f17049c;
        r8.f17050d = r11.f17050d;
        r8.f17051e = r11.f17051e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0101, code lost:
    
        r6 = r28.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0105, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x010c, code lost:
    
        if (r6.hasNext() == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x010e, code lost:
    
        r7 = (androidx.fragment.app.C1806E) r6.next();
        r1.add(new androidx.fragment.app.C1811d(r7, r29));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x011e, code lost:
    
        if (r29 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0120, code lost:
    
        if (r7 != r3) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0122, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x012a, code lost:
    
        r5.add(new p000.C1094QP(r7, r29, r11));
        r7.f20951d.add(new p000.RunnableC0555IP(r27, r7, r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0125, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0127, code lost:
    
        if (r7 != r4) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x013b, code lost:
    
        r6 = new java.util.ArrayList();
        r5 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0148, code lost:
    
        if (r5.hasNext() == false) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x014a, code lost:
    
        r7 = r5.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0155, code lost:
    
        if (((p000.C1094QP) r7).m9812a() != false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0157, code lost:
    
        r6.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x015b, code lost:
    
        r5 = new java.util.ArrayList();
        r6 = r6.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0168, code lost:
    
        if (r6.hasNext() == false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016a, code lost:
    
        r7 = r6.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0175, code lost:
    
        if (((p000.C1094QP) r7).m6011b() == null) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0177, code lost:
    
        r5.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017b, code lost:
    
        r6 = r5.iterator();
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0185, code lost:
    
        if (r6.hasNext() == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0187, code lost:
    
        r10 = (p000.C1094QP) r6.next();
        r11 = r10.m6011b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0191, code lost:
    
        if (r5 == null) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0193, code lost:
    
        if (r11 != r5) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01c0, code lost:
    
        throw new java.lang.IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + r10.f20987a.f20950c + " returned Transition " + r10.f12451b + " which uses a different Transition type than other Fragments.").toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01c1, code lost:
    
        r5 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c3, code lost:
    
        if (r5 != null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01c5, code lost:
    
        r23 = r1;
        r22 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x03fd, code lost:
    
        r15 = "FragmentManager";
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0441, code lost:
    
        r1 = new java.util.ArrayList();
        r2 = new java.util.ArrayList();
        r3 = r23.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0453, code lost:
    
        if (r3.hasNext() == false) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0455, code lost:
    
        p000.AbstractC8539yz.m36252x0(((androidx.fragment.app.C1811d) r3.next()).f20987a.f20958k, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0463, code lost:
    
        r2 = r2.isEmpty();
        r3 = r23.iterator();
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0470, code lost:
    
        if (r3.hasNext() == false) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0472, code lost:
    
        r4 = (androidx.fragment.app.C1811d) r3.next();
        r5 = r27.f21004a.getContext();
        r6 = r4.f20987a;
        p000.AbstractC10379bz0.m10864p(r5, "context");
        r5 = r4.m9811b(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0489, code lost:
    
        if (r5 != null) goto L233;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m9821b(java.util.ArrayList r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 1328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C1815h.m9821b(java.util.ArrayList, boolean):void");
    }

    /* renamed from: c */
    public final void m9822c(List list) {
        AbstractC10379bz0.m10865q(list, "operations");
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            AbstractC8539yz.m36252x0(((C1806E) it.next()).f20958k, arrayList);
        }
        List m34825u1 = AbstractC8207tz.m34825u1(AbstractC8207tz.m34829y1(arrayList));
        int size = m34825u1.size();
        for (int i = 0; i < size; i++) {
            ((XX1) m34825u1.get(i)).mo8223c(this.f21004a);
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            m9820a((C1806E) list.get(i2));
        }
        List m34825u12 = AbstractC8207tz.m34825u1(list2);
        int size3 = m34825u12.size();
        for (int i3 = 0; i3 < size3; i3++) {
            C1806E c1806e = (C1806E) m34825u12.get(i3);
            if (c1806e.f20958k.isEmpty()) {
                c1806e.m9794b();
            }
        }
    }

    /* renamed from: d */
    public final void m9823d(int i, int i2, C1802A c1802a) {
        synchronized (this.f21005b) {
            try {
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1802a.f20933c;
                AbstractC10379bz0.m10864p(abstractComponentCallbacksC1822o, "fragmentStateManager.fragment");
                C1806E m9825g = m9825g(abstractComponentCallbacksC1822o);
                if (m9825g == null) {
                    AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = c1802a.f20933c;
                    if (!abstractComponentCallbacksC1822o2.mTransitioning && !abstractComponentCallbacksC1822o2.mRemoving) {
                        m9825g = null;
                    }
                    m9825g = m9826h(abstractComponentCallbacksC1822o2);
                }
                if (m9825g != null) {
                    m9825g.m9796d(i, i2);
                    return;
                }
                final C1806E c1806e = new C1806E(i, i2, c1802a);
                this.f21005b.add(c1806e);
                c1806e.f20951d.add(new Runnable() { // from class: androidx.fragment.app.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1815h c1815h = C1815h.this;
                        ArrayList arrayList = c1815h.f21005b;
                        C1806E c1806e2 = c1806e;
                        if (arrayList.contains(c1806e2)) {
                            int i3 = c1806e2.f20948a;
                            View view = c1806e2.f20950c.mView;
                            AbstractC10379bz0.m10864p(view, "operation.fragment.mView");
                            AbstractC9327Mm1.m4794a(i3, view, c1815h.f21004a);
                        }
                    }
                });
                c1806e.f20951d.add(new RunnableC0555IP(this, c1806e, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public final void m9824e() {
        boolean z;
        if (this.f21009f) {
            return;
        }
        if (!this.f21004a.isAttachedToWindow()) {
            m9827i();
            this.f21008e = false;
            return;
        }
        synchronized (this.f21005b) {
            try {
                ArrayList m34826v1 = AbstractC8207tz.m34826v1(this.f21006c);
                this.f21006c.clear();
                Iterator it = m34826v1.iterator();
                while (true) {
                    z = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    C1806E c1806e = (C1806E) it.next();
                    if (this.f21005b.isEmpty() || !c1806e.f20950c.mTransitioning) {
                        z = false;
                    }
                    c1806e.f20954g = z;
                }
                Iterator it2 = m34826v1.iterator();
                while (it2.hasNext()) {
                    C1806E c1806e2 = (C1806E) it2.next();
                    if (this.f21007d) {
                        if (AbstractC1831x.m9841M(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + c1806e2);
                        }
                        c1806e2.m9794b();
                    } else {
                        if (AbstractC1831x.m9841M(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + c1806e2);
                        }
                        c1806e2.m9793a(this.f21004a);
                    }
                    this.f21007d = false;
                    if (!c1806e2.f20953f) {
                        this.f21006c.add(c1806e2);
                    }
                }
                if (!this.f21005b.isEmpty()) {
                    m9830n();
                    ArrayList m34826v12 = AbstractC8207tz.m34826v1(this.f21005b);
                    if (m34826v12.isEmpty()) {
                        return;
                    }
                    this.f21005b.clear();
                    this.f21006c.addAll(m34826v12);
                    if (AbstractC1831x.m9841M(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    m9821b(m34826v12, this.f21008e);
                    boolean m9819k = m9819k(m34826v12);
                    Iterator it3 = m34826v12.iterator();
                    boolean z2 = true;
                    while (it3.hasNext()) {
                        if (!((C1806E) it3.next()).f20950c.mTransitioning) {
                            z2 = false;
                        }
                    }
                    if (!z2 || m9819k) {
                        z = false;
                    }
                    this.f21007d = z;
                    if (AbstractC1831x.m9841M(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + m9819k + " \ntransition = " + z2);
                    }
                    if (!z2) {
                        m9829m(m34826v12);
                        m9822c(m34826v12);
                    } else if (m9819k) {
                        m9829m(m34826v12);
                        int size = m34826v12.size();
                        for (int i = 0; i < size; i++) {
                            m9820a((C1806E) m34826v12.get(i));
                        }
                    }
                    this.f21008e = false;
                    if (AbstractC1831x.m9841M(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public final C1806E m9825g(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        Object obj;
        Iterator it = this.f21005b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            C1806E c1806e = (C1806E) obj;
            if (AbstractC10379bz0.m10859k(c1806e.f20950c, abstractComponentCallbacksC1822o) && !c1806e.f20952e) {
                break;
            }
        }
        return (C1806E) obj;
    }

    /* renamed from: h */
    public final C1806E m9826h(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        Object obj;
        Iterator it = this.f21006c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            C1806E c1806e = (C1806E) obj;
            if (AbstractC10379bz0.m10859k(c1806e.f20950c, abstractComponentCallbacksC1822o) && !c1806e.f20952e) {
                break;
            }
        }
        return (C1806E) obj;
    }

    /* renamed from: i */
    public final void m9827i() {
        String str;
        String str2;
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean isAttachedToWindow = this.f21004a.isAttachedToWindow();
        synchronized (this.f21005b) {
            try {
                m9830n();
                m9829m(this.f21005b);
                ArrayList m34826v1 = AbstractC8207tz.m34826v1(this.f21006c);
                Iterator it = m34826v1.iterator();
                while (it.hasNext()) {
                    ((C1806E) it.next()).f20954g = false;
                }
                Iterator it2 = m34826v1.iterator();
                while (it2.hasNext()) {
                    C1806E c1806e = (C1806E) it2.next();
                    if (AbstractC1831x.m9841M(2)) {
                        if (isAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f21004a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + c1806e);
                    }
                    c1806e.m9793a(this.f21004a);
                }
                ArrayList m34826v12 = AbstractC8207tz.m34826v1(this.f21005b);
                Iterator it3 = m34826v12.iterator();
                while (it3.hasNext()) {
                    ((C1806E) it3.next()).f20954g = false;
                }
                Iterator it4 = m34826v12.iterator();
                while (it4.hasNext()) {
                    C1806E c1806e2 = (C1806E) it4.next();
                    if (AbstractC1831x.m9841M(2)) {
                        if (isAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.f21004a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + c1806e2);
                    }
                    c1806e2.m9793a(this.f21004a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: l */
    public final void m9828l() {
        Object obj;
        synchronized (this.f21005b) {
            try {
                m9830n();
                ArrayList arrayList = this.f21005b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    obj = listIterator.previous();
                    C1806E c1806e = (C1806E) obj;
                    View view = c1806e.f20950c.mView;
                    AbstractC10379bz0.m10864p(view, "operation.fragment.mView");
                    char c = 4;
                    if (view.getAlpha() != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || view.getVisibility() != 0) {
                        int visibility = view.getVisibility();
                        if (visibility == 0) {
                            c = 2;
                        } else if (visibility != 4) {
                            if (visibility != 8) {
                                throw new IllegalArgumentException("Unknown visibility " + visibility);
                            }
                            c = 3;
                        }
                    }
                    if (c1806e.f20948a == 2 && c != 2) {
                        break;
                    }
                }
                C1806E c1806e2 = (C1806E) obj;
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1806e2 != null ? c1806e2.f20950c : null;
                this.f21009f = abstractComponentCallbacksC1822o != null ? abstractComponentCallbacksC1822o.isPostponed() : false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: m */
    public final void m9829m(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C1806E c1806e = (C1806E) list.get(i);
            C1802A c1802a = c1806e.f20959l;
            if (!c1806e.f20955h) {
                c1806e.f20955h = true;
                int i2 = c1806e.f20949b;
                if (i2 == 2) {
                    AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1802a.f20933c;
                    AbstractC10379bz0.m10864p(abstractComponentCallbacksC1822o, "fragmentStateManager.fragment");
                    View findFocus = abstractComponentCallbacksC1822o.mView.findFocus();
                    if (findFocus != null) {
                        abstractComponentCallbacksC1822o.setFocusedView(findFocus);
                        if (AbstractC1831x.m9841M(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + abstractComponentCallbacksC1822o);
                        }
                    }
                    View requireView = c1806e.f20950c.requireView();
                    AbstractC10379bz0.m10864p(requireView, "this.fragment.requireView()");
                    if (requireView.getParent() == null) {
                        if (AbstractC1831x.m9841M(2)) {
                            Log.v("FragmentManager", "Adding fragment " + abstractComponentCallbacksC1822o + " view " + requireView + " to container in onStart");
                        }
                        c1802a.m9768b();
                        requireView.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    }
                    if (requireView.getAlpha() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && requireView.getVisibility() == 0) {
                        if (AbstractC1831x.m9841M(2)) {
                            Log.v("FragmentManager", "Making view " + requireView + " INVISIBLE in onStart");
                        }
                        requireView.setVisibility(4);
                    }
                    requireView.setAlpha(abstractComponentCallbacksC1822o.getPostOnViewCreatedAlpha());
                    if (AbstractC1831x.m9841M(2)) {
                        Log.v("FragmentManager", "Setting view alpha to " + abstractComponentCallbacksC1822o.getPostOnViewCreatedAlpha() + " in onStart");
                    }
                } else if (i2 == 3) {
                    AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = c1802a.f20933c;
                    AbstractC10379bz0.m10864p(abstractComponentCallbacksC1822o2, "fragmentStateManager.fragment");
                    View requireView2 = abstractComponentCallbacksC1822o2.requireView();
                    AbstractC10379bz0.m10864p(requireView2, "fragment.requireView()");
                    if (AbstractC1831x.m9841M(2)) {
                        Log.v("FragmentManager", "Clearing focus " + requireView2.findFocus() + " on view " + requireView2 + " for Fragment " + abstractComponentCallbacksC1822o2);
                    }
                    requireView2.clearFocus();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC8539yz.m36252x0(((C1806E) it.next()).f20958k, arrayList);
        }
        List m34825u1 = AbstractC8207tz.m34825u1(AbstractC8207tz.m34829y1(arrayList));
        int size2 = m34825u1.size();
        for (int i3 = 0; i3 < size2; i3++) {
            XX1 xx1 = (XX1) m34825u1.get(i3);
            xx1.getClass();
            ViewGroup viewGroup = this.f21004a;
            AbstractC10379bz0.m10865q(viewGroup, "container");
            if (!xx1.f17718a) {
                xx1.mo8225e(viewGroup);
            }
            xx1.f17718a = true;
        }
    }

    /* renamed from: n */
    public final void m9830n() {
        Iterator it = this.f21005b.iterator();
        while (it.hasNext()) {
            C1806E c1806e = (C1806E) it.next();
            int i = 2;
            if (c1806e.f20949b == 2) {
                View requireView = c1806e.f20950c.requireView();
                AbstractC10379bz0.m10864p(requireView, "fragment.requireView()");
                int visibility = requireView.getVisibility();
                if (visibility != 0) {
                    i = 4;
                    if (visibility != 4) {
                        if (visibility != 8) {
                            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(visibility, "Unknown visibility "));
                        }
                        i = 3;
                    }
                }
                c1806e.m9796d(i, 1);
            }
        }
    }
}
