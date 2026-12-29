package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.mediation.MaxAdFormat;

/* renamed from: com.applovin.impl.x3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2851x3 {

    /* renamed from: a */
    private a f26285a;

    /* renamed from: b */
    private String f26286b;

    /* renamed from: com.applovin.impl.x3$a */
    public enum a {
        AD_UNIT_ID,
        AD_FORMAT,
        AD
    }

    public C2851x3(a aVar, String str) {
        this.f26285a = aVar;
        this.f26286b = str;
    }

    /* renamed from: a */
    public a m15656a() {
        return this.f26285a;
    }

    /* renamed from: b */
    public String m15657b() {
        return this.f26286b;
    }

    /* renamed from: a */
    public static C2851x3 m15655a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new C2851x3(a.AD_UNIT_ID, str);
    }

    /* renamed from: a */
    public static C2851x3 m15654a(MaxAdFormat maxAdFormat) {
        String label = maxAdFormat.getLabel();
        if (TextUtils.isEmpty(label)) {
            return null;
        }
        return new C2851x3(a.AD_FORMAT, label);
    }

    /* renamed from: a */
    public static C2851x3 m15653a(AbstractC2546c3 abstractC2546c3) {
        String m11934T = abstractC2546c3.m11934T();
        MaxAdFormat format = abstractC2546c3.getFormat();
        if (TextUtils.isEmpty(m11934T) || format == null) {
            return null;
        }
        return new C2823u3(new C2693n3(m11934T, format));
    }
}
