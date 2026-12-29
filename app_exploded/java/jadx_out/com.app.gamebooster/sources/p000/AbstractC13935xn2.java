package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: xn2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC13935xn2 {

    /* renamed from: a */
    public static WeakHashMap f60606a;

    /* renamed from: b */
    public static Field f60607b;

    /* renamed from: c */
    public static boolean f60608c;

    /* renamed from: d */
    public static final int[] f60609d = {2131361812, 2131361813, 2131361824, 2131361835, 2131361838, 2131361839, 2131361840, 2131361841, 2131361842, 2131361843, 2131361814, 2131361815, 2131361816, 2131361817, 2131361818, 2131361819, 2131361820, 2131361821, 2131361822, 2131361823, 2131361825, 2131361826, 2131361827, 2131361828, 2131361829, 2131361830, 2131361831, 2131361832, 2131361833, 2131361834, 2131361836, 2131361837};

    /* renamed from: e */
    public static final C11813kn2 f60610e = new C11813kn2();

    /* renamed from: f */
    public static final ViewTreeObserverOnGlobalLayoutListenerC12139mn2 f60611f = new ViewTreeObserverOnGlobalLayoutListenerC12139mn2();

    /* renamed from: a */
    public static void m35841a(ViewGroup viewGroup, View view) {
        viewGroup.getOverlay().add(view);
        View view2 = (View) view.getParent();
        AbstractC10379bz0.m10865q(view2, "<this>");
        view2.setTag(2131362651, viewGroup);
    }

    /* renamed from: b */
    public static Ko2 m35842b(View view) {
        if (f60606a == null) {
            f60606a = new WeakHashMap();
        }
        Ko2 ko2 = (Ko2) f60606a.get(view);
        if (ko2 != null) {
            return ko2;
        }
        Ko2 ko22 = new Ko2(view);
        f60606a.put(view, ko22);
        return ko22;
    }

    /* renamed from: c */
    public static void m35843c(View view, Qt2 qt2) {
        int i = Build.VERSION.SDK_INT;
        WindowInsets m6118f = qt2.m6118f();
        if (m6118f != null) {
            WindowInsets m34991a = i >= 30 ? AbstractC13446un2.m34991a(view, m6118f) : AbstractC12302nn2.m32813a(view, m6118f);
            if (m34991a.equals(m6118f)) {
                return;
            }
            Qt2.m6113g(view, m34991a);
        }
    }

    /* renamed from: d */
    public static boolean m35844d(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = C13772wn2.f59970d;
        C13772wn2 c13772wn2 = (C13772wn2) view.getTag(2131362593);
        if (c13772wn2 == null) {
            c13772wn2 = new C13772wn2();
            c13772wn2.f59971a = null;
            c13772wn2.f59972b = null;
            c13772wn2.f59973c = null;
            view.setTag(2131362593, c13772wn2);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = c13772wn2.f59971a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = C13772wn2.f59970d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (c13772wn2.f59971a == null) {
                            c13772wn2.f59971a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = C13772wn2.f59970d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                c13772wn2.f59971a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    c13772wn2.f59971a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
        View m35509a = c13772wn2.m35509a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (m35509a != null && !KeyEvent.isModifierKey(keyCode)) {
                if (c13772wn2.f59972b == null) {
                    c13772wn2.f59972b = new SparseArray();
                }
                c13772wn2.f59972b.put(keyCode, new WeakReference(m35509a));
            }
        }
        return m35509a != null;
    }

    /* renamed from: e */
    public static C0134C2 m35845e(View view) {
        View.AccessibilityDelegate m35846f = m35846f(view);
        if (m35846f == null) {
            return null;
        }
        return m35846f instanceof C0070B2 ? ((C0070B2) m35846f).f770a : new C0134C2(m35846f);
    }

    /* renamed from: f */
    public static View.AccessibilityDelegate m35846f(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC13283tn2.m34755a(view);
        }
        if (f60608c) {
            return null;
        }
        if (f60607b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f60607b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f60608c = true;
                return null;
            }
        }
        try {
            Object obj = f60607b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f60608c = true;
            return null;
        }
    }

    /* renamed from: g */
    public static CharSequence m35847g(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = AbstractC13120sn2.m34419a(view);
        } else {
            tag = view.getTag(2131362584);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    /* renamed from: h */
    public static ArrayList m35848h(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(2131362581);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(2131362581, arrayList2);
        return arrayList2;
    }

    /* renamed from: i */
    public static String[] m35849i(C8115sf c8115sf) {
        return Build.VERSION.SDK_INT >= 31 ? AbstractC13609vn2.m35221a(c8115sf) : (String[]) c8115sf.getTag(2131362588);
    }

    /* renamed from: j */
    public static void m35850j(int i, View view) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = m35847g(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z ? 32 : 2048);
                obtain.setContentChangeTypes(i);
                if (z) {
                    obtain.getText().add(m35847g(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e) {
                        AbstractC6925S.m30752i("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(obtain2);
            obtain2.setEventType(32);
            obtain2.setContentChangeTypes(i);
            obtain2.setSource(view);
            view.onPopulateAccessibilityEvent(obtain2);
            obtain2.getText().add(m35847g(view));
            accessibilityManager.sendAccessibilityEvent(obtain2);
        }
    }

    /* renamed from: k */
    public static Qt2 m35851k(View view, Qt2 qt2) {
        WindowInsets m6118f = qt2.m6118f();
        if (m6118f != null) {
            WindowInsets m32814b = AbstractC12302nn2.m32814b(view, m6118f);
            if (!m32814b.equals(m6118f)) {
                return Qt2.m6113g(view, m32814b);
            }
        }
        return qt2;
    }

    /* renamed from: l */
    public static void m35852l(int i, View view) {
        int i2;
        if (i == -1) {
            i2 = -1;
        } else {
            int i3 = Build.VERSION.SDK_INT;
            i2 = 6;
            if (i3 < 34) {
                switch (i) {
                    case 21:
                    case 23:
                    case 26:
                        i = 6;
                        break;
                    case 22:
                    case 24:
                    case 27:
                        i = 4;
                        break;
                    case 25:
                        i = 0;
                        break;
                }
            }
            if (i3 < 30) {
                if (i != 12) {
                    if (i != 13) {
                        if (i != 16) {
                            if (i == 17) {
                                i2 = 0;
                            }
                        }
                    }
                }
                i2 = 1;
            }
            i2 = i;
        }
        if (i2 == -1) {
            return;
        }
        view.performHapticFeedback(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public static C1406VE m35853m(View view, C1406VE c1406ve) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c1406ve + ", view=" + view.getClass().getSimpleName() + C5126m4.j.f36037d + view.getId() + C5126m4.j.f36039e);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC13609vn2.m35222b(view, c1406ve);
        }
        P92 p92 = (P92) view.getTag(2131362587);
        InterfaceC11296he1 interfaceC11296he1 = f60610e;
        if (p92 == null) {
            if (view instanceof InterfaceC11296he1) {
                interfaceC11296he1 = (InterfaceC11296he1) view;
            }
            return interfaceC11296he1.mo30089a(c1406ve);
        }
        C1406VE m5544a = P92.m5544a(view, c1406ve);
        if (m5544a == null) {
            return null;
        }
        if (view instanceof InterfaceC11296he1) {
            interfaceC11296he1 = (InterfaceC11296he1) view;
        }
        return interfaceC11296he1.mo30089a(m5544a);
    }

    /* renamed from: n */
    public static void m35854n(int i, View view) {
        ArrayList m35848h = m35848h(view);
        for (int i2 = 0; i2 < m35848h.size(); i2++) {
            if (((C1267T2) m35848h.get(i2)).m6904a() == i) {
                m35848h.remove(i2);
                return;
            }
        }
    }

    /* renamed from: o */
    public static void m35855o(View view, C1267T2 c1267t2, InterfaceC8000r3 interfaceC8000r3) {
        if (interfaceC8000r3 == null) {
            m35854n(c1267t2.m6904a(), view);
            m35850j(0, view);
            return;
        }
        C1267T2 c1267t22 = new C1267T2(null, c1267t2.f14343b, null, interfaceC8000r3, c1267t2.f14344c);
        C0134C2 m35845e = m35845e(view);
        if (m35845e == null) {
            m35845e = new C0134C2();
        }
        m35857q(view, m35845e);
        m35854n(c1267t22.m6904a(), view);
        m35848h(view).add(c1267t22);
        m35850j(0, view);
    }

    /* renamed from: p */
    public static void m35856p(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC13283tn2.m34756b(view, context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    /* renamed from: q */
    public static void m35857q(View view, C0134C2 c0134c2) {
        if (c0134c2 == null && (m35846f(view) instanceof C0070B2)) {
            c0134c2 = new C0134C2();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c0134c2 == null ? null : c0134c2.f1543b);
    }

    /* renamed from: r */
    public static void m35858r(View view, CharSequence charSequence) {
        new C11976ln2(2131362584, CharSequence.class, 8, 28, 1).m2298f(view, charSequence);
        ViewTreeObserverOnGlobalLayoutListenerC12139mn2 viewTreeObserverOnGlobalLayoutListenerC12139mn2 = f60611f;
        if (charSequence == null) {
            viewTreeObserverOnGlobalLayoutListenerC12139mn2.f52752a.remove(view);
            view.removeOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC12139mn2);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC12139mn2);
        } else {
            viewTreeObserverOnGlobalLayoutListenerC12139mn2.f52752a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC12139mn2);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC12139mn2);
            }
        }
    }

    /* renamed from: s */
    public static void m35859s(View view, AbstractC12320nt2 abstractC12320nt2) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(abstractC12320nt2 != null ? new C12975rt2(abstractC12320nt2) : null);
            return;
        }
        PathInterpolator pathInterpolator = C12812qt2.f55837e;
        View.OnApplyWindowInsetsListener viewOnApplyWindowInsetsListenerC12649pt2 = abstractC12320nt2 != null ? new ViewOnApplyWindowInsetsListenerC12649pt2(view, abstractC12320nt2) : null;
        view.setTag(2131362595, viewOnApplyWindowInsetsListenerC12649pt2);
        if (view.getTag(2131362585) == null && view.getTag(2131362586) == null) {
            view.setOnApplyWindowInsetsListener(viewOnApplyWindowInsetsListenerC12649pt2);
        }
    }
}
