package com.adapty.internal.crossplatform.p005ui;

import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.AdaptyCustomAssets;
import com.adapty.p007ui.AdaptyFlowInsets;
import com.adapty.p007ui.AdaptyFlowView;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.adapty.p007ui.listeners.AdaptyUiTimerResolver;
import com.adjust.sdk.Constants;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC8272uz;
import p000.E12;
import p000.O40;

@Metadata(m32049d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a{\u0010\u0013\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/ui/AdaptyFlowView;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "viewConfig", "", "Lcom/adapty/models/AdaptyPaywallProduct;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;", "eventListener", "Lcom/adapty/ui/AdaptyCustomAssets;", "customAssets", "", "", "customTags", "customTimers", "", "enableSafeAreaPaddings", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", "observerModeHandler", "LTi2;", "show", "(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;Lcom/adapty/ui/AdaptyCustomAssets;Ljava/util/Map;Ljava/util/Map;ZLcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)V", "dateToParse", "Ljava/util/Date;", "endTimeStrToDate", "(Ljava/lang/String;)Ljava/util/Date;", "crossplatform_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ExtKt {
    private static final Date endTimeStrToDate(String str) {
        Pair pair;
        SimpleTimeZone simpleTimeZone;
        TimeZone timeZone;
        if (E12.m1724k0(str, "Z", false)) {
            pair = new Pair(AbstractC13814x12.m35590B0(1, str), "Z");
        } else {
            int m35603O0 = AbstractC13814x12.m35603O0(str, new char[]{'+', '-'}, AbstractC13814x12.m35593E0(str));
            String substring = str.substring(0, m35603O0);
            AbstractC10379bz0.m10864p(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            String substring2 = str.substring(m35603O0);
            AbstractC10379bz0.m10864p(substring2, "this as java.lang.String).substring(startIndex)");
            pair = new Pair(substring, substring2);
        }
        String str2 = (String) pair.f51157a;
        String str3 = (String) pair.f51158b;
        List m35612X0 = AbstractC13814x12.m35612X0(str2, new String[]{RequestConfiguration.MAX_AD_CONTENT_RATING_T}, 6);
        String str4 = (String) m35612X0.get(0);
        String str5 = (String) m35612X0.get(1);
        List m35612X02 = AbstractC13814x12.m35612X0(str4, new String[]{"-"}, 6);
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m35612X02, 10));
        Iterator it = m35612X02.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        int intValue = ((Number) arrayList.get(0)).intValue();
        int intValue2 = ((Number) arrayList.get(1)).intValue();
        int intValue3 = ((Number) arrayList.get(2)).intValue();
        List m35612X03 = AbstractC13814x12.m35612X0(str5, new String[]{"."}, 6);
        Pair pair2 = m35612X03.size() > 1 ? new Pair(m35612X03.get(0), Integer.valueOf(Integer.parseInt((String) m35612X03.get(1)))) : new Pair(m35612X03.get(0), 0);
        String str6 = (String) pair2.f51157a;
        int intValue4 = ((Number) pair2.f51158b).intValue();
        List m35612X04 = AbstractC13814x12.m35612X0(str6, new String[]{":"}, 6);
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(m35612X04, 10));
        Iterator it2 = m35612X04.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
        }
        int intValue5 = ((Number) arrayList2.get(0)).intValue();
        int intValue6 = ((Number) arrayList2.get(1)).intValue();
        int intValue7 = ((Number) arrayList2.get(2)).intValue();
        if (AbstractC10379bz0.m10859k(str3, "Z")) {
            timeZone = TimeZone.getTimeZone("UTC");
        } else {
            if (AbstractC13814x12.m35631y0(str3, "+", false)) {
                String substring3 = str3.substring(1);
                AbstractC10379bz0.m10864p(substring3, "this as java.lang.String).substring(startIndex)");
                List m35612X05 = AbstractC13814x12.m35612X0(substring3, new String[]{":"}, 6);
                ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(m35612X05, 10));
                Iterator it3 = m35612X05.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(Integer.valueOf(Integer.parseInt((String) it3.next())));
                }
                simpleTimeZone = new SimpleTimeZone((((Number) arrayList3.get(1)).intValue() * 60000) + (((Number) arrayList3.get(0)).intValue() * Constants.ONE_HOUR), "Custom");
            } else {
                String substring4 = str3.substring(1);
                AbstractC10379bz0.m10864p(substring4, "this as java.lang.String).substring(startIndex)");
                List m35612X06 = AbstractC13814x12.m35612X0(substring4, new String[]{":"}, 6);
                ArrayList arrayList4 = new ArrayList(AbstractC8272uz.m35021t0(m35612X06, 10));
                Iterator it4 = m35612X06.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(Integer.valueOf(Integer.parseInt((String) it4.next())));
                }
                simpleTimeZone = new SimpleTimeZone(-((((Number) arrayList4.get(1)).intValue() * 60000) + (((Number) arrayList4.get(0)).intValue() * Constants.ONE_HOUR)), "Custom");
            }
            timeZone = simpleTimeZone;
        }
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.set(1, intValue);
        calendar.set(2, intValue2 - 1);
        calendar.set(5, intValue3);
        calendar.set(11, intValue5);
        calendar.set(12, intValue6);
        calendar.set(13, intValue7);
        calendar.set(14, intValue4);
        Date time = calendar.getTime();
        AbstractC10379bz0.m10864p(time, "getInstance(timeZone).ap…ECOND, millis)\n    }.time");
        return time;
    }

    public static final void show(AdaptyFlowView adaptyFlowView, AdaptyUI.FlowConfiguration flowConfiguration, List<AdaptyPaywallProduct> list, AdaptyUiEventListener adaptyUiEventListener, AdaptyCustomAssets adaptyCustomAssets, Map<String, String> map, Map<String, String> map2, boolean z, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler) {
        AbstractC10379bz0.m10865q(adaptyFlowView, "<this>");
        AbstractC10379bz0.m10865q(flowConfiguration, "viewConfig");
        AbstractC10379bz0.m10865q(adaptyUiEventListener, "eventListener");
        adaptyFlowView.showFlow(flowConfiguration, list, adaptyUiEventListener, z ? AdaptyFlowInsets.Unspecified : AdaptyFlowInsets.None, adaptyCustomAssets == null ? AdaptyCustomAssets.Empty : adaptyCustomAssets, map == null ? AdaptyUiTagResolver.Default : new O40(map), map2 == null ? AdaptyUiTimerResolver.Default : new O40(map2), adaptyUiObserverModeHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String show$lambda$0(Map map, String str) {
        AbstractC10379bz0.m10865q(str, "tag");
        return (String) map.get(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Date show$lambda$1(Map map, String str) {
        Date endTimeStrToDate;
        AbstractC10379bz0.m10865q(str, "timerId");
        String str2 = (String) map.get(str);
        return (str2 == null || (endTimeStrToDate = endTimeStrToDate(str2)) == null) ? AdaptyUiTimerResolver.Default.timerEndAtDate(str) : endTimeStrToDate;
    }
}
