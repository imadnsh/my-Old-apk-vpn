package p000;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import com.google.android.gms.ads.MobileAds;
import com.ironsource.C5115lf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class Cc2 {

    /* renamed from: a */
    public final TopicsManager f2092a;

    public Cc2(TopicsManager topicsManager) {
        AbstractC10379bz0.m10865q(topicsManager, "mTopicsManager");
        this.f2092a = topicsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object m1263d(p000.Cc2 r4, p000.C12608pg0 r5, p000.InterfaceC8489yF r6) {
        /*
            boolean r0 = r6 instanceof p000.Bc2
            if (r0 == 0) goto L13
            r0 = r6
            Bc2 r0 = (p000.Bc2) r0
            int r1 = r0.f1180i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1180i = r1
            goto L18
        L13:
            Bc2 r0 = new Bc2
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f1178g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f1180i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            Cc2 r4 = r0.f1177f
            p000.AbstractC13426uh0.m34954S(r6)
            goto L5f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p000.AbstractC13426uh0.m34954S(r6)
            android.adservices.topics.GetTopicsRequest r5 = r4.mo1264a(r5)
            r0.f1177f = r4
            r0.f1180i = r3
            nu r6 = new nu
            yF r0 = p000.AbstractC10369bv2.m10803y(r0)
            r6.<init>(r3, r0)
            r6.m32863t()
            android.adservices.topics.TopicsManager r0 = r4.f2092a
            Eh r2 = new Eh
            r3 = 2
            r2.<init>(r3)
            CF r3 = new CF
            r3.<init>(r6)
            p000.AbstractC14050yX0.m36129q(r0, r5, r2, r3)
            java.lang.Object r6 = r6.m32862s()
            if (r6 != r1) goto L5f
            return r1
        L5f:
            android.adservices.topics.GetTopicsResponse r5 = p000.AbstractC14050yX0.m36116d(r6)
            rg0 r4 = r4.mo1265b(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Cc2.m1263d(Cc2, pg0, yF):java.lang.Object");
    }

    /* renamed from: a */
    public GetTopicsRequest mo1264a(C12608pg0 c12608pg0) {
        GetTopicsRequest.Builder adsSdkName;
        GetTopicsRequest build;
        AbstractC10379bz0.m10865q(c12608pg0, "request");
        adsSdkName = AbstractC12771qg0.m33581f().setAdsSdkName(MobileAds.ERROR_DOMAIN);
        build = adsSdkName.build();
        AbstractC10379bz0.m10864p(build, "Builder()\n            .s…ame)\n            .build()");
        return build;
    }

    /* renamed from: b */
    public C12934rg0 mo1265b(GetTopicsResponse getTopicsResponse) {
        List topics;
        long taxonomyVersion;
        long modelVersion;
        int topicId;
        AbstractC10379bz0.m10865q(getTopicsResponse, C5115lf.f35640n);
        ArrayList arrayList = new ArrayList();
        topics = getTopicsResponse.getTopics();
        Iterator it = topics.iterator();
        while (it.hasNext()) {
            Topic m33582g = AbstractC12771qg0.m33582g(it.next());
            taxonomyVersion = m33582g.getTaxonomyVersion();
            modelVersion = m33582g.getModelVersion();
            topicId = m33582g.getTopicId();
            arrayList.add(new C13902xc2(taxonomyVersion, modelVersion, topicId));
        }
        return new C12934rg0(arrayList);
    }

    /* renamed from: c */
    public Object m1266c(C12608pg0 c12608pg0, InterfaceC8489yF interfaceC8489yF) {
        return m1263d(this, c12608pg0, interfaceC8489yF);
    }
}
