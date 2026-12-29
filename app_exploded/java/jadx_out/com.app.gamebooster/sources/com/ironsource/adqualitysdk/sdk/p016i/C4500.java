package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import p000.AbstractC13186t92;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᴊ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4500 {

    /* renamed from: ｋ */
    public final ArrayList f33028;

    /* renamed from: ﾇ */
    public final String f33029;

    /* renamed from: ﾒ */
    public final Class f33030;

    public C4500(Object obj, String str, ArrayList arrayList) {
        if (obj instanceof Class) {
            this.f33030 = (Class) obj;
        } else {
            this.f33030 = obj.getClass();
        }
        this.f33029 = str;
        this.f33028 = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4500.class != obj.getClass()) {
            return false;
        }
        C4500 c4500 = (C4500) obj;
        if (this.f33030.equals(c4500.f33030) && this.f33029.equals(c4500.f33029)) {
            return this.f33028.equals(c4500.f33028);
        }
        return false;
    }

    public final int hashCode() {
        return this.f33028.hashCode() + AbstractC13186t92.m34585c(this.f33030.hashCode() * 31, 31, this.f33029);
    }

    public final String toString() {
        return StringFog.decrypt("3xRS8n0PPUP0GEjzZgIWSOk=\n", "knEmmhJreSY=\n") + StringFog.decrypt("Jq1avqcOgdsng0un/w==\n", "S+I41MJt9Zg=\n") + this.f33030 + StringFog.decrypt("1Tx8nUcbhpWdUnC9R1LJ\n", "+RwR0CJv7vo=\n") + this.f33029 + '\'' + StringFog.decrypt("fjUfDd5n9FYzZgEp3z0=\n", "UhVyTKwAtzo=\n") + this.f33028 + '}';
    }
}
