package com.applovin.impl;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import com.applovin.impl.C2832v2;
import com.applovin.sdk.C2912R;

/* renamed from: com.applovin.impl.q1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2728q1 extends C2832v2 {

    /* renamed from: n */
    private final C2738r1 f25284n;

    /* renamed from: o */
    private final Context f25285o;

    public C2728q1(C2738r1 c2738r1, Context context) {
        super(C2832v2.c.DETAIL);
        this.f25284n = c2738r1;
        this.f25285o = context;
        this.f26113c = m13777r();
        this.f26114d = m13776q();
    }

    /* renamed from: q */
    private SpannedString m13776q() {
        return new SpannedString("Displayed " + AbstractC2817t7.m15150a(this.f25284n.m13933b(), true));
    }

    /* renamed from: r */
    private SpannedString m13777r() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.f25284n.m13935d());
        spannableStringBuilder.append((CharSequence) " - ");
        spannableStringBuilder.append((CharSequence) this.f25284n.m13937f());
        return new SpannedString(spannableStringBuilder);
    }

    @Override // com.applovin.impl.C2832v2
    /* renamed from: d */
    public int mo12147d() {
        return mo12150o() ? C2912R.drawable.applovin_ic_disclosure_arrow : super.mo12149h();
    }

    @Override // com.applovin.impl.C2832v2
    /* renamed from: e */
    public int mo12148e() {
        return this.f25285o.getColor(C2912R.color.applovin_sdk_disclosureButtonColor);
    }

    @Override // com.applovin.impl.C2832v2
    /* renamed from: o */
    public boolean mo12150o() {
        return true;
    }
}
