package p000;

import com.ironsource.C5045i2;
import io.sentry.android.replay.C7115y;
import io.sentry.android.replay.capture.AbstractC7052c;
import io.sentry.android.replay.capture.C7062m;
import io.sentry.protocol.C7307w;
import java.util.Date;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class Uz2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f15938a = 0;

    /* renamed from: b */
    public final /* synthetic */ long f15939b;

    /* renamed from: c */
    public final /* synthetic */ Object f15940c;

    /* renamed from: d */
    public final /* synthetic */ Object f15941d;

    /* renamed from: e */
    public final /* synthetic */ Object f15942e;

    /* renamed from: f */
    public final /* synthetic */ Object f15943f;

    public /* synthetic */ Uz2(C5045i2 c5045i2, long j, List list, List list2, C5045i2.d dVar) {
        this.f15940c = c5045i2;
        this.f15939b = j;
        this.f15941d = list;
        this.f15942e = list2;
        this.f15943f = dVar;
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [EI0, kotlin.jvm.functions.Function1] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15938a) {
            case 0:
                C5045i2.c.m21988a((C5045i2) this.f15940c, this.f15939b, (List) this.f15941d, (List) this.f15942e, (C5045i2.d) this.f15943f);
                break;
            default:
                C7062m c7062m = (C7062m) this.f15940c;
                C7307w c7307w = (C7307w) this.f15941d;
                C7115y c7115y = (C7115y) this.f15942e;
                ?? r11 = (EI0) this.f15943f;
                Date date = (Date) c7062m.f48377j.getValue(c7062m, AbstractC7052c.f48367u[1]);
                if (date != null) {
                    r11.invoke(AbstractC7052c.m30914g(c7062m, this.f15939b - date.getTime(), date, c7307w, c7062m.m30918i(), c7115y.f48568b, c7115y.f48567a, c7115y.f48571e, c7115y.f48572f));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Uz2(C7062m c7062m, long j, C7307w c7307w, C7115y c7115y, Function1 function1) {
        this.f15940c = c7062m;
        this.f15939b = j;
        this.f15941d = c7307w;
        this.f15942e = c7115y;
        this.f15943f = (EI0) function1;
    }
}
