package com.iab.omid.library.vungle.internal;

import android.view.View;
import com.iab.omid.library.vungle.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: com.iab.omid.library.vungle.internal.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3245f {

    /* renamed from: b */
    private static final Pattern f27838b = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: a */
    private final List<C3244e> f27839a = new ArrayList();

    /* renamed from: b */
    private C3244e m17255b(View view) {
        for (C3244e c3244e : this.f27839a) {
            if (c3244e.m17251c().get() == view) {
                return c3244e;
            }
        }
        return null;
    }

    /* renamed from: a */
    public List<C3244e> m17256a() {
        return this.f27839a;
    }

    /* renamed from: c */
    public void m17259c(View view) {
        m17253a(view);
        C3244e m17255b = m17255b(view);
        if (m17255b != null) {
            this.f27839a.remove(m17255b);
        }
    }

    /* renamed from: a */
    private void m17253a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* renamed from: b */
    public void m17258b() {
        this.f27839a.clear();
    }

    /* renamed from: a */
    public void m17257a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        m17253a(view);
        m17254a(str);
        if (m17255b(view) == null) {
            this.f27839a.add(new C3244e(view, friendlyObstructionPurpose, str));
        }
    }

    /* renamed from: a */
    private void m17254a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f27838b.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }
}
