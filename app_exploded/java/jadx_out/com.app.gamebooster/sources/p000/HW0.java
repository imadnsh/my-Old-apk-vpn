package p000;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.C2991d;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class HW0<S> extends AbstractC9221Kn1 {

    /* renamed from: b */
    public int f5811b;

    /* renamed from: c */
    public C6460dt f5812c;

    /* renamed from: d */
    public Q11 f5813d;

    /* renamed from: e */
    public int f5814e;

    /* renamed from: f */
    public C9076Hw0 f5815f;

    /* renamed from: g */
    public RecyclerView f5816g;

    /* renamed from: h */
    public RecyclerView f5817h;

    /* renamed from: i */
    public View f5818i;

    /* renamed from: j */
    public View f5819j;

    /* renamed from: k */
    public View f5820k;

    /* renamed from: l */
    public View f5821l;

    /* renamed from: m */
    public MaterialButton f5822m;

    /* renamed from: n */
    public AccessibilityManager f5823n;

    /* renamed from: o */
    public C9485Pk1 f5824o;

    /* renamed from: p */
    public boolean f5825p;

    /* renamed from: i */
    public static boolean m3214i(HW0 hw0, boolean z) {
        Q11 q11;
        if (hw0.f5825p) {
            return false;
        }
        if (hw0.f5817h.getScrollState() != 0) {
            return true;
        }
        C2991d c2991d = (C2991d) hw0.f5817h.getAdapter();
        if (c2991d == null || (q11 = hw0.f5813d) == null) {
            return false;
        }
        int m16447b = c2991d.m16447b(q11) + (z ? 1 : -1);
        if (m16447b < 0 || m16447b >= c2991d.f27110i.f43684g) {
            return false;
        }
        c2991d.f27115n = z ? 2 : 1;
        hw0.m3216j(c2991d.m16446a(m16447b));
        return true;
    }

    @Override // p000.AbstractC9221Kn1
    /* renamed from: h */
    public final void mo3215h(U81 u81) {
        this.f8195a.add(u81);
    }

    /* renamed from: j */
    public final void m3216j(Q11 q11) {
        C2991d c2991d = (C2991d) this.f5817h.getAdapter();
        int m16447b = c2991d.m16447b(q11);
        AccessibilityManager accessibilityManager = this.f5823n;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            int m16447b2 = m16447b - c2991d.m16447b(this.f5813d);
            boolean z = Math.abs(m16447b2) > 3;
            boolean z2 = m16447b2 > 0;
            this.f5813d = q11;
            if (z && z2) {
                this.f5817h.scrollToPosition(m16447b - 3);
                this.f5817h.post(new RunnableC8598zt(this, m16447b, 2));
            } else if (z) {
                this.f5817h.scrollToPosition(m16447b + 3);
                this.f5817h.post(new RunnableC8598zt(this, m16447b, 2));
            } else {
                this.f5817h.post(new RunnableC8598zt(this, m16447b, 2));
            }
        } else {
            this.f5813d = q11;
            this.f5817h.scrollToPosition(m16447b);
        }
        m3219m();
        m3220n(m16447b);
    }

    /* renamed from: k */
    public final void m3217k(int i) {
        this.f5814e = i;
        if (i == 2) {
            this.f5816g.getLayoutManager().mo10328q0(this.f5813d.f12154c - ((Wv2) this.f5816g.getAdapter()).f17293i.f5812c.f43678a.f12154c);
            this.f5820k.setVisibility(0);
            this.f5821l.setVisibility(8);
            this.f5818i.setVisibility(8);
            this.f5819j.setVisibility(8);
            return;
        }
        if (i == 1) {
            this.f5820k.setVisibility(8);
            this.f5821l.setVisibility(0);
            this.f5818i.setVisibility(0);
            this.f5819j.setVisibility(0);
            m3216j(this.f5813d);
        }
    }

    /* renamed from: l */
    public final void m3218l(View view) {
        if (view == null) {
            return;
        }
        int i = this.f5814e;
        if (i == 2) {
            AbstractC13935xn2.m35858r(view, getString(2131952083));
        } else if (i == 1) {
            AbstractC13935xn2.m35858r(view, getString(2131952082));
        }
    }

    /* renamed from: m */
    public final void m3219m() {
        Q11 q11;
        C2991d c2991d = (C2991d) this.f5817h.getAdapter();
        if (c2991d == null || this.f5825p || (q11 = this.f5813d) == null || q11.equals(c2991d.f27114m)) {
            return;
        }
        int m16447b = c2991d.m16447b(c2991d.f27114m);
        c2991d.f27114m = q11;
        int m16447b2 = c2991d.m16447b(q11);
        c2991d.notifyItemChanged(m16447b);
        c2991d.notifyItemChanged(m16447b2);
    }

    /* renamed from: n */
    public final void m3220n(int i) {
        View view = this.f5819j;
        if (view != null) {
            view.setEnabled(i + 1 < this.f5817h.getAdapter().getItemCount());
        }
        View view2 = this.f5818i;
        if (view2 != null) {
            view2.setEnabled(i - 1 >= 0);
        }
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f5811b = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f5812c = (C6460dt) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f5813d = (Q11) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f5811b);
        this.f5815f = new C9076Hw0(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        this.f5823n = (AccessibilityManager) requireContext().getSystemService("accessibility");
        Q11 q11 = this.f5812c.f43678a;
        boolean m4992k = NW0.m4992k(R.attr.windowFullscreen, contextThemeWrapper);
        this.f5825p = m4992k;
        if (m4992k) {
            i = 2131559118;
            i2 = 1;
        } else {
            i = 2131559113;
            i2 = 0;
        }
        View inflate = cloneInContext.inflate(i, viewGroup, false);
        Resources resources = requireContext().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(2131166140) + resources.getDimensionPixelOffset(2131166142) + resources.getDimensionPixelSize(2131166141);
        int dimensionPixelSize = resources.getDimensionPixelSize(2131166125);
        int i3 = R11.f12860d;
        inflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(2131166139) * (i3 - 1)) + (resources.getDimensionPixelSize(2131166120) * i3) + resources.getDimensionPixelOffset(2131166117));
        GridView gridView = (GridView) inflate.findViewById(2131362345);
        AbstractC13935xn2.m35857q(gridView, new C6570fX(1));
        int i4 = this.f5812c.f43682e;
        gridView.setAdapter((ListAdapter) (i4 > 0 ? new C1482WL(i4) : new C1482WL()));
        gridView.setNumColumns(q11.f12155d);
        gridView.setEnabled(false);
        this.f5817h = (RecyclerView) inflate.findViewById(2131362348);
        getContext();
        this.f5817h.setLayoutManager(new EW0(this, i2, i2));
        this.f5817h.setTag("MONTHS_VIEW_GROUP_TAG");
        C2991d c2991d = new C2991d(contextThemeWrapper, this.f5812c, new C13132sr2(this, 21), new Ow2(this));
        this.f5817h.setAdapter(c2991d);
        int integer = contextThemeWrapper.getResources().getInteger(2131427389);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(2131362351);
        this.f5816g = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f5816g.setLayoutManager(new GridLayoutManager(integer));
            this.f5816g.setAdapter(new Wv2(this));
            RecyclerView recyclerView2 = this.f5816g;
            FW0 fw0 = new FW0();
            Sk2.m6776c(null);
            Sk2.m6776c(null);
            recyclerView2.addItemDecoration(fw0);
        }
        if (!this.f5825p) {
            C9485Pk1 c9485Pk1 = new C9485Pk1();
            this.f5824o = c9485Pk1;
            c9485Pk1.m10454a(this.f5817h);
        }
        if (inflate.findViewById(2131362336) != null) {
            MaterialButton materialButton = (MaterialButton) inflate.findViewById(2131362336);
            this.f5822m = materialButton;
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            AbstractC13935xn2.m35857q(this.f5822m, new LB1(this, 4));
            View findViewById = inflate.findViewById(2131362338);
            this.f5818i = findViewById;
            findViewById.setTag("NAVIGATION_PREV_TAG");
            AbstractC13739wc2.m35482a(this.f5818i, getString(2131952084));
            View findViewById2 = inflate.findViewById(2131362337);
            this.f5819j = findViewById2;
            findViewById2.setTag("NAVIGATION_NEXT_TAG");
            AbstractC13739wc2.m35482a(this.f5819j, getString(2131952080));
            this.f5820k = inflate.findViewById(2131362351);
            this.f5821l = inflate.findViewById(2131362344);
            m3217k(1);
            this.f5822m.setText(this.f5813d.m5854c());
            this.f5817h.addOnScrollListener(new GW0(this, c2991d));
            this.f5822m.setOnClickListener(new ViewOnClickListenerC8212u3(this, 2));
            this.f5819j.setOnClickListener(new DW0(this, c2991d, 0));
            this.f5818i.setOnClickListener(new DW0(this, c2991d, 1));
            m3220n(c2991d.m16447b(this.f5813d));
        }
        this.f5817h.scrollToPosition(c2991d.m16447b(this.f5813d));
        AbstractC13935xn2.m35857q(this.f5817h, new C6570fX(2));
        m3218l(inflate);
        return inflate;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f5811b);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f5812c);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f5813d);
    }
}
