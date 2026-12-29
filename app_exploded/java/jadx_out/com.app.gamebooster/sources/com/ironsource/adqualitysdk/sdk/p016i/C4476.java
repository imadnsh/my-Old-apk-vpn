package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.concurrent.Executors;
import org.json.JSONObject;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᖿ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4476 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4475 f32971;

    /* renamed from: ﾇ */
    public final /* synthetic */ JSONObject f32972;

    public C4476(C4475 c4475, JSONObject jSONObject) {
        this.f32971 = c4475;
        this.f32972 = jSONObject;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        String m20824;
        JSONObject jSONObject;
        C4632 c4632 = this.f32971.f32968;
        JSONObject jSONObject2 = this.f32972;
        c4632.f33616.f33006.m20559(jSONObject2);
        C4490 c4490 = c4632.f33616;
        C4592 c4592 = c4490.f33016;
        C3829b c3829b = c4490.f33018;
        if (((C4623) AbstractC4622.m20895()).f33569) {
            m20824 = c4490.m20855().m20824();
        } else {
            C4469 m20855 = c4490.m20855();
            synchronized (m20855) {
                jSONObject = m20855.f32993;
            }
            JSONObject optJSONObject = jSONObject.optJSONObject(StringFog.decrypt("zBV1\n", "uWcZTwb+XMU=\n"));
            m20824 = optJSONObject != null ? optJSONObject.optString(StringFog.decrypt("Hg==\n", "bgrhu4yCo3g=\n"), m20855.f32955) : m20855.f32955;
        }
        String str = c3829b.f30751;
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        MA2.m4668q(str, "bg==\n", sb, "QUnVLwVDoiU=\n");
        if (m20824 == null) {
            m20824 = "";
        }
        sb.append(m20824);
        String sb2 = sb.toString();
        C4490 c44902 = c4632.f33616;
        C3836d0 c3836d0 = c44902.f33014.f31589;
        Context context = c44902.f33008;
        C4623 c4623 = (C4623) AbstractC4622.m20895();
        boolean z = c4623.m20920() && c4623.f33570 != c4623.m20922();
        C4633 c4633 = new C4633(c4632);
        c4592.getClass();
        if (TextUtils.isEmpty(sb2)) {
            String str2 = C4592.f33487;
            AbstractC4050.m20621(str2, str2, StringFog.decrypt("4/4A+gZlL6nZsBH3GXQvvsPjFfcHIH24x+UE6x4garTC+ATqSlVdkZb/E7gYZXyt2f4S/SJhYbna\n9RO4HWV9uJb+DuxKcH2ywPkF/Q4=\n", "tpBhmGoAD90=\n"), true);
            return;
        }
        C4635 c4635 = new C4635(jSONObject2, sb2, c3836d0, context, z);
        if (c4592.f33488) {
            AbstractC4050.m20618(C4592.f33487, StringFog.decrypt("xZdWBIP0+OniilIEiLrppraRVReD8fib84lOBJ/uvb7+nVVBov/pvvmKUCyN9Pyu84obFo3pvbr+\njU8Fg+3z\n", "lvg7Yeyanck=\n"));
            return;
        }
        C4593 c4593 = new C4593(c4592, c4633, c4635);
        String str3 = AbstractC3929.f31263;
        try {
            Executors.newSingleThreadExecutor().execute(c4593);
        } catch (Throwable th) {
            AbstractC4831.m21035(AbstractC3929.f31263, StringFog.decrypt("RBwP4uGkdPpkDQj5+up2omAdBOPwpGXjcgU=\n", "AW59jZOEEYI=\n"), th, false);
        }
    }
}
