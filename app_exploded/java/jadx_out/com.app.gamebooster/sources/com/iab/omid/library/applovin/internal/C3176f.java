package com.iab.omid.library.applovin.internal;

import android.view.View;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: com.iab.omid.library.applovin.internal.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3176f {

    /* renamed from: b */
    private static final Pattern f27670b = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: a */
    private final List<C3175e> f27671a = new ArrayList();

    /* renamed from: b */
    private C3175e m16941b(View view) {
        for (C3175e c3175e : this.f27671a) {
            if (c3175e.m16937c().get() == view) {
                return c3175e;
            }
        }
        return null;
    }

    /* renamed from: a */
    public List<C3175e> m16942a() {
        return this.f27671a;
    }

    /* renamed from: c */
    public void m16945c(View view) {
        m16939a(view);
        C3175e m16941b = m16941b(view);
        if (m16941b != null) {
            this.f27671a.remove(m16941b);
        }
    }

    /* renamed from: a */
    private void m16939a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* renamed from: b */
    public void m16944b() {
        this.f27671a.clear();
    }

    /* renamed from: a */
    public void m16943a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        m16939a(view);
        m16940a(str);
        if (m16941b(view) == null) {
            this.f27671a.add(new C3175e(view, friendlyObstructionPurpose, str));
        }
    }

    /* renamed from: a */
    private void m16940a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f27670b.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }
}
