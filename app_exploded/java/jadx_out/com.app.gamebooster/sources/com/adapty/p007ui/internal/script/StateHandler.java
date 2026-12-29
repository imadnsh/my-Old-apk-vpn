package com.adapty.p007ui.internal.script;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.utils.Scope;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.ironsource.C5115lf;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.InterfaceC13254te0;
import p000.InterfaceC1537XB;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fH¦@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0007J)\u0010\u000f\u001a\u00020\u00052\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH¦@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H¦@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0007J-\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001a\u001a\u00020\u0019H¦@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJA\u0010!\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\b2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u0019H¦@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u001b\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b$\u0010\u000bJ\u001b\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b&\u0010\u000bJ1\u0010)\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\b2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH¦@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J1\u0010+\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\b2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH¦@ø\u0001\u0000¢\u0006\u0004\b+\u0010*J1\u0010,\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\b2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH¦@ø\u0001\u0000¢\u0006\u0004\b,\u0010*J1\u0010-\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\b2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH¦@ø\u0001\u0000¢\u0006\u0004\b-\u0010*J#\u00100\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b2\u0010\u000bJ\u0019\u00105\u001a\u00020\u00052\b\u00104\u001a\u0004\u0018\u000103H&¢\u0006\u0004\b5\u00106R\u001e\u0010;\u001a\u0004\u0018\u00010\u00018&@&X¦\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010<8&@&X¦\u000e¢\u0006\f\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006B"}, m32050d2 = {"Lcom/adapty/ui/internal/script/StateHandler;", "", "Lcom/adapty/ui/internal/script/StateAccessor;", "observeState", "(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;", "LTi2;", "reset", "(LyF;)Ljava/lang/Object;", "", "script", "loadScript", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "", "collectStateSnapshot", "snapshot", "applyStateSnapshot", "(Ljava/util/Map;LyF;)Ljava/lang/Object;", "", "suppressed", "setActionsSuppressed", "(ZLyF;)Ljava/lang/Object;", "refreshState", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "binding", "value", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "screen", "setValue", "(Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/lang/Object;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;", "func", "params", "Lcom/adapty/ui/internal/utils/Scope;", "scope", "executeAction", "(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/internal/utils/Scope;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;", "timerId", "invokeTimerCallback", "eventJson", "sendSDKEvent", "callbackId", C5115lf.f35640n, "invokePurchaseCallback", "(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;", "invokeRestoreCallback", "invokeAlertCallback", "invokePermissionCallback", "sdkEnvJson", "sdkProductsJson", "injectSDKGlobals", "(Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;", "updateSDKProducts", "Lcom/adapty/ui/internal/script/ActionHandler;", "handler", "setActionHandler", "(Lcom/adapty/ui/internal/script/ActionHandler;)V", "getStateOwner", "()Ljava/lang/Object;", "setStateOwner", "(Ljava/lang/Object;)V", "stateOwner", "Lkotlin/Function0;", "getOnStateRefreshed", "()Lte0;", "setOnStateRefreshed", "(Lte0;)V", "onStateRefreshed", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface StateHandler {
    Object applyStateSnapshot(Map<String, ? extends Object> map, InterfaceC8489yF interfaceC8489yF);

    Object collectStateSnapshot(InterfaceC8489yF interfaceC8489yF);

    Object executeAction(String str, Map<String, ? extends Object> map, Scope scope, NavigationEntry navigationEntry, InterfaceC8489yF interfaceC8489yF);

    InterfaceC13254te0 getOnStateRefreshed();

    Object getStateOwner();

    Object injectSDKGlobals(String str, String str2, InterfaceC8489yF interfaceC8489yF);

    Object invokeAlertCallback(String str, Map<String, ? extends Object> map, InterfaceC8489yF interfaceC8489yF);

    Object invokePermissionCallback(String str, Map<String, ? extends Object> map, InterfaceC8489yF interfaceC8489yF);

    Object invokePurchaseCallback(String str, Map<String, ? extends Object> map, InterfaceC8489yF interfaceC8489yF);

    Object invokeRestoreCallback(String str, Map<String, ? extends Object> map, InterfaceC8489yF interfaceC8489yF);

    Object invokeTimerCallback(String str, InterfaceC8489yF interfaceC8489yF);

    Object loadScript(String str, InterfaceC8489yF interfaceC8489yF);

    StateAccessor observeState(InterfaceC1537XB interfaceC1537XB, int i);

    Object refreshState(InterfaceC8489yF interfaceC8489yF);

    Object reset(InterfaceC8489yF interfaceC8489yF);

    Object sendSDKEvent(String str, InterfaceC8489yF interfaceC8489yF);

    void setActionHandler(ActionHandler handler);

    Object setActionsSuppressed(boolean z, InterfaceC8489yF interfaceC8489yF);

    void setOnStateRefreshed(InterfaceC13254te0 interfaceC13254te0);

    void setStateOwner(Object obj);

    Object setValue(TwoWayBinding twoWayBinding, Object obj, NavigationEntry navigationEntry, InterfaceC8489yF interfaceC8489yF);

    Object updateSDKProducts(String str, InterfaceC8489yF interfaceC8489yF);
}
