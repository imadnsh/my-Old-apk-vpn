package p000;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;

/* renamed from: j71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11546j71 implements IZ0 {

    /* renamed from: a */
    public C0656Jp f49811a;

    /* renamed from: b */
    public boolean f49812b;

    /* renamed from: c */
    public int f49813c;

    @Override // p000.IZ0
    /* renamed from: b */
    public final boolean mo1909b(T12 t12) {
        return false;
    }

    @Override // p000.IZ0
    /* renamed from: c */
    public final void mo1910c(MenuC12588pZ0 menuC12588pZ0, boolean z) {
    }

    @Override // p000.IZ0
    /* renamed from: d */
    public final boolean mo210d(C13566vZ0 c13566vZ0) {
        return false;
    }

    @Override // p000.IZ0
    /* renamed from: e */
    public final void mo1911e(Parcelable parcelable) {
        if (parcelable instanceof C11383i71) {
            C0656Jp c0656Jp = this.f49811a;
            C11383i71 c11383i71 = (C11383i71) parcelable;
            int i = c11383i71.f46922a;
            int size = c0656Jp.f46083M.f44659b.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                MenuItem m29305a = c0656Jp.f46083M.m29305a(i2);
                if (i == m29305a.getItemId()) {
                    c0656Jp.f46100h = i;
                    c0656Jp.f46101i = i2;
                    c0656Jp.setCheckedItem(m29305a);
                    break;
                }
                i2++;
            }
            Context context = this.f49811a.getContext();
            C9487Pl1 c9487Pl1 = c11383i71.f46923b;
            SparseArray sparseArray = new SparseArray(c9487Pl1.size());
            for (int i3 = 0; i3 < c9487Pl1.size(); i3++) {
                int keyAt = c9487Pl1.keyAt(i3);
                C1051Pl c1051Pl = (C1051Pl) c9487Pl1.valueAt(i3);
                sparseArray.put(keyAt, c1051Pl != null ? new C0986Ol(context, c1051Pl) : null);
            }
            C0656Jp c0656Jp2 = this.f49811a;
            SparseArray sparseArray2 = c0656Jp2.f46114v;
            for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                int keyAt2 = sparseArray.keyAt(i4);
                if (sparseArray2.indexOfKey(keyAt2) < 0) {
                    sparseArray2.append(keyAt2, (C0986Ol) sparseArray.get(keyAt2));
                }
            }
            InterfaceC11057g71[] interfaceC11057g71Arr = c0656Jp2.f46099g;
            if (interfaceC11057g71Arr != null) {
                for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                    if (interfaceC11057g71 instanceof AbstractC10568d71) {
                        AbstractC10568d71 abstractC10568d71 = (AbstractC10568d71) interfaceC11057g71;
                        C0986Ol c0986Ol = (C0986Ol) sparseArray2.get(abstractC10568d71.getId());
                        if (c0986Ol != null) {
                            abstractC10568d71.setBadge(c0986Ol);
                        }
                    }
                }
            }
        }
    }

    @Override // p000.IZ0
    /* renamed from: g */
    public final Parcelable mo1913g() {
        C11383i71 c11383i71 = new C11383i71();
        c11383i71.f46922a = this.f49811a.getSelectedItemId();
        SparseArray<C0986Ol> badgeDrawables = this.f49811a.getBadgeDrawables();
        C9487Pl1 c9487Pl1 = new C9487Pl1();
        for (int i = 0; i < badgeDrawables.size(); i++) {
            int keyAt = badgeDrawables.keyAt(i);
            C0986Ol valueAt = badgeDrawables.valueAt(i);
            c9487Pl1.put(keyAt, valueAt != null ? valueAt.f11107e.f12646a : null);
        }
        c11383i71.f46923b = c9487Pl1;
        return c11383i71;
    }

    @Override // p000.IZ0
    public final int getId() {
        return this.f49813c;
    }

    @Override // p000.IZ0
    /* renamed from: h */
    public final void mo1914h(boolean z) {
        C10894f71 c10894f71;
        int i;
        C0376Fk c0376Fk;
        if (this.f49812b) {
            return;
        }
        if (z) {
            this.f49811a.m29984b();
            return;
        }
        C0656Jp c0656Jp = this.f49811a;
        C10894f71 c10894f712 = c0656Jp.f46083M;
        if (c10894f712 == null || c0656Jp.f46099g == null) {
            return;
        }
        c0656Jp.f46082L.f49812b = true;
        c10894f712.m29306b();
        c0656Jp.f46082L.f49812b = false;
        if (c0656Jp.f46099g != null && (c10894f71 = c0656Jp.f46083M) != null && c10894f71.f44659b.size() == c0656Jp.f46099g.length) {
            for (0; i < c0656Jp.f46099g.length; i + 1) {
                if (!(c0656Jp.f46083M.m29305a(i) instanceof MenuItemC1956bV) || (c0656Jp.f46099g[i] instanceof C10078a71)) {
                    i = ((c0656Jp.f46083M.m29305a(i) instanceof MenuItemC1956bV) || !((c0656Jp.f46083M.m29305a(i).hasSubMenu() && !(c0656Jp.f46099g[i] instanceof C11709k71)) || ((c0656Jp.f46083M.m29305a(i).hasSubMenu() || (c0656Jp.f46099g[i] instanceof AbstractC10568d71)) ? false : true))) ? i + 1 : 0;
                }
            }
            int i2 = c0656Jp.f46100h;
            int size = c0656Jp.f46083M.f44659b.size();
            for (int i3 = 0; i3 < size; i3++) {
                MenuItem m29305a = c0656Jp.f46083M.m29305a(i3);
                if (m29305a.isChecked()) {
                    c0656Jp.setCheckedItem(m29305a);
                    c0656Jp.f46100h = m29305a.getItemId();
                    c0656Jp.f46101i = i3;
                }
            }
            if (i2 != c0656Jp.f46100h && (c0376Fk = c0656Jp.f46093a) != null) {
                AbstractC11623je2.m31698a(c0656Jp, c0376Fk);
            }
            int i4 = c0656Jp.f46097e;
            boolean z2 = i4 != -1 ? i4 == 0 : c0656Jp.getCurrentVisibleContentItemCount() > 3;
            for (int i5 = 0; i5 < size; i5++) {
                c0656Jp.f46082L.f49812b = true;
                c0656Jp.f46099g[i5].setExpanded(c0656Jp.f46088R);
                InterfaceC11057g71 interfaceC11057g71 = c0656Jp.f46099g[i5];
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    AbstractC10568d71 abstractC10568d71 = (AbstractC10568d71) interfaceC11057g71;
                    abstractC10568d71.setLabelVisibilityMode(c0656Jp.f46097e);
                    abstractC10568d71.setItemIconGravity(c0656Jp.f46098f);
                    abstractC10568d71.setItemGravity(c0656Jp.f46078H);
                    abstractC10568d71.setShifting(z2);
                }
                if (c0656Jp.f46083M.m29305a(i5) instanceof C13566vZ0) {
                    c0656Jp.f46099g[i5].mo4152b((C13566vZ0) c0656Jp.f46083M.m29305a(i5));
                }
                c0656Jp.f46082L.f49812b = false;
            }
            return;
        }
        c0656Jp.m29984b();
    }

    @Override // p000.IZ0
    /* renamed from: i */
    public final boolean mo1915i() {
        return false;
    }

    @Override // p000.IZ0
    /* renamed from: j */
    public final boolean mo211j(C13566vZ0 c13566vZ0) {
        return false;
    }

    @Override // p000.IZ0
    /* renamed from: k */
    public final void mo212k(Context context, MenuC12588pZ0 menuC12588pZ0) {
        this.f49811a.mo4441a(menuC12588pZ0);
    }
}
