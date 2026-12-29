package p000;

import android.content.Context;
import com.adjust.sdk.Reflection;
import java.util.concurrent.Callable;

/* renamed from: el2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CallableC10829el2 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f44383a;

    /* renamed from: b */
    public final /* synthetic */ Context f44384b;

    /* renamed from: c */
    public final /* synthetic */ Object f44385c;

    public /* synthetic */ CallableC10829el2(Object obj, Context context, int i) {
        this.f44383a = i;
        this.f44384b = context;
        this.f44385c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f44383a) {
            case 0:
                return Reflection.getGoogleAdId(this.f44384b, this.f44385c);
            default:
                return Reflection.isGoogleAdIdTrackingEnabled(this.f44384b, this.f44385c);
        }
    }
}
