package p000;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.TopicsManager;
import com.google.android.gms.ads.MobileAds;
import com.ironsource.C5115lf;

/* renamed from: yc2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14064yc2 extends Cc2 {

    /* renamed from: b */
    public final /* synthetic */ int f61299b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C14064yc2(TopicsManager topicsManager, int i) {
        super(topicsManager);
        this.f61299b = i;
    }

    @Override // p000.Cc2
    /* renamed from: a */
    public GetTopicsRequest mo1264a(C12608pg0 c12608pg0) {
        GetTopicsRequest.Builder adsSdkName;
        GetTopicsRequest.Builder shouldRecordObservation;
        GetTopicsRequest build;
        GetTopicsRequest.Builder adsSdkName2;
        GetTopicsRequest.Builder shouldRecordObservation2;
        GetTopicsRequest build2;
        GetTopicsRequest.Builder adsSdkName3;
        GetTopicsRequest.Builder shouldRecordObservation3;
        GetTopicsRequest build3;
        GetTopicsRequest.Builder adsSdkName4;
        GetTopicsRequest.Builder shouldRecordObservation4;
        GetTopicsRequest build4;
        switch (this.f61299b) {
            case 0:
                AbstractC10379bz0.m10865q(c12608pg0, "request");
                adsSdkName = AbstractC12771qg0.m33581f().setAdsSdkName(MobileAds.ERROR_DOMAIN);
                shouldRecordObservation = adsSdkName.setShouldRecordObservation(c12608pg0.f54974a);
                build = shouldRecordObservation.build();
                AbstractC10379bz0.m10864p(build, "Builder()\n            .s…ion)\n            .build()");
                return build;
            case 1:
                AbstractC10379bz0.m10865q(c12608pg0, "request");
                adsSdkName2 = AbstractC12771qg0.m33581f().setAdsSdkName(MobileAds.ERROR_DOMAIN);
                shouldRecordObservation2 = adsSdkName2.setShouldRecordObservation(c12608pg0.f54974a);
                build2 = shouldRecordObservation2.build();
                AbstractC10379bz0.m10864p(build2, "Builder()\n            .s…ion)\n            .build()");
                return build2;
            case 2:
                AbstractC10379bz0.m10865q(c12608pg0, "request");
                adsSdkName3 = AbstractC12771qg0.m33581f().setAdsSdkName(MobileAds.ERROR_DOMAIN);
                shouldRecordObservation3 = adsSdkName3.setShouldRecordObservation(c12608pg0.f54974a);
                build3 = shouldRecordObservation3.build();
                AbstractC10379bz0.m10864p(build3, "Builder()\n            .s…ion)\n            .build()");
                return build3;
            case 3:
            default:
                return super.mo1264a(c12608pg0);
            case 4:
                AbstractC10379bz0.m10865q(c12608pg0, "request");
                adsSdkName4 = AbstractC12771qg0.m33581f().setAdsSdkName(MobileAds.ERROR_DOMAIN);
                shouldRecordObservation4 = adsSdkName4.setShouldRecordObservation(c12608pg0.f54974a);
                build4 = shouldRecordObservation4.build();
                AbstractC10379bz0.m10864p(build4, "Builder()\n            .s…ion)\n            .build()");
                return build4;
        }
    }

    @Override // p000.Cc2
    /* renamed from: b */
    public C12934rg0 mo1265b(GetTopicsResponse getTopicsResponse) {
        switch (this.f61299b) {
            case 0:
                AbstractC10379bz0.m10865q(getTopicsResponse, C5115lf.f35640n);
                return AbstractC13032sC2.m34190n(getTopicsResponse);
            case 1:
            default:
                return super.mo1265b(getTopicsResponse);
            case 2:
                AbstractC10379bz0.m10865q(getTopicsResponse, C5115lf.f35640n);
                return AbstractC13032sC2.m34190n(getTopicsResponse);
        }
    }
}
