package com.vungle.ads.internal.util;

import android.content.Intent;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.p022ui.InterfaceC6311m;
import java.lang.ref.WeakReference;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.util.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6343c {

    /* renamed from: a */
    public final WeakReference f42747a;

    /* renamed from: b */
    public final Intent f42748b;

    /* renamed from: c */
    public final Intent f42749c;

    /* renamed from: d */
    public final InterfaceC6311m f42750d;

    public C6343c(WeakReference weakReference, Intent intent, Intent intent2, InterfaceC6311m interfaceC6311m) {
        AbstractC10379bz0.m10865q(weakReference, "context");
        this.f42747a = weakReference;
        this.f42748b = intent;
        this.f42749c = intent2;
        this.f42750d = interfaceC6311m;
    }

    /* renamed from: a */
    public final InterfaceC6311m m28506a() {
        return this.f42750d;
    }

    /* renamed from: b */
    public final WeakReference m28507b() {
        return this.f42747a;
    }

    /* renamed from: c */
    public final Intent m28508c() {
        return this.f42748b;
    }

    /* renamed from: d */
    public final Intent m28509d() {
        return this.f42749c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6343c)) {
            return false;
        }
        C6343c c6343c = (C6343c) obj;
        return AbstractC10379bz0.m10859k(this.f42747a, c6343c.f42747a) && AbstractC10379bz0.m10859k(this.f42748b, c6343c.f42748b) && AbstractC10379bz0.m10859k(this.f42749c, c6343c.f42749c) && AbstractC10379bz0.m10859k(this.f42750d, c6343c.f42750d);
    }

    public final int hashCode() {
        int hashCode = this.f42747a.hashCode() * 31;
        Intent intent = this.f42748b;
        int hashCode2 = (hashCode + (intent == null ? 0 : intent.hashCode())) * 31;
        Intent intent2 = this.f42749c;
        int hashCode3 = (hashCode2 + (intent2 == null ? 0 : intent2.hashCode())) * 31;
        InterfaceC6311m interfaceC6311m = this.f42750d;
        return hashCode3 + (interfaceC6311m != null ? interfaceC6311m.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("TargetActivityInfo(context=");
        m17298a.append(this.f42747a);
        m17298a.append(", deepLinkOverrideIntent=");
        m17298a.append(this.f42748b);
        m17298a.append(", defaultIntent=");
        m17298a.append(this.f42749c);
        m17298a.append(", adOpenCallback=");
        m17298a.append(this.f42750d);
        m17298a.append(')');
        return m17298a.toString();
    }
}
