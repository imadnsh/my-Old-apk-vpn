package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.SystemClock;
import android.view.MotionEvent;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Calendar;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ḟ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4579 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4533 f33467;

    /* renamed from: ﾇ */
    public final /* synthetic */ MotionEvent f33468;

    public C4579(C4533 c4533, MotionEvent motionEvent) {
        this.f33467 = c4533;
        this.f33468 = motionEvent;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        try {
            int round = Math.round(this.f33468.getRawX());
            int round2 = Math.round(this.f33468.getRawY());
            String str = AbstractC4875.f34450;
            if (round >= 0 && round2 >= 0 && round <= AbstractC4666.m20963(AbstractC4875.m21100(), false).optInt(AbstractC4875.f34443) && round2 <= AbstractC4666.m20963(AbstractC4875.m21100(), false).optInt(AbstractC4875.f34442)) {
                String str2 = AbstractC3929.f31263;
                C3892w c3892w = new C3892w(round, round2, Calendar.getInstance().getTimeInMillis(), SystemClock.elapsedRealtime());
                C4533 c4533 = this.f33467;
                synchronized (c4533) {
                    c4533.f33277 = c3892w;
                }
                return;
            }
            AbstractC4050.m20618(StringFog.decrypt("mxHFCxfThdKpHsIlH8yl2LIY2DoTzafUvxg=\n", "3H2qaXa/0b0=\n"), StringFog.decrypt("8CyXPaS1kZfBLZZ+vvCXhM01hzrs+oGVhCyEfq76gY/AMMI9o/qGhc0tgyqp5s7B3w==\n", "pEPiXsyV9OE=\n") + round + StringFog.decrypt("D5c=\n", "I7dP7/fX0C0=\n") + round2 + StringFog.decrypt("Cw==\n", "dmkU6Fdx484=\n"));
        } catch (Throwable th) {
            AbstractC4831.m21035(StringFog.decrypt("TqFO1nW9mpt8rkn4faK6kWeoU+dxo7idaqg=\n", "Cc0htBTRzvQ=\n"), StringFog.decrypt("MqTtMuqUPztXufEJ98E1PQ==\n", "d9afXZi0VlU=\n"), th, false);
        }
    }
}
