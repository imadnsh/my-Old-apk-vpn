package p000;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* renamed from: C2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C0134C2 {

    /* renamed from: c */
    public static final View.AccessibilityDelegate f1541c = new View.AccessibilityDelegate();

    /* renamed from: a */
    public final View.AccessibilityDelegate f1542a;

    /* renamed from: b */
    public final C0070B2 f1543b;

    public C0134C2() {
        this(f1541c);
    }

    /* renamed from: a */
    public boolean mo987a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f1542a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: b */
    public C0941O5 mo988b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f1542a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new C0941O5(accessibilityNodeProvider, 2);
        }
        return null;
    }

    /* renamed from: c */
    public void mo989c(View view, AccessibilityEvent accessibilityEvent) {
        this.f1542a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: d */
    public void mo990d(C1592Y2 c1592y2, View view) {
        this.f1542a.onInitializeAccessibilityNodeInfo(view, c1592y2.f18207a);
    }

    /* renamed from: e */
    public void mo991e(View view, AccessibilityEvent accessibilityEvent) {
        this.f1542a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: f */
    public boolean mo992f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f1542a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* renamed from: g */
    public boolean mo993g(View view, int i, Bundle bundle) {
        boolean z;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(2131362581);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= list.size()) {
                break;
            }
            C1267T2 c1267t2 = (C1267T2) list.get(i2);
            if (c1267t2.m6904a() == i) {
                Class cls = c1267t2.f14344c;
                InterfaceC8000r3 interfaceC8000r3 = c1267t2.f14345d;
                if (interfaceC8000r3 != null) {
                    if (cls != null) {
                        try {
                            if (cls.getDeclaredConstructor(null).newInstance(null) == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        } catch (Exception e) {
                            AbstractC6925S.m30752i("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: ".concat(cls.getName()), e);
                        }
                    }
                    z = interfaceC8000r3.mo2634n(view);
                }
            } else {
                i2++;
            }
        }
        z = false;
        if (!z) {
            z = this.f1542a.performAccessibilityAction(view, i, bundle);
        }
        if (z || i != 2131361808 || bundle == null) {
            return z;
        }
        int i3 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(2131362582);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i3)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            int i4 = 0;
            while (true) {
                if (clickableSpanArr == null || i4 >= clickableSpanArr.length) {
                    break;
                }
                if (clickableSpan.equals(clickableSpanArr[i4])) {
                    clickableSpan.onClick(view);
                    z2 = true;
                    break;
                }
                i4++;
            }
        }
        return z2;
    }

    /* renamed from: h */
    public void mo994h(View view, int i) {
        this.f1542a.sendAccessibilityEvent(view, i);
    }

    /* renamed from: i */
    public void mo995i(View view, AccessibilityEvent accessibilityEvent) {
        this.f1542a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C0134C2(View.AccessibilityDelegate accessibilityDelegate) {
        this.f1542a = accessibilityDelegate;
        this.f1543b = new C0070B2(this);
    }
}
