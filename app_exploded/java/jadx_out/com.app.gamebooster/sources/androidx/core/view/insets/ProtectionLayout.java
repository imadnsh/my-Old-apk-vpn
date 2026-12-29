package androidx.core.view.insets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import p000.AbstractC13186t92;
import p000.C9233Kt1;
import p000.D42;
import p000.RunnableC10740eA1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class ProtectionLayout extends FrameLayout {

    /* renamed from: c */
    public static final Object f20849c = new Object();

    /* renamed from: a */
    public final ArrayList f20850a;

    /* renamed from: b */
    public C9233Kt1 f20851b;

    public ProtectionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.f20850a = new ArrayList();
    }

    private D42 getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(2131362591);
        if (tag instanceof D42) {
            return (D42) tag;
        }
        D42 d42 = new D42(viewGroup);
        viewGroup.setTag(2131362591, d42);
        return d42;
    }

    /* renamed from: a */
    public final void m9587a() {
        ArrayList arrayList = this.f20850a;
        if (arrayList.isEmpty()) {
            return;
        }
        this.f20851b = new C9233Kt1(getOrInstallSystemBarStateMonitor(), arrayList);
        getChildCount();
        if (this.f20851b.f8254a.size() <= 0) {
            return;
        }
        if (this.f20851b.f8254a.get(0) != null) {
            throw new ClassCastException();
        }
        getContext();
        throw null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != f20849c) {
            C9233Kt1 c9233Kt1 = this.f20851b;
            int childCount = getChildCount() - (c9233Kt1 != null ? c9233Kt1.f8254a.size() : 0);
            if (i > childCount || i < 0) {
                i = childCount;
            }
        }
        super.addView(view, i, layoutParams);
    }

    /* renamed from: b */
    public final void m9588b() {
        if (this.f20851b != null) {
            removeViews(getChildCount() - this.f20851b.f8254a.size(), this.f20851b.f8254a.size());
            if (this.f20851b.f8254a.size() > 0) {
                throw AbstractC13186t92.m34590h(0, this.f20851b.f8254a);
            }
            C9233Kt1 c9233Kt1 = this.f20851b;
            ArrayList arrayList = c9233Kt1.f8254a;
            if (!c9233Kt1.f8257d) {
                c9233Kt1.f8257d = true;
                c9233Kt1.f8255b.f2417b.remove(c9233Kt1);
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    throw AbstractC13186t92.m34590h(size, arrayList);
                }
                arrayList.clear();
            }
            this.f20851b = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f20851b != null) {
            m9588b();
        }
        m9587a();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m9588b();
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(2131362591);
        if (tag instanceof D42) {
            D42 d42 = (D42) tag;
            if (d42.f2417b.isEmpty()) {
                d42.f2416a.post(new RunnableC10740eA1(d42, 18));
                viewGroup.setTag(2131362591, null);
            }
        }
    }

    public void setProtections(List<Object> list) {
        ArrayList arrayList = this.f20850a;
        arrayList.clear();
        arrayList.addAll(list);
        if (isAttachedToWindow()) {
            m9588b();
            m9587a();
            requestApplyInsets();
        }
    }
}
