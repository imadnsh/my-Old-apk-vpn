package p000;

import android.icu.util.ULocale;
import android.text.TextUtils;
import com.facebook.hermes.intl.JSRangeErrorException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NQ0 {

    /* renamed from: a */
    public ULocale f10121a;

    /* renamed from: b */
    public ULocale.Builder f10122b = null;

    /* renamed from: c */
    public boolean f10123c = false;

    public NQ0(ULocale uLocale) {
        this.f10121a = uLocale;
    }

    /* renamed from: a */
    public final NQ0 m4975a() {
        m4976b();
        return new NQ0(this.f10121a);
    }

    /* renamed from: b */
    public final void m4976b() {
        if (this.f10123c) {
            try {
                this.f10121a = this.f10122b.build();
                this.f10123c = false;
            } catch (RuntimeException e) {
                throw new JSRangeErrorException(e.getMessage());
            }
        }
    }

    /* renamed from: c */
    public final Object m4977c() {
        m4976b();
        return this.f10121a;
    }

    /* renamed from: d */
    public final HashMap m4978d() {
        m4976b();
        HashMap hashMap = new HashMap();
        Iterator<String> keywords = this.f10121a.getKeywords();
        if (keywords != null) {
            while (keywords.hasNext()) {
                String next = keywords.next();
                Oi2 oi2 = Pi2.f11806b;
                hashMap.put(oi2.containsKey(next) ? (String) oi2.get(next) : next, this.f10121a.getKeywordValue(next));
            }
        }
        return hashMap;
    }

    /* renamed from: e */
    public final void m4979e(String str, ArrayList arrayList) {
        m4976b();
        if (this.f10122b == null) {
            this.f10122b = new ULocale.Builder().setLocale(this.f10121a);
        }
        try {
            this.f10122b.setUnicodeLocaleKeyword(str, TextUtils.join("-", arrayList));
            this.f10123c = true;
        } catch (RuntimeException e) {
            throw new JSRangeErrorException(e.getMessage());
        }
    }

    /* renamed from: f */
    public final String m4980f() {
        m4976b();
        return this.f10121a.toLanguageTag();
    }
}
