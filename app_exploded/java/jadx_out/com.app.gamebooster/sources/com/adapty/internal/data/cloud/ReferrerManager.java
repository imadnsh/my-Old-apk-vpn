package com.adapty.internal.data.cloud;

import android.content.Context;
import com.android.installreferrer.api.InstallReferrerClient;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC10938fQ1;
import p000.C10775eQ1;
import p000.C6556fK;
import p000.InterfaceC10122aQ1;
import p000.InterfaceC13999y90;
import p000.O90;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\n¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/ReferrerManager;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/android/installreferrer/api/InstallReferrerClient;", "Lcom/android/installreferrer/api/ReferrerDetails;", "getDataSync", "(Lcom/android/installreferrer/api/InstallReferrerClient;LyF;)Ljava/lang/Object;", "Ly90;", "getData", "()Ly90;", "kotlin.jvm.PlatformType", "referrerClient", "Lcom/android/installreferrer/api/InstallReferrerClient;", "LaQ1;", "startConnectionSemaphore", "LaQ1;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ReferrerManager {
    private final InstallReferrerClient referrerClient;
    private final InterfaceC10122aQ1 startConnectionSemaphore;

    public ReferrerManager(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.referrerClient = InstallReferrerClient.newBuilder(context).build();
        int i = AbstractC10938fQ1.f44965a;
        this.startConnectionSemaphore = new C10775eQ1(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getDataSync(com.android.installreferrer.api.InstallReferrerClient r6, p000.InterfaceC8489yF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.adapty.internal.data.cloud.ReferrerManager$getDataSync$1
            if (r0 == 0) goto L13
            r0 = r7
            com.adapty.internal.data.cloud.ReferrerManager$getDataSync$1 r0 = (com.adapty.internal.data.cloud.ReferrerManager$getDataSync$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.internal.data.cloud.ReferrerManager$getDataSync$1 r0 = new com.adapty.internal.data.cloud.ReferrerManager$getDataSync$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r6 = r0.L$1
            com.android.installreferrer.api.InstallReferrerClient r6 = (com.android.installreferrer.api.InstallReferrerClient) r6
            java.lang.Object r6 = r0.L$0
            com.adapty.internal.data.cloud.ReferrerManager r6 = (com.adapty.internal.data.cloud.ReferrerManager) r6
            p000.AbstractC13426uh0.m34954S(r7)
            return r7
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            java.lang.Object r6 = r0.L$1
            com.android.installreferrer.api.InstallReferrerClient r6 = (com.android.installreferrer.api.InstallReferrerClient) r6
            java.lang.Object r2 = r0.L$0
            com.adapty.internal.data.cloud.ReferrerManager r2 = (com.adapty.internal.data.cloud.ReferrerManager) r2
            p000.AbstractC13426uh0.m34954S(r7)
            goto L5b
        L46:
            p000.AbstractC13426uh0.m34954S(r7)
            aQ1 r7 = r5.startConnectionSemaphore
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            dQ1 r7 = (p000.C10612dQ1) r7
            java.lang.Object r7 = r7.m28819a(r0)
            if (r7 != r1) goto L5a
            goto L7b
        L5a:
            r2 = r5
        L5b:
            r0.L$0 = r2
            r0.L$1 = r6
            r0.label = r3
            nu r7 = new nu
            yF r0 = p000.AbstractC10369bv2.m10803y(r0)
            r7.<init>(r4, r0)
            r7.m32863t()
            com.adapty.internal.data.cloud.ReferrerManager$getDataSync$2$1 r0 = new com.adapty.internal.data.cloud.ReferrerManager$getDataSync$2$1
            r0.<init>()
            r6.startConnection(r0)
            java.lang.Object r6 = r7.m32862s()
            if (r6 != r1) goto L7c
        L7b:
            return r1
        L7c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.ReferrerManager.getDataSync(com.android.installreferrer.api.InstallReferrerClient, yF):java.lang.Object");
    }

    public final InterfaceC13999y90 getData() {
        return new O90(new C6556fK(new ReferrerManager$getData$1(this, null)), 1);
    }
}
