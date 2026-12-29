package p000;

import android.content.Context;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: fJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10924fJ1 extends ViewGroup {

    /* renamed from: a */
    public final int f44887a;

    /* renamed from: b */
    public final ArrayList f44888b;

    /* renamed from: c */
    public final ArrayList f44889c;

    /* renamed from: d */
    public final C11250hJ1 f44890d;

    /* renamed from: e */
    public int f44891e;

    public C10924fJ1(Context context) {
        super(context);
        this.f44887a = 5;
        ArrayList arrayList = new ArrayList();
        this.f44888b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f44889c = arrayList2;
        this.f44890d = new C11250hJ1(0);
        setClipChildren(false);
        C11413iJ1 c11413iJ1 = new C11413iJ1(context);
        addView(c11413iJ1);
        arrayList.add(c11413iJ1);
        arrayList2.add(c11413iJ1);
        this.f44891e = 1;
        setTag(2131362251, Boolean.TRUE);
    }

    /* renamed from: a */
    public final C11413iJ1 m29420a(InterfaceC11087gJ1 interfaceC11087gJ1) {
        C11250hJ1 c11250hJ1 = this.f44890d;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c11250hJ1.f46215a;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) c11250hJ1.f46215a;
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) c11250hJ1.f46216b;
        C11413iJ1 c11413iJ1 = (C11413iJ1) linkedHashMap.get(interfaceC11087gJ1);
        if (c11413iJ1 != null) {
            return c11413iJ1;
        }
        C11413iJ1 c11413iJ12 = (C11413iJ1) AbstractC8539yz.m36249B0(this.f44889c);
        if (c11413iJ12 == null) {
            int i = this.f44891e;
            ArrayList arrayList = this.f44888b;
            if (i > Uv2.m7475H(arrayList)) {
                c11413iJ12 = new C11413iJ1(getContext());
                addView(c11413iJ12);
                arrayList.add(c11413iJ12);
            } else {
                c11413iJ12 = (C11413iJ1) arrayList.get(this.f44891e);
                InterfaceC11087gJ1 interfaceC11087gJ12 = (InterfaceC11087gJ1) linkedHashMap3.get(c11413iJ12);
                if (interfaceC11087gJ12 != null) {
                    interfaceC11087gJ12.mo1532W();
                    C11413iJ1 c11413iJ13 = (C11413iJ1) linkedHashMap2.get(interfaceC11087gJ12);
                    if (c11413iJ13 != null) {
                    }
                    linkedHashMap2.remove(interfaceC11087gJ12);
                    c11413iJ12.m30278c();
                }
            }
            int i2 = this.f44891e;
            if (i2 < this.f44887a - 1) {
                this.f44891e = i2 + 1;
            } else {
                this.f44891e = 0;
            }
        }
        linkedHashMap2.put(interfaceC11087gJ1, c11413iJ12);
        linkedHashMap3.put(c11413iJ12, interfaceC11087gJ1);
        return c11413iJ12;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
