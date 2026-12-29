package com.adapty.p007ui.internal.script;

import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.adjust.sdk.Constants;
import com.ironsource.C5126m4;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.C12994s00;
import p000.C13157t00;
import p000.C9696Ti0;
import p000.InterfaceC9040He0;
import p000.Rg2;

@Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\t2\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00060\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R(\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m32050d2 = {"Lcom/adapty/ui/internal/script/JSActionBridge;", "", "LTi0;", "gson", "<init>", "(LTi0;)V", "LTi2;", "reset", "()V", "", "message", "onJsError", "(Ljava/lang/String;)V", "jsonString", "Lkotlin/Function3;", "onResult", "handleRpc", "(Ljava/lang/String;LHe0;)V", "LTi0;", "Lcom/adapty/ui/internal/script/ActionHandlerSubject;", "actionHandlerSubject", "Lcom/adapty/ui/internal/script/ActionHandlerSubject;", "Lcom/adapty/ui/internal/script/ActionHandler;", "value", "getActionHandler", "()Lcom/adapty/ui/internal/script/ActionHandler;", "setActionHandler", "(Lcom/adapty/ui/internal/script/ActionHandler;)V", "actionHandler", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSActionBridge {
    private final ActionHandlerSubject actionHandlerSubject;
    private final C9696Ti0 gson;

    public JSActionBridge(C9696Ti0 c9696Ti0) {
        AbstractC10379bz0.m10865q(c9696Ti0, "gson");
        this.gson = c9696Ti0;
        this.actionHandlerSubject = new ActionHandlerSubject();
    }

    public final ActionHandler getActionHandler() {
        return this.actionHandlerSubject.getHandler();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12, types: [s00] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.util.ArrayList] */
    public final void handleRpc(String jsonString, InterfaceC9040He0 onResult) {
        AdaptyLogLevel adaptyLogLevel;
        Message.JSCallback.OpenUrl.Source stringId;
        Map map;
        ?? r6;
        Message.JSCallback.ShowAlertDialog.AlertAction alertAction;
        AbstractC10379bz0.m10865q(jsonString, "jsonString");
        AbstractC10379bz0.m10865q(onResult, "onResult");
        try {
            Object m7075e = this.gson.m7075e(jsonString, new Rg2<Map<String, ? extends Object>>() { // from class: com.adapty.ui.internal.script.JSActionBridge$handleRpc$type$1
            }.getType());
            AbstractC10379bz0.m10864p(m7075e, "gson.fromJson(jsonString, type)");
            Map map2 = (Map) m7075e;
            Object obj = map2.get("method");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                return;
            }
            Object obj2 = map2.get("params");
            Map map3 = obj2 instanceof Map ? (Map) obj2 : null;
            if (map3 == null) {
                map3 = C13157t00.f57499a;
            }
            Object obj3 = map2.get("promiseId");
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            switch (str.hashCode()) {
                case -2109018147:
                    if (str.equals("SDK.closeAll")) {
                        this.actionHandlerSubject.execute(JSActionBridge$handleRpc$7.INSTANCE);
                        return;
                    }
                    break;
                case -1796737193:
                    if (str.equals("SDK.setTimer")) {
                        Object obj4 = map3.get("id");
                        String str3 = obj4 instanceof String ? (String) obj4 : null;
                        if (str3 == null) {
                            return;
                        }
                        Object obj5 = map3.get("endAt");
                        Number number = obj5 instanceof Number ? (Number) obj5 : null;
                        Long valueOf = number != null ? Long.valueOf(number.longValue()) : null;
                        Object obj6 = map3.get("duration");
                        Number number2 = obj6 instanceof Number ? (Number) obj6 : null;
                        Long valueOf2 = number2 != null ? Long.valueOf(number2.longValue()) : null;
                        Object obj7 = map3.get("behavior");
                        this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$13(str3, valueOf, valueOf2, obj7 instanceof String ? (String) obj7 : null));
                        return;
                    }
                    break;
                case -1722523706:
                    if (str.equals("SDK.userCustomAction")) {
                        Object obj8 = map3.get("userCustomId");
                        String str4 = obj8 instanceof String ? (String) obj8 : null;
                        if (str4 == null) {
                            return;
                        }
                        this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$3(str4));
                        return;
                    }
                    break;
                case -1661697771:
                    if (str.equals("SDK.sendEvents")) {
                        Object obj9 = map3.get("events");
                        List list = obj9 instanceof List ? (List) obj9 : null;
                        if (list != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj10 : list) {
                                String str5 = obj10 instanceof String ? (String) obj10 : null;
                                if (str5 != null) {
                                    arrayList.add(str5);
                                }
                            }
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            Object obj11 = map3.get("instanceId");
                            this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$15(obj11 instanceof String ? (String) obj11 : null, arrayList));
                            return;
                        }
                        return;
                    }
                    break;
                case -1414455894:
                    if (str.equals("SDK.openScreen")) {
                        Object obj12 = map3.get("instanceId");
                        String str6 = obj12 instanceof String ? (String) obj12 : null;
                        if (str6 == null) {
                            UtilsKt.log(AdaptyLogLevel.WARN, JSActionBridge$handleRpc$screenInstanceId$1$1.INSTANCE);
                            return;
                        }
                        Object obj13 = map3.get("type");
                        String str7 = obj13 instanceof String ? (String) obj13 : null;
                        if (str7 == null) {
                            UtilsKt.log(AdaptyLogLevel.WARN, JSActionBridge$handleRpc$screenType$1$1.INSTANCE);
                            return;
                        }
                        Object obj14 = map3.get("contextPath");
                        String str8 = obj14 instanceof String ? (String) obj14 : null;
                        Object obj15 = map3.get("navigatorId");
                        String str9 = obj15 instanceof String ? (String) obj15 : null;
                        String str10 = str9 == null ? BuildConfig.FLAVOR : str9;
                        Object obj16 = map3.get("transitionId");
                        String str11 = obj16 instanceof String ? (String) obj16 : null;
                        if (str11 == null) {
                            UtilsKt.log(AdaptyLogLevel.WARN, JSActionBridge$handleRpc$transitionId$1$1.INSTANCE);
                            return;
                        } else {
                            this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$9(str6, str7, str8, str10, str11));
                            return;
                        }
                    }
                    break;
                case -1133747082:
                    if (str.equals("logMessageFromJS")) {
                        Object obj17 = map2.get("params");
                        List list2 = obj17 instanceof List ? (List) obj17 : null;
                        Object obj18 = list2 != null ? list2.get(0) : null;
                        String str12 = obj18 instanceof String ? (String) obj18 : null;
                        Object obj19 = list2 != null ? list2.get(1) : null;
                        String str13 = obj19 instanceof String ? (String) obj19 : null;
                        if (str12 == null || str13 == null) {
                            return;
                        }
                        String lowerCase = str13.toLowerCase(Locale.ROOT);
                        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
                        int hashCode = lowerCase.hashCode();
                        if (hashCode == 3237038) {
                            if (lowerCase.equals(Constants.SAMSUNG_PREINSTALL_CONTENT_URI_PATH)) {
                                adaptyLogLevel = AdaptyLogLevel.INFO;
                                UtilsKt.log(adaptyLogLevel, new JSActionBridge$handleRpc$1(str12));
                                return;
                            }
                            adaptyLogLevel = AdaptyLogLevel.VERBOSE;
                            UtilsKt.log(adaptyLogLevel, new JSActionBridge$handleRpc$1(str12));
                            return;
                        }
                        if (hashCode == 3641990) {
                            if (lowerCase.equals("warn")) {
                                adaptyLogLevel = AdaptyLogLevel.WARN;
                                UtilsKt.log(adaptyLogLevel, new JSActionBridge$handleRpc$1(str12));
                                return;
                            } else {
                                adaptyLogLevel = AdaptyLogLevel.VERBOSE;
                                UtilsKt.log(adaptyLogLevel, new JSActionBridge$handleRpc$1(str12));
                                return;
                            }
                        }
                        if (hashCode == 96784904 && lowerCase.equals("error")) {
                            adaptyLogLevel = AdaptyLogLevel.ERROR;
                            UtilsKt.log(adaptyLogLevel, new JSActionBridge$handleRpc$1(str12));
                            return;
                        }
                        adaptyLogLevel = AdaptyLogLevel.VERBOSE;
                        UtilsKt.log(adaptyLogLevel, new JSActionBridge$handleRpc$1(str12));
                        return;
                    }
                    break;
                case -1116301606:
                    if (str.equals("SDK.purchaseProduct")) {
                        Object obj20 = map3.get(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                        String str14 = obj20 instanceof String ? (String) obj20 : null;
                        if (str14 == null) {
                            return;
                        }
                        Object obj21 = map3.get("paywallId");
                        String str15 = obj21 instanceof String ? (String) obj21 : null;
                        Object obj22 = map3.get("__callback_id__");
                        this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$4(str14, str15, obj22 instanceof String ? (String) obj22 : null));
                        return;
                    }
                    break;
                case -960406258:
                    if (str.equals("SDK.webPurchaseProduct")) {
                        Object obj23 = map3.get(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                        String str16 = obj23 instanceof String ? (String) obj23 : null;
                        if (str16 == null) {
                            return;
                        }
                        Object obj24 = map3.get("paywallId");
                        String str17 = obj24 instanceof String ? (String) obj24 : null;
                        Object obj25 = map3.get("openIn");
                        String str18 = obj25 instanceof String ? (String) obj25 : null;
                        Object obj26 = map3.get("__callback_id__");
                        this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$5(str16, str17, str18, obj26 instanceof String ? (String) obj26 : null));
                        return;
                    }
                    break;
                case -119561999:
                    if (str.equals("SDK.openUrl")) {
                        Object obj27 = map3.get("url");
                        String str19 = obj27 instanceof String ? (String) obj27 : null;
                        if (str19 != null) {
                            stringId = new Message.JSCallback.OpenUrl.Source.Url(str19);
                        } else {
                            Object obj28 = map3.get("stringId");
                            String str20 = obj28 instanceof String ? (String) obj28 : null;
                            if (str20 == null) {
                                return;
                            } else {
                                stringId = new Message.JSCallback.OpenUrl.Source.StringId(str20);
                            }
                        }
                        Object obj29 = map3.get("openIn");
                        this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$2(stringId, obj29 instanceof String ? (String) obj29 : null));
                        return;
                    }
                    break;
                case -54915408:
                    if (str.equals("SDK.sendAnalyticsEvent")) {
                        Object obj30 = map3.get("name");
                        String str21 = obj30 instanceof String ? (String) obj30 : null;
                        if (str21 == null) {
                            return;
                        }
                        this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$14(str21, map3));
                        return;
                    }
                    break;
                case -10764492:
                    if (str.equals("SDK.changeFocus")) {
                        Object obj31 = map3.get("id");
                        this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$12(obj31 instanceof String ? (String) obj31 : null));
                        return;
                    }
                    break;
                case 453797229:
                    if (str.equals("SDK.showRequestPermission")) {
                        Object obj32 = map3.get(AdaptyUiEventListener.PERMISSION);
                        String str22 = obj32 instanceof String ? (String) obj32 : null;
                        Object obj33 = map3.get("customArgs");
                        Map map4 = obj33 instanceof Map ? (Map) obj33 : null;
                        if (map4 != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Map.Entry entry : map4.entrySet()) {
                                String str23 = (String) entry.getKey();
                                Object value = entry.getValue();
                                String str24 = value instanceof String ? (String) value : null;
                                Pair pair = str24 != null ? new Pair(str23, str24) : null;
                                if (pair != null) {
                                    arrayList2.add(pair);
                                }
                            }
                            map = AbstractC10949fW0.m29447t0(arrayList2);
                        } else {
                            map = null;
                        }
                        Object obj34 = map3.get("__callback_id__");
                        this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$18(str22, map, obj34 instanceof String ? (String) obj34 : null));
                        return;
                    }
                    break;
                case 951441490:
                    if (str.equals("SDK.moveScroll")) {
                        Object obj35 = map3.get("instanceId");
                        String str25 = obj35 instanceof String ? (String) obj35 : null;
                        if (str25 == null) {
                            return;
                        }
                        Object obj36 = map3.get("kind");
                        String str26 = obj36 instanceof String ? (String) obj36 : null;
                        if (str26 == null) {
                            return;
                        }
                        Object obj37 = map3.get("value");
                        String str27 = obj37 instanceof String ? (String) obj37 : null;
                        if (str27 == null) {
                            return;
                        }
                        this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$11(str25, str26, str27));
                        return;
                    }
                    break;
                case 1034593459:
                    if (str.equals("SDK.showAlertDialog")) {
                        Object obj38 = map3.get(C5126m4.i.f35925G0);
                        String str28 = obj38 instanceof String ? (String) obj38 : null;
                        Object obj39 = map3.get("message");
                        String str29 = obj39 instanceof String ? (String) obj39 : null;
                        Object obj40 = map3.get("actions");
                        List list3 = obj40 instanceof List ? (List) obj40 : null;
                        if (list3 != null) {
                            r6 = new ArrayList();
                            for (Object obj41 : list3) {
                                Map map5 = obj41 instanceof Map ? (Map) obj41 : null;
                                if (map5 == null) {
                                    alertAction = null;
                                } else {
                                    Object obj42 = map5.get(C5126m4.i.f35925G0);
                                    String str30 = obj42 instanceof String ? (String) obj42 : null;
                                    Object obj43 = map5.get("style");
                                    String str31 = obj43 instanceof String ? (String) obj43 : null;
                                    Message.JSCallback.ShowAlertDialog.AlertAction.Style style = AbstractC10379bz0.m10859k(str31, "destructive") ? Message.JSCallback.ShowAlertDialog.AlertAction.Style.DESTRUCTIVE : AbstractC10379bz0.m10859k(str31, "cancel") ? Message.JSCallback.ShowAlertDialog.AlertAction.Style.CANCEL : Message.JSCallback.ShowAlertDialog.AlertAction.Style.DEFAULT;
                                    Object obj44 = map5.get("actionId");
                                    String str32 = obj44 instanceof String ? (String) obj44 : null;
                                    if (str32 == null) {
                                        str32 = str30;
                                    }
                                    alertAction = new Message.JSCallback.ShowAlertDialog.AlertAction(str30, style, str32);
                                }
                                if (alertAction != null) {
                                    r6.add(alertAction);
                                }
                            }
                        } else {
                            r6 = C12994s00.f56619a;
                        }
                        Object obj45 = map3.get("__callback_id__");
                        this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$17(str28, str29, r6, obj45 instanceof String ? (String) obj45 : null));
                        return;
                    }
                    break;
                case 1261091088:
                    if (str.equals("SDK.showAppRate")) {
                        this.actionHandlerSubject.execute(JSActionBridge$handleRpc$16.INSTANCE);
                        return;
                    }
                    break;
                case 1376093176:
                    if (str.equals("SDK.restorePurchases")) {
                        Object obj46 = map3.get("__callback_id__");
                        this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$6(obj46 instanceof String ? (String) obj46 : null));
                        return;
                    }
                    break;
                case 1521707744:
                    if (str.equals("SDK.onSelectProduct")) {
                        Object obj47 = map3.get(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                        String str33 = obj47 instanceof String ? (String) obj47 : null;
                        if (str33 == null) {
                            return;
                        }
                        Object obj48 = map3.get("paywallId");
                        this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$8(str33, obj48 instanceof String ? (String) obj48 : null));
                        return;
                    }
                    break;
                case 1824247984:
                    if (str.equals("SDK.closeScreen")) {
                        Object obj49 = map3.get("navigatorId");
                        String str34 = obj49 instanceof String ? (String) obj49 : null;
                        String str35 = str34 == null ? BuildConfig.FLAVOR : str34;
                        Object obj50 = map3.get("transitionId");
                        String str36 = obj50 instanceof String ? (String) obj50 : null;
                        if (str36 == null) {
                            str36 = "on_disappear";
                        }
                        this.actionHandlerSubject.execute(new JSActionBridge$handleRpc$10(str35, str36));
                        return;
                    }
                    break;
            }
            UtilsKt.log(AdaptyLogLevel.WARN, new JSActionBridge$handleRpc$19(str));
            if (str2 != null) {
                onResult.invoke(str2, null, "method '" + str + "' not found");
            }
        } catch (Exception e) {
            UtilsKt.log(AdaptyLogLevel.WARN, new JSActionBridge$handleRpc$21(jsonString, e));
        }
    }

    public final void onJsError(String message) {
        AbstractC10379bz0.m10865q(message, "message");
        this.actionHandlerSubject.execute(new JSActionBridge$onJsError$1(message));
    }

    public final void reset() {
        this.actionHandlerSubject.reset();
    }

    public final void setActionHandler(ActionHandler actionHandler) {
        this.actionHandlerSubject.setHandler(actionHandler);
    }
}
