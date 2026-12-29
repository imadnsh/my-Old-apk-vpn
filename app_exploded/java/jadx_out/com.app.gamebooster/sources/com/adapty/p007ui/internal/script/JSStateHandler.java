package com.adapty.p007ui.internal.script;

import com.adapty.p007ui.internal.utils.Scope;
import com.ironsource.C5115lf;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC11621je0;
import p000.AbstractC8207tz;
import p000.C6548fC;
import p000.C9696Ti0;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC13254te0;
import p000.InterfaceC1537XB;
import p000.InterfaceC8489yF;
import p000.Ti2;
import p000.V31;

@Metadata(m32049d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 o2\u00020\u0001:\u0002opB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\rJ)\u0010\u0013\u001a\u00020\u000b2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\rJA\u0010#\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000f2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0096@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J-\u0010(\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\u00102\u0006\u0010\"\u001a\u00020!H\u0096@ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0004\b+\u0010\u001bJ\u001b\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0004\b-\u0010\u001bJ1\u00100\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000f2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b0\u00101J1\u00102\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000f2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b2\u00101J1\u00103\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000f2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b3\u00101J1\u00104\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000f2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b4\u00101J#\u00107\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0004\b7\u00108J\u001b\u00109\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0004\b9\u0010\u001bJ\u0019\u0010<\u001a\u00020\u000b2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J\u001f\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100?2\u0006\u0010>\u001a\u00020\u000fH\u0002¢\u0006\u0004\b@\u0010AJ!\u0010E\u001a\u00020\u00152\f\u0010D\u001a\b\u0012\u0004\u0012\u00020C0BH\u0082@ø\u0001\u0000¢\u0006\u0004\bE\u0010FJ7\u0010G\u001a\u00020\u000b2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020C0B2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0082@ø\u0001\u0000¢\u0006\u0004\bG\u0010HJ+\u0010J\u001a\u00020\u000b2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020C0B2\b\u0010'\u001a\u0004\u0018\u00010\u0010H\u0082@ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJ-\u0010M\u001a\u0004\u0018\u00010\u00102\b\u0010'\u001a\u0004\u0018\u00010\u00102\u0006\u0010L\u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\bM\u0010NJ!\u0010O\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u000f2\b\u0010'\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\bO\u0010PJ\u0013\u0010Q\u001a\u00020\u000bH\u0082@ø\u0001\u0000¢\u0006\u0004\bQ\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010RR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010SR\u0018\u0010U\u001a\u00060TR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR*\u0010X\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010W8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R(\u0010_\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100?0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R8\u0010d\u001a&\u0012\f\u0012\n b*\u0004\u0018\u00010\u000f0\u000f b*\u0012\u0012\f\u0012\n b*\u0004\u0018\u00010\u000f0\u000f\u0018\u00010c0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR \u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010`R\u001e\u0010h\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR(\u0010n\u001a\u0004\u0018\u00010\u00102\b\u0010'\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bj\u0010k\"\u0004\bl\u0010m\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006q"}, m32050d2 = {"Lcom/adapty/ui/internal/script/JSStateHandler;", "Lcom/adapty/ui/internal/script/StateHandler;", "Lcom/adapty/ui/internal/script/JSStateMachine;", "stateMachine", "LTi0;", "gson", "<init>", "(Lcom/adapty/ui/internal/script/JSStateMachine;LTi0;)V", "Lcom/adapty/ui/internal/script/StateAccessor;", "observeState", "(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;", "LTi2;", "reset", "(LyF;)Ljava/lang/Object;", "", "", "", "collectStateSnapshot", "snapshot", "applyStateSnapshot", "(Ljava/util/Map;LyF;)Ljava/lang/Object;", "", "suppressed", "setActionsSuppressed", "(ZLyF;)Ljava/lang/Object;", "script", "loadScript", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "refreshState", "func", "params", "Lcom/adapty/ui/internal/utils/Scope;", "scope", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "screen", "executeAction", "(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/internal/utils/Scope;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "binding", "value", "setValue", "(Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/lang/Object;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;", "timerId", "invokeTimerCallback", "eventJson", "sendSDKEvent", "callbackId", C5115lf.f35640n, "invokePurchaseCallback", "(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;", "invokeRestoreCallback", "invokeAlertCallback", "invokePermissionCallback", "sdkEnvJson", "sdkProductsJson", "injectSDKGlobals", "(Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;", "updateSDKProducts", "Lcom/adapty/ui/internal/script/ActionHandler;", "handler", "setActionHandler", "(Lcom/adapty/ui/internal/script/ActionHandler;)V", "key", "LV31;", "cell", "(Ljava/lang/String;)LV31;", "", "Lcom/adapty/ui/internal/script/PathComponent;", "setterPath", "checkSetterExists", "(Ljava/util/List;LyF;)Ljava/lang/Object;", "callSetter", "(Ljava/util/List;Ljava/util/Map;LyF;)Ljava/lang/Object;", "fullPath", "setValueDirectly", "(Ljava/util/List;Ljava/lang/Object;LyF;)Ljava/lang/Object;", "converter", "applyReverseConverter", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "setStaticValue", "(Ljava/lang/String;Ljava/lang/Object;)V", "refreshStateCache", "Lcom/adapty/ui/internal/script/JSStateMachine;", "LTi0;", "Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;", "stateAccessor", "Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;", "Lkotlin/Function0;", "onStateRefreshed", "Lte0;", "getOnStateRefreshed", "()Lte0;", "setOnStateRefreshed", "(Lte0;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "stateCells", "Ljava/util/concurrent/ConcurrentHashMap;", "", "kotlin.jvm.PlatformType", "", "staticKeys", "Ljava/util/Set;", "setterExistsCache", "Ljava/lang/ref/WeakReference;", "stateOwnerRef", "Ljava/lang/ref/WeakReference;", "getStateOwner", "()Ljava/lang/Object;", "setStateOwner", "(Ljava/lang/Object;)V", "stateOwner", "Companion", "JSStateAccessor", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSStateHandler implements StateHandler {
    private final C9696Ti0 gson;
    private InterfaceC13254te0 onStateRefreshed;
    private final ConcurrentHashMap<String, Boolean> setterExistsCache;
    private final JSStateAccessor stateAccessor;
    private final ConcurrentHashMap<String, V31> stateCells;
    private final JSStateMachine stateMachine;
    private WeakReference<Object> stateOwnerRef;
    private final Set<String> staticKeys;
    private static final String COLLECT_STATE_SCRIPT = "(function() {\n    var result = {};\n    var g = (typeof globalThis !== 'undefined') ? globalThis : this;\n    var skip = (typeof __adapty_baseline_keys__ !== 'undefined')\n        ? __adapty_baseline_keys__\n        : {'SDK':1,'console':1,'undefined':1,'NaN':1,'Infinity':1,\n           'window':1,'self':1,'globalThis':1,'document':1,\n           'navigator':1,'location':1,'history':1,'screen':1,\n           'postToHost':1,'log':1};\n    skip['SDKEnv'] = 1;\n    skip['SDKProducts'] = 1;\n    function collect(obj, name) {\n        result[name] = {};\n        var keys = Object.keys(obj);\n        for (var j = 0; j < keys.length; j++) {\n            try {\n                var v = obj[keys[j]];\n                if (typeof v !== 'function' && v !== g) {\n                    result[name][keys[j]] = v;\n                }\n            } catch(e) {}\n        }\n    }\n    var names = Object.getOwnPropertyNames(g);\n    for (var i = 0; i < names.length; i++) {\n        var key = names[i];\n        if (skip[key]) continue;\n        try {\n            var val_ = g[key];\n            if (val_ === null || val_ === undefined || val_ === g) continue;\n            if (typeof val_ === 'function') continue;\n            if (typeof val_ === 'object' && !Array.isArray(val_)) {\n                collect(val_, key);\n            } else {\n                result[key] = val_;\n            }\n        } catch(e) {}\n    }\n    try { if (typeof Legacy !== 'undefined' && !result['Legacy']) collect(Legacy, 'Legacy'); } catch(e) {}\n    return result;\n})()";

    @Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "()V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.internal.script.JSStateHandler$1 */
    public static final class C22191 extends EI0 implements InterfaceC13254te0 {
        public C22191() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public /* bridge */ /* synthetic */ Object invoke() {
            m36466invoke();
            return Ti2.f14964a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m36466invoke() {
            JSStateHandler.this.stateOwnerRef = null;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096\u0002¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;", "Lcom/adapty/ui/internal/script/StateAccessor;", "(Lcom/adapty/ui/internal/script/JSStateHandler;)V", "get", "", "key", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public final class JSStateAccessor implements StateAccessor {
        public JSStateAccessor() {
        }

        @Override // com.adapty.p007ui.internal.script.StateAccessor
        public Object get(String key) {
            String value;
            AbstractC10379bz0.m10865q(key, "key");
            List<PathComponent> parsePath = JSPathUtils.INSTANCE.parsePath(key);
            PathComponent pathComponent = (PathComponent) AbstractC8207tz.m34797S0(parsePath);
            if (pathComponent == null || (value = pathComponent.getValue()) == null) {
                return null;
            }
            Object value2 = JSStateHandler.this.cell(value).getValue();
            for (PathComponent pathComponent2 : AbstractC8207tz.m34792N0(parsePath)) {
                Map map = value2 instanceof Map ? (Map) value2 : null;
                value2 = map != null ? map.get(pathComponent2.getValue()) : null;
                if (value2 == null) {
                    break;
                }
            }
            return value2;
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Scope.values().length];
            try {
                iArr[Scope.Global.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Scope.Screen.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public JSStateHandler(JSStateMachine jSStateMachine, C9696Ti0 c9696Ti0) {
        AbstractC10379bz0.m10865q(jSStateMachine, "stateMachine");
        AbstractC10379bz0.m10865q(c9696Ti0, "gson");
        this.stateMachine = jSStateMachine;
        this.gson = c9696Ti0;
        this.stateAccessor = new JSStateAccessor();
        this.stateCells = new ConcurrentHashMap<>();
        this.staticKeys = ConcurrentHashMap.newKeySet();
        this.setterExistsCache = new ConcurrentHashMap<>();
        jSStateMachine.setOnEngineStateLost(new C22191());
    }

    private final Object applyReverseConverter(Object value, String converter, Object params) {
        if (!AbstractC10379bz0.m10859k(converter, "is_equal")) {
            return value;
        }
        if (params instanceof Map) {
            return ((Map) params).get(AbstractC10379bz0.m10859k(value, Boolean.TRUE) ? "value" : "false_value");
        }
        if (AbstractC10379bz0.m10859k(value, Boolean.TRUE)) {
            return params;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
    
        if (r6.refreshStateCache(r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object callSetter(java.util.List<com.adapty.p007ui.internal.script.PathComponent> r6, java.util.Map<java.lang.String, ? extends java.lang.Object> r7, p000.InterfaceC8489yF r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.adapty.p007ui.internal.script.JSStateHandler$callSetter$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.ui.internal.script.JSStateHandler$callSetter$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$callSetter$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$callSetter$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$callSetter$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r8)
            goto L68
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r6 = (com.adapty.p007ui.internal.script.JSStateHandler) r6
            p000.AbstractC13426uh0.m34954S(r8)
            goto L5c
        L3a:
            p000.AbstractC13426uh0.m34954S(r8)
            Ti0 r8 = r5.gson
            java.lang.String r7 = r8.m7080j(r7)
            com.adapty.ui.internal.script.JSPathUtils r8 = com.adapty.p007ui.internal.script.JSPathUtils.INSTANCE
            java.lang.String r2 = "paramsJson"
            p000.AbstractC10379bz0.m10864p(r7, r2)
            java.lang.String r6 = r8.generateCallScript(r6, r7)
            com.adapty.ui.internal.script.JSStateMachine r7 = r5.stateMachine
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r7.executeScript(r6, r0)
            if (r6 != r1) goto L5b
            goto L67
        L5b:
            r6 = r5
        L5c:
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.refreshStateCache(r0)
            if (r6 != r1) goto L68
        L67:
            return r1
        L68:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.callSetter(java.util.List, java.util.Map, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V31 cell(String key) {
        V31 putIfAbsent;
        ConcurrentHashMap<String, V31> concurrentHashMap = this.stateCells;
        V31 v31 = concurrentHashMap.get(key);
        if (v31 == null && (putIfAbsent = concurrentHashMap.putIfAbsent(key, (v31 = AbstractC11621je0.m31648I(null)))) != null) {
            v31 = putIfAbsent;
        }
        return v31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkSetterExists(java.util.List<com.adapty.p007ui.internal.script.PathComponent> r11, p000.InterfaceC8489yF r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.adapty.p007ui.internal.script.JSStateHandler$checkSetterExists$1
            if (r0 == 0) goto L13
            r0 = r12
            com.adapty.ui.internal.script.JSStateHandler$checkSetterExists$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$checkSetterExists$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$checkSetterExists$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$checkSetterExists$1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r11 = r0.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r0 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r0 = (com.adapty.p007ui.internal.script.JSStateHandler) r0
            p000.AbstractC13426uh0.m34954S(r12)
            goto L67
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            p000.AbstractC13426uh0.m34954S(r12)
            r4 = r11
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            com.adapty.ui.internal.script.JSStateHandler$checkSetterExists$cacheKey$1 r8 = com.adapty.p007ui.internal.script.JSStateHandler$checkSetterExists$cacheKey$1.INSTANCE
            r9 = 30
            java.lang.String r5 = "."
            r6 = 0
            r7 = 0
            java.lang.String r12 = p000.AbstractC8207tz.m34802X0(r4, r5, r6, r7, r8, r9)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r2 = r10.setterExistsCache
            java.lang.Object r2 = r2.get(r12)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 == 0) goto L54
            return r2
        L54:
            com.adapty.ui.internal.script.JSStateMachine r2 = r10.stateMachine
            r0.L$0 = r10
            r0.L$1 = r12
            r0.label = r3
            java.lang.Object r11 = r2.hasFunction(r11, r0)
            if (r11 != r1) goto L63
            return r1
        L63:
            r0 = r12
            r12 = r11
            r11 = r0
            r0 = r10
        L67:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            r12.booleanValue()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r0 = r0.setterExistsCache
            r0.put(r11, r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.checkSetterExists(java.util.List, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:44|45))(3:46|47|(1:49)(1:50))|12|(1:14)(1:43)|(1:16)(9:18|(2:21|19)|22|23|(4:26|(3:31|32|33)|34|24)|37|38|(1:40)|42)))|55|6|7|(0)(0)|12|(0)(0)|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0030, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d7, code lost:
    
        throw r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x002d, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cc, code lost:
    
        com.adapty.p007ui.internal.utils.UtilsKt.log(com.adapty.utils.AdaptyLogLevel.ERROR, new com.adapty.p007ui.internal.script.JSStateHandler$refreshStateCache$4(r8));
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0053 A[Catch: Exception -> 0x002d, CancellationException -> 0x0030, TryCatch #2 {CancellationException -> 0x0030, Exception -> 0x002d, blocks: (B:11:0x0029, B:12:0x004e, B:14:0x0053, B:18:0x005a, B:19:0x006b, B:21:0x0071, B:23:0x008e, B:24:0x0098, B:26:0x009e, B:29:0x00b6, B:32:0x00be, B:38:0x00c2, B:40:0x00c8, B:47:0x003e), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005a A[Catch: Exception -> 0x002d, CancellationException -> 0x0030, TryCatch #2 {CancellationException -> 0x0030, Exception -> 0x002d, blocks: (B:11:0x0029, B:12:0x004e, B:14:0x0053, B:18:0x005a, B:19:0x006b, B:21:0x0071, B:23:0x008e, B:24:0x0098, B:26:0x009e, B:29:0x00b6, B:32:0x00be, B:38:0x00c2, B:40:0x00c8, B:47:0x003e), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshStateCache(p000.InterfaceC8489yF r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.adapty.p007ui.internal.script.JSStateHandler$refreshStateCache$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.ui.internal.script.JSStateHandler$refreshStateCache$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$refreshStateCache$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$refreshStateCache$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$refreshStateCache$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r0 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r0 = (com.adapty.p007ui.internal.script.JSStateHandler) r0
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            goto L4e
        L2d:
            r8 = move-exception
            goto Lcc
        L30:
            r8 = move-exception
            goto Ld7
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3b:
            p000.AbstractC13426uh0.m34954S(r8)
            com.adapty.ui.internal.script.JSStateMachine r8 = r7.stateMachine     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            java.lang.String r2 = com.adapty.p007ui.internal.script.JSStateHandler.COLLECT_STATE_SCRIPT     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            r0.L$0 = r7     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            r0.label = r4     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            java.lang.Object r8 = r8.getValue(r2, r0)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            if (r8 != r1) goto L4d
            return r1
        L4d:
            r0 = r7
        L4e:
            boolean r1 = r8 instanceof java.util.Map     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            r2 = 0
            if (r1 == 0) goto L56
            java.util.Map r8 = (java.util.Map) r8     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            goto L57
        L56:
            r8 = r2
        L57:
            if (r8 != 0) goto L5a
            return r3
        L5a:
            java.util.HashSet r1 = new java.util.HashSet     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            int r4 = r8.size()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            r1.<init>(r4)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            java.util.Set r8 = r8.entrySet()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
        L6b:
            boolean r4 = r8.hasNext()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            if (r4 == 0) goto L8e
            java.lang.Object r4 = r8.next()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            java.lang.Object r5 = r4.getKey()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            r1.add(r5)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            V31 r5 = r0.cell(r5)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            r5.setValue(r4)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            goto L6b
        L8e:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, V31> r8 = r0.stateCells     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            java.util.Set r8 = r8.entrySet()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
        L98:
            boolean r4 = r8.hasNext()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            if (r4 == 0) goto Lc2
            java.lang.Object r4 = r8.next()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            java.lang.Object r5 = r4.getKey()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            V31 r4 = (p000.V31) r4     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            boolean r6 = r1.contains(r5)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            if (r6 != 0) goto L98
            java.util.Set<java.lang.String> r6 = r0.staticKeys     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            boolean r5 = r6.contains(r5)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            if (r5 != 0) goto L98
            r4.setValue(r2)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            goto L98
        Lc2:
            te0 r8 = r0.getOnStateRefreshed()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            if (r8 == 0) goto Ld6
            r8.invoke()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L30
            goto Ld6
        Lcc:
            com.adapty.utils.AdaptyLogLevel r0 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateHandler$refreshStateCache$4 r1 = new com.adapty.ui.internal.script.JSStateHandler$refreshStateCache$4
            r1.<init>(r8)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r0, r1)
        Ld6:
            return r3
        Ld7:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.refreshStateCache(yF):java.lang.Object");
    }

    private final void setStaticValue(String key, Object value) {
        this.staticKeys.add(key);
        cell(key).setValue(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
    
        if (r6.refreshStateCache(r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setValueDirectly(java.util.List<com.adapty.p007ui.internal.script.PathComponent> r6, java.lang.Object r7, p000.InterfaceC8489yF r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.adapty.p007ui.internal.script.JSStateHandler$setValueDirectly$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.ui.internal.script.JSStateHandler$setValueDirectly$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$setValueDirectly$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$setValueDirectly$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$setValueDirectly$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r8)
            goto L68
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r6 = (com.adapty.p007ui.internal.script.JSStateHandler) r6
            p000.AbstractC13426uh0.m34954S(r8)
            goto L5c
        L3a:
            p000.AbstractC13426uh0.m34954S(r8)
            Ti0 r8 = r5.gson
            java.lang.String r7 = r8.m7080j(r7)
            com.adapty.ui.internal.script.JSPathUtils r8 = com.adapty.p007ui.internal.script.JSPathUtils.INSTANCE
            java.lang.String r2 = "valueJson"
            p000.AbstractC10379bz0.m10864p(r7, r2)
            java.lang.String r6 = r8.generateSetValueScript(r6, r7)
            com.adapty.ui.internal.script.JSStateMachine r7 = r5.stateMachine
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r7.executeScript(r6, r0)
            if (r6 != r1) goto L5b
            goto L67
        L5b:
            r6 = r5
        L5c:
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.refreshStateCache(r0)
            if (r6 != r1) goto L68
        L67:
            return r1
        L68:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.setValueDirectly(java.util.List, java.lang.Object, yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
    
        if (r6.refreshStateCache(r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.adapty.p007ui.internal.script.StateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object applyStateSnapshot(java.util.Map<java.lang.String, ? extends java.lang.Object> r6, p000.InterfaceC8489yF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.adapty.p007ui.internal.script.JSStateHandler$applyStateSnapshot$1
            if (r0 == 0) goto L13
            r0 = r7
            com.adapty.ui.internal.script.JSStateHandler$applyStateSnapshot$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$applyStateSnapshot$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$applyStateSnapshot$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$applyStateSnapshot$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r7)
            goto L74
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r6 = (com.adapty.p007ui.internal.script.JSStateHandler) r6
            p000.AbstractC13426uh0.m34954S(r7)
            goto L68
        L3a:
            p000.AbstractC13426uh0.m34954S(r7)
            Ti0 r7 = r5.gson
            java.lang.String r6 = r7.m7080j(r6)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "\n            (function(saved) {\n                var g = (typeof globalThis !== 'undefined') ? globalThis : this;\n                function mergeInto(target, source) {\n                    for (var p in source) {\n                        if (Object.prototype.hasOwnProperty.call(source, p)) target[p] = source[p];\n                    }\n                }\n                for (var key in saved) {\n                    if (!Object.prototype.hasOwnProperty.call(saved, key)) continue;\n                    var v = saved[key];\n                    if (key === 'Legacy') {\n                        try {\n                            if (typeof Legacy !== 'undefined' && v !== null && typeof v === 'object' && !Array.isArray(v)) {\n                                mergeInto(Legacy, v);\n                                continue;\n                            }\n                        } catch (e) {}\n                    }\n                    var cur = g[key];\n                    if (v !== null && typeof v === 'object' && !Array.isArray(v)\n                            && cur !== null && cur !== undefined && typeof cur === 'object' && !Array.isArray(cur)) {\n                        mergeInto(cur, v);\n                    } else {\n                        g[key] = v;\n                    }\n                }\n            })("
            r7.<init>(r2)
            r7.append(r6)
            java.lang.String r6 = ")\n        "
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r6 = p000.AbstractC13977y12.m35973e0(r6)
            com.adapty.ui.internal.script.JSStateMachine r7 = r5.stateMachine
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r7.executeScript(r6, r0)
            if (r6 != r1) goto L67
            goto L73
        L67:
            r6 = r5
        L68:
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.refreshStateCache(r0)
            if (r6 != r1) goto L74
        L73:
            return r1
        L74:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.applyStateSnapshot(java.util.Map, yF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.adapty.p007ui.internal.script.StateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object collectStateSnapshot(p000.InterfaceC8489yF r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.adapty.p007ui.internal.script.JSStateHandler$collectStateSnapshot$1
            if (r0 == 0) goto L13
            r0 = r5
            com.adapty.ui.internal.script.JSStateHandler$collectStateSnapshot$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$collectStateSnapshot$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$collectStateSnapshot$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$collectStateSnapshot$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r5)
            goto L3f
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r5)
            com.adapty.ui.internal.script.JSStateMachine r5 = r4.stateMachine
            java.lang.String r2 = com.adapty.p007ui.internal.script.JSStateHandler.COLLECT_STATE_SCRIPT
            r0.label = r3
            java.lang.Object r5 = r5.getValue(r2, r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            boolean r0 = r5 instanceof java.util.Map
            r1 = 0
            if (r0 == 0) goto L47
            java.util.Map r5 = (java.util.Map) r5
            goto L48
        L47:
            r5 = r1
        L48:
            if (r5 != 0) goto L4b
            return r1
        L4b:
            java.util.Set r5 = r5.entrySet()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            r0 = 10
            int r0 = p000.AbstractC8272uz.m35021t0(r5, r0)
            int r0 = p000.AbstractC11112gW0.m29786e0(r0)
            r1 = 16
            if (r0 >= r1) goto L60
            r0 = r1
        L60:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>(r0)
            java.util.Iterator r5 = r5.iterator()
        L69:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L85
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.put(r2, r0)
            goto L69
        L85:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.collectStateSnapshot(yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00bc, code lost:
    
        if (r11.refreshStateCache(r0) != r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0095, code lost:
    
        if (r13.length() > 0) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.adapty.p007ui.internal.script.StateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object executeAction(java.lang.String r11, java.util.Map<java.lang.String, ? extends java.lang.Object> r12, com.adapty.p007ui.internal.utils.Scope r13, com.adapty.p007ui.internal.p008ui.NavigationEntry r14, p000.InterfaceC8489yF r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof com.adapty.p007ui.internal.script.JSStateHandler$executeAction$1
            if (r0 == 0) goto L13
            r0 = r15
            com.adapty.ui.internal.script.JSStateHandler$executeAction$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$executeAction$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$executeAction$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$executeAction$1
            r0.<init>(r10, r15)
        L18:
            java.lang.Object r15 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            p000.AbstractC13426uh0.m34954S(r15)
            goto Lbf
        L2c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L34:
            java.lang.Object r11 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r11 = (com.adapty.p007ui.internal.script.JSStateHandler) r11
            p000.AbstractC13426uh0.m34954S(r15)
            goto Lb4
        L3d:
            p000.AbstractC13426uh0.m34954S(r15)
            java.lang.String r15 = r14.getScreenInstanceId()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r6 = "instanceId"
            r2.<init>(r6, r15)
            java.lang.String r15 = r14.getScreenType()
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r7 = "type"
            r6.<init>(r7, r15)
            java.lang.String r15 = r14.getContextPath()
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "contextPath"
            r7.<init>(r8, r15)
            java.lang.String r15 = r14.getNavigatorId()
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r9 = "navigatorId"
            r8.<init>(r9, r15)
            kotlin.Pair[] r15 = new kotlin.Pair[]{r2, r6, r7, r8}
            java.util.Map r15 = p000.AbstractC10949fW0.m29437j0(r15)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r6 = "_screen"
            r2.<init>(r6, r15)
            java.util.Map r12 = p000.AbstractC10949fW0.m29442o0(r12, r2)
            int[] r15 = com.adapty.ui.internal.script.JSStateHandler.WhenMappings.$EnumSwitchMapping$0
            int r13 = r13.ordinal()
            r13 = r15[r13]
            if (r13 == r4) goto L98
            if (r13 != r3) goto L9a
            java.lang.String r13 = r14.getContextPath()
            if (r13 == 0) goto L98
            int r14 = r13.length()
            if (r14 <= 0) goto L98
            goto La0
        L98:
            r13 = r5
            goto La0
        L9a:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        La0:
            com.adapty.ui.internal.script.JSPathUtils r14 = com.adapty.p007ui.internal.script.JSPathUtils.INSTANCE
            java.util.List r11 = r14.buildPath(r13, r11)
            com.adapty.ui.internal.script.JSStateMachine r13 = r10.stateMachine
            r0.L$0 = r10
            r0.label = r4
            java.lang.Object r11 = r13.executeAction(r11, r12, r0)
            if (r11 != r1) goto Lb3
            goto Lbe
        Lb3:
            r11 = r10
        Lb4:
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r11 = r11.refreshStateCache(r0)
            if (r11 != r1) goto Lbf
        Lbe:
            return r1
        Lbf:
            Ti2 r11 = p000.Ti2.f14964a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.executeAction(java.lang.String, java.util.Map, com.adapty.ui.internal.utils.Scope, com.adapty.ui.internal.ui.NavigationEntry, yF):java.lang.Object");
    }

    @Override // com.adapty.p007ui.internal.script.StateHandler
    public InterfaceC13254te0 getOnStateRefreshed() {
        return this.onStateRefreshed;
    }

    @Override // com.adapty.p007ui.internal.script.StateHandler
    public Object getStateOwner() {
        WeakReference<Object> weakReference = this.stateOwnerRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.adapty.p007ui.internal.script.StateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object injectSDKGlobals(java.lang.String r5, java.lang.String r6, p000.InterfaceC8489yF r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.adapty.p007ui.internal.script.JSStateHandler$injectSDKGlobals$1
            if (r0 == 0) goto L13
            r0 = r7
            com.adapty.ui.internal.script.JSStateHandler$injectSDKGlobals$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$injectSDKGlobals$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$injectSDKGlobals$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$injectSDKGlobals$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r5 = r0.L$2
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r0 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r0 = (com.adapty.p007ui.internal.script.JSStateHandler) r0
            p000.AbstractC13426uh0.m34954S(r7)
            goto L51
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            p000.AbstractC13426uh0.m34954S(r7)
            com.adapty.ui.internal.script.JSStateMachine r7 = r4.stateMachine
            r0.L$0 = r4
            r0.L$1 = r5
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r7 = r7.injectSDKGlobals(r5, r6, r0)
            if (r7 != r1) goto L50
            return r1
        L50:
            r0 = r4
        L51:
            Ti0 r7 = r0.gson
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            java.lang.Object r5 = r7.m7074d(r5, r1)
            java.lang.String r7 = "SDKEnv"
            r0.setStaticValue(r7, r5)
            Ti0 r5 = r0.gson
            java.lang.Object r5 = r5.m7074d(r6, r1)
            java.lang.String r6 = "SDKProducts"
            r0.setStaticValue(r6, r5)
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.injectSDKGlobals(java.lang.String, java.lang.String, yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r6.refreshStateCache(r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.adapty.p007ui.internal.script.StateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invokeAlertCallback(java.lang.String r6, java.util.Map<java.lang.String, ? extends java.lang.Object> r7, p000.InterfaceC8489yF r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.adapty.p007ui.internal.script.JSStateHandler$invokeAlertCallback$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.ui.internal.script.JSStateHandler$invokeAlertCallback$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$invokeAlertCallback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$invokeAlertCallback$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$invokeAlertCallback$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r8)
            goto L57
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r6 = (com.adapty.p007ui.internal.script.JSStateHandler) r6
            p000.AbstractC13426uh0.m34954S(r8)
            goto L4b
        L3a:
            p000.AbstractC13426uh0.m34954S(r8)
            com.adapty.ui.internal.script.JSStateMachine r8 = r5.stateMachine
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r8.invokeAlertCallback(r6, r7, r0)
            if (r6 != r1) goto L4a
            goto L56
        L4a:
            r6 = r5
        L4b:
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.refreshStateCache(r0)
            if (r6 != r1) goto L57
        L56:
            return r1
        L57:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.invokeAlertCallback(java.lang.String, java.util.Map, yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r6.refreshStateCache(r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.adapty.p007ui.internal.script.StateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invokePermissionCallback(java.lang.String r6, java.util.Map<java.lang.String, ? extends java.lang.Object> r7, p000.InterfaceC8489yF r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.adapty.p007ui.internal.script.JSStateHandler$invokePermissionCallback$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.ui.internal.script.JSStateHandler$invokePermissionCallback$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$invokePermissionCallback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$invokePermissionCallback$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$invokePermissionCallback$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r8)
            goto L57
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r6 = (com.adapty.p007ui.internal.script.JSStateHandler) r6
            p000.AbstractC13426uh0.m34954S(r8)
            goto L4b
        L3a:
            p000.AbstractC13426uh0.m34954S(r8)
            com.adapty.ui.internal.script.JSStateMachine r8 = r5.stateMachine
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r8.invokePermissionCallback(r6, r7, r0)
            if (r6 != r1) goto L4a
            goto L56
        L4a:
            r6 = r5
        L4b:
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.refreshStateCache(r0)
            if (r6 != r1) goto L57
        L56:
            return r1
        L57:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.invokePermissionCallback(java.lang.String, java.util.Map, yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r6.refreshStateCache(r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.adapty.p007ui.internal.script.StateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invokePurchaseCallback(java.lang.String r6, java.util.Map<java.lang.String, ? extends java.lang.Object> r7, p000.InterfaceC8489yF r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.adapty.p007ui.internal.script.JSStateHandler$invokePurchaseCallback$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.ui.internal.script.JSStateHandler$invokePurchaseCallback$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$invokePurchaseCallback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$invokePurchaseCallback$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$invokePurchaseCallback$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r8)
            goto L57
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r6 = (com.adapty.p007ui.internal.script.JSStateHandler) r6
            p000.AbstractC13426uh0.m34954S(r8)
            goto L4b
        L3a:
            p000.AbstractC13426uh0.m34954S(r8)
            com.adapty.ui.internal.script.JSStateMachine r8 = r5.stateMachine
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r8.invokePurchaseCallback(r6, r7, r0)
            if (r6 != r1) goto L4a
            goto L56
        L4a:
            r6 = r5
        L4b:
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.refreshStateCache(r0)
            if (r6 != r1) goto L57
        L56:
            return r1
        L57:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.invokePurchaseCallback(java.lang.String, java.util.Map, yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r6.refreshStateCache(r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.adapty.p007ui.internal.script.StateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invokeRestoreCallback(java.lang.String r6, java.util.Map<java.lang.String, ? extends java.lang.Object> r7, p000.InterfaceC8489yF r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.adapty.p007ui.internal.script.JSStateHandler$invokeRestoreCallback$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.ui.internal.script.JSStateHandler$invokeRestoreCallback$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$invokeRestoreCallback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$invokeRestoreCallback$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$invokeRestoreCallback$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r8)
            goto L57
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r6 = (com.adapty.p007ui.internal.script.JSStateHandler) r6
            p000.AbstractC13426uh0.m34954S(r8)
            goto L4b
        L3a:
            p000.AbstractC13426uh0.m34954S(r8)
            com.adapty.ui.internal.script.JSStateMachine r8 = r5.stateMachine
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r8.invokeRestoreCallback(r6, r7, r0)
            if (r6 != r1) goto L4a
            goto L56
        L4a:
            r6 = r5
        L4b:
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.refreshStateCache(r0)
            if (r6 != r1) goto L57
        L56:
            return r1
        L57:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.invokeRestoreCallback(java.lang.String, java.util.Map, yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r6.refreshStateCache(r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.adapty.p007ui.internal.script.StateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invokeTimerCallback(java.lang.String r6, p000.InterfaceC8489yF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.adapty.p007ui.internal.script.JSStateHandler$invokeTimerCallback$1
            if (r0 == 0) goto L13
            r0 = r7
            com.adapty.ui.internal.script.JSStateHandler$invokeTimerCallback$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$invokeTimerCallback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$invokeTimerCallback$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$invokeTimerCallback$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r7)
            goto L57
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r6 = (com.adapty.p007ui.internal.script.JSStateHandler) r6
            p000.AbstractC13426uh0.m34954S(r7)
            goto L4b
        L3a:
            p000.AbstractC13426uh0.m34954S(r7)
            com.adapty.ui.internal.script.JSStateMachine r7 = r5.stateMachine
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r7.invokeTimerCallback(r6, r0)
            if (r6 != r1) goto L4a
            goto L56
        L4a:
            r6 = r5
        L4b:
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.refreshStateCache(r0)
            if (r6 != r1) goto L57
        L56:
            return r1
        L57:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.invokeTimerCallback(java.lang.String, yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r6.refreshStateCache(r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.adapty.p007ui.internal.script.StateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadScript(java.lang.String r6, p000.InterfaceC8489yF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.adapty.p007ui.internal.script.JSStateHandler$loadScript$1
            if (r0 == 0) goto L13
            r0 = r7
            com.adapty.ui.internal.script.JSStateHandler$loadScript$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$loadScript$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$loadScript$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$loadScript$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r7)
            goto L57
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r6 = (com.adapty.p007ui.internal.script.JSStateHandler) r6
            p000.AbstractC13426uh0.m34954S(r7)
            goto L4b
        L3a:
            p000.AbstractC13426uh0.m34954S(r7)
            com.adapty.ui.internal.script.JSStateMachine r7 = r5.stateMachine
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r7.loadScript(r6, r0)
            if (r6 != r1) goto L4a
            goto L56
        L4a:
            r6 = r5
        L4b:
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.refreshStateCache(r0)
            if (r6 != r1) goto L57
        L56:
            return r1
        L57:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.loadScript(java.lang.String, yF):java.lang.Object");
    }

    @Override // com.adapty.p007ui.internal.script.StateHandler
    public StateAccessor observeState(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-332905339);
        JSStateAccessor jSStateAccessor = this.stateAccessor;
        c6548fC.m29367p(false);
        return jSStateAccessor;
    }

    @Override // com.adapty.p007ui.internal.script.StateHandler
    public Object refreshState(InterfaceC8489yF interfaceC8489yF) {
        Object refreshStateCache = refreshStateCache(interfaceC8489yF);
        return refreshStateCache == EnumC1281TG.f14601a ? refreshStateCache : Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.adapty.p007ui.internal.script.StateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object reset(p000.InterfaceC8489yF r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.adapty.p007ui.internal.script.JSStateHandler$reset$1
            if (r0 == 0) goto L13
            r0 = r6
            com.adapty.ui.internal.script.JSStateHandler$reset$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$reset$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$reset$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$reset$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r0 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r0 = (com.adapty.p007ui.internal.script.JSStateHandler) r0
            p000.AbstractC13426uh0.m34954S(r6)
            goto L70
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            p000.AbstractC13426uh0.m34954S(r6)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, V31> r6 = r5.stateCells
            java.util.Collection r6 = r6.values()
            java.lang.String r2 = "stateCells.values"
            p000.AbstractC10379bz0.m10864p(r6, r2)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L48:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L58
            java.lang.Object r2 = r6.next()
            V31 r2 = (p000.V31) r2
            r2.setValue(r3)
            goto L48
        L58:
            java.util.Set<java.lang.String> r6 = r5.staticKeys
            r6.clear()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r6 = r5.setterExistsCache
            r6.clear()
            com.adapty.ui.internal.script.JSStateMachine r6 = r5.stateMachine
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.reset(r0)
            if (r6 != r1) goto L6f
            return r1
        L6f:
            r0 = r5
        L70:
            r0.stateOwnerRef = r3
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.reset(yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r6.refreshStateCache(r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.adapty.p007ui.internal.script.StateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendSDKEvent(java.lang.String r6, p000.InterfaceC8489yF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.adapty.p007ui.internal.script.JSStateHandler$sendSDKEvent$1
            if (r0 == 0) goto L13
            r0 = r7
            com.adapty.ui.internal.script.JSStateHandler$sendSDKEvent$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$sendSDKEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$sendSDKEvent$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$sendSDKEvent$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r7)
            goto L57
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r6 = (com.adapty.p007ui.internal.script.JSStateHandler) r6
            p000.AbstractC13426uh0.m34954S(r7)
            goto L4b
        L3a:
            p000.AbstractC13426uh0.m34954S(r7)
            com.adapty.ui.internal.script.JSStateMachine r7 = r5.stateMachine
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r7.sendSDKEvent(r6, r0)
            if (r6 != r1) goto L4a
            goto L56
        L4a:
            r6 = r5
        L4b:
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.refreshStateCache(r0)
            if (r6 != r1) goto L57
        L56:
            return r1
        L57:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.sendSDKEvent(java.lang.String, yF):java.lang.Object");
    }

    @Override // com.adapty.p007ui.internal.script.StateHandler
    public void setActionHandler(ActionHandler handler) {
        this.stateMachine.setActionHandler(handler);
    }

    @Override // com.adapty.p007ui.internal.script.StateHandler
    public Object setActionsSuppressed(boolean z, InterfaceC8489yF interfaceC8489yF) {
        Object executeScript = this.stateMachine.executeScript("globalThis.__adapty_suppress_actions__ = " + z, interfaceC8489yF);
        return executeScript == EnumC1281TG.f14601a ? executeScript : Ti2.f14964a;
    }

    @Override // com.adapty.p007ui.internal.script.StateHandler
    public void setOnStateRefreshed(InterfaceC13254te0 interfaceC13254te0) {
        this.onStateRefreshed = interfaceC13254te0;
    }

    @Override // com.adapty.p007ui.internal.script.StateHandler
    public void setStateOwner(Object obj) {
        this.stateOwnerRef = obj != null ? new WeakReference<>(obj) : null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ae, code lost:
    
        if (r1.length() > 0) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    @Override // com.adapty.p007ui.internal.script.StateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object setValue(com.adapty.p007ui.internal.utils.TwoWayBinding r17, java.lang.Object r18, com.adapty.p007ui.internal.p008ui.NavigationEntry r19, p000.InterfaceC8489yF r20) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.setValue(com.adapty.ui.internal.utils.TwoWayBinding, java.lang.Object, com.adapty.ui.internal.ui.NavigationEntry, yF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.adapty.p007ui.internal.script.StateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateSDKProducts(java.lang.String r5, p000.InterfaceC8489yF r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.adapty.p007ui.internal.script.JSStateHandler$updateSDKProducts$1
            if (r0 == 0) goto L13
            r0 = r6
            com.adapty.ui.internal.script.JSStateHandler$updateSDKProducts$1 r0 = (com.adapty.p007ui.internal.script.JSStateHandler$updateSDKProducts$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateHandler$updateSDKProducts$1 r0 = new com.adapty.ui.internal.script.JSStateHandler$updateSDKProducts$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r0 = r0.L$0
            com.adapty.ui.internal.script.JSStateHandler r0 = (com.adapty.p007ui.internal.script.JSStateHandler) r0
            p000.AbstractC13426uh0.m34954S(r6)
            goto L4a
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            p000.AbstractC13426uh0.m34954S(r6)
            com.adapty.ui.internal.script.JSStateMachine r6 = r4.stateMachine
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r6.updateSDKProducts(r5, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            r0 = r4
        L4a:
            Ti0 r6 = r0.gson
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            java.lang.Object r5 = r6.m7074d(r5, r1)
            java.lang.String r6 = "SDKProducts"
            r0.setStaticValue(r6, r5)
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateHandler.updateSDKProducts(java.lang.String, yF):java.lang.Object");
    }
}
