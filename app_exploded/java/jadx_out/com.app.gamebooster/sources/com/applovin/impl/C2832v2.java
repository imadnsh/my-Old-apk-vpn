package com.applovin.impl;

import android.R;
import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.sdk.C2912R;

/* renamed from: com.applovin.impl.v2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2832v2 {

    /* renamed from: a */
    protected c f26111a;

    /* renamed from: b */
    protected boolean f26112b;

    /* renamed from: c */
    protected SpannedString f26113c;

    /* renamed from: d */
    protected SpannedString f26114d;

    /* renamed from: e */
    protected String f26115e;

    /* renamed from: f */
    protected String f26116f;

    /* renamed from: g */
    protected int f26117g;

    /* renamed from: h */
    protected int f26118h;

    /* renamed from: i */
    protected int f26119i;

    /* renamed from: j */
    protected int f26120j;

    /* renamed from: k */
    protected int f26121k;

    /* renamed from: l */
    protected int f26122l;

    /* renamed from: m */
    protected boolean f26123m;

    /* renamed from: com.applovin.impl.v2$b */
    public static class b {

        /* renamed from: a */
        final c f26124a;

        /* renamed from: b */
        boolean f26125b;

        /* renamed from: c */
        SpannedString f26126c;

        /* renamed from: d */
        SpannedString f26127d;

        /* renamed from: e */
        String f26128e;

        /* renamed from: f */
        String f26129f;

        /* renamed from: g */
        int f26130g = 0;

        /* renamed from: h */
        int f26131h = 0;

        /* renamed from: i */
        int f26132i = -16777216;

        /* renamed from: j */
        int f26133j = -16777216;

        /* renamed from: k */
        int f26134k = 0;

        /* renamed from: l */
        int f26135l = 0;

        /* renamed from: m */
        boolean f26136m;

        public b(c cVar) {
            this.f26124a = cVar;
        }

        /* renamed from: a */
        public b m15445a(boolean z) {
            this.f26125b = z;
            return this;
        }

        /* renamed from: b */
        public b m15448b(SpannedString spannedString) {
            this.f26126c = spannedString;
            return this;
        }

        /* renamed from: c */
        public b m15452c(String str) {
            return m15443a(!TextUtils.isEmpty(str) ? new SpannedString(str) : null);
        }

        /* renamed from: d */
        public b m15454d(String str) {
            return m15448b(!TextUtils.isEmpty(str) ? new SpannedString(str) : null);
        }

        /* renamed from: a */
        public b m15443a(SpannedString spannedString) {
            this.f26127d = spannedString;
            return this;
        }

        /* renamed from: b */
        public b m15449b(String str) {
            this.f26128e = str;
            return this;
        }

        /* renamed from: a */
        public b m15444a(String str) {
            this.f26129f = str;
            return this;
        }

        /* renamed from: b */
        public b m15447b(int i) {
            this.f26135l = i;
            return this;
        }

        /* renamed from: c */
        public b m15451c(int i) {
            this.f26133j = i;
            return this;
        }

        /* renamed from: d */
        public b m15453d(int i) {
            this.f26132i = i;
            return this;
        }

        /* renamed from: a */
        public b m15441a(int i) {
            this.f26131h = i;
            return this;
        }

        /* renamed from: b */
        public b m15450b(boolean z) {
            this.f26136m = z;
            return this;
        }

        /* renamed from: a */
        public b m15442a(Context context) {
            this.f26131h = C2912R.drawable.applovin_ic_disclosure_arrow;
            this.f26135l = context.getColor(C2912R.color.applovin_sdk_disclosureButtonColor);
            return this;
        }

        /* renamed from: a */
        public C2832v2 m15446a() {
            int i;
            if (this.f26125b && (i = this.f26131h) != 0 && i != C2912R.drawable.applovin_ic_disclosure_arrow) {
                this.f26132i = -16776961;
            }
            return new C2832v2(this);
        }
    }

    /* renamed from: com.applovin.impl.v2$c */
    public enum c {
        SECTION(0),
        SECTION_CENTERED(1),
        SIMPLE(2),
        DETAIL(3),
        RIGHT_DETAIL(4),
        COUNT(5);


        /* renamed from: a */
        private final int f26144a;

        c(int i) {
            this.f26144a = i;
        }

        /* renamed from: b */
        public int m15456b() {
            return this == SECTION ? C2912R.layout.mediation_debugger_list_section : this == SECTION_CENTERED ? C2912R.layout.mediation_debugger_list_section_centered : this == SIMPLE ? R.layout.simple_list_item_1 : this == DETAIL ? C2912R.layout.applovin_debugger_list_item_detail : C2912R.layout.mediation_debugger_list_item_right_detail;
        }

        /* renamed from: c */
        public int m15457c() {
            return this.f26144a;
        }
    }

    /* renamed from: a */
    public static b m15430a() {
        return m15431a(c.RIGHT_DETAIL);
    }

    /* renamed from: n */
    public static int m15432n() {
        return c.COUNT.m15457c();
    }

    /* renamed from: b */
    public String m15433b() {
        return this.f26116f;
    }

    /* renamed from: c */
    public String m15434c() {
        return this.f26115e;
    }

    /* renamed from: d */
    public int mo12147d() {
        return this.f26118h;
    }

    /* renamed from: e */
    public int mo12148e() {
        return this.f26122l;
    }

    /* renamed from: f */
    public SpannedString mo15435f() {
        return this.f26114d;
    }

    /* renamed from: g */
    public int mo12966g() {
        return this.f26120j;
    }

    /* renamed from: h */
    public int mo12149h() {
        return this.f26117g;
    }

    /* renamed from: i */
    public int m15436i() {
        return this.f26121k;
    }

    /* renamed from: j */
    public int m15437j() {
        return this.f26111a.m15456b();
    }

    /* renamed from: k */
    public SpannedString mo12746k() {
        return this.f26113c;
    }

    /* renamed from: l */
    public int m15438l() {
        return this.f26119i;
    }

    /* renamed from: m */
    public int m15439m() {
        return this.f26111a.m15457c();
    }

    /* renamed from: o */
    public boolean mo12150o() {
        return this.f26112b;
    }

    /* renamed from: p */
    public boolean mo15440p() {
        return this.f26123m;
    }

    public C2832v2(c cVar) {
        this.f26117g = 0;
        this.f26118h = 0;
        this.f26119i = -16777216;
        this.f26120j = -16777216;
        this.f26121k = 0;
        this.f26122l = 0;
        this.f26111a = cVar;
    }

    /* renamed from: a */
    public static b m15431a(c cVar) {
        return new b(cVar);
    }

    private C2832v2(b bVar) {
        this.f26117g = 0;
        this.f26118h = 0;
        this.f26119i = -16777216;
        this.f26120j = -16777216;
        this.f26121k = 0;
        this.f26122l = 0;
        this.f26111a = bVar.f26124a;
        this.f26112b = bVar.f26125b;
        this.f26113c = bVar.f26126c;
        this.f26114d = bVar.f26127d;
        this.f26115e = bVar.f26128e;
        this.f26116f = bVar.f26129f;
        this.f26117g = bVar.f26130g;
        this.f26118h = bVar.f26131h;
        this.f26119i = bVar.f26132i;
        this.f26120j = bVar.f26133j;
        this.f26121k = bVar.f26134k;
        this.f26122l = bVar.f26135l;
        this.f26123m = bVar.f26136m;
    }
}
