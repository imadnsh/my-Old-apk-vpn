package p000;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* renamed from: mZ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12096mZ0 extends BaseAdapter {

    /* renamed from: a */
    public final MenuC12588pZ0 f52564a;

    /* renamed from: b */
    public int f52565b = -1;

    /* renamed from: c */
    public boolean f52566c;

    /* renamed from: d */
    public final boolean f52567d;

    /* renamed from: e */
    public final LayoutInflater f52568e;

    /* renamed from: f */
    public final int f52569f;

    public C12096mZ0(MenuC12588pZ0 menuC12588pZ0, LayoutInflater layoutInflater, boolean z, int i) {
        this.f52567d = z;
        this.f52568e = layoutInflater;
        this.f52564a = menuC12588pZ0;
        this.f52569f = i;
        m32497a();
    }

    /* renamed from: a */
    public final void m32497a() {
        MenuC12588pZ0 menuC12588pZ0 = this.f52564a;
        C13566vZ0 c13566vZ0 = menuC12588pZ0.f54907v;
        if (c13566vZ0 != null) {
            menuC12588pZ0.m33303i();
            ArrayList arrayList = menuC12588pZ0.f54895j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((C13566vZ0) arrayList.get(i)) == c13566vZ0) {
                    this.f52565b = i;
                    return;
                }
            }
        }
        this.f52565b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C13566vZ0 getItem(int i) {
        ArrayList m33304l;
        boolean z = this.f52567d;
        MenuC12588pZ0 menuC12588pZ0 = this.f52564a;
        if (z) {
            menuC12588pZ0.m33303i();
            m33304l = menuC12588pZ0.f54895j;
        } else {
            m33304l = menuC12588pZ0.m33304l();
        }
        int i2 = this.f52565b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (C13566vZ0) m33304l.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList m33304l;
        boolean z = this.f52567d;
        MenuC12588pZ0 menuC12588pZ0 = this.f52564a;
        if (z) {
            menuC12588pZ0.m33303i();
            m33304l = menuC12588pZ0.f54895j;
        } else {
            m33304l = menuC12588pZ0.m33304l();
        }
        return this.f52565b < 0 ? m33304l.size() : m33304l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.f52568e.inflate(this.f52569f, viewGroup, false);
        }
        int i2 = getItem(i).f59116b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).f59116b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f52564a.mo6901m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        KZ0 kz0 = (KZ0) view;
        if (this.f52566c) {
            listMenuItemView.setForceShowIcon(true);
        }
        kz0.mo4152b(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m32497a();
        super.notifyDataSetChanged();
    }
}
