package p000;

import io.sentry.C6864U2;
import io.sentry.C6872W2;
import io.sentry.EnumC7361t2;
import io.sentry.android.replay.C7070i;
import io.sentry.android.replay.C7071j;
import io.sentry.android.replay.capture.C7054e;
import io.sentry.android.replay.capture.C7057h;
import java.io.File;
import java.io.Serializable;
import kotlin.jvm.functions.Function1;

/* renamed from: nc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7749nc extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f53341i;

    /* renamed from: j */
    public final /* synthetic */ long f53342j;

    /* renamed from: k */
    public final /* synthetic */ Object f53343k;

    /* renamed from: l */
    public final /* synthetic */ Object f53344l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7749nc(long j, Object obj, Serializable serializable, int i) {
        super(1);
        this.f53341i = i;
        this.f53342j = j;
        this.f53343k = obj;
        this.f53344l = serializable;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f53341i;
        Object obj2 = this.f53344l;
        long j = this.f53342j;
        Object obj3 = this.f53343k;
        switch (i) {
            case 0:
                ((C7901pc) obj3).f54934d.getClass();
                long j2 = (r3.f44409a << 32) | (r3.f44410b & 4294967295L);
                EnumC10270bJ0 enumC10270bJ0 = EnumC10270bJ0.f21742a;
                float f = (((int) (j >> 32)) - ((int) (j2 >> 32))) / 2.0f;
                float f2 = (((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f;
                EnumC10270bJ0 enumC10270bJ02 = EnumC10270bJ0.f21742a;
                AbstractC10674do1.m28912o((AbstractC10674do1) obj, (AbstractC10837eo1) obj2, (Math.round((r1 - 1.0f) * f2) & 4294967295L) | (Math.round((1 - 1.0f) * f) << 32));
                break;
            case 1:
                C7071j c7071j = (C7071j) obj;
                AbstractC10379bz0.m10865q(c7071j, "it");
                if (c7071j.f48436b >= j) {
                    YE1 ye1 = (YE1) obj2;
                    if (ye1.f18428a == null) {
                        ye1.f18428a = c7071j.f48437c;
                    }
                    break;
                } else {
                    ((C7070i) obj3).m30935e(c7071j.f48435a);
                    break;
                }
            default:
                C7057h c7057h = (C7057h) obj;
                C7054e c7054e = (C7054e) obj3;
                AbstractC10379bz0.m10865q(c7057h, "it");
                C6872W2 c6872w2 = c7057h.f48394a;
                if (c6872w2.f47573u.getTime() >= j) {
                    break;
                } else {
                    c7054e.m30920k(c7054e.m30918i() - 1);
                    File file = c6872w2.f47568p;
                    C6864U2 c6864u2 = c7054e.f48390v;
                    if (file != null) {
                        try {
                            if (!file.delete()) {
                                c6864u2.getLogger().mo30505i(EnumC7361t2.ERROR, "Failed to delete replay segment: %s", file.getAbsolutePath());
                            }
                        } catch (Throwable th) {
                            c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Failed to delete replay segment: %s", file.getAbsolutePath());
                        }
                    }
                    ((TE1) obj2).f14597a = true;
                    break;
                }
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7749nc(C7901pc c7901pc, AbstractC10837eo1 abstractC10837eo1, long j) {
        super(1);
        this.f53341i = 0;
        this.f53343k = c7901pc;
        this.f53344l = abstractC10837eo1;
        this.f53342j = j;
    }
}
