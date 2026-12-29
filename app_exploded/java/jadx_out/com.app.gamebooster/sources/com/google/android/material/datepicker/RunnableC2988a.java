package com.google.android.material.datepicker;

import p000.R11;

/* renamed from: com.google.android.material.datepicker.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC2988a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ MaterialCalendarGridView f27104a;

    /* renamed from: b */
    public final /* synthetic */ int f27105b;

    public /* synthetic */ RunnableC2988a(C2991d c2991d, MaterialCalendarGridView materialCalendarGridView, int i) {
        this.f27104a = materialCalendarGridView;
        this.f27105b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int m6158a;
        MaterialCalendarGridView materialCalendarGridView = this.f27104a;
        if (!materialCalendarGridView.hasFocus() || (i = this.f27105b) == 0) {
            return;
        }
        R11 m16443a = materialCalendarGridView.m16443a();
        if (i == 1) {
            m6158a = m16443a.m6159b(m16443a.m6163f() + 1);
            if (m6158a == -1) {
                m6158a = m16443a.m6163f();
            }
        } else {
            m6158a = m16443a.m6158a(m16443a.m6160c() - 1);
            if (m6158a == -1) {
                m6158a = m16443a.m6160c();
            }
        }
        materialCalendarGridView.setSelection(m6158a);
    }
}
