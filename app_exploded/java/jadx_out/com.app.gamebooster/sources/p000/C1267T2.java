package p000;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.media3.common.C1848C;

/* renamed from: T2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1267T2 {

    /* renamed from: e */
    public static final C1267T2 f14327e = new C1267T2(1, (String) null);

    /* renamed from: f */
    public static final C1267T2 f14328f = new C1267T2(2, (String) null);

    /* renamed from: g */
    public static final C1267T2 f14329g;

    /* renamed from: h */
    public static final C1267T2 f14330h;

    /* renamed from: i */
    public static final C1267T2 f14331i;

    /* renamed from: j */
    public static final C1267T2 f14332j;

    /* renamed from: k */
    public static final C1267T2 f14333k;

    /* renamed from: l */
    public static final C1267T2 f14334l;

    /* renamed from: m */
    public static final C1267T2 f14335m;

    /* renamed from: n */
    public static final C1267T2 f14336n;

    /* renamed from: o */
    public static final C1267T2 f14337o;

    /* renamed from: p */
    public static final C1267T2 f14338p;

    /* renamed from: q */
    public static final C1267T2 f14339q;

    /* renamed from: r */
    public static final C1267T2 f14340r;

    /* renamed from: s */
    public static final C1267T2 f14341s;

    /* renamed from: a */
    public final Object f14342a;

    /* renamed from: b */
    public final int f14343b;

    /* renamed from: c */
    public final Class f14344c;

    /* renamed from: d */
    public final InterfaceC8000r3 f14345d;

    static {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction8;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction9;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction10;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction11;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction12;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction13;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction14;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction15;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction16;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction17;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction18;
        new C1267T2(4, (String) null);
        new C1267T2(8, (String) null);
        f14329g = new C1267T2(16, (String) null);
        f14330h = new C1267T2(32, (String) null);
        f14331i = new C1267T2(64, (String) null);
        f14332j = new C1267T2(128, (String) null);
        new C1267T2(AbstractC7510k3.class, 256);
        new C1267T2(AbstractC7510k3.class, 512);
        new C1267T2(AbstractC7583l3.class, 1024);
        new C1267T2(AbstractC7583l3.class, 2048);
        f14333k = new C1267T2(4096, (String) null);
        f14334l = new C1267T2(8192, (String) null);
        new C1267T2(16384, (String) null);
        new C1267T2(32768, (String) null);
        new C1267T2(C1848C.DEFAULT_BUFFER_SEGMENT_SIZE, (String) null);
        new C1267T2(AbstractC7865p3.class, 131072);
        f14335m = new C1267T2(262144, (String) null);
        f14336n = new C1267T2(524288, (String) null);
        f14337o = new C1267T2(1048576, (String) null);
        new C1267T2(AbstractC7934q3.class, 2097152);
        int i = Build.VERSION.SDK_INT;
        new C1267T2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new C1267T2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, AbstractC7714n3.class);
        f14338p = new C1267T2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        f14339q = new C1267T2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        f14340r = new C1267T2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        f14341s = new C1267T2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        if (i >= 29) {
            accessibilityAction18 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP;
            accessibilityAction = accessibilityAction18;
        } else {
            accessibilityAction = null;
        }
        new C1267T2(accessibilityAction, R.id.accessibilityActionPageUp, null, null, null);
        if (i >= 29) {
            accessibilityAction17 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
            accessibilityAction2 = accessibilityAction17;
        } else {
            accessibilityAction2 = null;
        }
        new C1267T2(accessibilityAction2, R.id.accessibilityActionPageDown, null, null, null);
        new C1267T2(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        if (i >= 29) {
            accessibilityAction16 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
            accessibilityAction3 = accessibilityAction16;
        } else {
            accessibilityAction3 = null;
        }
        new C1267T2(accessibilityAction3, R.id.accessibilityActionPageRight, null, null, null);
        new C1267T2(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        new C1267T2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, AbstractC7780o3.class);
        new C1267T2(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, AbstractC7651m3.class);
        if (i >= 28) {
            accessibilityAction15 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
            accessibilityAction4 = accessibilityAction15;
        } else {
            accessibilityAction4 = null;
        }
        new C1267T2(accessibilityAction4, R.id.accessibilityActionShowTooltip, null, null, null);
        if (i >= 28) {
            accessibilityAction14 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
            accessibilityAction5 = accessibilityAction14;
        } else {
            accessibilityAction5 = null;
        }
        new C1267T2(accessibilityAction5, R.id.accessibilityActionHideTooltip, null, null, null);
        new C1267T2(i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        if (i >= 30) {
            accessibilityAction13 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
            accessibilityAction6 = accessibilityAction13;
        } else {
            accessibilityAction6 = null;
        }
        new C1267T2(accessibilityAction6, R.id.accessibilityActionImeEnter, null, null, null);
        new C1267T2(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        if (i >= 32) {
            accessibilityAction12 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
            accessibilityAction7 = accessibilityAction12;
        } else {
            accessibilityAction7 = null;
        }
        new C1267T2(accessibilityAction7, R.id.accessibilityActionDragDrop, null, null, null);
        if (i >= 32) {
            accessibilityAction11 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
            accessibilityAction8 = accessibilityAction11;
        } else {
            accessibilityAction8 = null;
        }
        new C1267T2(accessibilityAction8, R.id.accessibilityActionDragCancel, null, null, null);
        if (i >= 33) {
            accessibilityAction10 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
            accessibilityAction9 = accessibilityAction10;
        } else {
            accessibilityAction9 = null;
        }
        new C1267T2(accessibilityAction9, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new C1267T2(i >= 34 ? AbstractC0201D2.m1440a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
    }

    public C1267T2(int i, String str) {
        this(null, i, str, null, null);
    }

    /* renamed from: a */
    public final int m6904a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f14342a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1267T2)) {
            return false;
        }
        Object obj2 = ((C1267T2) obj).f14342a;
        Object obj3 = this.f14342a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f14342a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String m8358e = C1592Y2.m8358e(this.f14343b);
        if (m8358e.equals("ACTION_UNKNOWN")) {
            Object obj = this.f14342a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                m8358e = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(m8358e);
        return sb.toString();
    }

    public C1267T2(Class cls, int i) {
        this(null, i, null, null, cls);
    }

    public C1267T2(Object obj, int i, CharSequence charSequence, InterfaceC8000r3 interfaceC8000r3, Class cls) {
        this.f14343b = i;
        this.f14345d = interfaceC8000r3;
        if (obj == null) {
            this.f14342a = new AccessibilityNodeInfo.AccessibilityAction(i, charSequence);
        } else {
            this.f14342a = obj;
        }
        this.f14344c = cls;
    }
}
