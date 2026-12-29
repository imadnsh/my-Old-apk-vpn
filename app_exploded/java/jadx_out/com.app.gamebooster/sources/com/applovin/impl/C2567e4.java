package com.applovin.impl;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.impl.C2606i3;
import com.applovin.impl.C2832v2;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.C2912R;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.applovin.impl.e4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2567e4 extends C2832v2 {

    /* renamed from: n */
    private final C2606i3 f23985n;

    /* renamed from: o */
    private final Context f23986o;

    public C2567e4(C2606i3 c2606i3, Context context) {
        super(C2832v2.c.DETAIL);
        this.f23985n = c2606i3;
        this.f23986o = context;
        this.f26113c = m12145t();
        this.f26114d = m12144s();
    }

    /* renamed from: q */
    private SpannedString m12143q() {
        if (!this.f23985n.m12609z()) {
            return StringUtils.createListItemDetailSpannedString("Adapter Missing", -65536);
        }
        if (TextUtils.isEmpty(this.f23985n.m12586c())) {
            return StringUtils.createListItemDetailSpannedString("Adapter Found", -16777216);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringUtils.createListItemDetailSubSpannedString("ADAPTER  ", -7829368));
        spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(this.f23985n.m12586c(), -16777216));
        if (this.f23985n.m12574A()) {
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSubSpannedString("  LATEST  ", this.f23986o.getColor(C2912R.color.applovin_sdk_orangeColor)));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(this.f23985n.m12594k(), -16777216));
        }
        if (!this.f23985n.m12575B()) {
            spannableStringBuilder.append((CharSequence) new SpannableString(IOUtils.LINE_SEPARATOR_UNIX));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSubSpannedString("INCOMPATIBLE WITH MAX SDK VERSION", -65536));
        }
        return new SpannedString(spannableStringBuilder);
    }

    /* renamed from: s */
    private SpannedString m12144s() {
        if (!mo12150o()) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) m12146u());
        spannableStringBuilder.append((CharSequence) new SpannableString(IOUtils.LINE_SEPARATOR_UNIX));
        spannableStringBuilder.append((CharSequence) m12143q());
        if (this.f23985n.m12600q() == C2606i3.a.INVALID_INTEGRATION) {
            spannableStringBuilder.append((CharSequence) new SpannableString(IOUtils.LINE_SEPARATOR_UNIX));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString("Invalid Integration", -65536));
        } else if (this.f23985n.m12600q() == C2606i3.a.INCOMPLETE_INTEGRATION && this.f23985n.m12578E()) {
            spannableStringBuilder.append((CharSequence) new SpannableString(IOUtils.LINE_SEPARATOR_UNIX));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString("Mismatched SDK/Adapter Versions", -65536));
        }
        return new SpannedString(spannableStringBuilder);
    }

    /* renamed from: t */
    private SpannedString m12145t() {
        return StringUtils.createSpannedString(this.f23985n.m12590g(), mo12150o() ? -16777216 : -7829368, 18, 1);
    }

    /* renamed from: u */
    private SpannedString m12146u() {
        if (!this.f23985n.m12579F()) {
            return StringUtils.createListItemDetailSpannedString("SDK Missing", -65536);
        }
        if (!StringUtils.isValidString(this.f23985n.m12599p())) {
            return StringUtils.createListItemDetailSpannedString(this.f23985n.m12609z() ? "Retrieving SDK Version..." : "SDK Found", -16777216);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringUtils.createListItemDetailSubSpannedString("SDK\t\t\t\t\t  ", -7829368));
        spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(this.f23985n.m12599p(), -16777216));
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
        return this.f23986o.getColor(C2912R.color.applovin_sdk_disclosureButtonColor);
    }

    @Override // com.applovin.impl.C2832v2
    /* renamed from: h */
    public int mo12149h() {
        int m12591h = this.f23985n.m12591h();
        return m12591h > 0 ? m12591h : C2912R.drawable.applovin_ic_mediation_placeholder;
    }

    @Override // com.applovin.impl.C2832v2
    /* renamed from: o */
    public boolean mo12150o() {
        return this.f23985n.m12600q() != C2606i3.a.MISSING;
    }

    /* renamed from: r */
    public C2606i3 m12151r() {
        return this.f23985n;
    }

    public String toString() {
        return "MediatedNetworkListItemViewModel{text=" + ((Object) this.f26113c) + ", detailText=" + ((Object) this.f26114d) + ", network=" + this.f23985n + "}";
    }
}
