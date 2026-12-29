package com.adapty.p007ui.internal.store;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyProfile;
import com.adapty.models.AdaptyPurchaseParameters;
import com.adapty.models.AdaptyPurchaseResult;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.UserArgs;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;

@Metadata(m32049d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:'\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'(\u0082\u0001')*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNO¨\u0006P"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message;", "", "ActionsRequested", "AlertDialogResolved", "AssetLoaded", "AssetsUpdated", "DataUpdated", "FlowEntered", "FlowExited", "FlushPendingNavigation", "FocusChanged", "FocusCommandConsumed", "FocusLost", "FocusLostConfirmed", "JSAlertCallbackInvoked", "JSCallback", "JSError", "JSPermissionCallbackInvoked", "NavigatorAppeared", "NavigatorDismissed", "ObserverPurchaseFinished", "ObserverPurchaseStarted", "ObserverRestoreFinished", "ObserverRestoreStarted", "PreviewPurchaseCompleted", "PreviewRestoreCompleted", "ProductsLoadFailed", "ProductsLoaded", "PurchaseFailed", "PurchaseParamsReceived", "PurchaseSucceeded", "RestoreFailed", "RestoreSucceeded", "ScrollCommandConsumed", "TextsUpdated", "TimerCallbackExpired", "TimerCommandResolved", "TimerCompleted", "ToggleChanged", "UIError", "ValueChanged", "Lcom/adapty/ui/internal/store/Message$ActionsRequested;", "Lcom/adapty/ui/internal/store/Message$AlertDialogResolved;", "Lcom/adapty/ui/internal/store/Message$AssetLoaded;", "Lcom/adapty/ui/internal/store/Message$AssetsUpdated;", "Lcom/adapty/ui/internal/store/Message$DataUpdated;", "Lcom/adapty/ui/internal/store/Message$FlowEntered;", "Lcom/adapty/ui/internal/store/Message$FlowExited;", "Lcom/adapty/ui/internal/store/Message$FlushPendingNavigation;", "Lcom/adapty/ui/internal/store/Message$FocusChanged;", "Lcom/adapty/ui/internal/store/Message$FocusCommandConsumed;", "Lcom/adapty/ui/internal/store/Message$FocusLost;", "Lcom/adapty/ui/internal/store/Message$FocusLostConfirmed;", "Lcom/adapty/ui/internal/store/Message$JSAlertCallbackInvoked;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", "Lcom/adapty/ui/internal/store/Message$JSError;", "Lcom/adapty/ui/internal/store/Message$JSPermissionCallbackInvoked;", "Lcom/adapty/ui/internal/store/Message$NavigatorAppeared;", "Lcom/adapty/ui/internal/store/Message$NavigatorDismissed;", "Lcom/adapty/ui/internal/store/Message$ObserverPurchaseFinished;", "Lcom/adapty/ui/internal/store/Message$ObserverPurchaseStarted;", "Lcom/adapty/ui/internal/store/Message$ObserverRestoreFinished;", "Lcom/adapty/ui/internal/store/Message$ObserverRestoreStarted;", "Lcom/adapty/ui/internal/store/Message$PreviewPurchaseCompleted;", "Lcom/adapty/ui/internal/store/Message$PreviewRestoreCompleted;", "Lcom/adapty/ui/internal/store/Message$ProductsLoadFailed;", "Lcom/adapty/ui/internal/store/Message$ProductsLoaded;", "Lcom/adapty/ui/internal/store/Message$PurchaseFailed;", "Lcom/adapty/ui/internal/store/Message$PurchaseParamsReceived;", "Lcom/adapty/ui/internal/store/Message$PurchaseSucceeded;", "Lcom/adapty/ui/internal/store/Message$RestoreFailed;", "Lcom/adapty/ui/internal/store/Message$RestoreSucceeded;", "Lcom/adapty/ui/internal/store/Message$ScrollCommandConsumed;", "Lcom/adapty/ui/internal/store/Message$TextsUpdated;", "Lcom/adapty/ui/internal/store/Message$TimerCallbackExpired;", "Lcom/adapty/ui/internal/store/Message$TimerCommandResolved;", "Lcom/adapty/ui/internal/store/Message$TimerCompleted;", "Lcom/adapty/ui/internal/store/Message$ToggleChanged;", "Lcom/adapty/ui/internal/store/Message$UIError;", "Lcom/adapty/ui/internal/store/Message$ValueChanged;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface Message {

    @Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$ActionsRequested;", "Lcom/adapty/ui/internal/store/Message;", "actions", "", "Lcom/adapty/ui/internal/ui/element/Action;", "screen", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V", "getActions", "()Ljava/util/List;", "getScreen", "()Lcom/adapty/ui/internal/ui/NavigationEntry;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class ActionsRequested implements Message {
        public static final int $stable = 8;
        private final List<Action> actions;
        private final NavigationEntry screen;

        public ActionsRequested(List<Action> list, NavigationEntry navigationEntry) {
            AbstractC10379bz0.m10865q(list, "actions");
            AbstractC10379bz0.m10865q(navigationEntry, "screen");
            this.actions = list;
            this.screen = navigationEntry;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ActionsRequested copy$default(ActionsRequested actionsRequested, List list, NavigationEntry navigationEntry, int i, Object obj) {
            if ((i & 1) != 0) {
                list = actionsRequested.actions;
            }
            if ((i & 2) != 0) {
                navigationEntry = actionsRequested.screen;
            }
            return actionsRequested.copy(list, navigationEntry);
        }

        public final List<Action> component1() {
            return this.actions;
        }

        /* renamed from: component2, reason: from getter */
        public final NavigationEntry getScreen() {
            return this.screen;
        }

        public final ActionsRequested copy(List<Action> actions, NavigationEntry screen) {
            AbstractC10379bz0.m10865q(actions, "actions");
            AbstractC10379bz0.m10865q(screen, "screen");
            return new ActionsRequested(actions, screen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionsRequested)) {
                return false;
            }
            ActionsRequested actionsRequested = (ActionsRequested) other;
            return AbstractC10379bz0.m10859k(this.actions, actionsRequested.actions) && AbstractC10379bz0.m10859k(this.screen, actionsRequested.screen);
        }

        public final List<Action> getActions() {
            return this.actions;
        }

        public final NavigationEntry getScreen() {
            return this.screen;
        }

        public int hashCode() {
            return this.screen.hashCode() + (this.actions.hashCode() * 31);
        }

        public String toString() {
            return "ActionsRequested(actions=" + this.actions + ", screen=" + this.screen + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$AlertDialogResolved;", "Lcom/adapty/ui/internal/store/Message;", "callbackId", "", "actionId", "(Ljava/lang/String;Ljava/lang/String;)V", "getActionId", "()Ljava/lang/String;", "getCallbackId", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class AlertDialogResolved implements Message {
        public static final int $stable = 0;
        private final String actionId;
        private final String callbackId;

        public AlertDialogResolved(String str, String str2) {
            this.callbackId = str;
            this.actionId = str2;
        }

        public static /* synthetic */ AlertDialogResolved copy$default(AlertDialogResolved alertDialogResolved, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = alertDialogResolved.callbackId;
            }
            if ((i & 2) != 0) {
                str2 = alertDialogResolved.actionId;
            }
            return alertDialogResolved.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        public final AlertDialogResolved copy(String callbackId, String actionId) {
            return new AlertDialogResolved(callbackId, actionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AlertDialogResolved)) {
                return false;
            }
            AlertDialogResolved alertDialogResolved = (AlertDialogResolved) other;
            return AbstractC10379bz0.m10859k(this.callbackId, alertDialogResolved.callbackId) && AbstractC10379bz0.m10859k(this.actionId, alertDialogResolved.actionId);
        }

        public final String getActionId() {
            return this.actionId;
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public int hashCode() {
            String str = this.callbackId;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.actionId;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return AbstractC0804Lz.m4594k("AlertDialogResolved(callbackId=", this.callbackId, ", actionId=", this.actionId, ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$AssetLoaded;", "Lcom/adapty/ui/internal/store/Message;", "id", "", "asset", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V", "getAsset", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "getId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class AssetLoaded implements Message {
        public static final int $stable = 0;
        private final AdaptyUI.FlowConfiguration.Asset asset;
        private final String id;

        public AssetLoaded(String str, AdaptyUI.FlowConfiguration.Asset asset) {
            AbstractC10379bz0.m10865q(str, "id");
            AbstractC10379bz0.m10865q(asset, "asset");
            this.id = str;
            this.asset = asset;
        }

        public static /* synthetic */ AssetLoaded copy$default(AssetLoaded assetLoaded, String str, AdaptyUI.FlowConfiguration.Asset asset, int i, Object obj) {
            if ((i & 1) != 0) {
                str = assetLoaded.id;
            }
            if ((i & 2) != 0) {
                asset = assetLoaded.asset;
            }
            return assetLoaded.copy(str, asset);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final AdaptyUI.FlowConfiguration.Asset getAsset() {
            return this.asset;
        }

        public final AssetLoaded copy(String id, AdaptyUI.FlowConfiguration.Asset asset) {
            AbstractC10379bz0.m10865q(id, "id");
            AbstractC10379bz0.m10865q(asset, "asset");
            return new AssetLoaded(id, asset);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssetLoaded)) {
                return false;
            }
            AssetLoaded assetLoaded = (AssetLoaded) other;
            return AbstractC10379bz0.m10859k(this.id, assetLoaded.id) && AbstractC10379bz0.m10859k(this.asset, assetLoaded.asset);
        }

        public final AdaptyUI.FlowConfiguration.Asset getAsset() {
            return this.asset;
        }

        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.asset.hashCode() + (this.id.hashCode() * 31);
        }

        public String toString() {
            return "AssetLoaded(id=" + this.id + ", asset=" + this.asset + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$AssetsUpdated;", "Lcom/adapty/ui/internal/store/Message;", ViewConfigurationMapper.ASSETS, "", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "(Ljava/util/Map;)V", "getAssets", "()Ljava/util/Map;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class AssetsUpdated implements Message {
        public static final int $stable = 8;
        private final Map<String, AdaptyUI.FlowConfiguration.Asset> assets;

        /* JADX WARN: Multi-variable type inference failed */
        public AssetsUpdated(Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map) {
            AbstractC10379bz0.m10865q(map, ViewConfigurationMapper.ASSETS);
            this.assets = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AssetsUpdated copy$default(AssetsUpdated assetsUpdated, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = assetsUpdated.assets;
            }
            return assetsUpdated.copy(map);
        }

        public final Map<String, AdaptyUI.FlowConfiguration.Asset> component1() {
            return this.assets;
        }

        public final AssetsUpdated copy(Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> assets) {
            AbstractC10379bz0.m10865q(assets, ViewConfigurationMapper.ASSETS);
            return new AssetsUpdated(assets);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AssetsUpdated) && AbstractC10379bz0.m10859k(this.assets, ((AssetsUpdated) other).assets);
        }

        public final Map<String, AdaptyUI.FlowConfiguration.Asset> getAssets() {
            return this.assets;
        }

        public int hashCode() {
            return this.assets.hashCode();
        }

        public String toString() {
            return "AssetsUpdated(assets=" + this.assets + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$DataUpdated;", "Lcom/adapty/ui/internal/store/Message;", "newData", "Lcom/adapty/ui/internal/ui/UserArgs;", "(Lcom/adapty/ui/internal/ui/UserArgs;)V", "getNewData", "()Lcom/adapty/ui/internal/ui/UserArgs;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class DataUpdated implements Message {
        public static final int $stable = 8;
        private final UserArgs newData;

        public DataUpdated(UserArgs userArgs) {
            AbstractC10379bz0.m10865q(userArgs, "newData");
            this.newData = userArgs;
        }

        public static /* synthetic */ DataUpdated copy$default(DataUpdated dataUpdated, UserArgs userArgs, int i, Object obj) {
            if ((i & 1) != 0) {
                userArgs = dataUpdated.newData;
            }
            return dataUpdated.copy(userArgs);
        }

        /* renamed from: component1, reason: from getter */
        public final UserArgs getNewData() {
            return this.newData;
        }

        public final DataUpdated copy(UserArgs newData) {
            AbstractC10379bz0.m10865q(newData, "newData");
            return new DataUpdated(newData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DataUpdated) && AbstractC10379bz0.m10859k(this.newData, ((DataUpdated) other).newData);
        }

        public final UserArgs getNewData() {
            return this.newData;
        }

        public int hashCode() {
            return this.newData.hashCode();
        }

        public String toString() {
            return "DataUpdated(newData=" + this.newData + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$FlowEntered;", "Lcom/adapty/ui/internal/store/Message;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class FlowEntered implements Message {
        public static final int $stable = 0;
        public static final FlowEntered INSTANCE = new FlowEntered();

        private FlowEntered() {
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$FlowExited;", "Lcom/adapty/ui/internal/store/Message;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class FlowExited implements Message {
        public static final int $stable = 0;
        public static final FlowExited INSTANCE = new FlowExited();

        private FlowExited() {
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$FlushPendingNavigation;", "Lcom/adapty/ui/internal/store/Message;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class FlushPendingNavigation implements Message {
        public static final int $stable = 0;
        public static final FlushPendingNavigation INSTANCE = new FlushPendingNavigation();

        private FlushPendingNavigation() {
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$FocusChanged;", "Lcom/adapty/ui/internal/store/Message;", "focusId", "", "(Ljava/lang/String;)V", "getFocusId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class FocusChanged implements Message {
        public static final int $stable = 0;
        private final String focusId;

        public FocusChanged(String str) {
            this.focusId = str;
        }

        public static /* synthetic */ FocusChanged copy$default(FocusChanged focusChanged, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = focusChanged.focusId;
            }
            return focusChanged.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFocusId() {
            return this.focusId;
        }

        public final FocusChanged copy(String focusId) {
            return new FocusChanged(focusId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FocusChanged) && AbstractC10379bz0.m10859k(this.focusId, ((FocusChanged) other).focusId);
        }

        public final String getFocusId() {
            return this.focusId;
        }

        public int hashCode() {
            String str = this.focusId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("FocusChanged(focusId=", this.focusId, ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$FocusCommandConsumed;", "Lcom/adapty/ui/internal/store/Message;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class FocusCommandConsumed implements Message {
        public static final int $stable = 0;
        public static final FocusCommandConsumed INSTANCE = new FocusCommandConsumed();

        private FocusCommandConsumed() {
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$FocusLost;", "Lcom/adapty/ui/internal/store/Message;", "focusId", "", "(Ljava/lang/String;)V", "getFocusId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class FocusLost implements Message {
        public static final int $stable = 0;
        private final String focusId;

        public FocusLost(String str) {
            AbstractC10379bz0.m10865q(str, "focusId");
            this.focusId = str;
        }

        public static /* synthetic */ FocusLost copy$default(FocusLost focusLost, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = focusLost.focusId;
            }
            return focusLost.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFocusId() {
            return this.focusId;
        }

        public final FocusLost copy(String focusId) {
            AbstractC10379bz0.m10865q(focusId, "focusId");
            return new FocusLost(focusId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FocusLost) && AbstractC10379bz0.m10859k(this.focusId, ((FocusLost) other).focusId);
        }

        public final String getFocusId() {
            return this.focusId;
        }

        public int hashCode() {
            return this.focusId.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("FocusLost(focusId=", this.focusId, ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$FocusLostConfirmed;", "Lcom/adapty/ui/internal/store/Message;", "focusId", "", "generation", "", "(Ljava/lang/String;I)V", "getFocusId", "()Ljava/lang/String;", "getGeneration", "()I", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class FocusLostConfirmed implements Message {
        public static final int $stable = 0;
        private final String focusId;
        private final int generation;

        public FocusLostConfirmed(String str, int i) {
            AbstractC10379bz0.m10865q(str, "focusId");
            this.focusId = str;
            this.generation = i;
        }

        public static /* synthetic */ FocusLostConfirmed copy$default(FocusLostConfirmed focusLostConfirmed, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = focusLostConfirmed.focusId;
            }
            if ((i2 & 2) != 0) {
                i = focusLostConfirmed.generation;
            }
            return focusLostConfirmed.copy(str, i);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFocusId() {
            return this.focusId;
        }

        /* renamed from: component2, reason: from getter */
        public final int getGeneration() {
            return this.generation;
        }

        public final FocusLostConfirmed copy(String focusId, int generation) {
            AbstractC10379bz0.m10865q(focusId, "focusId");
            return new FocusLostConfirmed(focusId, generation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FocusLostConfirmed)) {
                return false;
            }
            FocusLostConfirmed focusLostConfirmed = (FocusLostConfirmed) other;
            return AbstractC10379bz0.m10859k(this.focusId, focusLostConfirmed.focusId) && this.generation == focusLostConfirmed.generation;
        }

        public final String getFocusId() {
            return this.focusId;
        }

        public final int getGeneration() {
            return this.generation;
        }

        public int hashCode() {
            return Integer.hashCode(this.generation) + (this.focusId.hashCode() * 31);
        }

        public String toString() {
            return "FocusLostConfirmed(focusId=" + this.focusId + ", generation=" + this.generation + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSAlertCallbackInvoked;", "Lcom/adapty/ui/internal/store/Message;", "callbackId", "", "actionId", "(Ljava/lang/String;Ljava/lang/String;)V", "getActionId", "()Ljava/lang/String;", "getCallbackId", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class JSAlertCallbackInvoked implements Message {
        public static final int $stable = 0;
        private final String actionId;
        private final String callbackId;

        public JSAlertCallbackInvoked(String str, String str2) {
            AbstractC10379bz0.m10865q(str, "callbackId");
            this.callbackId = str;
            this.actionId = str2;
        }

        public static /* synthetic */ JSAlertCallbackInvoked copy$default(JSAlertCallbackInvoked jSAlertCallbackInvoked, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = jSAlertCallbackInvoked.callbackId;
            }
            if ((i & 2) != 0) {
                str2 = jSAlertCallbackInvoked.actionId;
            }
            return jSAlertCallbackInvoked.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        public final JSAlertCallbackInvoked copy(String callbackId, String actionId) {
            AbstractC10379bz0.m10865q(callbackId, "callbackId");
            return new JSAlertCallbackInvoked(callbackId, actionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JSAlertCallbackInvoked)) {
                return false;
            }
            JSAlertCallbackInvoked jSAlertCallbackInvoked = (JSAlertCallbackInvoked) other;
            return AbstractC10379bz0.m10859k(this.callbackId, jSAlertCallbackInvoked.callbackId) && AbstractC10379bz0.m10859k(this.actionId, jSAlertCallbackInvoked.actionId);
        }

        public final String getActionId() {
            return this.actionId;
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public int hashCode() {
            int hashCode = this.callbackId.hashCode() * 31;
            String str = this.actionId;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return AbstractC0804Lz.m4594k("JSAlertCallbackInvoked(callbackId=", this.callbackId, ", actionId=", this.actionId, ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0011\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0082\u0001\u0011\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#¨\u0006$"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback;", "Lcom/adapty/ui/internal/store/Message;", "ChangeFocus", "CloseAll", "CloseScreen", "CustomAction", "MoveScroll", "OpenScreen", "OpenUrl", "PurchaseProduct", "RestorePurchases", "SelectProduct", "SendAnalyticsEvent", "SendEvents", "SetTimer", "ShowAlertDialog", "ShowAppRate", "ShowRequestPermission", "WebPurchaseProduct", "Lcom/adapty/ui/internal/store/Message$JSCallback$ChangeFocus;", "Lcom/adapty/ui/internal/store/Message$JSCallback$CloseAll;", "Lcom/adapty/ui/internal/store/Message$JSCallback$CloseScreen;", "Lcom/adapty/ui/internal/store/Message$JSCallback$CustomAction;", "Lcom/adapty/ui/internal/store/Message$JSCallback$MoveScroll;", "Lcom/adapty/ui/internal/store/Message$JSCallback$OpenScreen;", "Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl;", "Lcom/adapty/ui/internal/store/Message$JSCallback$PurchaseProduct;", "Lcom/adapty/ui/internal/store/Message$JSCallback$RestorePurchases;", "Lcom/adapty/ui/internal/store/Message$JSCallback$SelectProduct;", "Lcom/adapty/ui/internal/store/Message$JSCallback$SendAnalyticsEvent;", "Lcom/adapty/ui/internal/store/Message$JSCallback$SendEvents;", "Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;", "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog;", "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAppRate;", "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowRequestPermission;", "Lcom/adapty/ui/internal/store/Message$JSCallback$WebPurchaseProduct;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface JSCallback extends Message {

        @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$ChangeFocus;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", "focusId", "", "(Ljava/lang/String;)V", "getFocusId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class ChangeFocus implements JSCallback {
            public static final int $stable = 0;
            private final String focusId;

            public ChangeFocus(String str) {
                this.focusId = str;
            }

            public static /* synthetic */ ChangeFocus copy$default(ChangeFocus changeFocus, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = changeFocus.focusId;
                }
                return changeFocus.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getFocusId() {
                return this.focusId;
            }

            public final ChangeFocus copy(String focusId) {
                return new ChangeFocus(focusId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ChangeFocus) && AbstractC10379bz0.m10859k(this.focusId, ((ChangeFocus) other).focusId);
            }

            public final String getFocusId() {
                return this.focusId;
            }

            public int hashCode() {
                String str = this.focusId;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return AbstractC8323vk.m35203n("ChangeFocus(focusId=", this.focusId, ")");
            }
        }

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$CloseAll;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class CloseAll implements JSCallback {
            public static final int $stable = 0;
            public static final CloseAll INSTANCE = new CloseAll();

            private CloseAll() {
            }
        }

        @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$CloseScreen;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", "navigatorId", "", "transitionId", "(Ljava/lang/String;Ljava/lang/String;)V", "getNavigatorId", "()Ljava/lang/String;", "getTransitionId", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class CloseScreen implements JSCallback {
            public static final int $stable = 0;
            private final String navigatorId;
            private final String transitionId;

            /* JADX WARN: Multi-variable type inference failed */
            public CloseScreen() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            public static /* synthetic */ CloseScreen copy$default(CloseScreen closeScreen, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = closeScreen.navigatorId;
                }
                if ((i & 2) != 0) {
                    str2 = closeScreen.transitionId;
                }
                return closeScreen.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getNavigatorId() {
                return this.navigatorId;
            }

            /* renamed from: component2, reason: from getter */
            public final String getTransitionId() {
                return this.transitionId;
            }

            public final CloseScreen copy(String navigatorId, String transitionId) {
                AbstractC10379bz0.m10865q(navigatorId, "navigatorId");
                AbstractC10379bz0.m10865q(transitionId, "transitionId");
                return new CloseScreen(navigatorId, transitionId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CloseScreen)) {
                    return false;
                }
                CloseScreen closeScreen = (CloseScreen) other;
                return AbstractC10379bz0.m10859k(this.navigatorId, closeScreen.navigatorId) && AbstractC10379bz0.m10859k(this.transitionId, closeScreen.transitionId);
            }

            public final String getNavigatorId() {
                return this.navigatorId;
            }

            public final String getTransitionId() {
                return this.transitionId;
            }

            public int hashCode() {
                return this.transitionId.hashCode() + (this.navigatorId.hashCode() * 31);
            }

            public String toString() {
                return AbstractC0804Lz.m4594k("CloseScreen(navigatorId=", this.navigatorId, ", transitionId=", this.transitionId, ")");
            }

            public CloseScreen(String str, String str2) {
                AbstractC10379bz0.m10865q(str, "navigatorId");
                AbstractC10379bz0.m10865q(str2, "transitionId");
                this.navigatorId = str;
                this.transitionId = str2;
            }

            public /* synthetic */ CloseScreen(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? BuildConfig.FLAVOR : str, (i & 2) != 0 ? "on_disappear" : str2);
            }
        }

        @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$CustomAction;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", "id", "", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class CustomAction implements JSCallback {
            public static final int $stable = 0;
            private final String id;

            public CustomAction(String str) {
                AbstractC10379bz0.m10865q(str, "id");
                this.id = str;
            }

            public static /* synthetic */ CustomAction copy$default(CustomAction customAction, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = customAction.id;
                }
                return customAction.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            public final CustomAction copy(String id) {
                AbstractC10379bz0.m10865q(id, "id");
                return new CustomAction(id);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CustomAction) && AbstractC10379bz0.m10859k(this.id, ((CustomAction) other).id);
            }

            public final String getId() {
                return this.id;
            }

            public int hashCode() {
                return this.id.hashCode();
            }

            public String toString() {
                return AbstractC8323vk.m35203n("CustomAction(id=", this.id, ")");
            }
        }

        @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$MoveScroll;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", "instanceId", "", "kind", "value", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInstanceId", "()Ljava/lang/String;", "getKind", "getValue", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class MoveScroll implements JSCallback {
            public static final int $stable = 0;
            private final String instanceId;
            private final String kind;
            private final String value;

            public MoveScroll(String str, String str2, String str3) {
                AbstractC10379bz0.m10865q(str, "instanceId");
                AbstractC10379bz0.m10865q(str2, "kind");
                AbstractC10379bz0.m10865q(str3, "value");
                this.instanceId = str;
                this.kind = str2;
                this.value = str3;
            }

            public static /* synthetic */ MoveScroll copy$default(MoveScroll moveScroll, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = moveScroll.instanceId;
                }
                if ((i & 2) != 0) {
                    str2 = moveScroll.kind;
                }
                if ((i & 4) != 0) {
                    str3 = moveScroll.value;
                }
                return moveScroll.copy(str, str2, str3);
            }

            /* renamed from: component1, reason: from getter */
            public final String getInstanceId() {
                return this.instanceId;
            }

            /* renamed from: component2, reason: from getter */
            public final String getKind() {
                return this.kind;
            }

            /* renamed from: component3, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            public final MoveScroll copy(String instanceId, String kind, String value) {
                AbstractC10379bz0.m10865q(instanceId, "instanceId");
                AbstractC10379bz0.m10865q(kind, "kind");
                AbstractC10379bz0.m10865q(value, "value");
                return new MoveScroll(instanceId, kind, value);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MoveScroll)) {
                    return false;
                }
                MoveScroll moveScroll = (MoveScroll) other;
                return AbstractC10379bz0.m10859k(this.instanceId, moveScroll.instanceId) && AbstractC10379bz0.m10859k(this.kind, moveScroll.kind) && AbstractC10379bz0.m10859k(this.value, moveScroll.value);
            }

            public final String getInstanceId() {
                return this.instanceId;
            }

            public final String getKind() {
                return this.kind;
            }

            public final String getValue() {
                return this.value;
            }

            public int hashCode() {
                return this.value.hashCode() + AbstractC13186t92.m34585c(this.instanceId.hashCode() * 31, 31, this.kind);
            }

            public String toString() {
                return AbstractC0804Lz.m4595l(this.value, ")", AbstractC13186t92.m34593k("MoveScroll(instanceId=", this.instanceId, ", kind=", this.kind, ", value="));
            }
        }

        @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$OpenScreen;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", "entry", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "(Lcom/adapty/ui/internal/ui/NavigationEntry;)V", "getEntry", "()Lcom/adapty/ui/internal/ui/NavigationEntry;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class OpenScreen implements JSCallback {
            public static final int $stable = 0;
            private final NavigationEntry entry;

            public OpenScreen(NavigationEntry navigationEntry) {
                AbstractC10379bz0.m10865q(navigationEntry, "entry");
                this.entry = navigationEntry;
            }

            public static /* synthetic */ OpenScreen copy$default(OpenScreen openScreen, NavigationEntry navigationEntry, int i, Object obj) {
                if ((i & 1) != 0) {
                    navigationEntry = openScreen.entry;
                }
                return openScreen.copy(navigationEntry);
            }

            /* renamed from: component1, reason: from getter */
            public final NavigationEntry getEntry() {
                return this.entry;
            }

            public final OpenScreen copy(NavigationEntry entry) {
                AbstractC10379bz0.m10865q(entry, "entry");
                return new OpenScreen(entry);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OpenScreen) && AbstractC10379bz0.m10859k(this.entry, ((OpenScreen) other).entry);
            }

            public final NavigationEntry getEntry() {
                return this.entry;
            }

            public int hashCode() {
                return this.entry.hashCode();
            }

            public String toString() {
                return "OpenScreen(entry=" + this.entry + ")";
            }
        }

        @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", "source", "Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;", "openIn", "", "(Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;Ljava/lang/String;)V", "getOpenIn", "()Ljava/lang/String;", "getSource", "()Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "Source", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class OpenUrl implements JSCallback {
            public static final int $stable = 0;
            private final String openIn;
            private final Source source;

            @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;", "", "()V", "StringId", "Url", "Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;", "Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$Url;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static abstract class Source {
                public static final int $stable = 0;

                @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;", "Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;", "stringId", "", "(Ljava/lang/String;)V", "getStringId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public static final /* data */ class StringId extends Source {
                    public static final int $stable = 0;
                    private final String stringId;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public StringId(String str) {
                        super(null);
                        AbstractC10379bz0.m10865q(str, "stringId");
                        this.stringId = str;
                    }

                    public static /* synthetic */ StringId copy$default(StringId stringId, String str, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = stringId.stringId;
                        }
                        return stringId.copy(str);
                    }

                    /* renamed from: component1, reason: from getter */
                    public final String getStringId() {
                        return this.stringId;
                    }

                    public final StringId copy(String stringId) {
                        AbstractC10379bz0.m10865q(stringId, "stringId");
                        return new StringId(stringId);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof StringId) && AbstractC10379bz0.m10859k(this.stringId, ((StringId) other).stringId);
                    }

                    public final String getStringId() {
                        return this.stringId;
                    }

                    public int hashCode() {
                        return this.stringId.hashCode();
                    }

                    public String toString() {
                        return AbstractC8323vk.m35203n("StringId(stringId=", this.stringId, ")");
                    }
                }

                @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$Url;", "Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;", "url", "", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public static final /* data */ class Url extends Source {
                    public static final int $stable = 0;
                    private final String url;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public Url(String str) {
                        super(null);
                        AbstractC10379bz0.m10865q(str, "url");
                        this.url = str;
                    }

                    public static /* synthetic */ Url copy$default(Url url, String str, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = url.url;
                        }
                        return url.copy(str);
                    }

                    /* renamed from: component1, reason: from getter */
                    public final String getUrl() {
                        return this.url;
                    }

                    public final Url copy(String url) {
                        AbstractC10379bz0.m10865q(url, "url");
                        return new Url(url);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof Url) && AbstractC10379bz0.m10859k(this.url, ((Url) other).url);
                    }

                    public final String getUrl() {
                        return this.url;
                    }

                    public int hashCode() {
                        return this.url.hashCode();
                    }

                    public String toString() {
                        return AbstractC8323vk.m35203n("Url(url=", this.url, ")");
                    }
                }

                public /* synthetic */ Source(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Source() {
                }
            }

            public OpenUrl(Source source, String str) {
                AbstractC10379bz0.m10865q(source, "source");
                this.source = source;
                this.openIn = str;
            }

            public static /* synthetic */ OpenUrl copy$default(OpenUrl openUrl, Source source, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    source = openUrl.source;
                }
                if ((i & 2) != 0) {
                    str = openUrl.openIn;
                }
                return openUrl.copy(source, str);
            }

            /* renamed from: component1, reason: from getter */
            public final Source getSource() {
                return this.source;
            }

            /* renamed from: component2, reason: from getter */
            public final String getOpenIn() {
                return this.openIn;
            }

            public final OpenUrl copy(Source source, String openIn) {
                AbstractC10379bz0.m10865q(source, "source");
                return new OpenUrl(source, openIn);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OpenUrl)) {
                    return false;
                }
                OpenUrl openUrl = (OpenUrl) other;
                return AbstractC10379bz0.m10859k(this.source, openUrl.source) && AbstractC10379bz0.m10859k(this.openIn, openUrl.openIn);
            }

            public final String getOpenIn() {
                return this.openIn;
            }

            public final Source getSource() {
                return this.source;
            }

            public int hashCode() {
                int hashCode = this.source.hashCode() * 31;
                String str = this.openIn;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "OpenUrl(source=" + this.source + ", openIn=" + this.openIn + ")";
            }
        }

        @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$PurchaseProduct;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "paywallId", "callbackId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "getPaywallId", "getProductId", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class PurchaseProduct implements JSCallback {
            public static final int $stable = 0;
            private final String callbackId;
            private final String paywallId;
            private final String productId;

            public PurchaseProduct(String str, String str2, String str3) {
                AbstractC10379bz0.m10865q(str, InAppPurchaseMetaData.KEY_PRODUCT_ID);
                this.productId = str;
                this.paywallId = str2;
                this.callbackId = str3;
            }

            public static /* synthetic */ PurchaseProduct copy$default(PurchaseProduct purchaseProduct, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = purchaseProduct.productId;
                }
                if ((i & 2) != 0) {
                    str2 = purchaseProduct.paywallId;
                }
                if ((i & 4) != 0) {
                    str3 = purchaseProduct.callbackId;
                }
                return purchaseProduct.copy(str, str2, str3);
            }

            /* renamed from: component1, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            /* renamed from: component2, reason: from getter */
            public final String getPaywallId() {
                return this.paywallId;
            }

            /* renamed from: component3, reason: from getter */
            public final String getCallbackId() {
                return this.callbackId;
            }

            public final PurchaseProduct copy(String productId, String paywallId, String callbackId) {
                AbstractC10379bz0.m10865q(productId, InAppPurchaseMetaData.KEY_PRODUCT_ID);
                return new PurchaseProduct(productId, paywallId, callbackId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PurchaseProduct)) {
                    return false;
                }
                PurchaseProduct purchaseProduct = (PurchaseProduct) other;
                return AbstractC10379bz0.m10859k(this.productId, purchaseProduct.productId) && AbstractC10379bz0.m10859k(this.paywallId, purchaseProduct.paywallId) && AbstractC10379bz0.m10859k(this.callbackId, purchaseProduct.callbackId);
            }

            public final String getCallbackId() {
                return this.callbackId;
            }

            public final String getPaywallId() {
                return this.paywallId;
            }

            public final String getProductId() {
                return this.productId;
            }

            public int hashCode() {
                int hashCode = this.productId.hashCode() * 31;
                String str = this.paywallId;
                int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.callbackId;
                return hashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return AbstractC0804Lz.m4595l(this.callbackId, ")", AbstractC13186t92.m34593k("PurchaseProduct(productId=", this.productId, ", paywallId=", this.paywallId, ", callbackId="));
            }

            public /* synthetic */ PurchaseProduct(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
            }
        }

        @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$RestorePurchases;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", "callbackId", "", "(Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class RestorePurchases implements JSCallback {
            public static final int $stable = 0;
            private final String callbackId;

            /* JADX WARN: Multi-variable type inference failed */
            public RestorePurchases() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            public static /* synthetic */ RestorePurchases copy$default(RestorePurchases restorePurchases, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = restorePurchases.callbackId;
                }
                return restorePurchases.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getCallbackId() {
                return this.callbackId;
            }

            public final RestorePurchases copy(String callbackId) {
                return new RestorePurchases(callbackId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RestorePurchases) && AbstractC10379bz0.m10859k(this.callbackId, ((RestorePurchases) other).callbackId);
            }

            public final String getCallbackId() {
                return this.callbackId;
            }

            public int hashCode() {
                String str = this.callbackId;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return AbstractC8323vk.m35203n("RestorePurchases(callbackId=", this.callbackId, ")");
            }

            public RestorePurchases(String str) {
                this.callbackId = str;
            }

            public /* synthetic */ RestorePurchases(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str);
            }
        }

        @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$SelectProduct;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "paywallId", "(Ljava/lang/String;Ljava/lang/String;)V", "getPaywallId", "()Ljava/lang/String;", "getProductId", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class SelectProduct implements JSCallback {
            public static final int $stable = 0;
            private final String paywallId;
            private final String productId;

            public SelectProduct(String str, String str2) {
                AbstractC10379bz0.m10865q(str, InAppPurchaseMetaData.KEY_PRODUCT_ID);
                this.productId = str;
                this.paywallId = str2;
            }

            public static /* synthetic */ SelectProduct copy$default(SelectProduct selectProduct, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = selectProduct.productId;
                }
                if ((i & 2) != 0) {
                    str2 = selectProduct.paywallId;
                }
                return selectProduct.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            /* renamed from: component2, reason: from getter */
            public final String getPaywallId() {
                return this.paywallId;
            }

            public final SelectProduct copy(String productId, String paywallId) {
                AbstractC10379bz0.m10865q(productId, InAppPurchaseMetaData.KEY_PRODUCT_ID);
                return new SelectProduct(productId, paywallId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SelectProduct)) {
                    return false;
                }
                SelectProduct selectProduct = (SelectProduct) other;
                return AbstractC10379bz0.m10859k(this.productId, selectProduct.productId) && AbstractC10379bz0.m10859k(this.paywallId, selectProduct.paywallId);
            }

            public final String getPaywallId() {
                return this.paywallId;
            }

            public final String getProductId() {
                return this.productId;
            }

            public int hashCode() {
                int hashCode = this.productId.hashCode() * 31;
                String str = this.paywallId;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return AbstractC0804Lz.m4594k("SelectProduct(productId=", this.productId, ", paywallId=", this.paywallId, ")");
            }

            public /* synthetic */ SelectProduct(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2);
            }
        }

        @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0003J+\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$SendAnalyticsEvent;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", "name", "", "params", "", "", "(Ljava/lang/String;Ljava/util/Map;)V", "getName", "()Ljava/lang/String;", "getParams", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class SendAnalyticsEvent implements JSCallback {
            public static final int $stable = 8;
            private final String name;
            private final Map<String, Object> params;

            public SendAnalyticsEvent(String str, Map<String, ? extends Object> map) {
                AbstractC10379bz0.m10865q(str, "name");
                AbstractC10379bz0.m10865q(map, "params");
                this.name = str;
                this.params = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SendAnalyticsEvent copy$default(SendAnalyticsEvent sendAnalyticsEvent, String str, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sendAnalyticsEvent.name;
                }
                if ((i & 2) != 0) {
                    map = sendAnalyticsEvent.params;
                }
                return sendAnalyticsEvent.copy(str, map);
            }

            /* renamed from: component1, reason: from getter */
            public final String getName() {
                return this.name;
            }

            public final Map<String, Object> component2() {
                return this.params;
            }

            public final SendAnalyticsEvent copy(String name, Map<String, ? extends Object> params) {
                AbstractC10379bz0.m10865q(name, "name");
                AbstractC10379bz0.m10865q(params, "params");
                return new SendAnalyticsEvent(name, params);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SendAnalyticsEvent)) {
                    return false;
                }
                SendAnalyticsEvent sendAnalyticsEvent = (SendAnalyticsEvent) other;
                return AbstractC10379bz0.m10859k(this.name, sendAnalyticsEvent.name) && AbstractC10379bz0.m10859k(this.params, sendAnalyticsEvent.params);
            }

            public final String getName() {
                return this.name;
            }

            public final Map<String, Object> getParams() {
                return this.params;
            }

            public int hashCode() {
                return this.params.hashCode() + (this.name.hashCode() * 31);
            }

            public String toString() {
                return "SendAnalyticsEvent(name=" + this.name + ", params=" + this.params + ")";
            }
        }

        @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J%\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$SendEvents;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", "instanceId", "", "eventIds", "", "(Ljava/lang/String;Ljava/util/List;)V", "getEventIds", "()Ljava/util/List;", "getInstanceId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class SendEvents implements JSCallback {
            public static final int $stable = 8;
            private final List<String> eventIds;
            private final String instanceId;

            public SendEvents(String str, List<String> list) {
                AbstractC10379bz0.m10865q(list, "eventIds");
                this.instanceId = str;
                this.eventIds = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SendEvents copy$default(SendEvents sendEvents, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sendEvents.instanceId;
                }
                if ((i & 2) != 0) {
                    list = sendEvents.eventIds;
                }
                return sendEvents.copy(str, list);
            }

            /* renamed from: component1, reason: from getter */
            public final String getInstanceId() {
                return this.instanceId;
            }

            public final List<String> component2() {
                return this.eventIds;
            }

            public final SendEvents copy(String instanceId, List<String> eventIds) {
                AbstractC10379bz0.m10865q(eventIds, "eventIds");
                return new SendEvents(instanceId, eventIds);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SendEvents)) {
                    return false;
                }
                SendEvents sendEvents = (SendEvents) other;
                return AbstractC10379bz0.m10859k(this.instanceId, sendEvents.instanceId) && AbstractC10379bz0.m10859k(this.eventIds, sendEvents.eventIds);
            }

            public final List<String> getEventIds() {
                return this.eventIds;
            }

            public final String getInstanceId() {
                return this.instanceId;
            }

            public int hashCode() {
                String str = this.instanceId;
                return this.eventIds.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
            }

            public String toString() {
                return "SendEvents(instanceId=" + this.instanceId + ", eventIds=" + this.eventIds + ")";
            }
        }

        @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J<\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u001d"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", "timerId", "", "endAtMs", "", "durationSeconds", "behavior", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getBehavior", "()Ljava/lang/String;", "getDurationSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEndAtMs", "getTimerId", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class SetTimer implements JSCallback {
            public static final int $stable = 0;
            private final String behavior;
            private final Long durationSeconds;
            private final Long endAtMs;
            private final String timerId;

            public SetTimer(String str, Long l, Long l2, String str2) {
                AbstractC10379bz0.m10865q(str, "timerId");
                this.timerId = str;
                this.endAtMs = l;
                this.durationSeconds = l2;
                this.behavior = str2;
            }

            public static /* synthetic */ SetTimer copy$default(SetTimer setTimer, String str, Long l, Long l2, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = setTimer.timerId;
                }
                if ((i & 2) != 0) {
                    l = setTimer.endAtMs;
                }
                if ((i & 4) != 0) {
                    l2 = setTimer.durationSeconds;
                }
                if ((i & 8) != 0) {
                    str2 = setTimer.behavior;
                }
                return setTimer.copy(str, l, l2, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTimerId() {
                return this.timerId;
            }

            /* renamed from: component2, reason: from getter */
            public final Long getEndAtMs() {
                return this.endAtMs;
            }

            /* renamed from: component3, reason: from getter */
            public final Long getDurationSeconds() {
                return this.durationSeconds;
            }

            /* renamed from: component4, reason: from getter */
            public final String getBehavior() {
                return this.behavior;
            }

            public final SetTimer copy(String timerId, Long endAtMs, Long durationSeconds, String behavior) {
                AbstractC10379bz0.m10865q(timerId, "timerId");
                return new SetTimer(timerId, endAtMs, durationSeconds, behavior);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SetTimer)) {
                    return false;
                }
                SetTimer setTimer = (SetTimer) other;
                return AbstractC10379bz0.m10859k(this.timerId, setTimer.timerId) && AbstractC10379bz0.m10859k(this.endAtMs, setTimer.endAtMs) && AbstractC10379bz0.m10859k(this.durationSeconds, setTimer.durationSeconds) && AbstractC10379bz0.m10859k(this.behavior, setTimer.behavior);
            }

            public final String getBehavior() {
                return this.behavior;
            }

            public final Long getDurationSeconds() {
                return this.durationSeconds;
            }

            public final Long getEndAtMs() {
                return this.endAtMs;
            }

            public final String getTimerId() {
                return this.timerId;
            }

            public int hashCode() {
                int hashCode = this.timerId.hashCode() * 31;
                Long l = this.endAtMs;
                int hashCode2 = (hashCode + (l == null ? 0 : l.hashCode())) * 31;
                Long l2 = this.durationSeconds;
                int hashCode3 = (hashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
                String str = this.behavior;
                return hashCode3 + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "SetTimer(timerId=" + this.timerId + ", endAtMs=" + this.endAtMs + ", durationSeconds=" + this.durationSeconds + ", behavior=" + this.behavior + ")";
            }
        }

        @Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB3\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001d"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", C5126m4.i.f35925G0, "", "message", "actions", "", "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;", "callbackId", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getActions", "()Ljava/util/List;", "getCallbackId", "()Ljava/lang/String;", "getMessage", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "AlertAction", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class ShowAlertDialog implements JSCallback {
            public static final int $stable = 8;
            private final List<AlertAction> actions;
            private final String callbackId;
            private final String message;
            private final String title;

            @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B#\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;", "", C5126m4.i.f35925G0, "", "style", "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction$Style;", "actionId", "(Ljava/lang/String;Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction$Style;Ljava/lang/String;)V", "getActionId", "()Ljava/lang/String;", "getStyle", "()Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction$Style;", "getTitle", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "Style", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final /* data */ class AlertAction {
                public static final int $stable = 0;
                private final String actionId;
                private final Style style;
                private final String title;

                @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction$Style;", "", "(Ljava/lang/String;I)V", "DEFAULT", "DESTRUCTIVE", "CANCEL", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public enum Style {
                    DEFAULT,
                    DESTRUCTIVE,
                    CANCEL
                }

                public AlertAction(String str, Style style, String str2) {
                    AbstractC10379bz0.m10865q(style, "style");
                    this.title = str;
                    this.style = style;
                    this.actionId = str2;
                }

                public static /* synthetic */ AlertAction copy$default(AlertAction alertAction, String str, Style style, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = alertAction.title;
                    }
                    if ((i & 2) != 0) {
                        style = alertAction.style;
                    }
                    if ((i & 4) != 0) {
                        str2 = alertAction.actionId;
                    }
                    return alertAction.copy(str, style, str2);
                }

                /* renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* renamed from: component2, reason: from getter */
                public final Style getStyle() {
                    return this.style;
                }

                /* renamed from: component3, reason: from getter */
                public final String getActionId() {
                    return this.actionId;
                }

                public final AlertAction copy(String title, Style style, String actionId) {
                    AbstractC10379bz0.m10865q(style, "style");
                    return new AlertAction(title, style, actionId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof AlertAction)) {
                        return false;
                    }
                    AlertAction alertAction = (AlertAction) other;
                    return AbstractC10379bz0.m10859k(this.title, alertAction.title) && this.style == alertAction.style && AbstractC10379bz0.m10859k(this.actionId, alertAction.actionId);
                }

                public final String getActionId() {
                    return this.actionId;
                }

                public final Style getStyle() {
                    return this.style;
                }

                public final String getTitle() {
                    return this.title;
                }

                public int hashCode() {
                    String str = this.title;
                    int hashCode = (this.style.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
                    String str2 = this.actionId;
                    return hashCode + (str2 != null ? str2.hashCode() : 0);
                }

                public String toString() {
                    String str = this.title;
                    Style style = this.style;
                    String str2 = this.actionId;
                    StringBuilder sb = new StringBuilder("AlertAction(title=");
                    sb.append(str);
                    sb.append(", style=");
                    sb.append(style);
                    sb.append(", actionId=");
                    return AbstractC0804Lz.m4595l(str2, ")", sb);
                }
            }

            public ShowAlertDialog(String str, String str2, List<AlertAction> list, String str3) {
                AbstractC10379bz0.m10865q(list, "actions");
                this.title = str;
                this.message = str2;
                this.actions = list;
                this.callbackId = str3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ShowAlertDialog copy$default(ShowAlertDialog showAlertDialog, String str, String str2, List list, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = showAlertDialog.title;
                }
                if ((i & 2) != 0) {
                    str2 = showAlertDialog.message;
                }
                if ((i & 4) != 0) {
                    list = showAlertDialog.actions;
                }
                if ((i & 8) != 0) {
                    str3 = showAlertDialog.callbackId;
                }
                return showAlertDialog.copy(str, str2, list, str3);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final List<AlertAction> component3() {
                return this.actions;
            }

            /* renamed from: component4, reason: from getter */
            public final String getCallbackId() {
                return this.callbackId;
            }

            public final ShowAlertDialog copy(String title, String message, List<AlertAction> actions, String callbackId) {
                AbstractC10379bz0.m10865q(actions, "actions");
                return new ShowAlertDialog(title, message, actions, callbackId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ShowAlertDialog)) {
                    return false;
                }
                ShowAlertDialog showAlertDialog = (ShowAlertDialog) other;
                return AbstractC10379bz0.m10859k(this.title, showAlertDialog.title) && AbstractC10379bz0.m10859k(this.message, showAlertDialog.message) && AbstractC10379bz0.m10859k(this.actions, showAlertDialog.actions) && AbstractC10379bz0.m10859k(this.callbackId, showAlertDialog.callbackId);
            }

            public final List<AlertAction> getActions() {
                return this.actions;
            }

            public final String getCallbackId() {
                return this.callbackId;
            }

            public final String getMessage() {
                return this.message;
            }

            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.title;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.message;
                int m34586d = AbstractC13186t92.m34586d((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.actions);
                String str3 = this.callbackId;
                return m34586d + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                String str = this.title;
                String str2 = this.message;
                List<AlertAction> list = this.actions;
                String str3 = this.callbackId;
                StringBuilder m34593k = AbstractC13186t92.m34593k("ShowAlertDialog(title=", str, ", message=", str2, ", actions=");
                m34593k.append(list);
                m34593k.append(", callbackId=");
                m34593k.append(str3);
                m34593k.append(")");
                return m34593k.toString();
            }
        }

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAppRate;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class ShowAppRate implements JSCallback {
            public static final int $stable = 0;
            public static final ShowAppRate INSTANCE = new ShowAppRate();

            private ShowAppRate() {
            }
        }

        @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$ShowRequestPermission;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", AdaptyUiEventListener.PERMISSION, "", "customArgs", "", "callbackId", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "getCustomArgs", "()Ljava/util/Map;", "getPermission", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class ShowRequestPermission implements JSCallback {
            public static final int $stable = 8;
            private final String callbackId;
            private final Map<String, String> customArgs;
            private final String permission;

            public ShowRequestPermission(String str, Map<String, String> map, String str2) {
                this.permission = str;
                this.customArgs = map;
                this.callbackId = str2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ShowRequestPermission copy$default(ShowRequestPermission showRequestPermission, String str, Map map, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = showRequestPermission.permission;
                }
                if ((i & 2) != 0) {
                    map = showRequestPermission.customArgs;
                }
                if ((i & 4) != 0) {
                    str2 = showRequestPermission.callbackId;
                }
                return showRequestPermission.copy(str, map, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getPermission() {
                return this.permission;
            }

            public final Map<String, String> component2() {
                return this.customArgs;
            }

            /* renamed from: component3, reason: from getter */
            public final String getCallbackId() {
                return this.callbackId;
            }

            public final ShowRequestPermission copy(String permission, Map<String, String> customArgs, String callbackId) {
                return new ShowRequestPermission(permission, customArgs, callbackId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ShowRequestPermission)) {
                    return false;
                }
                ShowRequestPermission showRequestPermission = (ShowRequestPermission) other;
                return AbstractC10379bz0.m10859k(this.permission, showRequestPermission.permission) && AbstractC10379bz0.m10859k(this.customArgs, showRequestPermission.customArgs) && AbstractC10379bz0.m10859k(this.callbackId, showRequestPermission.callbackId);
            }

            public final String getCallbackId() {
                return this.callbackId;
            }

            public final Map<String, String> getCustomArgs() {
                return this.customArgs;
            }

            public final String getPermission() {
                return this.permission;
            }

            public int hashCode() {
                String str = this.permission;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                Map<String, String> map = this.customArgs;
                int hashCode2 = (hashCode + (map == null ? 0 : map.hashCode())) * 31;
                String str2 = this.callbackId;
                return hashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                String str = this.permission;
                Map<String, String> map = this.customArgs;
                String str2 = this.callbackId;
                StringBuilder sb = new StringBuilder("ShowRequestPermission(permission=");
                sb.append(str);
                sb.append(", customArgs=");
                sb.append(map);
                sb.append(", callbackId=");
                return AbstractC0804Lz.m4595l(str2, ")", sb);
            }
        }

        @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSCallback$WebPurchaseProduct;", "Lcom/adapty/ui/internal/store/Message$JSCallback;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "paywallId", "openIn", "callbackId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "getOpenIn", "getPaywallId", "getProductId", "component1", "component2", "component3", "component4", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class WebPurchaseProduct implements JSCallback {
            public static final int $stable = 0;
            private final String callbackId;
            private final String openIn;
            private final String paywallId;
            private final String productId;

            public WebPurchaseProduct(String str, String str2, String str3, String str4) {
                AbstractC10379bz0.m10865q(str, InAppPurchaseMetaData.KEY_PRODUCT_ID);
                this.productId = str;
                this.paywallId = str2;
                this.openIn = str3;
                this.callbackId = str4;
            }

            public static /* synthetic */ WebPurchaseProduct copy$default(WebPurchaseProduct webPurchaseProduct, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = webPurchaseProduct.productId;
                }
                if ((i & 2) != 0) {
                    str2 = webPurchaseProduct.paywallId;
                }
                if ((i & 4) != 0) {
                    str3 = webPurchaseProduct.openIn;
                }
                if ((i & 8) != 0) {
                    str4 = webPurchaseProduct.callbackId;
                }
                return webPurchaseProduct.copy(str, str2, str3, str4);
            }

            /* renamed from: component1, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            /* renamed from: component2, reason: from getter */
            public final String getPaywallId() {
                return this.paywallId;
            }

            /* renamed from: component3, reason: from getter */
            public final String getOpenIn() {
                return this.openIn;
            }

            /* renamed from: component4, reason: from getter */
            public final String getCallbackId() {
                return this.callbackId;
            }

            public final WebPurchaseProduct copy(String productId, String paywallId, String openIn, String callbackId) {
                AbstractC10379bz0.m10865q(productId, InAppPurchaseMetaData.KEY_PRODUCT_ID);
                return new WebPurchaseProduct(productId, paywallId, openIn, callbackId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WebPurchaseProduct)) {
                    return false;
                }
                WebPurchaseProduct webPurchaseProduct = (WebPurchaseProduct) other;
                return AbstractC10379bz0.m10859k(this.productId, webPurchaseProduct.productId) && AbstractC10379bz0.m10859k(this.paywallId, webPurchaseProduct.paywallId) && AbstractC10379bz0.m10859k(this.openIn, webPurchaseProduct.openIn) && AbstractC10379bz0.m10859k(this.callbackId, webPurchaseProduct.callbackId);
            }

            public final String getCallbackId() {
                return this.callbackId;
            }

            public final String getOpenIn() {
                return this.openIn;
            }

            public final String getPaywallId() {
                return this.paywallId;
            }

            public final String getProductId() {
                return this.productId;
            }

            public int hashCode() {
                int hashCode = this.productId.hashCode() * 31;
                String str = this.paywallId;
                int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.openIn;
                int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.callbackId;
                return hashCode3 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                String str = this.productId;
                String str2 = this.paywallId;
                return AbstractC8432xM.m35722h(AbstractC13186t92.m34593k("WebPurchaseProduct(productId=", str, ", paywallId=", str2, ", openIn="), this.openIn, ", callbackId=", this.callbackId, ")");
            }

            public /* synthetic */ WebPurchaseProduct(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, str3, (i & 8) != 0 ? null : str4);
            }
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSError;", "Lcom/adapty/ui/internal/store/Message;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class JSError implements Message {
        public static final int $stable = 0;
        private final String message;

        public JSError(String str) {
            AbstractC10379bz0.m10865q(str, "message");
            this.message = str;
        }

        public static /* synthetic */ JSError copy$default(JSError jSError, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = jSError.message;
            }
            return jSError.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final JSError copy(String message) {
            AbstractC10379bz0.m10865q(message, "message");
            return new JSError(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof JSError) && AbstractC10379bz0.m10859k(this.message, ((JSError) other).message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("JSError(message=", this.message, ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001f"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$JSPermissionCallbackInvoked;", "Lcom/adapty/ui/internal/store/Message;", "callbackId", "", AdaptyUiEventListener.PERMISSION, "customArgs", "", "granted", "", "detailResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "getCustomArgs", "()Ljava/util/Map;", "getDetailResult", "getGranted", "()Z", "getPermission", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class JSPermissionCallbackInvoked implements Message {
        public static final int $stable = 8;
        private final String callbackId;
        private final Map<String, String> customArgs;
        private final String detailResult;
        private final boolean granted;
        private final String permission;

        public JSPermissionCallbackInvoked(String str, String str2, Map<String, String> map, boolean z, String str3) {
            AbstractC10379bz0.m10865q(str, "callbackId");
            this.callbackId = str;
            this.permission = str2;
            this.customArgs = map;
            this.granted = z;
            this.detailResult = str3;
        }

        public static /* synthetic */ JSPermissionCallbackInvoked copy$default(JSPermissionCallbackInvoked jSPermissionCallbackInvoked, String str, String str2, Map map, boolean z, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = jSPermissionCallbackInvoked.callbackId;
            }
            if ((i & 2) != 0) {
                str2 = jSPermissionCallbackInvoked.permission;
            }
            if ((i & 4) != 0) {
                map = jSPermissionCallbackInvoked.customArgs;
            }
            if ((i & 8) != 0) {
                z = jSPermissionCallbackInvoked.granted;
            }
            if ((i & 16) != 0) {
                str3 = jSPermissionCallbackInvoked.detailResult;
            }
            String str4 = str3;
            Map map2 = map;
            return jSPermissionCallbackInvoked.copy(str, str2, map2, z, str4);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPermission() {
            return this.permission;
        }

        public final Map<String, String> component3() {
            return this.customArgs;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getGranted() {
            return this.granted;
        }

        /* renamed from: component5, reason: from getter */
        public final String getDetailResult() {
            return this.detailResult;
        }

        public final JSPermissionCallbackInvoked copy(String callbackId, String permission, Map<String, String> customArgs, boolean granted, String detailResult) {
            AbstractC10379bz0.m10865q(callbackId, "callbackId");
            return new JSPermissionCallbackInvoked(callbackId, permission, customArgs, granted, detailResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JSPermissionCallbackInvoked)) {
                return false;
            }
            JSPermissionCallbackInvoked jSPermissionCallbackInvoked = (JSPermissionCallbackInvoked) other;
            return AbstractC10379bz0.m10859k(this.callbackId, jSPermissionCallbackInvoked.callbackId) && AbstractC10379bz0.m10859k(this.permission, jSPermissionCallbackInvoked.permission) && AbstractC10379bz0.m10859k(this.customArgs, jSPermissionCallbackInvoked.customArgs) && this.granted == jSPermissionCallbackInvoked.granted && AbstractC10379bz0.m10859k(this.detailResult, jSPermissionCallbackInvoked.detailResult);
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public final Map<String, String> getCustomArgs() {
            return this.customArgs;
        }

        public final String getDetailResult() {
            return this.detailResult;
        }

        public final boolean getGranted() {
            return this.granted;
        }

        public final String getPermission() {
            return this.permission;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int hashCode = this.callbackId.hashCode() * 31;
            String str = this.permission;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Map<String, String> map = this.customArgs;
            int hashCode3 = (hashCode2 + (map == null ? 0 : map.hashCode())) * 31;
            boolean z = this.granted;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            int i2 = (hashCode3 + i) * 31;
            String str2 = this.detailResult;
            return i2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            String str = this.callbackId;
            String str2 = this.permission;
            Map<String, String> map = this.customArgs;
            boolean z = this.granted;
            String str3 = this.detailResult;
            StringBuilder m34593k = AbstractC13186t92.m34593k("JSPermissionCallbackInvoked(callbackId=", str, ", permission=", str2, ", customArgs=");
            m34593k.append(map);
            m34593k.append(", granted=");
            m34593k.append(z);
            m34593k.append(", detailResult=");
            return AbstractC0804Lz.m4595l(str3, ")", m34593k);
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$NavigatorAppeared;", "Lcom/adapty/ui/internal/store/Message;", "navigatorId", "", "(Ljava/lang/String;)V", "getNavigatorId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class NavigatorAppeared implements Message {
        public static final int $stable = 0;
        private final String navigatorId;

        public NavigatorAppeared(String str) {
            AbstractC10379bz0.m10865q(str, "navigatorId");
            this.navigatorId = str;
        }

        public static /* synthetic */ NavigatorAppeared copy$default(NavigatorAppeared navigatorAppeared, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = navigatorAppeared.navigatorId;
            }
            return navigatorAppeared.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getNavigatorId() {
            return this.navigatorId;
        }

        public final NavigatorAppeared copy(String navigatorId) {
            AbstractC10379bz0.m10865q(navigatorId, "navigatorId");
            return new NavigatorAppeared(navigatorId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigatorAppeared) && AbstractC10379bz0.m10859k(this.navigatorId, ((NavigatorAppeared) other).navigatorId);
        }

        public final String getNavigatorId() {
            return this.navigatorId;
        }

        public int hashCode() {
            return this.navigatorId.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("NavigatorAppeared(navigatorId=", this.navigatorId, ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$NavigatorDismissed;", "Lcom/adapty/ui/internal/store/Message;", "navigatorId", "", "(Ljava/lang/String;)V", "getNavigatorId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class NavigatorDismissed implements Message {
        public static final int $stable = 0;
        private final String navigatorId;

        public NavigatorDismissed(String str) {
            AbstractC10379bz0.m10865q(str, "navigatorId");
            this.navigatorId = str;
        }

        public static /* synthetic */ NavigatorDismissed copy$default(NavigatorDismissed navigatorDismissed, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = navigatorDismissed.navigatorId;
            }
            return navigatorDismissed.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getNavigatorId() {
            return this.navigatorId;
        }

        public final NavigatorDismissed copy(String navigatorId) {
            AbstractC10379bz0.m10865q(navigatorId, "navigatorId");
            return new NavigatorDismissed(navigatorId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigatorDismissed) && AbstractC10379bz0.m10859k(this.navigatorId, ((NavigatorDismissed) other).navigatorId);
        }

        public final String getNavigatorId() {
            return this.navigatorId;
        }

        public int hashCode() {
            return this.navigatorId.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("NavigatorDismissed(navigatorId=", this.navigatorId, ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$ObserverPurchaseFinished;", "Lcom/adapty/ui/internal/store/Message;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "(Lcom/adapty/models/AdaptyPaywallProduct;)V", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class ObserverPurchaseFinished implements Message {
        public static final int $stable = 8;
        private final AdaptyPaywallProduct product;

        public ObserverPurchaseFinished(AdaptyPaywallProduct adaptyPaywallProduct) {
            AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
            this.product = adaptyPaywallProduct;
        }

        public static /* synthetic */ ObserverPurchaseFinished copy$default(ObserverPurchaseFinished observerPurchaseFinished, AdaptyPaywallProduct adaptyPaywallProduct, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyPaywallProduct = observerPurchaseFinished.product;
            }
            return observerPurchaseFinished.copy(adaptyPaywallProduct);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public final ObserverPurchaseFinished copy(AdaptyPaywallProduct product) {
            AbstractC10379bz0.m10865q(product, "product");
            return new ObserverPurchaseFinished(product);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ObserverPurchaseFinished) && AbstractC10379bz0.m10859k(this.product, ((ObserverPurchaseFinished) other).product);
        }

        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public int hashCode() {
            return this.product.hashCode();
        }

        public String toString() {
            return "ObserverPurchaseFinished(product=" + this.product + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$ObserverPurchaseStarted;", "Lcom/adapty/ui/internal/store/Message;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "(Lcom/adapty/models/AdaptyPaywallProduct;)V", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class ObserverPurchaseStarted implements Message {
        public static final int $stable = 8;
        private final AdaptyPaywallProduct product;

        public ObserverPurchaseStarted(AdaptyPaywallProduct adaptyPaywallProduct) {
            AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
            this.product = adaptyPaywallProduct;
        }

        public static /* synthetic */ ObserverPurchaseStarted copy$default(ObserverPurchaseStarted observerPurchaseStarted, AdaptyPaywallProduct adaptyPaywallProduct, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyPaywallProduct = observerPurchaseStarted.product;
            }
            return observerPurchaseStarted.copy(adaptyPaywallProduct);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public final ObserverPurchaseStarted copy(AdaptyPaywallProduct product) {
            AbstractC10379bz0.m10865q(product, "product");
            return new ObserverPurchaseStarted(product);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ObserverPurchaseStarted) && AbstractC10379bz0.m10859k(this.product, ((ObserverPurchaseStarted) other).product);
        }

        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public int hashCode() {
            return this.product.hashCode();
        }

        public String toString() {
            return "ObserverPurchaseStarted(product=" + this.product + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$ObserverRestoreFinished;", "Lcom/adapty/ui/internal/store/Message;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ObserverRestoreFinished implements Message {
        public static final int $stable = 0;
        public static final ObserverRestoreFinished INSTANCE = new ObserverRestoreFinished();

        private ObserverRestoreFinished() {
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$ObserverRestoreStarted;", "Lcom/adapty/ui/internal/store/Message;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ObserverRestoreStarted implements Message {
        public static final int $stable = 0;
        public static final ObserverRestoreStarted INSTANCE = new ObserverRestoreStarted();

        private ObserverRestoreStarted() {
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$PreviewPurchaseCompleted;", "Lcom/adapty/ui/internal/store/Message;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "callbackId", "(Ljava/lang/String;Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "getProductId", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class PreviewPurchaseCompleted implements Message {
        public static final int $stable = 0;
        private final String callbackId;
        private final String productId;

        public PreviewPurchaseCompleted(String str, String str2) {
            AbstractC10379bz0.m10865q(str, InAppPurchaseMetaData.KEY_PRODUCT_ID);
            this.productId = str;
            this.callbackId = str2;
        }

        public static /* synthetic */ PreviewPurchaseCompleted copy$default(PreviewPurchaseCompleted previewPurchaseCompleted, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = previewPurchaseCompleted.productId;
            }
            if ((i & 2) != 0) {
                str2 = previewPurchaseCompleted.callbackId;
            }
            return previewPurchaseCompleted.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        public final PreviewPurchaseCompleted copy(String productId, String callbackId) {
            AbstractC10379bz0.m10865q(productId, InAppPurchaseMetaData.KEY_PRODUCT_ID);
            return new PreviewPurchaseCompleted(productId, callbackId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreviewPurchaseCompleted)) {
                return false;
            }
            PreviewPurchaseCompleted previewPurchaseCompleted = (PreviewPurchaseCompleted) other;
            return AbstractC10379bz0.m10859k(this.productId, previewPurchaseCompleted.productId) && AbstractC10379bz0.m10859k(this.callbackId, previewPurchaseCompleted.callbackId);
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public final String getProductId() {
            return this.productId;
        }

        public int hashCode() {
            int hashCode = this.productId.hashCode() * 31;
            String str = this.callbackId;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return AbstractC0804Lz.m4594k("PreviewPurchaseCompleted(productId=", this.productId, ", callbackId=", this.callbackId, ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$PreviewRestoreCompleted;", "Lcom/adapty/ui/internal/store/Message;", "callbackId", "", "(Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class PreviewRestoreCompleted implements Message {
        public static final int $stable = 0;
        private final String callbackId;

        public PreviewRestoreCompleted(String str) {
            this.callbackId = str;
        }

        public static /* synthetic */ PreviewRestoreCompleted copy$default(PreviewRestoreCompleted previewRestoreCompleted, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = previewRestoreCompleted.callbackId;
            }
            return previewRestoreCompleted.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        public final PreviewRestoreCompleted copy(String callbackId) {
            return new PreviewRestoreCompleted(callbackId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PreviewRestoreCompleted) && AbstractC10379bz0.m10859k(this.callbackId, ((PreviewRestoreCompleted) other).callbackId);
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public int hashCode() {
            String str = this.callbackId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("PreviewRestoreCompleted(callbackId=", this.callbackId, ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$ProductsLoadFailed;", "Lcom/adapty/ui/internal/store/Message;", "error", "Lcom/adapty/errors/AdaptyError;", "(Lcom/adapty/errors/AdaptyError;)V", "getError", "()Lcom/adapty/errors/AdaptyError;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class ProductsLoadFailed implements Message {
        public static final int $stable = 8;
        private final AdaptyError error;

        public ProductsLoadFailed(AdaptyError adaptyError) {
            AbstractC10379bz0.m10865q(adaptyError, "error");
            this.error = adaptyError;
        }

        public static /* synthetic */ ProductsLoadFailed copy$default(ProductsLoadFailed productsLoadFailed, AdaptyError adaptyError, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyError = productsLoadFailed.error;
            }
            return productsLoadFailed.copy(adaptyError);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyError getError() {
            return this.error;
        }

        public final ProductsLoadFailed copy(AdaptyError error) {
            AbstractC10379bz0.m10865q(error, "error");
            return new ProductsLoadFailed(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProductsLoadFailed) && AbstractC10379bz0.m10859k(this.error, ((ProductsLoadFailed) other).error);
        }

        public final AdaptyError getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "ProductsLoadFailed(error=" + this.error + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$ProductsLoaded;", "Lcom/adapty/ui/internal/store/Message;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "", "", "Lcom/adapty/models/AdaptyPaywallProduct;", "(Ljava/util/Map;)V", "getProducts", "()Ljava/util/Map;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class ProductsLoaded implements Message {
        public static final int $stable = 8;
        private final Map<String, AdaptyPaywallProduct> products;

        public ProductsLoaded(Map<String, AdaptyPaywallProduct> map) {
            AbstractC10379bz0.m10865q(map, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
            this.products = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ProductsLoaded copy$default(ProductsLoaded productsLoaded, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = productsLoaded.products;
            }
            return productsLoaded.copy(map);
        }

        public final Map<String, AdaptyPaywallProduct> component1() {
            return this.products;
        }

        public final ProductsLoaded copy(Map<String, AdaptyPaywallProduct> products) {
            AbstractC10379bz0.m10865q(products, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
            return new ProductsLoaded(products);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProductsLoaded) && AbstractC10379bz0.m10859k(this.products, ((ProductsLoaded) other).products);
        }

        public final Map<String, AdaptyPaywallProduct> getProducts() {
            return this.products;
        }

        public int hashCode() {
            return this.products.hashCode();
        }

        public String toString() {
            return "ProductsLoaded(products=" + this.products + ")";
        }
    }

    @Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$PurchaseFailed;", "Lcom/adapty/ui/internal/store/Message;", "error", "Lcom/adapty/errors/AdaptyError;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;)V", "getError", "()Lcom/adapty/errors/AdaptyError;", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class PurchaseFailed implements Message {
        public static final int $stable = 8;
        private final AdaptyError error;
        private final AdaptyPaywallProduct product;

        public PurchaseFailed(AdaptyError adaptyError, AdaptyPaywallProduct adaptyPaywallProduct) {
            AbstractC10379bz0.m10865q(adaptyError, "error");
            AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
            this.error = adaptyError;
            this.product = adaptyPaywallProduct;
        }

        public static /* synthetic */ PurchaseFailed copy$default(PurchaseFailed purchaseFailed, AdaptyError adaptyError, AdaptyPaywallProduct adaptyPaywallProduct, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyError = purchaseFailed.error;
            }
            if ((i & 2) != 0) {
                adaptyPaywallProduct = purchaseFailed.product;
            }
            return purchaseFailed.copy(adaptyError, adaptyPaywallProduct);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyError getError() {
            return this.error;
        }

        /* renamed from: component2, reason: from getter */
        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public final PurchaseFailed copy(AdaptyError error, AdaptyPaywallProduct product) {
            AbstractC10379bz0.m10865q(error, "error");
            AbstractC10379bz0.m10865q(product, "product");
            return new PurchaseFailed(error, product);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PurchaseFailed)) {
                return false;
            }
            PurchaseFailed purchaseFailed = (PurchaseFailed) other;
            return AbstractC10379bz0.m10859k(this.error, purchaseFailed.error) && AbstractC10379bz0.m10859k(this.product, purchaseFailed.product);
        }

        public final AdaptyError getError() {
            return this.error;
        }

        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public int hashCode() {
            return this.product.hashCode() + (this.error.hashCode() * 31);
        }

        public String toString() {
            return "PurchaseFailed(error=" + this.error + ", product=" + this.product + ")";
        }
    }

    @Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$PurchaseParamsReceived;", "Lcom/adapty/ui/internal/store/Message;", "params", "Lcom/adapty/models/AdaptyPurchaseParameters;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "(Lcom/adapty/models/AdaptyPurchaseParameters;Lcom/adapty/models/AdaptyPaywallProduct;)V", "getParams", "()Lcom/adapty/models/AdaptyPurchaseParameters;", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class PurchaseParamsReceived implements Message {
        public static final int $stable = 8;
        private final AdaptyPurchaseParameters params;
        private final AdaptyPaywallProduct product;

        public PurchaseParamsReceived(AdaptyPurchaseParameters adaptyPurchaseParameters, AdaptyPaywallProduct adaptyPaywallProduct) {
            AbstractC10379bz0.m10865q(adaptyPurchaseParameters, "params");
            AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
            this.params = adaptyPurchaseParameters;
            this.product = adaptyPaywallProduct;
        }

        public static /* synthetic */ PurchaseParamsReceived copy$default(PurchaseParamsReceived purchaseParamsReceived, AdaptyPurchaseParameters adaptyPurchaseParameters, AdaptyPaywallProduct adaptyPaywallProduct, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyPurchaseParameters = purchaseParamsReceived.params;
            }
            if ((i & 2) != 0) {
                adaptyPaywallProduct = purchaseParamsReceived.product;
            }
            return purchaseParamsReceived.copy(adaptyPurchaseParameters, adaptyPaywallProduct);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyPurchaseParameters getParams() {
            return this.params;
        }

        /* renamed from: component2, reason: from getter */
        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public final PurchaseParamsReceived copy(AdaptyPurchaseParameters params, AdaptyPaywallProduct product) {
            AbstractC10379bz0.m10865q(params, "params");
            AbstractC10379bz0.m10865q(product, "product");
            return new PurchaseParamsReceived(params, product);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PurchaseParamsReceived)) {
                return false;
            }
            PurchaseParamsReceived purchaseParamsReceived = (PurchaseParamsReceived) other;
            return AbstractC10379bz0.m10859k(this.params, purchaseParamsReceived.params) && AbstractC10379bz0.m10859k(this.product, purchaseParamsReceived.product);
        }

        public final AdaptyPurchaseParameters getParams() {
            return this.params;
        }

        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public int hashCode() {
            return this.product.hashCode() + (this.params.hashCode() * 31);
        }

        public String toString() {
            return "PurchaseParamsReceived(params=" + this.params + ", product=" + this.product + ")";
        }
    }

    @Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$PurchaseSucceeded;", "Lcom/adapty/ui/internal/store/Message;", "result", "Lcom/adapty/models/AdaptyPurchaseResult;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;)V", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "getResult", "()Lcom/adapty/models/AdaptyPurchaseResult;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class PurchaseSucceeded implements Message {
        public static final int $stable = 8;
        private final AdaptyPaywallProduct product;
        private final AdaptyPurchaseResult result;

        public PurchaseSucceeded(AdaptyPurchaseResult adaptyPurchaseResult, AdaptyPaywallProduct adaptyPaywallProduct) {
            AbstractC10379bz0.m10865q(adaptyPurchaseResult, "result");
            AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
            this.result = adaptyPurchaseResult;
            this.product = adaptyPaywallProduct;
        }

        public static /* synthetic */ PurchaseSucceeded copy$default(PurchaseSucceeded purchaseSucceeded, AdaptyPurchaseResult adaptyPurchaseResult, AdaptyPaywallProduct adaptyPaywallProduct, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyPurchaseResult = purchaseSucceeded.result;
            }
            if ((i & 2) != 0) {
                adaptyPaywallProduct = purchaseSucceeded.product;
            }
            return purchaseSucceeded.copy(adaptyPurchaseResult, adaptyPaywallProduct);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyPurchaseResult getResult() {
            return this.result;
        }

        /* renamed from: component2, reason: from getter */
        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public final PurchaseSucceeded copy(AdaptyPurchaseResult result, AdaptyPaywallProduct product) {
            AbstractC10379bz0.m10865q(result, "result");
            AbstractC10379bz0.m10865q(product, "product");
            return new PurchaseSucceeded(result, product);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PurchaseSucceeded)) {
                return false;
            }
            PurchaseSucceeded purchaseSucceeded = (PurchaseSucceeded) other;
            return AbstractC10379bz0.m10859k(this.result, purchaseSucceeded.result) && AbstractC10379bz0.m10859k(this.product, purchaseSucceeded.product);
        }

        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public final AdaptyPurchaseResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.product.hashCode() + (this.result.hashCode() * 31);
        }

        public String toString() {
            return "PurchaseSucceeded(result=" + this.result + ", product=" + this.product + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$RestoreFailed;", "Lcom/adapty/ui/internal/store/Message;", "error", "Lcom/adapty/errors/AdaptyError;", "(Lcom/adapty/errors/AdaptyError;)V", "getError", "()Lcom/adapty/errors/AdaptyError;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class RestoreFailed implements Message {
        public static final int $stable = 8;
        private final AdaptyError error;

        public RestoreFailed(AdaptyError adaptyError) {
            AbstractC10379bz0.m10865q(adaptyError, "error");
            this.error = adaptyError;
        }

        public static /* synthetic */ RestoreFailed copy$default(RestoreFailed restoreFailed, AdaptyError adaptyError, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyError = restoreFailed.error;
            }
            return restoreFailed.copy(adaptyError);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyError getError() {
            return this.error;
        }

        public final RestoreFailed copy(AdaptyError error) {
            AbstractC10379bz0.m10865q(error, "error");
            return new RestoreFailed(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RestoreFailed) && AbstractC10379bz0.m10859k(this.error, ((RestoreFailed) other).error);
        }

        public final AdaptyError getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "RestoreFailed(error=" + this.error + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$RestoreSucceeded;", "Lcom/adapty/ui/internal/store/Message;", "profile", "Lcom/adapty/models/AdaptyProfile;", "(Lcom/adapty/models/AdaptyProfile;)V", "getProfile", "()Lcom/adapty/models/AdaptyProfile;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class RestoreSucceeded implements Message {
        public static final int $stable = 8;
        private final AdaptyProfile profile;

        public RestoreSucceeded(AdaptyProfile adaptyProfile) {
            AbstractC10379bz0.m10865q(adaptyProfile, "profile");
            this.profile = adaptyProfile;
        }

        public static /* synthetic */ RestoreSucceeded copy$default(RestoreSucceeded restoreSucceeded, AdaptyProfile adaptyProfile, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyProfile = restoreSucceeded.profile;
            }
            return restoreSucceeded.copy(adaptyProfile);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyProfile getProfile() {
            return this.profile;
        }

        public final RestoreSucceeded copy(AdaptyProfile profile) {
            AbstractC10379bz0.m10865q(profile, "profile");
            return new RestoreSucceeded(profile);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RestoreSucceeded) && AbstractC10379bz0.m10859k(this.profile, ((RestoreSucceeded) other).profile);
        }

        public final AdaptyProfile getProfile() {
            return this.profile;
        }

        public int hashCode() {
            return this.profile.hashCode();
        }

        public String toString() {
            return "RestoreSucceeded(profile=" + this.profile + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$ScrollCommandConsumed;", "Lcom/adapty/ui/internal/store/Message;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ScrollCommandConsumed implements Message {
        public static final int $stable = 0;
        public static final ScrollCommandConsumed INSTANCE = new ScrollCommandConsumed();

        private ScrollCommandConsumed() {
        }
    }

    @Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$TextsUpdated;", "Lcom/adapty/ui/internal/store/Message;", "texts", "", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;", "(Ljava/util/Map;)V", "getTexts", "()Ljava/util/Map;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class TextsUpdated implements Message {
        public static final int $stable = 8;
        private final Map<String, AdaptyUI.FlowConfiguration.TextItem> texts;

        public TextsUpdated(Map<String, AdaptyUI.FlowConfiguration.TextItem> map) {
            AbstractC10379bz0.m10865q(map, "texts");
            this.texts = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TextsUpdated copy$default(TextsUpdated textsUpdated, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = textsUpdated.texts;
            }
            return textsUpdated.copy(map);
        }

        public final Map<String, AdaptyUI.FlowConfiguration.TextItem> component1() {
            return this.texts;
        }

        public final TextsUpdated copy(Map<String, AdaptyUI.FlowConfiguration.TextItem> texts) {
            AbstractC10379bz0.m10865q(texts, "texts");
            return new TextsUpdated(texts);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TextsUpdated) && AbstractC10379bz0.m10859k(this.texts, ((TextsUpdated) other).texts);
        }

        public final Map<String, AdaptyUI.FlowConfiguration.TextItem> getTexts() {
            return this.texts;
        }

        public int hashCode() {
            return this.texts.hashCode();
        }

        public String toString() {
            return "TextsUpdated(texts=" + this.texts + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$TimerCallbackExpired;", "Lcom/adapty/ui/internal/store/Message;", "timerId", "", "(Ljava/lang/String;)V", "getTimerId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class TimerCallbackExpired implements Message {
        public static final int $stable = 0;
        private final String timerId;

        public TimerCallbackExpired(String str) {
            AbstractC10379bz0.m10865q(str, "timerId");
            this.timerId = str;
        }

        public static /* synthetic */ TimerCallbackExpired copy$default(TimerCallbackExpired timerCallbackExpired, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = timerCallbackExpired.timerId;
            }
            return timerCallbackExpired.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTimerId() {
            return this.timerId;
        }

        public final TimerCallbackExpired copy(String timerId) {
            AbstractC10379bz0.m10865q(timerId, "timerId");
            return new TimerCallbackExpired(timerId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TimerCallbackExpired) && AbstractC10379bz0.m10859k(this.timerId, ((TimerCallbackExpired) other).timerId);
        }

        public final String getTimerId() {
            return this.timerId;
        }

        public int hashCode() {
            return this.timerId.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("TimerCallbackExpired(timerId=", this.timerId, ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$TimerCommandResolved;", "Lcom/adapty/ui/internal/store/Message;", "timerId", "", "endAtSeconds", "", "(Ljava/lang/String;J)V", "getEndAtSeconds", "()J", "getTimerId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class TimerCommandResolved implements Message {
        public static final int $stable = 0;
        private final long endAtSeconds;
        private final String timerId;

        public TimerCommandResolved(String str, long j) {
            AbstractC10379bz0.m10865q(str, "timerId");
            this.timerId = str;
            this.endAtSeconds = j;
        }

        public static /* synthetic */ TimerCommandResolved copy$default(TimerCommandResolved timerCommandResolved, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = timerCommandResolved.timerId;
            }
            if ((i & 2) != 0) {
                j = timerCommandResolved.endAtSeconds;
            }
            return timerCommandResolved.copy(str, j);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTimerId() {
            return this.timerId;
        }

        /* renamed from: component2, reason: from getter */
        public final long getEndAtSeconds() {
            return this.endAtSeconds;
        }

        public final TimerCommandResolved copy(String timerId, long endAtSeconds) {
            AbstractC10379bz0.m10865q(timerId, "timerId");
            return new TimerCommandResolved(timerId, endAtSeconds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimerCommandResolved)) {
                return false;
            }
            TimerCommandResolved timerCommandResolved = (TimerCommandResolved) other;
            return AbstractC10379bz0.m10859k(this.timerId, timerCommandResolved.timerId) && this.endAtSeconds == timerCommandResolved.endAtSeconds;
        }

        public final long getEndAtSeconds() {
            return this.endAtSeconds;
        }

        public final String getTimerId() {
            return this.timerId;
        }

        public int hashCode() {
            return Long.hashCode(this.endAtSeconds) + (this.timerId.hashCode() * 31);
        }

        public String toString() {
            return "TimerCommandResolved(timerId=" + this.timerId + ", endAtSeconds=" + this.endAtSeconds + ")";
        }
    }

    @Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$TimerCompleted;", "Lcom/adapty/ui/internal/store/Message;", "timerId", "", "actions", "", "Lcom/adapty/ui/internal/ui/element/Action;", "screen", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "(Ljava/lang/String;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V", "getActions", "()Ljava/util/List;", "getScreen", "()Lcom/adapty/ui/internal/ui/NavigationEntry;", "getTimerId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class TimerCompleted implements Message {
        public static final int $stable = 8;
        private final List<Action> actions;
        private final NavigationEntry screen;
        private final String timerId;

        public TimerCompleted(String str, List<Action> list, NavigationEntry navigationEntry) {
            AbstractC10379bz0.m10865q(list, "actions");
            AbstractC10379bz0.m10865q(navigationEntry, "screen");
            this.timerId = str;
            this.actions = list;
            this.screen = navigationEntry;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TimerCompleted copy$default(TimerCompleted timerCompleted, String str, List list, NavigationEntry navigationEntry, int i, Object obj) {
            if ((i & 1) != 0) {
                str = timerCompleted.timerId;
            }
            if ((i & 2) != 0) {
                list = timerCompleted.actions;
            }
            if ((i & 4) != 0) {
                navigationEntry = timerCompleted.screen;
            }
            return timerCompleted.copy(str, list, navigationEntry);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTimerId() {
            return this.timerId;
        }

        public final List<Action> component2() {
            return this.actions;
        }

        /* renamed from: component3, reason: from getter */
        public final NavigationEntry getScreen() {
            return this.screen;
        }

        public final TimerCompleted copy(String timerId, List<Action> actions, NavigationEntry screen) {
            AbstractC10379bz0.m10865q(actions, "actions");
            AbstractC10379bz0.m10865q(screen, "screen");
            return new TimerCompleted(timerId, actions, screen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimerCompleted)) {
                return false;
            }
            TimerCompleted timerCompleted = (TimerCompleted) other;
            return AbstractC10379bz0.m10859k(this.timerId, timerCompleted.timerId) && AbstractC10379bz0.m10859k(this.actions, timerCompleted.actions) && AbstractC10379bz0.m10859k(this.screen, timerCompleted.screen);
        }

        public final List<Action> getActions() {
            return this.actions;
        }

        public final NavigationEntry getScreen() {
            return this.screen;
        }

        public final String getTimerId() {
            return this.timerId;
        }

        public int hashCode() {
            String str = this.timerId;
            return this.screen.hashCode() + AbstractC13186t92.m34586d((str == null ? 0 : str.hashCode()) * 31, 31, this.actions);
        }

        public String toString() {
            return "TimerCompleted(timerId=" + this.timerId + ", actions=" + this.actions + ", screen=" + this.screen + ")";
        }
    }

    @Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$ToggleChanged;", "Lcom/adapty/ui/internal/store/Message;", "binding", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "value", "", "screen", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "(Lcom/adapty/ui/internal/utils/TwoWayBinding;ZLcom/adapty/ui/internal/ui/NavigationEntry;)V", "getBinding", "()Lcom/adapty/ui/internal/utils/TwoWayBinding;", "getScreen", "()Lcom/adapty/ui/internal/ui/NavigationEntry;", "getValue", "()Z", "component1", "component2", "component3", "copy", "equals", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class ToggleChanged implements Message {
        public static final int $stable = 8;
        private final TwoWayBinding binding;
        private final NavigationEntry screen;
        private final boolean value;

        public ToggleChanged(TwoWayBinding twoWayBinding, boolean z, NavigationEntry navigationEntry) {
            AbstractC10379bz0.m10865q(twoWayBinding, "binding");
            AbstractC10379bz0.m10865q(navigationEntry, "screen");
            this.binding = twoWayBinding;
            this.value = z;
            this.screen = navigationEntry;
        }

        public static /* synthetic */ ToggleChanged copy$default(ToggleChanged toggleChanged, TwoWayBinding twoWayBinding, boolean z, NavigationEntry navigationEntry, int i, Object obj) {
            if ((i & 1) != 0) {
                twoWayBinding = toggleChanged.binding;
            }
            if ((i & 2) != 0) {
                z = toggleChanged.value;
            }
            if ((i & 4) != 0) {
                navigationEntry = toggleChanged.screen;
            }
            return toggleChanged.copy(twoWayBinding, z, navigationEntry);
        }

        /* renamed from: component1, reason: from getter */
        public final TwoWayBinding getBinding() {
            return this.binding;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        /* renamed from: component3, reason: from getter */
        public final NavigationEntry getScreen() {
            return this.screen;
        }

        public final ToggleChanged copy(TwoWayBinding binding, boolean value, NavigationEntry screen) {
            AbstractC10379bz0.m10865q(binding, "binding");
            AbstractC10379bz0.m10865q(screen, "screen");
            return new ToggleChanged(binding, value, screen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToggleChanged)) {
                return false;
            }
            ToggleChanged toggleChanged = (ToggleChanged) other;
            return AbstractC10379bz0.m10859k(this.binding, toggleChanged.binding) && this.value == toggleChanged.value && AbstractC10379bz0.m10859k(this.screen, toggleChanged.screen);
        }

        public final TwoWayBinding getBinding() {
            return this.binding;
        }

        public final NavigationEntry getScreen() {
            return this.screen;
        }

        public final boolean getValue() {
            return this.value;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int hashCode = this.binding.hashCode() * 31;
            boolean z = this.value;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return this.screen.hashCode() + ((hashCode + i) * 31);
        }

        public String toString() {
            return "ToggleChanged(binding=" + this.binding + ", value=" + this.value + ", screen=" + this.screen + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$UIError;", "Lcom/adapty/ui/internal/store/Message;", "message", "", BackendInternalErrorDeserializer.CODE, "Lcom/adapty/errors/AdaptyErrorCode;", "(Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;)V", "getCode", "()Lcom/adapty/errors/AdaptyErrorCode;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class UIError implements Message {
        public static final int $stable = 0;
        private final AdaptyErrorCode code;
        private final String message;

        public UIError(String str, AdaptyErrorCode adaptyErrorCode) {
            AbstractC10379bz0.m10865q(str, "message");
            AbstractC10379bz0.m10865q(adaptyErrorCode, BackendInternalErrorDeserializer.CODE);
            this.message = str;
            this.code = adaptyErrorCode;
        }

        public static /* synthetic */ UIError copy$default(UIError uIError, String str, AdaptyErrorCode adaptyErrorCode, int i, Object obj) {
            if ((i & 1) != 0) {
                str = uIError.message;
            }
            if ((i & 2) != 0) {
                adaptyErrorCode = uIError.code;
            }
            return uIError.copy(str, adaptyErrorCode);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: component2, reason: from getter */
        public final AdaptyErrorCode getCode() {
            return this.code;
        }

        public final UIError copy(String message, AdaptyErrorCode code) {
            AbstractC10379bz0.m10865q(message, "message");
            AbstractC10379bz0.m10865q(code, BackendInternalErrorDeserializer.CODE);
            return new UIError(message, code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UIError)) {
                return false;
            }
            UIError uIError = (UIError) other;
            return AbstractC10379bz0.m10859k(this.message, uIError.message) && this.code == uIError.code;
        }

        public final AdaptyErrorCode getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.code.hashCode() + (this.message.hashCode() * 31);
        }

        public String toString() {
            return "UIError(message=" + this.message + ", code=" + this.code + ")";
        }
    }

    @Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message$ValueChanged;", "Lcom/adapty/ui/internal/store/Message;", "binding", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "value", "", "screen", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "(Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/lang/Object;Lcom/adapty/ui/internal/ui/NavigationEntry;)V", "getBinding", "()Lcom/adapty/ui/internal/utils/TwoWayBinding;", "getScreen", "()Lcom/adapty/ui/internal/ui/NavigationEntry;", "getValue", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class ValueChanged implements Message {
        public static final int $stable = 8;
        private final TwoWayBinding binding;
        private final NavigationEntry screen;
        private final Object value;

        public ValueChanged(TwoWayBinding twoWayBinding, Object obj, NavigationEntry navigationEntry) {
            AbstractC10379bz0.m10865q(twoWayBinding, "binding");
            AbstractC10379bz0.m10865q(navigationEntry, "screen");
            this.binding = twoWayBinding;
            this.value = obj;
            this.screen = navigationEntry;
        }

        public static /* synthetic */ ValueChanged copy$default(ValueChanged valueChanged, TwoWayBinding twoWayBinding, Object obj, NavigationEntry navigationEntry, int i, Object obj2) {
            if ((i & 1) != 0) {
                twoWayBinding = valueChanged.binding;
            }
            if ((i & 2) != 0) {
                obj = valueChanged.value;
            }
            if ((i & 4) != 0) {
                navigationEntry = valueChanged.screen;
            }
            return valueChanged.copy(twoWayBinding, obj, navigationEntry);
        }

        /* renamed from: component1, reason: from getter */
        public final TwoWayBinding getBinding() {
            return this.binding;
        }

        /* renamed from: component2, reason: from getter */
        public final Object getValue() {
            return this.value;
        }

        /* renamed from: component3, reason: from getter */
        public final NavigationEntry getScreen() {
            return this.screen;
        }

        public final ValueChanged copy(TwoWayBinding binding, Object value, NavigationEntry screen) {
            AbstractC10379bz0.m10865q(binding, "binding");
            AbstractC10379bz0.m10865q(screen, "screen");
            return new ValueChanged(binding, value, screen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ValueChanged)) {
                return false;
            }
            ValueChanged valueChanged = (ValueChanged) other;
            return AbstractC10379bz0.m10859k(this.binding, valueChanged.binding) && AbstractC10379bz0.m10859k(this.value, valueChanged.value) && AbstractC10379bz0.m10859k(this.screen, valueChanged.screen);
        }

        public final TwoWayBinding getBinding() {
            return this.binding;
        }

        public final NavigationEntry getScreen() {
            return this.screen;
        }

        public final Object getValue() {
            return this.value;
        }

        public int hashCode() {
            int hashCode = this.binding.hashCode() * 31;
            Object obj = this.value;
            return this.screen.hashCode() + ((hashCode + (obj == null ? 0 : obj.hashCode())) * 31);
        }

        public String toString() {
            return "ValueChanged(binding=" + this.binding + ", value=" + this.value + ", screen=" + this.screen + ")";
        }
    }
}
