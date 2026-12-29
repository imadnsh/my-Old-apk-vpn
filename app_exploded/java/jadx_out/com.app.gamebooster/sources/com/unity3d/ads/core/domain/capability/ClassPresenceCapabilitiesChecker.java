package com.unity3d.ads.core.domain.capability;

import com.unity3d.ads.core.domain.IsCronetFallbackAvailable;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8272uz;
import p000.C10319bf0;
import p000.EnumC10534cw0;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\u000e"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/capability/ClassPresenceCapabilitiesChecker;", "Lcom/unity3d/ads/core/domain/capability/CapabilitiesChecker;", "Lkotlin/Function1;", "", "", "isClassPresent", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "Lcw0;", "invoke", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function1;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ClassPresenceCapabilitiesChecker implements CapabilitiesChecker {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<Pair<EnumC10534cw0, String>> PROBES = Uv2.m7484S(new Pair(EnumC10534cw0.CAPABILITY_CRONET, "org.chromium.net.CronetEngine"), new Pair(EnumC10534cw0.CAPABILITY_CRONET_FALLBACK_PROVIDER, IsCronetFallbackAvailable.FALLBACK_PROVIDER_CLASS), new Pair(EnumC10534cw0.CAPABILITY_OKHTTP3, "okhttp3.OkHttpClient"), new Pair(EnumC10534cw0.CAPABILITY_PLAY_SERVICES_BASE, "com.google.android.gms.common.GoogleApiAvailability"), new Pair(EnumC10534cw0.CAPABILITY_OMID, "com.iab.omid.library.unity3d.Omid"), new Pair(EnumC10534cw0.CAPABILITY_INSTALL_REFERRER, "com.android.installreferrer.api.InstallReferrerClient"), new Pair(EnumC10534cw0.CAPABILITY_APP_SET_ID, "com.google.android.gms.appset.AppSet"), new Pair(EnumC10534cw0.CAPABILITY_FIREBASE_INSTALLATIONS, "com.google.firebase.installations.FirebaseInstallations"), new Pair(EnumC10534cw0.CAPABILITY_BILLING_CLIENT, "com.android.billingclient.api.BillingClient"), new Pair(EnumC10534cw0.CAPABILITY_AD_QUALITY, "com.ironsource.adqualitysdk.sdk.IronSourceAdQuality"));
    private final Function1 isClassPresent;

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.unity3d.ads.core.domain.capability.ClassPresenceCapabilitiesChecker$1 */
    public /* synthetic */ class C57801 extends C10319bf0 implements Function1 {
        public static final C57801 INSTANCE = new C57801();

        public C57801() {
            super(1, CapabilitiesCheckerKt.class, "isClassResolvable", "isClassResolvable(Ljava/lang/String;)Z", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(String str) {
            AbstractC10379bz0.m10865q(str, "p0");
            return Boolean.valueOf(CapabilitiesCheckerKt.isClassResolvable(str));
        }
    }

    @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/capability/ClassPresenceCapabilitiesChecker$Companion;", "", "<init>", "()V", "", "Lkotlin/Pair;", "Lcw0;", "", "PROBES", "Ljava/util/List;", "getPROBES", "()Ljava/util/List;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<Pair<EnumC10534cw0, String>> getPROBES() {
            return ClassPresenceCapabilitiesChecker.PROBES;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClassPresenceCapabilitiesChecker() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.unity3d.ads.core.domain.capability.CapabilitiesChecker
    public List<EnumC10534cw0> invoke() {
        List<Pair<EnumC10534cw0, String>> list = PROBES;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Boolean) this.isClassPresent.invoke((String) ((Pair) obj).f51158b)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((EnumC10534cw0) ((Pair) it.next()).f51157a);
        }
        return arrayList2;
    }

    public ClassPresenceCapabilitiesChecker(Function1 function1) {
        AbstractC10379bz0.m10865q(function1, "isClassPresent");
        this.isClassPresent = function1;
    }

    public /* synthetic */ ClassPresenceCapabilitiesChecker(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C57801.INSTANCE : function1);
    }
}
