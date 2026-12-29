package p000;

import android.adservices.measurement.MeasurementManager;
import android.adservices.topics.TopicsManager;
import android.content.Context;
import kotlin.jvm.functions.Function1;

/* renamed from: rX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12910rX0 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f56194i;

    /* renamed from: j */
    public final /* synthetic */ Context f56195j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12910rX0(Context context, int i) {
        super(1);
        this.f56194i = i;
        this.f56195j = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MeasurementManager measurementManager;
        TopicsManager topicsManager;
        TopicsManager topicsManager2;
        switch (this.f56194i) {
            case 0:
                AbstractC10379bz0.m10865q((Context) obj, "it");
                Context context = this.f56195j;
                AbstractC10379bz0.m10865q(context, "context");
                measurementManager = MeasurementManager.get(context);
                AbstractC10379bz0.m10864p(measurementManager, "get(context)");
                return new C13073sX0(measurementManager);
            case 1:
                AbstractC10379bz0.m10865q((Context) obj, "it");
                Context context2 = this.f56195j;
                AbstractC10379bz0.m10865q(context2, "context");
                topicsManager = TopicsManager.get(context2);
                AbstractC10379bz0.m10864p(topicsManager, "get(context)");
                return new C14064yc2(topicsManager, 0);
            default:
                AbstractC10379bz0.m10865q((Context) obj, "it");
                Context context3 = this.f56195j;
                AbstractC10379bz0.m10865q(context3, "context");
                topicsManager2 = TopicsManager.get(context3);
                AbstractC10379bz0.m10864p(topicsManager2, "get(context)");
                return new C14064yc2(topicsManager2, 1);
        }
    }
}
