package com.unity3d.services.core.extensions;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.sync.Mutex;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC1676ZI;
import p000.C11411iI1;
import p000.C11537j41;
import p000.C11574jI1;
import p000.InterfaceC8235uQ;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a<\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u001e\b\u0004\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\u0086H¢\u0006\u0004\b\u0006\u0010\u0007\u001a<\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u001e\b\u0004\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\u0086H¢\u0006\u0004\b\b\u0010\u0007\u001a>\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\u0006\u0010\n\u001a\u00020\u00032\u001e\b\u0004\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\u0086H¢\u0006\u0004\b\f\u0010\r\";\u0010\u0011\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000ej\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f`\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m32050d2 = {"R", "Lkotlin/Function1;", "LyF;", "", "block", "LjI1;", "runSuspendCatching", "(Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;", "runReturnSuspendCatching", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "key", "action", "memoize", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;", "Ljava/util/LinkedHashMap;", "LuQ;", "Lkotlin/collections/LinkedHashMap;", "deferreds", "Ljava/util/LinkedHashMap;", "getDeferreds", "()Ljava/util/LinkedHashMap;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "getMutex", "()Lkotlinx/coroutines/sync/Mutex;", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CoroutineExtensionsKt {
    private static final LinkedHashMap<Object, InterfaceC8235uQ> deferreds = new LinkedHashMap<Object, InterfaceC8235uQ>() { // from class: com.unity3d.services.core.extensions.CoroutineExtensionsKt$deferreds$1
        public /* bridge */ boolean containsValue(InterfaceC8235uQ interfaceC8235uQ) {
            return super.containsValue((Object) interfaceC8235uQ);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<Object, InterfaceC8235uQ>> entrySet() {
            return getEntries();
        }

        public /* bridge */ Set<Map.Entry<Object, InterfaceC8235uQ>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<Object> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<InterfaceC8235uQ> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Object> keySet() {
            return getKeys();
        }

        public /* bridge */ boolean remove(Object obj, InterfaceC8235uQ interfaceC8235uQ) {
            return super.remove(obj, (Object) interfaceC8235uQ);
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<Object, InterfaceC8235uQ> eldest) {
            AbstractC10379bz0.m10865q(eldest, "eldest");
            return size() > 100;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<InterfaceC8235uQ> values() {
            return getValues();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof InterfaceC8235uQ) {
                return containsValue((InterfaceC8235uQ) obj);
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (obj != null && (obj2 instanceof InterfaceC8235uQ)) {
                return remove(obj, (InterfaceC8235uQ) obj2);
            }
            return false;
        }
    };
    private static final Mutex mutex = new C11537j41();

    public static final LinkedHashMap<Object, InterfaceC8235uQ> getDeferreds() {
        return deferreds;
    }

    public static final Mutex getMutex() {
        return mutex;
    }

    public static final <T> Object memoize(Object obj, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        return AbstractC1676ZI.m8934m(new CoroutineExtensionsKt$memoize$2(obj, function1, null), interfaceC8489yF);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:22|23))(3:24|25|(1:27))|11|12|(2:18|19)(1:20)))|32|6|7|(0)(0)|11|12|(1:14)(3:16|18|19)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0051, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x003b, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x003c, code lost:
    
        r5 = p000.AbstractC13426uh0.m34972o(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <R> java.lang.Object runReturnSuspendCatching(kotlin.jvm.functions.Function1 r4, p000.InterfaceC8489yF r5) {
        /*
            boolean r0 = r5 instanceof com.unity3d.services.core.extensions.CoroutineExtensionsKt$runReturnSuspendCatching$1
            if (r0 == 0) goto L13
            r0 = r5
            com.unity3d.services.core.extensions.CoroutineExtensionsKt$runReturnSuspendCatching$1 r0 = (com.unity3d.services.core.extensions.CoroutineExtensionsKt$runReturnSuspendCatching$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.services.core.extensions.CoroutineExtensionsKt$runReturnSuspendCatching$1 r0 = new com.unity3d.services.core.extensions.CoroutineExtensionsKt$runReturnSuspendCatching$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r5)     // Catch: java.lang.Throwable -> L3b java.util.concurrent.CancellationException -> L51
            goto L40
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p000.AbstractC13426uh0.m34954S(r5)
            r0.label = r3     // Catch: java.lang.Throwable -> L3b java.util.concurrent.CancellationException -> L51
            java.lang.Object r5 = r4.invoke(r0)     // Catch: java.lang.Throwable -> L3b java.util.concurrent.CancellationException -> L51
            if (r5 != r1) goto L40
            return r1
        L3b:
            r4 = move-exception
            iI1 r5 = p000.AbstractC13426uh0.m34972o(r4)
        L40:
            boolean r4 = r5 instanceof p000.C11411iI1
            if (r4 != 0) goto L45
            return r5
        L45:
            java.lang.Throwable r4 = p000.C11574jI1.m31478a(r5)
            if (r4 == 0) goto L50
            iI1 r4 = p000.AbstractC13426uh0.m34972o(r4)
            return r4
        L50:
            return r5
        L51:
            r4 = move-exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.services.core.extensions.CoroutineExtensionsKt.runReturnSuspendCatching(kotlin.jvm.functions.Function1, yF):java.lang.Object");
    }

    private static final <R> Object runReturnSuspendCatching$$forInline(Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        Object m34972o;
        Throwable m31478a;
        try {
            m34972o = function1.invoke(interfaceC8489yF);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        return ((m34972o instanceof C11411iI1) && (m31478a = C11574jI1.m31478a(m34972o)) != null) ? AbstractC13426uh0.m34972o(m31478a) : m34972o;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <R> java.lang.Object runSuspendCatching(kotlin.jvm.functions.Function1 r4, p000.InterfaceC8489yF r5) {
        /*
            boolean r0 = r5 instanceof com.unity3d.services.core.extensions.CoroutineExtensionsKt$runSuspendCatching$1
            if (r0 == 0) goto L13
            r0 = r5
            com.unity3d.services.core.extensions.CoroutineExtensionsKt$runSuspendCatching$1 r0 = (com.unity3d.services.core.extensions.CoroutineExtensionsKt$runSuspendCatching$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.services.core.extensions.CoroutineExtensionsKt$runSuspendCatching$1 r0 = new com.unity3d.services.core.extensions.CoroutineExtensionsKt$runSuspendCatching$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r5)     // Catch: java.lang.Throwable -> L3c java.util.concurrent.CancellationException -> L42
            return r5
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p000.AbstractC13426uh0.m34954S(r5)
            r0.label = r3     // Catch: java.lang.Throwable -> L3c java.util.concurrent.CancellationException -> L42
            java.lang.Object r4 = r4.invoke(r0)     // Catch: java.lang.Throwable -> L3c java.util.concurrent.CancellationException -> L42
            if (r4 != r1) goto L3b
            return r1
        L3b:
            return r4
        L3c:
            r4 = move-exception
            iI1 r4 = p000.AbstractC13426uh0.m34972o(r4)
            return r4
        L42:
            r4 = move-exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.services.core.extensions.CoroutineExtensionsKt.runSuspendCatching(kotlin.jvm.functions.Function1, yF):java.lang.Object");
    }

    private static final <R> Object runSuspendCatching$$forInline(Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        try {
            return function1.invoke(interfaceC8489yF);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            return AbstractC13426uh0.m34972o(th);
        }
    }
}
