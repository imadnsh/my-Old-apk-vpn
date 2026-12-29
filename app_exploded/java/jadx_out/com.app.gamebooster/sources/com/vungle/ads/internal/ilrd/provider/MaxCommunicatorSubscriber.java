package com.vungle.ads.internal.ilrd.provider;

import android.content.Context;
import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.ilrd.C5958b;
import com.vungle.ads.internal.protos.Ilrd;
import java.util.Set;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC11920lS1;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC7626li;
import p000.D12;

@Metadata(m32048bv = {}, m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;", "Lcom/applovin/communicator/AppLovinCommunicatorSubscriber;", "<init>", "()V", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MaxCommunicatorSubscriber implements AppLovinCommunicatorSubscriber {

    /* renamed from: a */
    public static final MaxCommunicatorSubscriber f41858a = new MaxCommunicatorSubscriber();

    /* renamed from: b */
    public static final Set f41859b = AbstractC7626li.m32280R0(new String[]{"id", BrandSafetyEvent.f40617ad, BrandSafetyEvent.f40644l, BrandSafetyEvent.f40643k, "ad_format", "creative_id", "ad_review_creative_id", "revenue", "precision", "revenue_event"});

    /* renamed from: c */
    public static final Set f41860c = AbstractC7626li.m32280R0(new String[]{"ad_view", "video_view", "country_code", "network_placement"});

    /* renamed from: d */
    public static volatile String f41861d = "insights";

    /* renamed from: e */
    public static final String f41862e = AppLovinSdk.VERSION;

    /* renamed from: f */
    public static volatile AppLovinCommunicator f41863f;

    private MaxCommunicatorSubscriber() {
    }

    /* renamed from: a */
    public static final Object m27820a(MaxCommunicatorSubscriber maxCommunicatorSubscriber, Bundle bundle, String str) {
        maxCommunicatorSubscriber.getClass();
        return bundle.get(str);
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public final String getCommunicatorId() {
        return f41861d;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public final void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        AbstractC10379bz0.m10865q(appLovinCommunicatorMessage, "message");
        try {
            ConfigManager.INSTANCE.getClass();
            if (ConfigManager.m27590c(AppLovinMediationProvider.MAX) && appLovinCommunicatorMessage.getMessageData() != null) {
                C5958b c5958b = C5958b.f41835a;
                C5958b.m27807a(AppLovinMediationProvider.MAX, new C5970e(this, appLovinCommunicatorMessage));
            }
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
    }

    /* renamed from: a */
    public final void m27822a(Context context) {
        AppLovinCommunicator appLovinCommunicator;
        AbstractC10379bz0.m10865q(context, "context");
        ConfigManager.INSTANCE.getClass();
        String m27579a = ConfigManager.m27579a(AppLovinMediationProvider.MAX);
        if (m27579a != null) {
            if (AbstractC13814x12.m35599K0(m27579a)) {
                m27579a = null;
            }
            if (m27579a != null) {
                f41861d = m27579a;
            }
        }
        try {
            appLovinCommunicator = AppLovinCommunicator.getInstance();
        } catch (Throwable unused) {
            appLovinCommunicator = AppLovinCommunicator.getInstance(context.getApplicationContext());
        }
        appLovinCommunicator.subscribe(this, "max_revenue_events");
        f41863f = appLovinCommunicator;
    }

    /* renamed from: a */
    public final void m27821a() {
        AppLovinCommunicator appLovinCommunicator = f41863f;
        if (appLovinCommunicator != null) {
            appLovinCommunicator.unsubscribe(this, "max_revenue_events");
        }
        f41863f = null;
    }

    /* renamed from: a */
    public static Ilrd.IlrdEvent.Builder m27819a(Bundle bundle) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Double m1439h0;
        String str7;
        String obj;
        AbstractC10379bz0.m10865q(bundle, "bundle");
        C5958b c5958b = C5958b.f41835a;
        String str8 = f41862e;
        AbstractC10379bz0.m10864p(str8, "mediationSdkVersion");
        Ilrd.IlrdEvent.Builder m27804a = C5958b.m27804a(AppLovinMediationProvider.MAX, str8);
        Object obj2 = bundle.get("id");
        String str9 = "";
        if (obj2 == null || (str = obj2.toString()) == null) {
            str = "";
        }
        Ilrd.IlrdEvent.Builder sourceEventId = m27804a.setSourceEventId(str);
        Object obj3 = bundle.get(BrandSafetyEvent.f40644l);
        if (obj3 == null || (str2 = obj3.toString()) == null) {
            str2 = "";
        }
        Ilrd.IlrdEvent.Builder sourceAdUnitId = sourceEventId.setSourceAdUnitId(str2);
        Object obj4 = bundle.get("ad_format");
        if (obj4 == null || (str3 = obj4.toString()) == null) {
            str3 = "";
        }
        Ilrd.IlrdEvent.Builder sourceAdFormat = sourceAdUnitId.setSourceAdFormat(str3);
        Set<String> keySet = bundle.keySet();
        AbstractC10379bz0.m10864p(keySet, "bundle.keySet()");
        Ilrd.IlrdEvent.Builder sourceExtraJson = sourceAdFormat.setSourceExtraJson(AbstractC5966a.m27823a(keySet, AbstractC11920lS1.m32220t0(f41859b, f41860c), new C5969d(bundle)));
        Object obj5 = bundle.get(BrandSafetyEvent.f40617ad);
        if (obj5 == null || (str4 = obj5.toString()) == null) {
            str4 = "";
        }
        Ilrd.IlrdEvent.Builder network = sourceExtraJson.setNetwork(str4);
        Object obj6 = bundle.get(BrandSafetyEvent.f40643k);
        if (obj6 == null || (str5 = obj6.toString()) == null) {
            str5 = "";
        }
        Ilrd.IlrdEvent.Builder networkPlacement = network.setNetworkPlacement(str5);
        Object obj7 = bundle.get("creative_id");
        if (obj7 == null || (str6 = obj7.toString()) == null) {
            str6 = "";
        }
        if (str6.length() == 0) {
            f41858a.getClass();
            Object obj8 = bundle.get("ad_review_creative_id");
            if (obj8 == null || (str6 = obj8.toString()) == null) {
                str6 = "";
            }
        }
        Ilrd.IlrdEvent.Builder networkCreativeId = networkPlacement.setNetworkCreativeId(str6);
        Object obj9 = bundle.get("revenue");
        Ilrd.IlrdEvent.Builder revenueUsd = networkCreativeId.setRevenueUsd(obj9 instanceof Number ? ((Number) obj9).doubleValue() : (obj9 == null || (m1439h0 = D12.m1439h0(obj9.toString())) == null) ? -1.0d : m1439h0.doubleValue());
        Object obj10 = bundle.get("precision");
        if (obj10 == null || (str7 = obj10.toString()) == null) {
            str7 = "";
        }
        Ilrd.IlrdEvent.Builder revenuePrecision = revenueUsd.setRevenuePrecision(str7);
        Object obj11 = bundle.get("revenue_event");
        if (obj11 != null && (obj = obj11.toString()) != null) {
            str9 = obj;
        }
        Ilrd.IlrdEvent.Builder revenueEvent = revenuePrecision.setRevenueEvent(str9);
        AbstractC10379bz0.m10864p(revenueEvent, "IlrdClient.newEvent(SOUR…e.str(KEY_REVENUE_EVENT))");
        return revenueEvent;
    }
}
