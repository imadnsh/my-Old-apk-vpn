package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import com.applovin.impl.AbstractC2727q0;
import com.applovin.impl.C2832v2;

/* renamed from: com.applovin.impl.w4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2843w4 extends C2832v2 {

    /* renamed from: n */
    private final AbstractC2727q0.a f26263n;

    /* renamed from: o */
    private final Context f26264o;

    /* renamed from: p */
    private final boolean f26265p;

    public C2843w4(AbstractC2727q0.a aVar, boolean z, Context context) {
        super(C2832v2.c.RIGHT_DETAIL);
        this.f26263n = aVar;
        this.f26264o = context;
        this.f26113c = new SpannedString(aVar.m13773a());
        this.f26265p = z;
    }

    @Override // com.applovin.impl.C2832v2
    /* renamed from: f */
    public SpannedString mo15435f() {
        return new SpannedString(this.f26263n.m13774a(this.f26264o));
    }

    @Override // com.applovin.impl.C2832v2
    /* renamed from: o */
    public boolean mo12150o() {
        return false;
    }

    @Override // com.applovin.impl.C2832v2
    /* renamed from: p */
    public boolean mo15440p() {
        Boolean m13775b = this.f26263n.m13775b(this.f26264o);
        if (m13775b != null) {
            return m13775b.equals(Boolean.valueOf(this.f26265p));
        }
        return false;
    }
}
