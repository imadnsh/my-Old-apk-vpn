package p000;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* renamed from: jP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11587jP0 extends BaseAdapter {

    /* renamed from: a */
    public int f49986a = -1;

    /* renamed from: b */
    public final /* synthetic */ C11750kP0 f49987b;

    public C11587jP0(C11750kP0 c11750kP0) {
        this.f49987b = c11750kP0;
        m31485a();
    }

    /* renamed from: a */
    public final void m31485a() {
        MenuC12588pZ0 menuC12588pZ0 = this.f49987b.f50817c;
        C13566vZ0 c13566vZ0 = menuC12588pZ0.f54907v;
        if (c13566vZ0 != null) {
            menuC12588pZ0.m33303i();
            ArrayList arrayList = menuC12588pZ0.f54895j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((C13566vZ0) arrayList.get(i)) == c13566vZ0) {
                    this.f49986a = i;
                    return;
                }
            }
        }
        this.f49986a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C13566vZ0 getItem(int i) {
        C11750kP0 c11750kP0 = this.f49987b;
        MenuC12588pZ0 menuC12588pZ0 = c11750kP0.f50817c;
        menuC12588pZ0.m33303i();
        ArrayList arrayList = menuC12588pZ0.f54895j;
        c11750kP0.getClass();
        int i2 = this.f49986a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (C13566vZ0) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        C11750kP0 c11750kP0 = this.f49987b;
        MenuC12588pZ0 menuC12588pZ0 = c11750kP0.f50817c;
        menuC12588pZ0.m33303i();
        int size = menuC12588pZ0.f54895j.size();
        c11750kP0.getClass();
        return this.f49986a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f49987b.f50816b.inflate(2131558416, viewGroup, false);
        }
        ((KZ0) view).mo4152b(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m31485a();
        super.notifyDataSetChanged();
    }
}
