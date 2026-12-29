package com.google.android.material.datepicker;

import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC1905q;
import java.util.WeakHashMap;
import p000.AbstractC13935xn2;
import p000.C11976ln2;

/* renamed from: com.google.android.material.datepicker.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2990c extends AbstractC1905q {

    /* renamed from: b */
    public final TextView f27108b;

    /* renamed from: c */
    public final MaterialCalendarGridView f27109c;

    public C2990c(LinearLayout linearLayout, boolean z) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(2131362339);
        this.f27108b = textView;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        new C11976ln2(2131362583, Boolean.class, 0, 28, 3).m2298f(textView, Boolean.TRUE);
        this.f27109c = (MaterialCalendarGridView) linearLayout.findViewById(2131362334);
        if (z) {
            return;
        }
        textView.setVisibility(8);
    }
}
