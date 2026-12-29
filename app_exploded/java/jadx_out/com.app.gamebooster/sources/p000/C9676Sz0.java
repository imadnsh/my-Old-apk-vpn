package p000;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: Sz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9676Sz0 {

    /* renamed from: l */
    public static final int[] f14282l = {0, 0};

    /* renamed from: a */
    public HashMap f14283a;

    /* renamed from: b */
    public HashMap f14284b;

    /* renamed from: k */
    public final ViewGroup f14293k;

    /* renamed from: d */
    public final HashSet f14286d = new HashSet();

    /* renamed from: e */
    public int f14287e = -1;

    /* renamed from: f */
    public int f14288f = -1;

    /* renamed from: g */
    public int f14289g = 0;

    /* renamed from: h */
    public int f14290h = 0;

    /* renamed from: i */
    public volatile long f14291i = 0;

    /* renamed from: j */
    public boolean f14292j = true;

    /* renamed from: c */
    public final HashMap f14285c = new HashMap();

    public C9676Sz0(ViewGroup viewGroup) {
        this.f14293k = viewGroup;
    }

    /* renamed from: a */
    public static void m6886a(String str, C9171Jp1 c9171Jp1, MotionEvent motionEvent, ArrayList arrayList, EventDispatcher eventDispatcher) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            eventDispatcher.mo85g(C9225Kp1.m4196c(str, ((Ic2) it.next()).f6492a, c9171Jp1, motionEvent));
        }
    }

    /* renamed from: b */
    public static ArrayList m6887b(List list, EnumC9333Mp1 enumC9333Mp1, EnumC9333Mp1 enumC9333Mp12, boolean z) {
        ArrayList arrayList = new ArrayList(list);
        if (!z) {
            boolean z2 = false;
            for (int size = list.size() - 1; size >= 0; size--) {
                View view = ((Ic2) list.get(size)).f6493b;
                if (!z2 && !C10987fk0.m29548V(view, enumC9333Mp12) && !C10987fk0.m29548V(view, enumC9333Mp1)) {
                    arrayList.remove(size);
                } else if (!z2 && C10987fk0.m29548V(view, enumC9333Mp12)) {
                    z2 = true;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static boolean m6888e(List list, EnumC9333Mp1 enumC9333Mp1, EnumC9333Mp1 enumC9333Mp12) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Ic2 ic2 = (Ic2) it.next();
            if (C10987fk0.m29548V(ic2.f6493b, enumC9333Mp1) || C10987fk0.m29548V(ic2.f6493b, enumC9333Mp12)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final void m6889c(int i, C9171Jp1 c9171Jp1, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        int i2 = c9171Jp1.f7439b;
        HashMap hashMap = c9171Jp1.f7443f;
        List arrayList = i != -1 ? (List) hashMap.get(Integer.valueOf(i2)) : new ArrayList();
        HashMap hashMap2 = this.f14283a;
        List arrayList2 = (hashMap2 == null || !hashMap2.containsKey(Integer.valueOf(i2))) ? new ArrayList() : (List) this.f14283a.get(Integer.valueOf(i2));
        int i3 = 0;
        boolean z = false;
        boolean z2 = false;
        while (i3 < Math.min(arrayList.size(), arrayList2.size()) && ((Ic2) arrayList.get((arrayList.size() - 1) - i3)).equals(arrayList2.get((arrayList2.size() - 1) - i3))) {
            View view = ((Ic2) arrayList.get((arrayList.size() - 1) - i3)).f6493b;
            if (!z && C10987fk0.m29548V(view, EnumC9333Mp1.f9662h)) {
                z = true;
            }
            if (!z2 && C10987fk0.m29548V(view, EnumC9333Mp1.f9664j)) {
                z2 = true;
            }
            i3++;
        }
        if (i3 < Math.max(arrayList.size(), arrayList2.size())) {
            this.f14289g = (this.f14289g + 1) % Integer.MAX_VALUE;
            if (arrayList2.size() > 0) {
                int i4 = ((Ic2) arrayList2.get(0)).f6492a;
                if (m6888e(arrayList2, EnumC9333Mp1.f9669o, EnumC9333Mp1.f9670p)) {
                    eventDispatcher.mo85g(C9225Kp1.m4196c("topPointerOut", i4, c9171Jp1, motionEvent));
                }
                ArrayList m6887b = m6887b(arrayList2.subList(0, arrayList2.size() - i3), EnumC9333Mp1.f9663i, EnumC9333Mp1.f9664j, z2);
                if (m6887b.size() > 0) {
                    m6886a("topPointerLeave", c9171Jp1, motionEvent, m6887b, eventDispatcher);
                }
            }
            if (m6888e(arrayList, EnumC9333Mp1.f9671q, EnumC9333Mp1.f9672r)) {
                eventDispatcher.mo85g(C9225Kp1.m4196c("topPointerOver", i, c9171Jp1, motionEvent));
            }
            ArrayList m6887b2 = m6887b(arrayList.subList(0, arrayList.size() - i3), EnumC9333Mp1.f9661g, EnumC9333Mp1.f9662h, z);
            if (m6887b2.size() > 0) {
                Collections.reverse(m6887b2);
                m6886a("topPointerEnter", c9171Jp1, motionEvent, m6887b2, eventDispatcher);
            }
        }
        HashMap hashMap3 = new HashMap(hashMap);
        if (i == -1) {
            hashMap3.remove(Integer.valueOf(i2));
        }
        this.f14283a = hashMap3;
    }

    /* renamed from: d */
    public final void m6890d(MotionEvent motionEvent, EventDispatcher eventDispatcher, boolean z) {
        View view;
        int i;
        ArrayList arrayList;
        int i2;
        float[] fArr;
        char c;
        char c2;
        ViewGroup viewGroup;
        int i3;
        int[] iArr = f14282l;
        int actionMasked = motionEvent.getActionMasked();
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        int i4 = 0;
        if (actionMasked == 0) {
            this.f14291i = motionEvent.getEventTime();
            this.f14288f = motionEvent.getPointerId(0);
        } else if (actionMasked == 7) {
            this.f14286d.add(Integer.valueOf(pointerId));
        }
        ViewGroup viewGroup2 = this.f14293k;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        int i5 = 0;
        while (true) {
            int i6 = i4;
            if (i5 >= motionEvent.getPointerCount()) {
                break;
            }
            float x = motionEvent.getX(i5);
            float y = motionEvent.getY(i5);
            float[] fArr2 = new float[2];
            fArr2[i6] = x;
            fArr2[1] = y;
            float f = fArr2[i6];
            float f2 = fArr2[1];
            float[] fArr3 = Jc2.f7272a;
            AbstractC10379bz0.m10865q(viewGroup2, "viewGroup");
            UiThreadUtil.assertOnUiThread();
            float[] fArr4 = new float[2];
            fArr4[i6] = f;
            fArr4[1] = f2;
            ArrayList arrayList2 = new ArrayList();
            View m3851c = Jc2.m3851c(viewGroup2, arrayList2, fArr4);
            if (m3851c != null) {
                viewGroup = viewGroup2;
                View view2 = m3851c;
                int i7 = i6;
                while (view2 != null && view2.getId() <= 0) {
                    Object parent = view2.getParent();
                    int i8 = pointerId;
                    view2 = parent instanceof View ? (View) parent : null;
                    i7++;
                    pointerId = i8;
                }
                i3 = pointerId;
                if (i7 > 0 && i7 <= arrayList2.size()) {
                    arrayList2.subList(i7, arrayList2.size());
                }
                if (view2 != null) {
                    int reactTagForTouch = view2 instanceof InterfaceC10544cz1 ? ((InterfaceC10544cz1) view2).reactTagForTouch(fArr4[i6], fArr4[1]) : view2.getId();
                    if (reactTagForTouch != view2.getId()) {
                        arrayList2.add(i6, new Ic2(reactTagForTouch, null));
                    }
                }
            } else {
                viewGroup = viewGroup2;
                i3 = pointerId;
            }
            int pointerId2 = motionEvent.getPointerId(i5);
            hashMap.put(Integer.valueOf(pointerId2), fArr4);
            hashMap2.put(Integer.valueOf(pointerId2), arrayList2);
            hashMap3.put(Integer.valueOf(pointerId2), fArr2);
            Integer valueOf = Integer.valueOf(pointerId2);
            this.f14293k.getLocationOnScreen(iArr);
            hashMap4.put(valueOf, new float[]{fArr2[0] + iArr[0], fArr2[1] + iArr[1]});
            i5++;
            viewGroup2 = viewGroup;
            pointerId = i3;
            i4 = 0;
        }
        int i9 = pointerId;
        C9171Jp1 c9171Jp1 = new C9171Jp1(this.f14288f, i9, this.f14290h, LV1.m4350F(viewGroup2), hashMap, hashMap2, hashMap3, hashMap4, this.f14286d);
        boolean z2 = z && actionMasked == 10;
        if (z2) {
            HashMap hashMap5 = this.f14283a;
            List list = hashMap5 != null ? (List) hashMap5.get(Integer.valueOf(i9)) : null;
            if (list == null || list.isEmpty()) {
                return;
            }
            Ic2 ic2 = (Ic2) AbstractC8323vk.m35197h(1, list);
            i = ic2.f6492a;
            view = ic2.f6493b;
            hashMap2.put(Integer.valueOf(i9), new ArrayList());
        } else {
            List list2 = (List) hashMap2.get(Integer.valueOf(i9));
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            Ic2 ic22 = (Ic2) list2.get(0);
            int i10 = ic22.f6492a;
            view = ic22.f6493b;
            i = i10;
        }
        m6889c(i, c9171Jp1, motionEvent, eventDispatcher);
        switch (actionMasked) {
            case 0:
            case 5:
                List list3 = (List) hashMap2.get(Integer.valueOf(i9));
                this.f14289g = (this.f14289g + 1) % Integer.MAX_VALUE;
                if (!this.f14286d.contains(Integer.valueOf(i9))) {
                    if (m6888e(list3, EnumC9333Mp1.f9671q, EnumC9333Mp1.f9672r)) {
                        eventDispatcher.mo85g(C9225Kp1.m4196c("topPointerOver", i, c9171Jp1, motionEvent));
                    }
                    ArrayList m6887b = m6887b(list3, EnumC9333Mp1.f9661g, EnumC9333Mp1.f9662h, false);
                    Collections.reverse(m6887b);
                    m6886a("topPointerEnter", c9171Jp1, motionEvent, m6887b, eventDispatcher);
                }
                if (m6888e(list3, EnumC9333Mp1.f9657c, EnumC9333Mp1.f9658d)) {
                    this.f14285c.put(Integer.valueOf(i9), new ArrayList(list3));
                }
                if (m6888e(list3, EnumC9333Mp1.f9659e, EnumC9333Mp1.f9660f)) {
                    eventDispatcher.mo85g(C9225Kp1.m4196c("topPointerDown", i, c9171Jp1, motionEvent));
                    break;
                }
                break;
            case 1:
            case 6:
                this.f14289g = (this.f14289g + 1) % Integer.MAX_VALUE;
                HashSet hashSet = this.f14286d;
                List<Ic2> list4 = (List) hashMap2.get(Integer.valueOf(i9));
                if (m6888e(list4, EnumC9333Mp1.f9667m, EnumC9333Mp1.f9668n)) {
                    eventDispatcher.mo85g(C9225Kp1.m4196c("topPointerUp", i, c9171Jp1, motionEvent));
                }
                if (!hashSet.contains(Integer.valueOf(i9))) {
                    if (m6888e(list4, EnumC9333Mp1.f9669o, EnumC9333Mp1.f9670p)) {
                        eventDispatcher.mo85g(C9225Kp1.m4196c("topPointerOut", i, c9171Jp1, motionEvent));
                    }
                    m6886a("topPointerLeave", c9171Jp1, motionEvent, m6887b(list4, EnumC9333Mp1.f9663i, EnumC9333Mp1.f9664j, false), eventDispatcher);
                }
                List list5 = (List) this.f14285c.remove(Integer.valueOf(i9));
                if (list5 != null && m6888e(list4, EnumC9333Mp1.f9657c, EnumC9333Mp1.f9658d)) {
                    if (list5.isEmpty()) {
                        arrayList = new ArrayList();
                    } else if (list4.isEmpty()) {
                        arrayList = new ArrayList();
                    } else {
                        HashSet hashSet2 = new HashSet(list5);
                        ArrayList arrayList3 = new ArrayList();
                        for (Ic2 ic23 : list4) {
                            if (hashSet2.contains(ic23)) {
                                arrayList3.add(ic23);
                            }
                        }
                        arrayList = arrayList3;
                    }
                    if (!arrayList.isEmpty()) {
                        eventDispatcher.mo85g(C9225Kp1.m4196c("topClick", ((Ic2) arrayList.get(0)).f6492a, c9171Jp1, motionEvent));
                    }
                }
                if (motionEvent.getActionMasked() == 1) {
                    this.f14288f = -1;
                }
                hashSet.remove(Integer.valueOf(i9));
                break;
            case 2:
                m6892g(i, c9171Jp1, motionEvent, eventDispatcher);
                break;
            case 3:
                R81.m6235l(this.f14287e == -1, "Expected to not have already sent a cancel for this gesture");
                List list6 = (List) hashMap2.get(Integer.valueOf(i9));
                if (!list6.isEmpty() && view != null) {
                    if (m6888e(list6, EnumC9333Mp1.f9655a, EnumC9333Mp1.f9656b)) {
                        int i11 = ((Ic2) list6.get(0)).f6492a;
                        i2 = Integer.MAX_VALUE;
                        Rect rect = new Rect(0, 0, 1, 1);
                        this.f14293k.offsetDescendantRectToMyCoords(view, rect);
                        int[] iArr2 = {rect.top, rect.left};
                        float f3 = iArr2[0];
                        float f4 = iArr2[1];
                        HashMap hashMap6 = new HashMap(hashMap);
                        HashMap hashMap7 = new HashMap(hashMap3);
                        HashMap hashMap8 = new HashMap(hashMap4);
                        float[] fArr5 = {f3, f4};
                        Iterator it = hashMap6.entrySet().iterator();
                        while (it.hasNext()) {
                            ((Map.Entry) it.next()).setValue(fArr5);
                        }
                        float[] fArr6 = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
                        Iterator it2 = hashMap7.entrySet().iterator();
                        while (it2.hasNext()) {
                            ((Map.Entry) it2.next()).setValue(fArr6);
                        }
                        this.f14293k.getLocationOnScreen(iArr);
                        float[] fArr7 = {fArr5[0] + iArr[0], fArr5[1] + iArr[1]};
                        Iterator it3 = hashMap8.entrySet().iterator();
                        while (it3.hasNext()) {
                            ((Map.Entry) it3.next()).setValue(fArr7);
                        }
                        C9171Jp1 c9171Jp12 = new C9171Jp1(c9171Jp1.f7438a, c9171Jp1.f7439b, c9171Jp1.f7440c, c9171Jp1.f7441d, hashMap6, new HashMap(hashMap2), hashMap7, hashMap8, new HashSet(c9171Jp1.f7446i));
                        R81.m6236m(eventDispatcher);
                        eventDispatcher.mo85g(C9225Kp1.m4196c("topPointerCancel", i11, c9171Jp12, motionEvent));
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    this.f14289g = (this.f14289g + 1) % i2;
                    this.f14288f = -1;
                }
                m6889c(-1, c9171Jp1, motionEvent, eventDispatcher);
                break;
            case 4:
            case 8:
            default:
                AbstractC13498v50.m35073s("ReactNative", "Motion Event was ignored. Action=" + actionMasked + " Target=" + i);
                return;
            case 7:
                float[] fArr8 = (float[]) hashMap3.get(Integer.valueOf(i9));
                HashMap hashMap9 = this.f14284b;
                if (hashMap9 == null || !hashMap9.containsKey(Integer.valueOf(i9))) {
                    c = 0;
                    c2 = 1;
                    fArr = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
                } else {
                    fArr = (float[]) this.f14284b.get(Integer.valueOf(i9));
                    c = 0;
                    c2 = 1;
                }
                if (Math.abs(fArr[c] - fArr8[c]) > 0.1f || Math.abs(fArr[c2] - fArr8[c2]) > 0.1f) {
                    m6892g(i, c9171Jp1, motionEvent, eventDispatcher);
                    break;
                } else {
                    return;
                }
                break;
            case 9:
                return;
            case 10:
                if (z2) {
                    m6892g(i, c9171Jp1, motionEvent, eventDispatcher);
                    break;
                }
                break;
        }
        this.f14284b = new HashMap(c9171Jp1.f7444g);
        this.f14290h = motionEvent.getButtonState();
        this.f14286d.retainAll(this.f14284b.keySet());
    }

    /* renamed from: f */
    public final void m6891f(View view, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (this.f14287e != -1 || view == null) {
            return;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        this.f14293k.getLocationOnScreen(new int[2]);
        obtain.setLocation(motionEvent.getRawX() - r1[0], motionEvent.getRawY() - r1[1]);
        obtain.setAction(3);
        handleMotionEvent(obtain, eventDispatcher, false);
        this.f14287e = view.getId();
    }

    /* renamed from: g */
    public final void m6892g(int i, C9171Jp1 c9171Jp1, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (m6888e((List) c9171Jp1.f7443f.get(Integer.valueOf(c9171Jp1.f7439b)), EnumC9333Mp1.f9665k, EnumC9333Mp1.f9666l)) {
            short s = (short) (65535 & this.f14289g);
            C9225Kp1 c9225Kp1 = (C9225Kp1) C9225Kp1.f8212g.mo3940b();
            if (c9225Kp1 == null) {
                c9225Kp1 = new C9225Kp1();
            }
            R81.m6236m(motionEvent);
            c9225Kp1.init(c9171Jp1.f7441d, i, motionEvent.getEventTime());
            c9225Kp1.f8214b = "topPointerMove";
            c9225Kp1.f8213a = MotionEvent.obtain(motionEvent);
            c9225Kp1.f8215c = s;
            c9225Kp1.f8217e = c9171Jp1;
            eventDispatcher.mo85g(c9225Kp1);
        }
    }

    public void handleMotionEvent(MotionEvent motionEvent, EventDispatcher eventDispatcher, boolean z) {
        if (this.f14287e != -1) {
            return;
        }
        if (!z || !this.f14292j || motionEvent.getActionMasked() != 10) {
            m6890d(motionEvent, eventDispatcher, z);
        } else {
            this.f14292j = false;
            Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC9622Rz0(this, motionEvent, eventDispatcher, z));
        }
    }
}
