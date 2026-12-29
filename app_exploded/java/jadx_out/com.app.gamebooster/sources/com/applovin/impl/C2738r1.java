package com.applovin.impl;

import com.applovin.impl.sdk.p011ad.AbstractC2770b;

/* renamed from: com.applovin.impl.r1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2738r1 {

    /* renamed from: a */
    private final long f25364a;

    /* renamed from: b */
    private String f25365b;

    /* renamed from: c */
    private AbstractC2546c3 f25366c;

    /* renamed from: d */
    private AbstractC2770b f25367d;

    public C2738r1(Object obj, long j) {
        this.f25364a = j;
        if (obj instanceof AbstractC2770b) {
            AbstractC2770b abstractC2770b = (AbstractC2770b) obj;
            this.f25367d = abstractC2770b;
            this.f25365b = abstractC2770b.getAdZone().m15265d() != null ? this.f25367d.getAdZone().m15265d().getLabel() : null;
        } else if (obj instanceof AbstractC2546c3) {
            AbstractC2546c3 abstractC2546c3 = (AbstractC2546c3) obj;
            this.f25366c = abstractC2546c3;
            this.f25365b = abstractC2546c3.getFormat().getLabel();
        }
    }

    /* renamed from: a */
    public void m13932a(Object obj) {
        if (obj instanceof AbstractC2770b) {
            this.f25367d = (AbstractC2770b) obj;
        } else if (obj instanceof AbstractC2546c3) {
            this.f25366c = (AbstractC2546c3) obj;
        }
    }

    /* renamed from: b */
    public long m13933b() {
        return this.f25364a;
    }

    /* renamed from: c */
    public AbstractC2770b m13934c() {
        return this.f25367d;
    }

    /* renamed from: d */
    public String m13935d() {
        String str = this.f25365b;
        return str != null ? str : "Unknown";
    }

    /* renamed from: e */
    public AbstractC2546c3 m13936e() {
        return this.f25366c;
    }

    /* renamed from: f */
    public String m13937f() {
        if (this.f25367d != null) {
            return "AppLovin";
        }
        AbstractC2546c3 abstractC2546c3 = this.f25366c;
        return abstractC2546c3 != null ? abstractC2546c3.getNetworkName() : "Unknown";
    }

    /* renamed from: a */
    public Object m13931a() {
        AbstractC2770b abstractC2770b = this.f25367d;
        return abstractC2770b != null ? abstractC2770b : this.f25366c;
    }
}
