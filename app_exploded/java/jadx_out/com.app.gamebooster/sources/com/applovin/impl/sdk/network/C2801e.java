package com.applovin.impl.sdk.network;

import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.C2548c5;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.network.C2797a;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.network.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C2801e extends C2797a {

    /* renamed from: s */
    private String f25924s;

    /* renamed from: t */
    private boolean f25925t;

    /* renamed from: com.applovin.impl.sdk.network.e$a */
    public static class a extends C2797a.a {

        /* renamed from: r */
        private String f25926r;

        /* renamed from: s */
        private boolean f25927s;

        public a(C2782l c2782l) {
            super(c2782l);
            this.f25873h = ((Integer) c2782l.m14652a(C2548c5.f23545P2)).intValue();
            this.f25874i = ((Integer) c2782l.m14652a(C2548c5.f23537O2)).intValue();
            this.f25875j = ((Integer) c2782l.m14652a(C2548c5.f23633a3)).intValue();
        }

        @Override // com.applovin.impl.sdk.network.C2797a.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo14914a(String str) {
            this.f25868c = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C2797a.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a mo14919b(int i) {
            this.f25875j = i;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C2797a.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a mo14920b(String str) {
            this.f25867b = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C2797a.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public a mo14924c(String str) {
            this.f25866a = str;
            return this;
        }

        /* renamed from: h */
        public a m15015h(boolean z) {
            this.f25927s = z;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C2797a.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public a mo14922b(boolean z) {
            this.f25881p = z;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C2797a.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo14921b(Map map) {
            this.f25869d = map;
            return this;
        }

        /* renamed from: e */
        public a m15010e(String str) {
            this.f25926r = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C2797a.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a mo14923c(int i) {
            this.f25874i = i;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C2797a.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public a mo14917a(boolean z) {
            this.f25879n = z;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C2797a.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a mo14915a(Map map) {
            this.f25870e = map;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C2797a.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo14911a(int i) {
            this.f25873h = i;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C2797a.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a mo14916a(JSONObject jSONObject) {
            this.f25871f = jSONObject;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C2797a.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a mo14913a(Object obj) {
            this.f25872g = obj;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C2797a.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a mo14912a(AbstractC2870z4.a aVar) {
            this.f25882q = aVar;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C2797a.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C2801e mo14918a() {
            return new C2801e(this);
        }
    }

    public C2801e(a aVar) {
        super(aVar);
        this.f25924s = aVar.f25926r;
        this.f25925t = aVar.f25927s;
    }

    /* renamed from: b */
    public static a m14995b(C2782l c2782l) {
        return new a(c2782l);
    }

    /* renamed from: s */
    public String m14996s() {
        return this.f25924s;
    }

    /* renamed from: t */
    public boolean m14997t() {
        return this.f25924s != null;
    }

    /* renamed from: u */
    public boolean m14998u() {
        return this.f25925t;
    }
}
