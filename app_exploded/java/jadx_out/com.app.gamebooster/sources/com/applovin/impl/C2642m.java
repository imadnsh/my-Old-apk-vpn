package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.impl.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
class C2642m extends AbstractViewOnClickListenerC2841w2 {

    /* renamed from: e */
    private final C2689n f24730e;

    /* renamed from: f */
    private final C2699o f24731f;

    /* renamed from: g */
    private final C2698n8 f24732g;

    /* renamed from: h */
    private final String f24733h;

    /* renamed from: i */
    private final List f24734i;

    /* renamed from: j */
    private final List f24735j;

    /* renamed from: k */
    private final List f24736k;

    /* renamed from: com.applovin.impl.m$a */
    public enum a {
        INFO,
        BIDDERS,
        WATERFALL,
        COUNT
    }

    /* renamed from: com.applovin.impl.m$b */
    public class b extends C2567e4 {

        /* renamed from: p */
        private final C2698n8 f24742p;

        public b(C2698n8 c2698n8, String str, boolean z) {
            super(c2698n8.m13531b().m15775d(), C2642m.this.f26248a);
            this.f24742p = c2698n8;
            this.f26113c = StringUtils.createSpannedString(c2698n8.m13531b().m15772a(), -16777216, 18, 1);
            this.f26114d = !TextUtils.isEmpty(str) ? new SpannedString(str) : null;
            this.f26112b = z;
        }

        @Override // com.applovin.impl.C2832v2
        /* renamed from: g */
        public int mo12966g() {
            return -12303292;
        }

        @Override // com.applovin.impl.C2567e4, com.applovin.impl.C2832v2
        /* renamed from: o */
        public boolean mo12150o() {
            return this.f26112b;
        }

        /* renamed from: v */
        public C2698n8 m12967v() {
            return this.f24742p;
        }
    }

    public C2642m(C2689n c2689n, C2699o c2699o, C2698n8 c2698n8, Context context) {
        super(context);
        this.f24730e = c2689n;
        this.f24732g = c2698n8;
        this.f24731f = c2699o != null ? c2699o : c2689n.m13499f();
        this.f24733h = c2699o != null ? c2699o.m13538c() : c2689n.m13497d();
        this.f24734i = m12960h();
        this.f24735j = m12957e();
        this.f24736k = m12962l();
        notifyDataSetChanged();
    }

    /* renamed from: f */
    private C2832v2 m12958f() {
        return C2832v2.m15430a().m15454d("AB Test Experiment Name").m15452c(m12963j().m13537b()).m15446a();
    }

    /* renamed from: g */
    private C2832v2 m12959g() {
        return C2832v2.m15430a().m15454d("ID").m15452c(this.f24730e.m13496c()).m15446a();
    }

    /* renamed from: h */
    private List m12960h() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(m12959g());
        arrayList.add(m12956d());
        if (this.f24731f.m13537b() != null) {
            arrayList.add(m12958f());
        }
        if (this.f24732g != null) {
            arrayList.add(m12961i());
        }
        return arrayList;
    }

    /* renamed from: i */
    private C2832v2 m12961i() {
        return C2832v2.m15430a().m15454d("Selected Network").m15452c(this.f24732g.m13531b().m15772a()).m15446a();
    }

    /* renamed from: l */
    private List m12962l() {
        C2698n8 c2698n8 = this.f24732g;
        if (c2698n8 != null && c2698n8.m13533d()) {
            return new ArrayList();
        }
        List<C2698n8> m13540e = this.f24731f.m13540e();
        ArrayList arrayList = new ArrayList(m13540e.size());
        for (C2698n8 c2698n82 : m13540e) {
            C2698n8 c2698n83 = this.f24732g;
            if (c2698n83 == null || c2698n83.m13531b().m15774c().equals(c2698n82.m13531b().m15774c())) {
                arrayList.add(new b(c2698n82, null, this.f24732g == null));
                for (C2577f4 c2577f4 : c2698n82.m13532c()) {
                    arrayList.add(C2832v2.m15430a().m15454d(c2577f4.m12266a()).m15452c(c2577f4.m12267b()).m15450b(true).m15446a());
                }
            }
        }
        return arrayList;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: b */
    public int mo12001b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: c */
    public List mo12002c(int i) {
        return i == a.INFO.ordinal() ? this.f24734i : i == a.BIDDERS.ordinal() ? this.f24735j : this.f24736k;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: d */
    public int mo12003d(int i) {
        return i == a.INFO.ordinal() ? this.f24734i.size() : i == a.BIDDERS.ordinal() ? this.f24735j.size() : this.f24736k.size();
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: e */
    public C2832v2 mo12004e(int i) {
        return i == a.INFO.ordinal() ? new C2502a5("INFO") : i == a.BIDDERS.ordinal() ? new C2502a5("BIDDERS") : new C2502a5("WATERFALL");
    }

    /* renamed from: j */
    public C2699o m12963j() {
        return this.f24731f;
    }

    /* renamed from: k */
    public String m12964k() {
        return this.f24733h;
    }

    /* renamed from: d */
    private C2832v2 m12956d() {
        return C2832v2.m15430a().m15454d("Ad Format").m15452c(this.f24730e.m13495b()).m15446a();
    }

    /* renamed from: e */
    private List m12957e() {
        C2698n8 c2698n8 = this.f24732g;
        if (c2698n8 != null && !c2698n8.m13533d()) {
            return new ArrayList();
        }
        List<C2698n8> m13536a = this.f24731f.m13536a();
        ArrayList arrayList = new ArrayList(m13536a.size());
        for (C2698n8 c2698n82 : m13536a) {
            C2698n8 c2698n83 = this.f24732g;
            if (c2698n83 == null || c2698n83.m13531b().m15774c().equals(c2698n82.m13531b().m15774c())) {
                arrayList.add(new b(c2698n82, c2698n82.m13530a() != null ? c2698n82.m13530a().m12266a() : "", this.f24732g == null));
            }
        }
        return arrayList;
    }
}
