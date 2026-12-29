package p000;

import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: je2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC11623je2 {

    /* renamed from: a */
    public static final C0376Fk f50174a = new C0376Fk();

    /* renamed from: b */
    public static final ThreadLocal f50175b = new ThreadLocal();

    /* renamed from: c */
    public static final ArrayList f50176c = new ArrayList();

    /* renamed from: a */
    public static void m31698a(ViewGroup viewGroup, AbstractC10481ce2 abstractC10481ce2) {
        ArrayList arrayList = f50176c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (abstractC10481ce2 == null) {
            abstractC10481ce2 = f50174a;
        }
        AbstractC10481ce2 clone = abstractC10481ce2.clone();
        m31700c(viewGroup, clone);
        viewGroup.setTag(2131362629, null);
        ViewTreeObserverOnPreDrawListenerC11460ie2 viewTreeObserverOnPreDrawListenerC11460ie2 = new ViewTreeObserverOnPreDrawListenerC11460ie2();
        viewTreeObserverOnPreDrawListenerC11460ie2.f47224a = clone;
        viewTreeObserverOnPreDrawListenerC11460ie2.f47225b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC11460ie2);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC11460ie2);
    }

    /* renamed from: b */
    public static C1969bi m31699b() {
        C1969bi c1969bi;
        ThreadLocal threadLocal = f50175b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (c1969bi = (C1969bi) weakReference.get()) != null) {
            return c1969bi;
        }
        C1969bi c1969bi2 = new C1969bi(0);
        threadLocal.set(new WeakReference(c1969bi2));
        return c1969bi2;
    }

    /* renamed from: c */
    public static void m31700c(ViewGroup viewGroup, AbstractC10481ce2 abstractC10481ce2) {
        ArrayList arrayList = (ArrayList) m31699b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AbstractC10481ce2) it.next()).mo11119z(viewGroup);
            }
        }
        if (abstractC10481ce2 != null) {
            abstractC10481ce2.m11107h(viewGroup, true);
        }
        if (viewGroup.getTag(2131362629) != null) {
            throw new ClassCastException();
        }
    }
}
