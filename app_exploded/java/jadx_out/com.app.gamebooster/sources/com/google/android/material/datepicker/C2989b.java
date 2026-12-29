package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import p000.HW0;
import p000.R11;

/* renamed from: com.google.android.material.datepicker.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2989b implements AdapterView.OnItemClickListener {

    /* renamed from: a */
    public final /* synthetic */ MaterialCalendarGridView f27106a;

    /* renamed from: b */
    public final /* synthetic */ C2991d f27107b;

    public C2989b(C2991d c2991d, MaterialCalendarGridView materialCalendarGridView) {
        this.f27107b = c2991d;
        this.f27106a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.f27106a;
        R11 m16443a = materialCalendarGridView.m16443a();
        if (i < m16443a.m6160c() || i > m16443a.m6163f()) {
            return;
        }
        if (materialCalendarGridView.m16443a().getItem(i).longValue() >= ((HW0) this.f27107b.f27111j.f57279b).f5812c.f43680c.f14659a) {
            throw null;
        }
    }
}
