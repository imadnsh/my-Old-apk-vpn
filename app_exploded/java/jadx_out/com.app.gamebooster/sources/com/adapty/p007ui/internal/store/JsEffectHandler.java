package com.adapty.p007ui.internal.store;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.script.StateHandler;
import com.adapty.p007ui.internal.store.Effect;
import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.internal.utils.Scope;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC8323vk;
import p000.E12;
import p000.InterfaceC1218SG;

@Metadata(m32049d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001d"}, m32050d2 = {"Lcom/adapty/ui/internal/store/JsEffectHandler;", "Lcom/adapty/ui/internal/store/EffectHandler;", "LSG;", "scope", "Lcom/adapty/ui/internal/script/StateHandler;", "stateHandler", "<init>", "(LSG;Lcom/adapty/ui/internal/script/StateHandler;)V", "", "func", "", "", "params", "Lcom/adapty/ui/internal/store/Message$JSCallback;", "sdkActionToJSCallback", "(Ljava/lang/String;Ljava/util/Map;)Lcom/adapty/ui/internal/store/Message$JSCallback;", "value", "jsonString", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/adapty/ui/internal/store/Effect;", "effect", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "handle", "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V", "LSG;", "Lcom/adapty/ui/internal/script/StateHandler;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class JsEffectHandler implements EffectHandler {
    private final InterfaceC1218SG scope;
    private final StateHandler stateHandler;

    public JsEffectHandler(InterfaceC1218SG interfaceC1218SG, StateHandler stateHandler) {
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        AbstractC10379bz0.m10865q(stateHandler, "stateHandler");
        this.scope = interfaceC1218SG;
        this.stateHandler = stateHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String jsonString(String value) {
        return AbstractC8323vk.m35203n("\"", E12.m1732s0(E12.m1732s0(value, "\\", "\\\\"), "\"", "\\\""), "\"");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final Message.JSCallback sdkActionToJSCallback(String func, Map<String, ? extends Object> params) {
        Message.JSCallback.OpenUrl.Source stringId;
        int hashCode = func.hashCode();
        String str = BuildConfig.FLAVOR;
        switch (hashCode) {
            case -2109018147:
                if (func.equals("SDK.closeAll")) {
                    return Message.JSCallback.CloseAll.INSTANCE;
                }
                return null;
            case -1796737193:
                if (func.equals("SDK.setTimer")) {
                    Object obj = params.get("id");
                    String str2 = obj instanceof String ? (String) obj : null;
                    if (str2 == null) {
                        return null;
                    }
                    Object obj2 = params.get("endAt");
                    Number number = obj2 instanceof Number ? (Number) obj2 : null;
                    Long valueOf = number != null ? Long.valueOf(number.longValue()) : null;
                    Object obj3 = params.get("duration");
                    Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
                    Long valueOf2 = number2 != null ? Long.valueOf(number2.longValue()) : null;
                    Object obj4 = params.get("behavior");
                    return new Message.JSCallback.SetTimer(str2, valueOf, valueOf2, obj4 instanceof String ? (String) obj4 : null);
                }
                return null;
            case -1722523706:
                if (func.equals("SDK.userCustomAction")) {
                    Object obj5 = params.get("userCustomId");
                    String str3 = obj5 instanceof String ? (String) obj5 : null;
                    if (str3 == null) {
                        return null;
                    }
                    return new Message.JSCallback.CustomAction(str3);
                }
                return null;
            case -1661697771:
                if (func.equals("SDK.sendEvents")) {
                    Object obj6 = params.get("events");
                    List list = obj6 instanceof List ? (List) obj6 : null;
                    if (list == null) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj7 : list) {
                        String str4 = obj7 instanceof String ? (String) obj7 : null;
                        if (str4 != null) {
                            arrayList.add(str4);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    Object obj8 = params.get("instanceId");
                    return new Message.JSCallback.SendEvents(obj8 instanceof String ? (String) obj8 : null, arrayList);
                }
                return null;
            case -1414455894:
                if (func.equals("SDK.openScreen")) {
                    Object obj9 = params.get("instanceId");
                    String str5 = obj9 instanceof String ? (String) obj9 : null;
                    if (str5 == null) {
                        return null;
                    }
                    Object obj10 = params.get("type");
                    String str6 = obj10 instanceof String ? (String) obj10 : null;
                    if (str6 == null) {
                        return null;
                    }
                    Object obj11 = params.get("contextPath");
                    String str7 = obj11 instanceof String ? (String) obj11 : null;
                    Object obj12 = params.get("navigatorId");
                    String str8 = obj12 instanceof String ? (String) obj12 : null;
                    String str9 = str8 == null ? BuildConfig.FLAVOR : str8;
                    Object obj13 = params.get("transitionId");
                    String str10 = obj13 instanceof String ? (String) obj13 : null;
                    if (str10 == null) {
                        return null;
                    }
                    return new Message.JSCallback.OpenScreen(new NavigationEntry(str5, str6, str7, str9, str10, 0L, 32, null));
                }
                return null;
            case -1116301606:
                if (func.equals("SDK.purchaseProduct")) {
                    Object obj14 = params.get(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                    String str11 = obj14 instanceof String ? (String) obj14 : null;
                    if (str11 == null) {
                        return null;
                    }
                    Object obj15 = params.get("paywallId");
                    return new Message.JSCallback.PurchaseProduct(str11, obj15 instanceof String ? (String) obj15 : null, null, 4, null);
                }
                return null;
            case -960406258:
                if (func.equals("SDK.webPurchaseProduct")) {
                    Object obj16 = params.get(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                    String str12 = obj16 instanceof String ? (String) obj16 : null;
                    if (str12 == null) {
                        return null;
                    }
                    Object obj17 = params.get("paywallId");
                    String str13 = obj17 instanceof String ? (String) obj17 : null;
                    Object obj18 = params.get("openIn");
                    return new Message.JSCallback.WebPurchaseProduct(str12, str13, obj18 instanceof String ? (String) obj18 : null, null, 8, null);
                }
                return null;
            case -119561999:
                if (func.equals("SDK.openUrl")) {
                    Object obj19 = params.get("url");
                    String str14 = obj19 instanceof String ? (String) obj19 : null;
                    if (str14 != null) {
                        stringId = new Message.JSCallback.OpenUrl.Source.Url(str14);
                    } else {
                        Object obj20 = params.get("stringId");
                        String str15 = obj20 instanceof String ? (String) obj20 : null;
                        if (str15 == null) {
                            return null;
                        }
                        stringId = new Message.JSCallback.OpenUrl.Source.StringId(str15);
                    }
                    Object obj21 = params.get("openIn");
                    return new Message.JSCallback.OpenUrl(stringId, obj21 instanceof String ? (String) obj21 : null);
                }
                return null;
            case -54915408:
                if (func.equals("SDK.sendAnalyticsEvent")) {
                    Object obj22 = params.get("name");
                    String str16 = obj22 instanceof String ? (String) obj22 : null;
                    if (str16 == null) {
                        return null;
                    }
                    return new Message.JSCallback.SendAnalyticsEvent(str16, params);
                }
                return null;
            case -10764492:
                if (func.equals("SDK.changeFocus")) {
                    Object obj23 = params.get("id");
                    return new Message.JSCallback.ChangeFocus(obj23 instanceof String ? (String) obj23 : null);
                }
                return null;
            case 951441490:
                if (func.equals("SDK.moveScroll")) {
                    Object obj24 = params.get("instanceId");
                    String str17 = obj24 instanceof String ? (String) obj24 : null;
                    if (str17 == null) {
                        return null;
                    }
                    Object obj25 = params.get("kind");
                    String str18 = obj25 instanceof String ? (String) obj25 : null;
                    if (str18 == null) {
                        return null;
                    }
                    Object obj26 = params.get("value");
                    String str19 = obj26 instanceof String ? (String) obj26 : null;
                    if (str19 == null) {
                        return null;
                    }
                    return new Message.JSCallback.MoveScroll(str17, str18, str19);
                }
                return null;
            case 1261091088:
                if (func.equals("SDK.showAppRate")) {
                    return Message.JSCallback.ShowAppRate.INSTANCE;
                }
                return null;
            case 1376093176:
                if (func.equals("SDK.restorePurchases")) {
                    return new Message.JSCallback.RestorePurchases(null, 1, null);
                }
                return null;
            case 1521707744:
                if (func.equals("SDK.onSelectProduct")) {
                    Object obj27 = params.get(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                    String str20 = obj27 instanceof String ? (String) obj27 : null;
                    if (str20 == null) {
                        return null;
                    }
                    Object obj28 = params.get("paywallId");
                    return new Message.JSCallback.SelectProduct(str20, obj28 instanceof String ? (String) obj28 : null);
                }
                return null;
            case 1824247984:
                if (func.equals("SDK.closeScreen")) {
                    Object obj29 = params.get("navigatorId");
                    String str21 = obj29 instanceof String ? (String) obj29 : null;
                    if (str21 != null) {
                        str = str21;
                    }
                    Object obj30 = params.get("transitionId");
                    String str22 = obj30 instanceof String ? (String) obj30 : null;
                    if (str22 == null) {
                        str22 = "on_disappear";
                    }
                    return new Message.JSCallback.CloseScreen(str, str22);
                }
                return null;
            default:
                return null;
        }
    }

    @Override // com.adapty.p007ui.internal.store.EffectHandler
    public void handle(Effect effect, Function1 dispatch) {
        AbstractC10379bz0.m10865q(effect, "effect");
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        if (effect instanceof Effect.ExecuteJSActions) {
            ArrayList arrayList = new ArrayList();
            for (Action action : ((Effect.ExecuteJSActions) effect).getActions()) {
                Message.JSCallback sdkActionToJSCallback = (E12.m1735v0(action.getFunc(), "SDK.", false) && action.getScope() == Scope.Global) ? sdkActionToJSCallback(action.getFunc(), action.getParams$adapty_ui_release()) : null;
                if (sdkActionToJSCallback != null) {
                    dispatch.invoke(sdkActionToJSCallback);
                } else {
                    arrayList.add(action);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            AbstractC13263th0.m34687G(this.scope, null, null, new JsEffectHandler$handle$1(arrayList, this, effect, null), 3);
            return;
        }
        if (effect instanceof Effect.SetJSValue) {
            AbstractC13263th0.m34687G(this.scope, null, null, new JsEffectHandler$handle$2(this, effect, null), 3);
            return;
        }
        if (effect instanceof Effect.RefreshStateCache) {
            AbstractC13263th0.m34687G(this.scope, null, null, new JsEffectHandler$handle$3(this, null), 3);
            return;
        }
        if (effect instanceof Effect.InvokeTimerCallback) {
            AbstractC13263th0.m34687G(this.scope, null, null, new JsEffectHandler$handle$4(this, effect, null), 3);
            return;
        }
        if (effect instanceof Effect.InvokeJSPurchaseCallback) {
            AbstractC13263th0.m34687G(this.scope, null, null, new JsEffectHandler$handle$5(this, effect, null), 3);
            return;
        }
        if (effect instanceof Effect.InvokeJSRestoreCallback) {
            AbstractC13263th0.m34687G(this.scope, null, null, new JsEffectHandler$handle$6(this, effect, null), 3);
            return;
        }
        if (effect instanceof Effect.InvokeJSAlertCallback) {
            AbstractC13263th0.m34687G(this.scope, null, null, new JsEffectHandler$handle$7(this, effect, null), 3);
            return;
        }
        if (effect instanceof Effect.InvokeJSPermissionCallback) {
            AbstractC13263th0.m34687G(this.scope, null, null, new JsEffectHandler$handle$8(this, effect, null), 3);
            return;
        }
        if (effect instanceof Effect.UpdateJSProducts) {
            AbstractC13263th0.m34687G(this.scope, null, null, new JsEffectHandler$handle$9(effect, this, null), 3);
        } else if (effect instanceof Effect.SendSDKEvent) {
            AbstractC13263th0.m34687G(this.scope, null, null, new JsEffectHandler$handle$10(effect, this, null), 3);
        } else if (effect instanceof Effect.ClearActionHandler) {
            this.stateHandler.setActionHandler(null);
        }
    }
}
