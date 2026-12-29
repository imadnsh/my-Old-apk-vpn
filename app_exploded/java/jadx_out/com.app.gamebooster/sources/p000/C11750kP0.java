package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* renamed from: kP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11750kP0 implements IZ0, AdapterView.OnItemClickListener {

    /* renamed from: a */
    public Context f50815a;

    /* renamed from: b */
    public LayoutInflater f50816b;

    /* renamed from: c */
    public MenuC12588pZ0 f50817c;

    /* renamed from: d */
    public ExpandedMenuView f50818d;

    /* renamed from: e */
    public HZ0 f50819e;

    /* renamed from: f */
    public C11587jP0 f50820f;

    public C11750kP0(Context context) {
        this.f50815a = context;
        this.f50816b = LayoutInflater.from(context);
    }

    @Override // p000.IZ0
    /* renamed from: b */
    public final boolean mo1909b(T12 t12) {
        boolean hasVisibleItems = t12.hasVisibleItems();
        Context context = t12.f54886a;
        if (!hasVisibleItems) {
            return false;
        }
        DialogInterfaceOnKeyListenerC12751qZ0 dialogInterfaceOnKeyListenerC12751qZ0 = new DialogInterfaceOnKeyListenerC12751qZ0();
        dialogInterfaceOnKeyListenerC12751qZ0.f55650a = t12;
        C0942O6 c0942o6 = new C0942O6(context);
        C11750kP0 c11750kP0 = new C11750kP0(c0942o6.getContext());
        dialogInterfaceOnKeyListenerC12751qZ0.f55652c = c11750kP0;
        c11750kP0.f50819e = dialogInterfaceOnKeyListenerC12751qZ0;
        t12.m33299b(c11750kP0, context);
        C11750kP0 c11750kP02 = dialogInterfaceOnKeyListenerC12751qZ0.f55652c;
        if (c11750kP02.f50820f == null) {
            c11750kP02.f50820f = new C11587jP0(c11750kP02);
        }
        C11587jP0 c11587jP0 = c11750kP02.f50820f;
        C0675K6 c0675k6 = c0942o6.f10645a;
        c0675k6.f7651o = c11587jP0;
        c0675k6.f7652p = dialogInterfaceOnKeyListenerC12751qZ0;
        View view = t12.f54900o;
        if (view != null) {
            c0675k6.f7641e = view;
        } else {
            c0675k6.f7639c = t12.f54899n;
            c0942o6.setTitle(t12.f54898m);
        }
        c0675k6.f7649m = dialogInterfaceOnKeyListenerC12751qZ0;
        DialogInterfaceC1008P6 create = c0942o6.create();
        dialogInterfaceOnKeyListenerC12751qZ0.f55651b = create;
        create.setOnDismissListener(dialogInterfaceOnKeyListenerC12751qZ0);
        WindowManager.LayoutParams attributes = dialogInterfaceOnKeyListenerC12751qZ0.f55651b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        dialogInterfaceOnKeyListenerC12751qZ0.f55651b.show();
        HZ0 hz0 = this.f50819e;
        if (hz0 == null) {
            return true;
        }
        hz0.mo3229x(t12);
        return true;
    }

    @Override // p000.IZ0
    /* renamed from: c */
    public final void mo1910c(MenuC12588pZ0 menuC12588pZ0, boolean z) {
        HZ0 hz0 = this.f50819e;
        if (hz0 != null) {
            hz0.mo3228c(menuC12588pZ0, z);
        }
    }

    @Override // p000.IZ0
    /* renamed from: d */
    public final boolean mo210d(C13566vZ0 c13566vZ0) {
        return false;
    }

    @Override // p000.IZ0
    /* renamed from: e */
    public final void mo1911e(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f50818d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // p000.IZ0
    /* renamed from: f */
    public final void mo1912f(HZ0 hz0) {
        throw null;
    }

    @Override // p000.IZ0
    /* renamed from: g */
    public final Parcelable mo1913g() {
        if (this.f50818d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f50818d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // p000.IZ0
    public final int getId() {
        return 0;
    }

    @Override // p000.IZ0
    /* renamed from: h */
    public final void mo1914h(boolean z) {
        C11587jP0 c11587jP0 = this.f50820f;
        if (c11587jP0 != null) {
            c11587jP0.notifyDataSetChanged();
        }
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
        if (this.f50815a != null) {
            this.f50815a = context;
            if (this.f50816b == null) {
                this.f50816b = LayoutInflater.from(context);
            }
        }
        this.f50817c = menuC12588pZ0;
        C11587jP0 c11587jP0 = this.f50820f;
        if (c11587jP0 != null) {
            c11587jP0.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.f50817c.m33306q(this.f50820f.getItem(i), this, 0);
    }
}
