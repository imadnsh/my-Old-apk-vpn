package com.adapty.p007ui.internal.mapping.viewconfig;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.google.firebase.messaging.Constants;
import com.ironsource.C5126m4;
import com.unity3d.ads.BuildConfig;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC8323vk;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0001\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour;", "", "(Ljava/lang/String;I)V", "DEFAULT", "HERO", "FLAT", "TRANSPARENT", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public enum LayoutBehaviour {
    DEFAULT,
    HERO,
    FLAT,
    TRANSPARENT;


    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour$Companion;", "", "()V", Constants.MessagePayloadKeys.FROM, "Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour;", "value", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final LayoutBehaviour from(String value) {
            if (value != null) {
                switch (value.hashCode()) {
                    case -1726194350:
                        if (value.equals(C5126m4.i.f35950W)) {
                            return LayoutBehaviour.TRANSPARENT;
                        }
                        break;
                    case 3145593:
                        if (value.equals("flat")) {
                            return LayoutBehaviour.FLAT;
                        }
                        break;
                    case 3198970:
                        if (value.equals("hero")) {
                            return LayoutBehaviour.HERO;
                        }
                        break;
                    case 1544803905:
                        if (value.equals(BuildConfig.FLAVOR)) {
                            return LayoutBehaviour.DEFAULT;
                        }
                        break;
                }
            }
            throw LibraryGroupInternalsKt.adaptyError$default(null, AbstractC8323vk.m35202m("Unsupported layout_behaviour: ", value), AdaptyErrorCode.DECODING_FAILED, 1, null);
        }

        private Companion() {
        }
    }
}
