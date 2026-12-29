package com.adapty.internal.crossplatform;

import android.app.Activity;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.C1058Ps;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\u000b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦\u0002¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ActivityProvider;", "", "invoke", "Landroid/app/Activity;", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface ActivityProvider {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ActivityProvider$Companion;", "", "()V", "Empty", "Lcom/adapty/internal/crossplatform/ActivityProvider;", "getEmpty", "()Lcom/adapty/internal/crossplatform/ActivityProvider;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final ActivityProvider Empty = new C1058Ps(3);

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Activity Empty$lambda$0() {
            return null;
        }

        public final ActivityProvider getEmpty() {
            return Empty;
        }
    }

    Activity invoke();
}
