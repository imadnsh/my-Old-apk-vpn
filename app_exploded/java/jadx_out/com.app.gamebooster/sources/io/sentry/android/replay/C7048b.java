package io.sentry.android.replay;

import com.ironsource.C3597R5;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.C13071sW0;
import p000.EI0;
import p000.InterfaceC12582pW0;
import p000.Ti2;

/* renamed from: io.sentry.android.replay.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7048b extends EI0 implements Function1 {

    /* renamed from: j */
    public static final C7048b f48351j;

    /* renamed from: k */
    public static final C7048b f48352k;

    /* renamed from: l */
    public static final C7048b f48353l;

    /* renamed from: i */
    public final /* synthetic */ int f48354i;

    static {
        int i = 1;
        f48351j = new C7048b(i, 0);
        f48352k = new C7048b(i, 1);
        f48353l = new C7048b(i, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7048b(int i, int i2) {
        super(i);
        this.f48354i = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f48354i) {
            case 0:
                InterfaceC12582pW0 interfaceC12582pW0 = (InterfaceC12582pW0) obj;
                AbstractC10379bz0.m10865q(interfaceC12582pW0, "it");
                String group = ((C13071sW0) interfaceC12582pW0).f57039a.group();
                AbstractC10379bz0.m10864p(group, "group(...)");
                String upperCase = String.valueOf(AbstractC13814x12.m35600L0(group)).toUpperCase(Locale.ROOT);
                AbstractC10379bz0.m10864p(upperCase, "toUpperCase(...)");
                return upperCase;
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC10379bz0.m10865q(entry, "<name for destructuring parameter 0>");
                return ((String) entry.getKey()) + C3597R5.f29677U + ((String) entry.getValue());
            default:
                AbstractC10379bz0.m10865q((Date) obj, "it");
                return Ti2.f14964a;
        }
    }
}
