package com.applovin.impl;

import android.view.View;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;

/* renamed from: com.applovin.impl.m4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2647m4 {

    /* renamed from: a */
    private final View f24766a;

    /* renamed from: b */
    private final FriendlyObstructionPurpose f24767b;

    /* renamed from: c */
    private final String f24768c;

    public C2647m4(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f24766a = view;
        this.f24767b = friendlyObstructionPurpose;
        this.f24768c = str;
    }

    /* renamed from: a */
    public String m13010a() {
        return this.f24768c;
    }

    /* renamed from: b */
    public FriendlyObstructionPurpose m13011b() {
        return this.f24767b;
    }

    /* renamed from: c */
    public View m13012c() {
        return this.f24766a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C2647m4 c2647m4 = (C2647m4) obj;
            View view = this.f24766a;
            if (view == null ? c2647m4.f24766a != null : !view.equals(c2647m4.f24766a)) {
                return false;
            }
            if (this.f24767b != c2647m4.f24767b) {
                return false;
            }
            String str = this.f24768c;
            String str2 = c2647m4.f24768c;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        View view = this.f24766a;
        int hashCode = (view != null ? view.hashCode() : 0) * 31;
        FriendlyObstructionPurpose friendlyObstructionPurpose = this.f24767b;
        int hashCode2 = (hashCode + (friendlyObstructionPurpose != null ? friendlyObstructionPurpose.hashCode() : 0)) * 31;
        String str = this.f24768c;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }
}
