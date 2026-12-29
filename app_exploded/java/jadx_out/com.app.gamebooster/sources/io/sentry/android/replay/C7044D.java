package io.sentry.android.replay;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;

/* renamed from: io.sentry.android.replay.D */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7044D extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f48308i;

    /* renamed from: j */
    public final /* synthetic */ View f48309j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7044D(View view, int i) {
        super(1);
        this.f48308i = i;
        this.f48309j = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f48308i) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                AbstractC10379bz0.m10865q(weakReference, "it");
                return Boolean.valueOf(AbstractC10379bz0.m10859k(weakReference.get(), this.f48309j));
            default:
                WeakReference weakReference2 = (WeakReference) obj;
                AbstractC10379bz0.m10865q(weakReference2, "it");
                return Boolean.valueOf(AbstractC10379bz0.m10859k(weakReference2.get(), this.f48309j));
        }
    }
}
