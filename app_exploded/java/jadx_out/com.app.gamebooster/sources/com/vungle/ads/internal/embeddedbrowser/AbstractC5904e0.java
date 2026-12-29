package com.vungle.ads.internal.embeddedbrowser;

import com.vungle.ads.internal.model.C6100s;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.util.List;
import p000.AbstractC9327Mm1;
import p000.E12;
import p000.GD0;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.e0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC5904e0 {
    /* renamed from: a */
    public static AbstractC5902d0 m27709a(String str, List list) {
        int intValue;
        if (list == null) {
            return C5900c0.f41722a;
        }
        if (str == null) {
            intValue = 0;
        } else {
            Integer m1736w0 = E12.m1736w0(str);
            if (m1736w0 == null) {
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("EmbeddedBrowser", "index is not an integer, original click behavior");
                return new C5898b0("non_integer");
            }
            intValue = m1736w0.intValue();
        }
        return m27710a(list, intValue);
    }

    /* renamed from: a */
    public static AbstractC5902d0 m27710a(List list, int i) {
        if (list == null) {
            return C5900c0.f41722a;
        }
        if (i < 0) {
            String m2526h = GD0.m2526h(i, "index ", " is negative");
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("EmbeddedBrowser", m2526h + ", original click behavior");
            return new C5898b0("negative");
        }
        if (i >= list.size()) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "index ", " out of bounds (");
            m4814u.append(list.size());
            m4814u.append(')');
            String sb = m4814u.toString();
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("EmbeddedBrowser", sb + ", original click behavior");
            return new C5898b0("out_of_bounds");
        }
        C5928x m27762a = AbstractC5926v.m27762a((C6100s) list.get(i));
        if (m27762a == null) {
            boolean z3 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("EmbeddedBrowser", "configs[" + i + "] is {}, original click behavior");
            return C5930z.f41785a;
        }
        return new C5896a0(m27762a);
    }
}
