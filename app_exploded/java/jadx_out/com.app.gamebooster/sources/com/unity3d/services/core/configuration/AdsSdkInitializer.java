package com.unity3d.services.core.configuration;

import android.app.Application;
import android.content.Context;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0624JU;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC1676ZI;
import p000.C0756LG;
import p000.C12994s00;
import p000.InterfaceC12327nw0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0010"}, m32050d2 = {"Lcom/unity3d/services/core/configuration/AdsSdkInitializer;", "Lnw0;", "LTi2;", "LKG;", "startupDispatcher", "<init>", "(LKG;)V", "Landroid/content/Context;", "context", "create", "(Landroid/content/Context;)V", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "LKG;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdsSdkInitializer implements InterfaceC12327nw0 {
    private final AbstractC0685KG startupDispatcher;

    public AdsSdkInitializer() {
        this(null, 1, null);
    }

    @Override // p000.InterfaceC12327nw0
    public /* bridge */ /* synthetic */ Object create(Context context) {
        m36839create(context);
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC12327nw0
    public List<Class<? extends InterfaceC12327nw0>> dependencies() {
        return C12994s00.f56619a;
    }

    public AdsSdkInitializer(AbstractC0685KG abstractC0685KG, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AbstractC0624JU.f7176a : abstractC0685KG);
    }

    /* renamed from: create, reason: collision with other method in class */
    public void m36839create(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        ClientProperties.setApplicationContext(context.getApplicationContext());
        if (context instanceof Application) {
            ClientProperties.setApplication((Application) context);
        } else if (context.getApplicationContext() instanceof Application) {
            Context applicationContext = context.getApplicationContext();
            AbstractC10379bz0.m10863o(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ClientProperties.setApplication((Application) applicationContext);
        }
        SdkProperties.setAppInitializationTimeSinceEpoch(System.currentTimeMillis());
        AbstractC13263th0.m34687G(AbstractC1676ZI.m8913M(AbstractC1676ZI.m8923b(this.startupDispatcher), new AdsSdkInitializer$create$$inlined$CoroutineExceptionHandler$1(C0756LG.f8560a)), null, null, new AdsSdkInitializer$create$1(context, null), 3);
    }

    public AdsSdkInitializer(AbstractC0685KG abstractC0685KG) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "startupDispatcher");
        this.startupDispatcher = abstractC0685KG;
    }
}
