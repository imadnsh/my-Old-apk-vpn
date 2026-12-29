package p000;

import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.ironsource.C5126m4;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* renamed from: p52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12522p52 extends ViewGroup implements InterfaceC13088sd0 {

    /* renamed from: p */
    public static final /* synthetic */ InterfaceC12711qF0[] f54573p;

    /* renamed from: a */
    public final S92 f54574a;

    /* renamed from: b */
    public WeakReference f54575b;

    /* renamed from: c */
    public C13011s52 f54576c;

    /* renamed from: d */
    public String f54577d;

    /* renamed from: e */
    public final C12356o52 f54578e;

    /* renamed from: f */
    public final C12356o52 f54579f;

    /* renamed from: g */
    public final C12356o52 f54580g;

    /* renamed from: h */
    public final C12356o52 f54581h;

    /* renamed from: i */
    public final C12356o52 f54582i;

    /* renamed from: j */
    public final C12356o52 f54583j;

    /* renamed from: k */
    public final C12356o52 f54584k;

    /* renamed from: l */
    public final C12356o52 f54585l;

    /* renamed from: m */
    public boolean f54586m;

    /* renamed from: n */
    public boolean f54587n;

    /* renamed from: o */
    public boolean f54588o;

    static {
        L31 l31 = new L31(C12522p52.class, "tabTitle", "getTabTitle()Ljava/lang/String;", 0);
        JF1 jf1 = IF1.f6249a;
        f54573p = new InterfaceC12711qF0[]{jf1.mo3772f(l31), AbstractC9327Mm1.m4801h(C12522p52.class, "badgeValue", "getBadgeValue()Ljava/lang/String;", 0, jf1), AbstractC9327Mm1.m4801h(C12522p52.class, "tabBarItemBadgeTextColor", "getTabBarItemBadgeTextColor()Ljava/lang/Integer;", 0, jf1), AbstractC9327Mm1.m4801h(C12522p52.class, "tabBarItemBadgeBackgroundColor", "getTabBarItemBadgeBackgroundColor()Ljava/lang/Integer;", 0, jf1), AbstractC9327Mm1.m4801h(C12522p52.class, "tabBarItemTestID", "getTabBarItemTestID()Ljava/lang/String;", 0, jf1), AbstractC9327Mm1.m4801h(C12522p52.class, "tabBarItemAccessibilityLabel", "getTabBarItemAccessibilityLabel()Ljava/lang/String;", 0, jf1), AbstractC9327Mm1.m4801h(C12522p52.class, "drawableIconResourceName", "getDrawableIconResourceName()Ljava/lang/String;", 0, jf1), AbstractC9327Mm1.m4801h(C12522p52.class, C5126m4.i.f35933K0, "getIcon()Landroid/graphics/drawable/Drawable;", 0, jf1)};
    }

    public C12522p52(S92 s92) {
        super(s92);
        this.f54574a = s92;
        this.f54575b = new WeakReference(null);
        this.f54578e = new C12356o52(this, 0);
        this.f54579f = new C12356o52(this, 1);
        this.f54580g = new C12356o52(this, 2);
        this.f54581h = new C12356o52(this, 3);
        this.f54582i = new C12356o52(this, 4);
        this.f54583j = new C12356o52(this, 5);
        this.f54584k = new C12356o52(this, 6);
        this.f54585l = new C12356o52(this, 7);
        this.f54586m = true;
        this.f54587n = true;
    }

    /* renamed from: a */
    public static final void m33140a(C12522p52 c12522p52, Object obj, Object obj2) {
        InterfaceC12685q52 interfaceC12685q52;
        if (AbstractC10379bz0.m10859k(obj2, obj) || (interfaceC12685q52 = (InterfaceC12685q52) c12522p52.f54575b.get()) == null) {
            return;
        }
        ViewOnLayoutChangeListenerC11541j52 viewOnLayoutChangeListenerC11541j52 = (ViewOnLayoutChangeListenerC11541j52) interfaceC12685q52;
        Iterator it = viewOnLayoutChangeListenerC11541j52.f49775i.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((C13174t52) it.next()).f57538a == c12522p52) {
                break;
            } else {
                i++;
            }
        }
        Integer valueOf = Integer.valueOf(i);
        if (i == -1) {
            valueOf = null;
        }
        MenuItem findItem = valueOf != null ? viewOnLayoutChangeListenerC11541j52.f49771e.getMenu().findItem(valueOf.intValue()) : null;
        if (findItem != null) {
            viewOnLayoutChangeListenerC11541j52.f49779m.m33207s(findItem, c12522p52);
            viewOnLayoutChangeListenerC11541j52.f49780n.m5585l(findItem, c12522p52);
        }
    }

    @Override // p000.InterfaceC13088sd0
    public AbstractComponentCallbacksC1822o getAssociatedFragment() {
        InterfaceC12685q52 interfaceC12685q52 = (InterfaceC12685q52) this.f54575b.get();
        Object obj = null;
        if (interfaceC12685q52 == null) {
            return null;
        }
        Iterator it = ((ViewOnLayoutChangeListenerC11541j52) interfaceC12685q52).f49775i.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C13174t52) next).f57538a == this) {
                obj = next;
                break;
            }
        }
        return (C13174t52) obj;
    }

    public final String getBadgeValue() {
        return (String) this.f54579f.getValue(this, f54573p[1]);
    }

    public final String getDrawableIconResourceName() {
        return (String) this.f54584k.getValue(this, f54573p[6]);
    }

    public final C13011s52 getEventEmitter$react_native_screens_release() {
        C13011s52 c13011s52 = this.f54576c;
        if (c13011s52 != null) {
            return c13011s52;
        }
        AbstractC10379bz0.m10851d0("eventEmitter");
        throw null;
    }

    public final Drawable getIcon() {
        return (Drawable) this.f54585l.getValue(this, f54573p[7]);
    }

    public final S92 getReactContext() {
        return this.f54574a;
    }

    public final boolean getShouldUseRepeatedTabSelectionPopToRootSpecialEffect() {
        return this.f54587n;
    }

    public final boolean getShouldUseRepeatedTabSelectionScrollToTopSpecialEffect() {
        return this.f54586m;
    }

    public final String getTabBarItemAccessibilityLabel() {
        return (String) this.f54583j.getValue(this, f54573p[5]);
    }

    public final Integer getTabBarItemBadgeBackgroundColor() {
        return (Integer) this.f54581h.getValue(this, f54573p[3]);
    }

    public final Integer getTabBarItemBadgeTextColor() {
        return (Integer) this.f54580g.getValue(this, f54573p[2]);
    }

    public final String getTabBarItemTestID() {
        return (String) this.f54582i.getValue(this, f54573p[4]);
    }

    public final String getTabKey() {
        return this.f54577d;
    }

    public final String getTabTitle() {
        return (String) this.f54578e.getValue(this, f54573p[0]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AbstractC10379bz0.m10865q("TabsScreen [" + getId() + "] attached to window", "message");
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setBadgeValue(String str) {
        this.f54579f.setValue(this, f54573p[1], str);
    }

    public final void setDrawableIconResourceName(String str) {
        this.f54584k.setValue(this, f54573p[6], str);
    }

    public final void setEventEmitter$react_native_screens_release(C13011s52 c13011s52) {
        AbstractC10379bz0.m10865q(c13011s52, "<set-?>");
        this.f54576c = c13011s52;
    }

    public final void setFocusedTab(boolean z) {
        if (this.f54588o != z) {
            this.f54588o = z;
            InterfaceC12685q52 interfaceC12685q52 = (InterfaceC12685q52) this.f54575b.get();
            if (interfaceC12685q52 != null) {
                C13069sV0 c13069sV0 = ((ViewOnLayoutChangeListenerC11541j52) interfaceC12685q52).f49768b;
                c13069sV0.m34259a();
                c13069sV0.m34260b();
            }
        }
    }

    public final void setIcon(Drawable drawable) {
        this.f54585l.setValue(this, f54573p[7], drawable);
    }

    public final void setShouldUseRepeatedTabSelectionPopToRootSpecialEffect(boolean z) {
        this.f54587n = z;
    }

    public final void setShouldUseRepeatedTabSelectionScrollToTopSpecialEffect(boolean z) {
        this.f54586m = z;
    }

    public final void setTabBarItemAccessibilityLabel(String str) {
        this.f54583j.setValue(this, f54573p[5], str);
    }

    public final void setTabBarItemBadgeBackgroundColor(Integer num) {
        this.f54581h.setValue(this, f54573p[3], num);
    }

    public final void setTabBarItemBadgeTextColor(Integer num) {
        this.f54580g.setValue(this, f54573p[2], num);
    }

    public final void setTabBarItemTestID(String str) {
        this.f54582i.setValue(this, f54573p[4], str);
    }

    public final void setTabKey(String str) {
        if (str != null && AbstractC13814x12.m35599K0(str)) {
            str = null;
        }
        this.f54577d = str;
    }

    public final void setTabTitle(String str) {
        this.f54578e.setValue(this, f54573p[0], str);
    }

    public final void setTabsScreenDelegate$react_native_screens_release(InterfaceC12685q52 interfaceC12685q52) {
        this.f54575b = new WeakReference(interfaceC12685q52);
    }
}
