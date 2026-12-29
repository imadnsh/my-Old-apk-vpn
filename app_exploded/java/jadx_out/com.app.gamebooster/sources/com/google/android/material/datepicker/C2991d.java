package com.google.android.material.datepicker;

import android.R;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.AbstractC1898j;
import androidx.recyclerview.widget.AbstractC1905q;
import java.util.Calendar;
import p000.AE1;
import p000.C13132sr2;
import p000.C6460dt;
import p000.NW0;
import p000.Ow2;
import p000.Q11;
import p000.R11;
import p000.Sk2;

/* renamed from: com.google.android.material.datepicker.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2991d extends AbstractC1898j {

    /* renamed from: i */
    public final C6460dt f27110i;

    /* renamed from: j */
    public final C13132sr2 f27111j;

    /* renamed from: k */
    public final Ow2 f27112k;

    /* renamed from: l */
    public final int f27113l;

    /* renamed from: m */
    public Q11 f27114m;

    /* renamed from: n */
    public int f27115n = 0;

    public C2991d(ContextThemeWrapper contextThemeWrapper, C6460dt c6460dt, C13132sr2 c13132sr2, Ow2 ow2) {
        Q11 q11 = c6460dt.f43678a;
        Q11 q112 = c6460dt.f43679b;
        Q11 q113 = c6460dt.f43681d;
        if (q11.f12152a.compareTo(q113.f12152a) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (q113.f12152a.compareTo(q112.f12152a) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f27113l = (contextThemeWrapper.getResources().getDimensionPixelSize(2131166120) * R11.f12860d) + (NW0.m4992k(R.attr.windowFullscreen, contextThemeWrapper) ? contextThemeWrapper.getResources().getDimensionPixelSize(2131166120) : 0);
        this.f27110i = c6460dt;
        this.f27111j = c13132sr2;
        this.f27112k = ow2;
        this.f27114m = q113;
        setHasStableIds(true);
    }

    /* renamed from: a */
    public final Q11 m16446a(int i) {
        Calendar m6774a = Sk2.m6774a(this.f27110i.f43678a.f12152a);
        m6774a.add(2, i);
        return new Q11(m6774a);
    }

    /* renamed from: b */
    public final int m16447b(Q11 q11) {
        return this.f27110i.f43678a.m5855d(q11);
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final int getItemCount() {
        return this.f27110i.f43684g;
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final long getItemId(int i) {
        Calendar m6774a = Sk2.m6774a(this.f27110i.f43678a.f12152a);
        m6774a.add(2, i);
        m6774a.set(5, 1);
        Calendar m6774a2 = Sk2.m6774a(m6774a);
        m6774a2.get(2);
        m6774a2.get(1);
        m6774a2.getMaximum(7);
        m6774a2.getActualMaximum(5);
        m6774a2.getTimeInMillis();
        return m6774a2.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final void onBindViewHolder(AbstractC1905q abstractC1905q, int i) {
        C2990c c2990c = (C2990c) abstractC1905q;
        C6460dt c6460dt = this.f27110i;
        Calendar m6774a = Sk2.m6774a(c6460dt.f43678a.f12152a);
        m6774a.add(2, i);
        Q11 q11 = new Q11(m6774a);
        c2990c.f27108b.setText(q11.m5854c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) c2990c.f27109c.findViewById(2131362334);
        if (materialCalendarGridView.m16443a() == null || !q11.equals(materialCalendarGridView.m16443a().f12862a)) {
            new R11(q11, c6460dt);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.m16443a().getClass();
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final AbstractC1905q onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(2131559115, viewGroup, false);
        if (!NW0.m4992k(R.attr.windowFullscreen, viewGroup.getContext())) {
            return new C2990c(linearLayout, false);
        }
        linearLayout.setLayoutParams(new AE1(-1, this.f27113l));
        return new C2990c(linearLayout, true);
    }
}
