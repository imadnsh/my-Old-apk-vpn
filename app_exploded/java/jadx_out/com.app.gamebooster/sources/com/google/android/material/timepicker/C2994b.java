package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import p000.Q92;

/* renamed from: com.google.android.material.timepicker.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C2994b extends Q92 {

    /* renamed from: a */
    public final /* synthetic */ ChipTextInputComboView f27289a;

    public C2994b(ChipTextInputComboView chipTextInputComboView) {
        this.f27289a = chipTextInputComboView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean isEmpty = TextUtils.isEmpty(editable);
        ChipTextInputComboView chipTextInputComboView = this.f27289a;
        if (isEmpty) {
            chipTextInputComboView.f27254d = ChipTextInputComboView.m16484a(chipTextInputComboView, "00");
            return;
        }
        String m16484a = ChipTextInputComboView.m16484a(chipTextInputComboView, editable);
        if (TextUtils.isEmpty(m16484a)) {
            m16484a = ChipTextInputComboView.m16484a(chipTextInputComboView, "00");
        }
        chipTextInputComboView.f27254d = m16484a;
    }
}
