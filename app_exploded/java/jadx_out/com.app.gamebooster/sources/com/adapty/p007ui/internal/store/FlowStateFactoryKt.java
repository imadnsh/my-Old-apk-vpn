package com.adapty.p007ui.internal.store;

import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.AdaptyCustomAsset;
import com.adapty.p007ui.AdaptyCustomAssets;
import com.adapty.p007ui.AdaptyCustomColorAsset;
import com.adapty.p007ui.AdaptyCustomFontAsset;
import com.adapty.p007ui.AdaptyCustomGradientAsset;
import com.adapty.p007ui.AdaptyCustomImageAsset;
import com.adapty.p007ui.AdaptyCustomVideoAsset;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.UserArgs;
import com.adapty.p007ui.internal.store.LoadingStatus;
import com.adapty.p007ui.internal.store.PurchaseFlowState;
import com.adapty.p007ui.internal.store.RestoreFlowState;
import com.adapty.p007ui.internal.utils.ConstsKt;
import com.adapty.p007ui.internal.utils.FlowMode;
import com.adapty.p007ui.internal.utils.FlowModeKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC13814x12;
import p000.AbstractC8272uz;
import p000.C13157t00;
import p000.E12;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000D\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0000\u001a$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\u001a\u0010\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0003H\u0000¨\u0006\u0017"}, m32050d2 = {"associateProductsToIds", "", "", "Lcom/adapty/models/AdaptyPaywallProduct;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "", "flow", "Lcom/adapty/models/AdaptyFlow;", "buildInitialState", "Lcom/adapty/ui/internal/store/FlowState;", "userArgs", "Lcom/adapty/ui/internal/ui/UserArgs;", "isObserverMode", "", "previousState", "buildLocalAssetsMap", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "viewConfig", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "customAssets", "Lcom/adapty/ui/AdaptyCustomAssets;", "resolveProductKey", "product", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FlowStateFactoryKt {
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e A[EDGE_INSN: B:30:0x008e->B:31:0x008e BREAK  A[LOOP:1: B:20:0x005e->B:40:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[LOOP:1: B:20:0x005e->B:40:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, com.adapty.models.AdaptyPaywallProduct> associateProductsToIds(java.util.List<com.adapty.models.AdaptyPaywallProduct> r9, com.adapty.models.AdaptyFlow r10) {
        /*
            java.lang.String r0 = "products"
            p000.AbstractC10379bz0.m10865q(r9, r0)
            java.lang.String r0 = "flow"
            p000.AbstractC10379bz0.m10865q(r10, r0)
            boolean r0 = r9.isEmpty()
            if (r0 == 0) goto L13
            t00 r9 = p000.C13157t00.f57499a
            return r9
        L13:
            java.util.List r10 = com.adapty.internal.utils.LibraryGroupInternalsKt.extractProducts(r10)
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r10 = r10.iterator()
        L22:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto L9d
            java.lang.Object r1 = r10.next()
            com.adapty.internal.domain.models.BackendProduct r1 = (com.adapty.internal.domain.models.BackendProduct) r1
            java.lang.String r2 = r1.getFlowProductId()
            if (r2 != 0) goto L38
            java.lang.String r2 = r1.getId()
        L38:
            java.lang.String r3 = r1.getVendorProductId()
            com.adapty.internal.domain.models.ProductType r1 = r1.getType()
            boolean r4 = r1 instanceof com.adapty.internal.domain.models.ProductType.Subscription
            r5 = 0
            if (r4 == 0) goto L48
            com.adapty.internal.domain.models.ProductType$Subscription r1 = (com.adapty.internal.domain.models.ProductType.Subscription) r1
            goto L49
        L48:
            r1 = r5
        L49:
            if (r1 == 0) goto L56
            com.adapty.internal.domain.models.BackendProduct$SubscriptionData r1 = r1.getSubscriptionData()
            if (r1 == 0) goto L56
            java.lang.String r1 = r1.getBasePlanId()
            goto L57
        L56:
            r1 = r5
        L57:
            r4 = r9
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L5e:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L8d
            java.lang.Object r6 = r4.next()
            r7 = r6
            com.adapty.models.AdaptyPaywallProduct r7 = (com.adapty.models.AdaptyPaywallProduct) r7
            java.lang.String r8 = r7.getVendorProductId()
            boolean r8 = p000.AbstractC10379bz0.m10859k(r8, r3)
            if (r8 == 0) goto L89
            com.adapty.models.AdaptyProductSubscriptionDetails r7 = r7.getSubscriptionDetails()
            r8 = 1
            if (r7 == 0) goto L85
            java.lang.String r7 = r7.getBasePlanId()
            boolean r7 = p000.AbstractC10379bz0.m10859k(r7, r1)
            goto L86
        L85:
            r7 = r8
        L86:
            if (r7 == 0) goto L89
            goto L8a
        L89:
            r8 = 0
        L8a:
            if (r8 == 0) goto L5e
            goto L8e
        L8d:
            r6 = r5
        L8e:
            com.adapty.models.AdaptyPaywallProduct r6 = (com.adapty.models.AdaptyPaywallProduct) r6
            if (r6 == 0) goto L97
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r2, r6)
        L97:
            if (r5 == 0) goto L22
            r0.add(r5)
            goto L22
        L9d:
            java.util.Map r9 = p000.AbstractC10949fW0.m29447t0(r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.store.FlowStateFactoryKt.associateProductsToIds(java.util.List, com.adapty.models.AdaptyFlow):java.util.Map");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final FlowState buildInitialState(UserArgs userArgs, boolean z, FlowState flowState) {
        Map map;
        UiState ui;
        NavigationState navigation;
        AbstractC10379bz0.m10865q(userArgs, "userArgs");
        AdaptyUI.FlowConfiguration viewConfig = userArgs.getViewConfig();
        FlowMode mode = viewConfig.getMode();
        ConfigState configState = new ConfigState(viewConfig, z, mode.getPlacementId(), userArgs.getObserverModeHandler(), userArgs.getEventListener(), userArgs.getUserInsets(), userArgs.getCustomAssets(), userArgs.getTagResolver(), userArgs.getTimerResolver(), userArgs.getProductLoadingFailureCallback());
        Map<String, AdaptyUI.FlowConfiguration.Asset> buildLocalAssetsMap = buildLocalAssetsMap(viewConfig, userArgs.getCustomAssets());
        if (FlowModeKt.isLive(mode)) {
            map = associateProductsToIds(userArgs.getProducts$adapty_ui_release(), ((FlowMode.Live) mode).getFlow());
        } else {
            List<AdaptyPaywallProduct> products$adapty_ui_release = userArgs.getProducts$adapty_ui_release();
            int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(products$adapty_ui_release, 10));
            if (m29786e0 < 16) {
                m29786e0 = 16;
            }
            Map linkedHashMap = new LinkedHashMap(m29786e0);
            for (Object obj : products$adapty_ui_release) {
                linkedHashMap.put(resolveProductKey((AdaptyPaywallProduct) obj), obj);
            }
            map = linkedHashMap;
        }
        return new FlowState(configState, new ProductsState(map, !map.isEmpty() ? LoadingStatus.Loaded.INSTANCE : LoadingStatus.Idle.INSTANCE, null, 4, null), new AssetsState(buildLocalAssetsMap), new TextsState(viewConfig.getTexts()), PurchaseFlowState.Idle.INSTANCE, RestoreFlowState.Idle.INSTANCE, (flowState == null || (navigation = flowState.getNavigation()) == null) ? new NavigationState(C13157t00.f57499a, null, null, 6, null) : navigation, new UiState(false, (flowState == null || (ui = flowState.getUi()) == null) ? false : ui.getFlowShown(), null, null, null, null, 0, null, TelnetCommand.WONT, null));
    }

    public static final Map<String, AdaptyUI.FlowConfiguration.Asset> buildLocalAssetsMap(AdaptyUI.FlowConfiguration flowConfiguration, AdaptyCustomAssets adaptyCustomAssets) {
        AbstractC10379bz0.m10865q(flowConfiguration, "viewConfig");
        AbstractC10379bz0.m10865q(adaptyCustomAssets, "customAssets");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : flowConfiguration.getAssets().entrySet()) {
            String str = (String) entry.getKey();
            AdaptyUI.FlowConfiguration.Asset asset = (AdaptyUI.FlowConfiguration.Asset) entry.getValue();
            if (asset instanceof AdaptyUI.FlowConfiguration.Asset.RemoteImage) {
                AdaptyUI.FlowConfiguration.Asset.Image preview = ((AdaptyUI.FlowConfiguration.Asset.RemoteImage) asset).getPreview();
                if (preview != null) {
                    linkedHashMap.put(str, preview);
                }
            } else {
                linkedHashMap.put(str, asset);
            }
        }
        for (Map.Entry entry2 : flowConfiguration.getAssets().entrySet()) {
            String str2 = (String) entry2.getKey();
            AdaptyUI.FlowConfiguration.Asset asset2 = (AdaptyUI.FlowConfiguration.Asset) entry2.getValue();
            if (asset2 instanceof AdaptyUI.FlowConfiguration.Asset.RemoteImage) {
                String customId = asset2.getCustomId();
                AdaptyCustomImageAsset<?> image$adapty_ui_release = customId != null ? adaptyCustomAssets.getImage$adapty_ui_release(customId) : null;
                if (image$adapty_ui_release instanceof AdaptyCustomImageAsset.Local) {
                    linkedHashMap.put(buildLocalAssetsMap$lambda$8$customAssetId(str2), ((AdaptyCustomImageAsset.Local) image$adapty_ui_release).getValue$adapty_ui_release());
                }
            }
            if (asset2 instanceof AdaptyUI.FlowConfiguration.Asset.Image) {
                String customId2 = asset2.getCustomId();
                AdaptyCustomImageAsset<?> image$adapty_ui_release2 = customId2 != null ? adaptyCustomAssets.getImage$adapty_ui_release(customId2) : null;
                if (image$adapty_ui_release2 instanceof AdaptyCustomImageAsset.Local) {
                    linkedHashMap.put(buildLocalAssetsMap$lambda$8$customAssetId(str2), ((AdaptyCustomImageAsset.Local) image$adapty_ui_release2).getValue$adapty_ui_release());
                }
            }
            if (asset2 instanceof AdaptyUI.FlowConfiguration.Asset.Color) {
                String customId3 = asset2.getCustomId();
                AdaptyCustomAsset firstAvailable$adapty_ui_release = customId3 != null ? adaptyCustomAssets.getFirstAvailable$adapty_ui_release(customId3, Uv2.m7484S(AdaptyCustomAssets.AssetType.COLOR, AdaptyCustomAssets.AssetType.GRADIENT)) : null;
                if (firstAvailable$adapty_ui_release instanceof AdaptyCustomColorAsset) {
                    linkedHashMap.put(buildLocalAssetsMap$lambda$8$customAssetId(str2), ((AdaptyCustomColorAsset) firstAvailable$adapty_ui_release).getValue());
                } else if (firstAvailable$adapty_ui_release instanceof AdaptyCustomGradientAsset) {
                    linkedHashMap.put(buildLocalAssetsMap$lambda$8$customAssetId(str2), ((AdaptyCustomGradientAsset) firstAvailable$adapty_ui_release).getValue());
                }
            }
            if (asset2 instanceof AdaptyUI.FlowConfiguration.Asset.Gradient) {
                String customId4 = asset2.getCustomId();
                AdaptyCustomAsset firstAvailable$adapty_ui_release2 = customId4 != null ? adaptyCustomAssets.getFirstAvailable$adapty_ui_release(customId4, Uv2.m7484S(AdaptyCustomAssets.AssetType.GRADIENT, AdaptyCustomAssets.AssetType.COLOR)) : null;
                if (firstAvailable$adapty_ui_release2 instanceof AdaptyCustomColorAsset) {
                    linkedHashMap.put(buildLocalAssetsMap$lambda$8$customAssetId(str2), ((AdaptyCustomColorAsset) firstAvailable$adapty_ui_release2).getValue());
                } else if (firstAvailable$adapty_ui_release2 instanceof AdaptyCustomGradientAsset) {
                    linkedHashMap.put(buildLocalAssetsMap$lambda$8$customAssetId(str2), ((AdaptyCustomGradientAsset) firstAvailable$adapty_ui_release2).getValue());
                }
            }
            if (asset2 instanceof AdaptyUI.FlowConfiguration.Asset.Video) {
                String customId5 = asset2.getCustomId();
                AdaptyCustomVideoAsset video$adapty_ui_release = customId5 != null ? adaptyCustomAssets.getVideo$adapty_ui_release(customId5) : null;
                if (video$adapty_ui_release != null) {
                    linkedHashMap.put(buildLocalAssetsMap$lambda$8$customAssetId(str2), video$adapty_ui_release.getValue());
                    AdaptyCustomImageAsset<?> preview$adapty_ui_release = video$adapty_ui_release.getPreview$adapty_ui_release();
                    if (preview$adapty_ui_release instanceof AdaptyCustomImageAsset.Local) {
                        linkedHashMap.put(buildLocalAssetsMap$lambda$8$customAssetId(str2), ((AdaptyCustomImageAsset.Local) preview$adapty_ui_release).getValue$adapty_ui_release());
                    }
                }
            }
            if (asset2 instanceof AdaptyUI.FlowConfiguration.Asset.Font) {
                String customId6 = asset2.getCustomId();
                AdaptyCustomFontAsset font$adapty_ui_release = customId6 != null ? adaptyCustomAssets.getFont$adapty_ui_release(customId6) : null;
                if (font$adapty_ui_release != null) {
                    linkedHashMap.put(buildLocalAssetsMap$lambda$8$customAssetId(str2), font$adapty_ui_release.getValue());
                }
            }
        }
        return linkedHashMap;
    }

    private static final String buildLocalAssetsMap$lambda$8$customAssetId(String str) {
        return E12.m1724k0(str, ConstsKt.DARK_THEME_ASSET_SUFFIX, false) ? AbstractC13814x12.m35623i1(str, ConstsKt.DARK_THEME_ASSET_SUFFIX, str).concat("$$custom@dark") : str.concat(ConstsKt.CUSTOM_ASSET_SUFFIX);
    }

    public static final String resolveProductKey(AdaptyPaywallProduct adaptyPaywallProduct) {
        AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
        String flowProductId = adaptyPaywallProduct.getPayloadData().getFlowProductId();
        return flowProductId == null ? adaptyPaywallProduct.getPayloadData().getAdaptyProductId() : flowProductId;
    }
}
