package com.adapty.p007ui.internal.script;

import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.store.Message;
import com.ironsource.C5126m4;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b`\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0013\u0010\u000bJ\u000f\u0010\u0014\u001a\u00020\u0006H&¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u0004H&¢\u0006\u0004\b\u001e\u0010\u0017J'\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H&¢\u0006\u0004\b\"\u0010\u0010J5\u0010(\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010&\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b+\u0010\u000bJ-\u0010/\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00042\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010-H&¢\u0006\u0004\b/\u00100J'\u00103\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u00042\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000401H&¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H&¢\u0006\u0004\b5\u0010\u0015J;\u0010:\u001a\u00020\u00062\b\u00106\u001a\u0004\u0018\u00010\u00042\b\u00107\u001a\u0004\u0018\u00010\u00042\f\u00109\u001a\b\u0012\u0004\u0012\u000208012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b:\u0010;J9\u0010>\u001a\u00020\u00062\b\u0010<\u001a\u0004\u0018\u00010\u00042\u0014\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010-2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u0004H&¢\u0006\u0004\b@\u0010\u000b¨\u0006A"}, m32050d2 = {"Lcom/adapty/ui/internal/script/ActionHandler;", "", "Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;", "source", "", "openIn", "LTi2;", "onOpenUrl", "(Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;Ljava/lang/String;)V", "userCustomId", "onUserCustomAction", "(Ljava/lang/String;)V", InAppPurchaseMetaData.KEY_PRODUCT_ID, "paywallId", "callbackId", "onPurchaseProduct", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onWebPurchaseProduct", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onRestorePurchases", "onCloseAll", "()V", "onSelectProduct", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "navEntry", "onOpenScreen", "(Lcom/adapty/ui/internal/ui/NavigationEntry;)V", "navigatorId", "transitionId", "onCloseScreen", "instanceId", "kind", "value", "onMoveScroll", "timerId", "", "endAtMs", "durationSeconds", "behavior", "onSetTimer", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "focusId", "onChangeFocus", "name", "", "params", "onSendAnalyticsEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "", "eventIds", "onSendEvents", "(Ljava/lang/String;Ljava/util/List;)V", "onShowAppRate", C5126m4.i.f35925G0, "message", "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;", "actions", "onShowAlertDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", AdaptyUiEventListener.PERMISSION, "customArgs", "onShowRequestPermission", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "onJsError", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface ActionHandler {

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class DefaultImpls {
        public static /* synthetic */ void onCloseScreen$default(ActionHandler actionHandler, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCloseScreen");
            }
            if ((i & 1) != 0) {
                str = BuildConfig.FLAVOR;
            }
            if ((i & 2) != 0) {
                str2 = "on_disappear";
            }
            actionHandler.onCloseScreen(str, str2);
        }
    }

    void onChangeFocus(String focusId);

    void onCloseAll();

    void onCloseScreen(String navigatorId, String transitionId);

    void onJsError(String message);

    void onMoveScroll(String instanceId, String kind, String value);

    void onOpenScreen(NavigationEntry navEntry);

    void onOpenUrl(Message.JSCallback.OpenUrl.Source source, String openIn);

    void onPurchaseProduct(String productId, String paywallId, String callbackId);

    void onRestorePurchases(String callbackId);

    void onSelectProduct(String productId, String paywallId);

    void onSendAnalyticsEvent(String name, Map<String, ? extends Object> params);

    void onSendEvents(String instanceId, List<String> eventIds);

    void onSetTimer(String timerId, Long endAtMs, Long durationSeconds, String behavior);

    void onShowAlertDialog(String title, String message, List<Message.JSCallback.ShowAlertDialog.AlertAction> actions, String callbackId);

    void onShowAppRate();

    void onShowRequestPermission(String permission, Map<String, String> customArgs, String callbackId);

    void onUserCustomAction(String userCustomId);

    void onWebPurchaseProduct(String productId, String paywallId, String openIn, String callbackId);
}
