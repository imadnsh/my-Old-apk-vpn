package p000;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function1;

/* renamed from: aq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10190aq1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f21540i;

    /* renamed from: j */
    public final /* synthetic */ C10353bq1 f21541j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10190aq1(C10353bq1 c10353bq1, int i) {
        super(1);
        this.f21540i = i;
        this.f21541j = c10353bq1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f21540i) {
            case 0:
                MotionEvent motionEvent = (MotionEvent) obj;
                C8182tb c8182tb = this.f21541j.f22049a;
                if (c8182tb != null) {
                    c8182tb.invoke(motionEvent);
                    return Ti2.f14964a;
                }
                AbstractC10379bz0.m10851d0("onTouchEvent");
                throw null;
            default:
                MotionEvent motionEvent2 = (MotionEvent) obj;
                C8182tb c8182tb2 = this.f21541j.f22049a;
                if (c8182tb2 != null) {
                    c8182tb2.invoke(motionEvent2);
                    return Ti2.f14964a;
                }
                AbstractC10379bz0.m10851d0("onTouchEvent");
                throw null;
        }
    }
}
