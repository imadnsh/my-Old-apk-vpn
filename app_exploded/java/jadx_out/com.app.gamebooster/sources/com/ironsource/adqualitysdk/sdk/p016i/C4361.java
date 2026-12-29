package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᒣ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4361 {

    /* renamed from: ﾇ */
    public final C4361 f32625;

    /* renamed from: ﾒ */
    public final C4315 f32626;

    public C4361(C4315 c4315, C4361 c4361) {
        this.f32626 = c4315;
        this.f32625 = c4361;
    }

    /* renamed from: ﾇ */
    public final ArrayList m20750() {
        ArrayList arrayList = new ArrayList(this.f32626.f32494);
        C4361 c4361 = this.f32625;
        if (c4361 != null) {
            arrayList.addAll(c4361.m20750());
        }
        return arrayList;
    }

    /* renamed from: ﾒ */
    public final ArrayList m20752() {
        ArrayList arrayList = new ArrayList(this.f32626.f32493);
        C4361 c4361 = this.f32625;
        if (c4361 != null) {
            arrayList.addAll(c4361.m20752());
        }
        return arrayList;
    }

    /* renamed from: ﾇ */
    public final C4671 m20749(String str) {
        C4361 c4361;
        C4671 c4671 = (C4671) this.f32626.f32491.get(str);
        return (c4671 != null || (c4361 = this.f32625) == null) ? c4671 : c4361.m20749(str);
    }

    /* renamed from: ﾒ */
    public final C4762 m20751(String str) {
        C4361 c4361;
        C4762 c4762 = (C4762) this.f32626.f32492.get(str);
        return (c4762 != null || (c4361 = this.f32625) == null) ? c4762 : c4361.m20751(str);
    }
}
