package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.ironsource.b4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C4911b4 {

    /* renamed from: a */
    private boolean f34538a = true;

    /* renamed from: b */
    private IronSourceError f34539b = null;

    /* renamed from: a */
    public void m21190a(IronSourceError ironSourceError) {
        this.f34538a = false;
        this.f34539b = ironSourceError;
    }

    /* renamed from: b */
    public boolean m21191b() {
        return this.f34538a;
    }

    /* renamed from: c */
    public void m21192c() {
        this.f34538a = true;
        this.f34539b = null;
    }

    public String toString() {
        if (m21191b()) {
            return "valid:" + this.f34538a;
        }
        return "valid:" + this.f34538a + ", IronSourceError:" + this.f34539b;
    }

    /* renamed from: a */
    public IronSourceError m21189a() {
        return this.f34539b;
    }
}
