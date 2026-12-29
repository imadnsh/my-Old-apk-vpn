package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import java.io.File;
import java.util.List;

/* renamed from: com.applovin.impl.e0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2563e0 extends AbstractCallableC2543c0 {

    /* renamed from: f */
    private final String f23965f;

    /* renamed from: g */
    private final AbstractC2770b f23966g;

    /* renamed from: h */
    private final List f23967h;

    /* renamed from: i */
    private final boolean f23968i;

    /* renamed from: j */
    private final String f23969j;

    /* renamed from: k */
    private final C2782l f23970k;

    /* renamed from: l */
    private final a f23971l;

    /* renamed from: com.applovin.impl.e0$a */
    public interface a {
        /* renamed from: a */
        void mo12047a(Uri uri);
    }

    public C2563e0(String str, AbstractC2770b abstractC2770b, List list, boolean z, String str2, C2782l c2782l, a aVar) {
        super("AsyncTaskCacheResource", c2782l);
        this.f23965f = str;
        this.f23966g = abstractC2770b;
        this.f23967h = list;
        this.f23968i = z;
        this.f23969j = str2;
        this.f23970k = c2782l;
        this.f23971l = aVar;
    }

    /* renamed from: a */
    private void m12124a(Uri uri) {
        a aVar;
        if (this.f23375e.get() || (aVar = this.f23971l) == null) {
            return;
        }
        aVar.mo12047a(uri);
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean call() {
        if (this.f23375e.get()) {
            return Boolean.FALSE;
        }
        String m14838a = this.f23970k.m14624I().m14838a(m11866a(), this.f23965f, this.f23966g.getCachePrefix(), this.f23967h, this.f23968i, this.f23970k.m14624I().m14835a(this.f23965f, this.f23966g), this.f23969j, AbstractC2615j2.m12719a((AppLovinAdImpl) this.f23966g));
        if (TextUtils.isEmpty(m14838a)) {
            m12124a((Uri) null);
            return Boolean.FALSE;
        }
        if (this.f23375e.get()) {
            return Boolean.FALSE;
        }
        File m14836a = this.f23970k.m14624I().m14836a(m14838a, m11866a());
        if (m14836a == null) {
            if (C2803p.m15039a()) {
                this.f23373c.m15053b(this.f23372b, "Unable to retrieve File for cached filename = " + m14838a);
            }
            m12124a((Uri) null);
            return Boolean.FALSE;
        }
        if (this.f23375e.get()) {
            return Boolean.FALSE;
        }
        Uri fromFile = Uri.fromFile(m14836a);
        if (fromFile == null) {
            if (C2803p.m15039a()) {
                this.f23373c.m15053b(this.f23372b, "Unable to extract Uri from file");
            }
            m12124a((Uri) null);
            return Boolean.FALSE;
        }
        if (this.f23375e.get()) {
            return Boolean.FALSE;
        }
        m12124a(fromFile);
        return Boolean.TRUE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f23965f.equals(((C2563e0) obj).f23965f);
    }

    public int hashCode() {
        String str = this.f23965f;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
