package com.ironsource;

import androidx.media3.common.C1848C;
import com.ironsource.AbstractC3377F0;
import com.ironsource.C3646U0;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8272uz;
import p000.C12994s00;

/* renamed from: com.ironsource.Ac */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3299Ac extends AbstractC3377F0 {

    /* renamed from: z */
    public static final a f28007z = new a(null);

    /* renamed from: u */
    private final C5005g0 f28008u;

    /* renamed from: v */
    private final C3359E0 f28009v;

    /* renamed from: w */
    private final C5112lc f28010w;

    /* renamed from: x */
    private final String f28011x;

    /* renamed from: y */
    private final String f28012y;

    /* renamed from: com.ironsource.Ac$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C3299Ac m17631a(C5005g0 c5005g0, C5133mb c5133mb) {
            List<C3640Tc> list;
            C5115lf m18539d;
            AbstractC10379bz0.m10865q(c5005g0, "adProperties");
            AbstractC3377F0.a aVar = AbstractC3377F0.f28352s;
            C4949d4 m22334c = (c5133mb == null || (m18539d = c5133mb.m18539d()) == null) ? null : m18539d.m22334c();
            C5112lc m21365e = m22334c != null ? m22334c.m21365e() : null;
            if (m21365e == null) {
                throw new IllegalStateException("Error getting " + c5005g0.m21756a() + " configurations");
            }
            if (c5133mb == null || (list = c5133mb.m22431d(c5005g0.m21761e(), c5005g0.m21759c())) == null) {
                list = C12994s00.f56619a;
            }
            String m23066f = IronSourceUtils.m23066f();
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C3640Tc) it.next()).m19800f());
            }
            C3387Fa m18352b = C3387Fa.m18352b();
            AbstractC10379bz0.m10864p(m18352b, "getInstance(...)");
            return new C3299Ac(c5005g0, new C3359E0(m23066f, arrayList, m18352b), m21365e);
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3299Ac(C5005g0 c5005g0, C3359E0 c3359e0, C5112lc c5112lc) {
        super(c5005g0, true, c3359e0.m18177f(), c3359e0.m18175d(), c3359e0.m18176e(), c5112lc.m22286d(), c5112lc.m22280b(), (int) (c5112lc.m22284c() / 1000), c5112lc.m22279a(), c5112lc.m22288f(), -1, new C3646U0(C3646U0.a.MANUAL, c5112lc.m22286d().m18676j(), c5112lc.m22286d().m18668b(), -1L), c5112lc.m22290h(), c5112lc.m22291i(), c5112lc.m22293k(), c5112lc.m22292j(), false, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE, null);
        AbstractC10379bz0.m10865q(c5005g0, "adProperties");
        AbstractC10379bz0.m10865q(c3359e0, "adUnitCommonData");
        AbstractC10379bz0.m10865q(c5112lc, C5383v8.f38082p);
        this.f28008u = c5005g0;
        this.f28009v = c3359e0;
        this.f28010w = c5112lc;
        this.f28011x = "NA";
        this.f28012y = C5199nb.f36720e;
    }

    /* renamed from: A */
    public final C3359E0 m17621A() {
        return this.f28009v;
    }

    /* renamed from: B */
    public final C5112lc m17622B() {
        return this.f28010w;
    }

    /* renamed from: a */
    public final C3299Ac m17623a(C5005g0 c5005g0, C3359E0 c3359e0, C5112lc c5112lc) {
        AbstractC10379bz0.m10865q(c5005g0, "adProperties");
        AbstractC10379bz0.m10865q(c3359e0, "adUnitCommonData");
        AbstractC10379bz0.m10865q(c5112lc, C5383v8.f38082p);
        return new C3299Ac(c5005g0, c3359e0, c5112lc);
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: b */
    public C5005g0 mo17624b() {
        return this.f28008u;
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: c */
    public String mo17626c() {
        return this.f28011x;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3299Ac)) {
            return false;
        }
        C3299Ac c3299Ac = (C3299Ac) obj;
        return AbstractC10379bz0.m10859k(this.f28008u, c3299Ac.f28008u) && AbstractC10379bz0.m10859k(this.f28009v, c3299Ac.f28009v) && AbstractC10379bz0.m10859k(this.f28010w, c3299Ac.f28010w);
    }

    public int hashCode() {
        return this.f28010w.hashCode() + ((this.f28009v.hashCode() + (this.f28008u.hashCode() * 31)) * 31);
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: k */
    public String mo17627k() {
        return this.f28012y;
    }

    public String toString() {
        return "NativeAdUnitData(adProperties=" + this.f28008u + ", adUnitCommonData=" + this.f28009v + ", configs=" + this.f28010w + ")";
    }

    /* renamed from: x */
    public final C5005g0 m17628x() {
        return this.f28008u;
    }

    /* renamed from: y */
    public final C3359E0 m17629y() {
        return this.f28009v;
    }

    /* renamed from: z */
    public final C5112lc m17630z() {
        return this.f28010w;
    }

    /* renamed from: a */
    public static /* synthetic */ C3299Ac m17620a(C3299Ac c3299Ac, C5005g0 c5005g0, C3359E0 c3359e0, C5112lc c5112lc, int i, Object obj) {
        if ((i & 1) != 0) {
            c5005g0 = c3299Ac.f28008u;
        }
        if ((i & 2) != 0) {
            c3359e0 = c3299Ac.f28009v;
        }
        if ((i & 4) != 0) {
            c5112lc = c3299Ac.f28010w;
        }
        return c3299Ac.m17623a(c5005g0, c3359e0, c5112lc);
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: b */
    public JSONObject mo17625b(NetworkSettings networkSettings) {
        AbstractC10379bz0.m10865q(networkSettings, C3624Se.f29847b);
        JSONObject nativeAdSettings = networkSettings.getNativeAdSettings();
        AbstractC10379bz0.m10864p(nativeAdSettings, "getNativeAdSettings(...)");
        return nativeAdSettings;
    }
}
