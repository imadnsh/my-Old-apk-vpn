package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;
import com.adapty.p007ui.internal.store.ClosingNavigator;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC0492HP;
import p000.AbstractC8207tz;
import p000.EI0;
import p000.InterfaceC10548d02;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2241x63cd8a7 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ InterfaceC10548d02 $closingEntries$delegate;
    final /* synthetic */ InterfaceC10548d02 $navEntries$delegate;
    final /* synthetic */ Map<String, AdaptyUI.FlowConfiguration.NavigatorConfig> $navigatorConfigs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2241x63cd8a7(InterfaceC10548d02 interfaceC10548d02, Map<String, AdaptyUI.FlowConfiguration.NavigatorConfig> map, InterfaceC10548d02 interfaceC10548d022) {
        super(0);
        this.$navEntries$delegate = interfaceC10548d02;
        this.$navigatorConfigs = map;
        this.$closingEntries$delegate = interfaceC10548d022;
    }

    @Override // p000.InterfaceC13254te0
    public final List<VisibleNavigator> invoke() {
        Map invoke$lambda$2;
        Map invoke$lambda$4;
        invoke$lambda$2 = AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1.C223811.invoke$lambda$2(this.$navEntries$delegate);
        Map<String, AdaptyUI.FlowConfiguration.NavigatorConfig> map = this.$navigatorConfigs;
        ArrayList arrayList = new ArrayList();
        Iterator it = invoke$lambda$2.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            NavigationEntry navigationEntry = (NavigationEntry) entry.getValue();
            AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig = map.get(str);
            VisibleNavigator visibleNavigator = navigatorConfig != null ? new VisibleNavigator(str, navigatorConfig, navigationEntry, false, null) : null;
            if (visibleNavigator != null) {
                arrayList.add(visibleNavigator);
            }
        }
        invoke$lambda$4 = AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1.C223811.invoke$lambda$4(this.$closingEntries$delegate);
        Map<String, AdaptyUI.FlowConfiguration.NavigatorConfig> map2 = this.$navigatorConfigs;
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry2 : invoke$lambda$4.entrySet()) {
            String str2 = (String) entry2.getKey();
            ClosingNavigator closingNavigator = (ClosingNavigator) entry2.getValue();
            AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig2 = map2.get(str2);
            VisibleNavigator visibleNavigator2 = navigatorConfig2 != null ? new VisibleNavigator(str2, navigatorConfig2, closingNavigator.getEntry(), true, closingNavigator.getAppearanceKey()) : null;
            if (visibleNavigator2 != null) {
                arrayList2.add(visibleNavigator2);
            }
        }
        ArrayList m34810f1 = AbstractC8207tz.m34810f1(arrayList2, arrayList);
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = m34810f1.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (hashSet.add(((VisibleNavigator) next).getNavId())) {
                arrayList3.add(next);
            }
        }
        return AbstractC8207tz.m34819o1(new Comparator() { // from class: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1$invoke$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return AbstractC0492HP.m3133q(Integer.valueOf(((VisibleNavigator) t).getConfig().getOrder()), Integer.valueOf(((VisibleNavigator) t2).getConfig().getOrder()));
            }
        }, arrayList3);
    }
}
