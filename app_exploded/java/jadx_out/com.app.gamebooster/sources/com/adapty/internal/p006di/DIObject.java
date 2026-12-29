package com.adapty.internal.p006di;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0010B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000b\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/internal/di/DIObject;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lkotlin/Function0;", "initializer", "Lcom/adapty/internal/di/DIObject$InitType;", "initType", "<init>", "(Lte0;Lcom/adapty/internal/di/DIObject$InitType;)V", "provide$adapty_release", "()Ljava/lang/Object;", "provide", "Lte0;", "Lcom/adapty/internal/di/DIObject$InitType;", "cachedObject", "Ljava/lang/Object;", "InitType", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class DIObject<T> {
    private T cachedObject;
    private final InitType initType;
    private final InterfaceC13254te0 initializer;

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/internal/di/DIObject$InitType;", "", "(Ljava/lang/String;I)V", "NEW", "SINGLETON", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    @InternalAdaptyApi
    public enum InitType {
        NEW,
        SINGLETON
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InitType.values().length];
            try {
                iArr[InitType.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DIObject(InterfaceC13254te0 interfaceC13254te0, InitType initType) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "initializer");
        AbstractC10379bz0.m10865q(initType, "initType");
        this.initializer = interfaceC13254te0;
        this.initType = initType;
    }

    public final /* synthetic */ Object provide$adapty_release() {
        if (WhenMappings.$EnumSwitchMapping$0[this.initType.ordinal()] == 1) {
            return this.initializer.invoke();
        }
        T t = this.cachedObject;
        if (t != null) {
            return t;
        }
        T t2 = (T) this.initializer.invoke();
        this.cachedObject = t2;
        return t2;
    }

    public /* synthetic */ DIObject(InterfaceC13254te0 interfaceC13254te0, InitType initType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC13254te0, (i & 2) != 0 ? InitType.SINGLETON : initType);
    }
}
