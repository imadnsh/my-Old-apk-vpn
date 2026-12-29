package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;

@Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/AnimationBehavior;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "()V", "Animated", "None", "Static", "Lcom/adapty/ui/internal/ui/element/AnimationBehavior$Animated;", "Lcom/adapty/ui/internal/ui/element/AnimationBehavior$None;", "Lcom/adapty/ui/internal/ui/element/AnimationBehavior$Static;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AnimationBehavior<T> {

    @Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B!\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0002\u0010\u0007J\u0015\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u0004HÆ\u0003J\u000e\u0010\u000e\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\tJ4\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u00042\b\b\u0002\u0010\u0006\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0006\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/AnimationBehavior$Animated;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/adapty/ui/internal/ui/element/AnimationBehavior;", "singleValueAnimsOrdered", "", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "defaultValue", "(Ljava/util/List;Ljava/lang/Object;)V", "getDefaultValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getSingleValueAnimsOrdered", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/util/List;Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/element/AnimationBehavior$Animated;", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class Animated<T> extends AnimationBehavior<T> {
        public static final int $stable = 8;
        private final T defaultValue;
        private final List<Animation<T>> singleValueAnimsOrdered;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Animated(List<Animation<T>> list, T t) {
            super(null);
            AbstractC10379bz0.m10865q(list, "singleValueAnimsOrdered");
            this.singleValueAnimsOrdered = list;
            this.defaultValue = t;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Animated copy$default(Animated animated, List list, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                list = animated.singleValueAnimsOrdered;
            }
            if ((i & 2) != 0) {
                obj = animated.defaultValue;
            }
            return animated.copy(list, obj);
        }

        public final List<Animation<T>> component1() {
            return this.singleValueAnimsOrdered;
        }

        public final T component2() {
            return this.defaultValue;
        }

        public final Animated<T> copy(List<Animation<T>> singleValueAnimsOrdered, T defaultValue) {
            AbstractC10379bz0.m10865q(singleValueAnimsOrdered, "singleValueAnimsOrdered");
            return new Animated<>(singleValueAnimsOrdered, defaultValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Animated)) {
                return false;
            }
            Animated animated = (Animated) other;
            return AbstractC10379bz0.m10859k(this.singleValueAnimsOrdered, animated.singleValueAnimsOrdered) && AbstractC10379bz0.m10859k(this.defaultValue, animated.defaultValue);
        }

        public final T getDefaultValue() {
            return this.defaultValue;
        }

        public final List<Animation<T>> getSingleValueAnimsOrdered() {
            return this.singleValueAnimsOrdered;
        }

        public int hashCode() {
            int hashCode = this.singleValueAnimsOrdered.hashCode() * 31;
            T t = this.defaultValue;
            return hashCode + (t == null ? 0 : t.hashCode());
        }

        public String toString() {
            return "Animated(singleValueAnimsOrdered=" + this.singleValueAnimsOrdered + ", defaultValue=" + this.defaultValue + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/AnimationBehavior$None;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/adapty/ui/internal/ui/element/AnimationBehavior;", "zero", "(Ljava/lang/Object;)V", "getZero", "()Ljava/lang/Object;", "Ljava/lang/Object;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class None<T> extends AnimationBehavior<T> {
        public static final int $stable = 0;
        private final T zero;

        public None(T t) {
            super(null);
            this.zero = t;
        }

        public final T getZero() {
            return this.zero;
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/AnimationBehavior$Static;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/adapty/ui/internal/ui/element/AnimationBehavior;", "value", "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/element/AnimationBehavior$Static;", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class Static<T> extends AnimationBehavior<T> {
        public static final int $stable = 0;
        private final T value;

        public Static(T t) {
            super(null);
            this.value = t;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Static copy$default(Static r0, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = r0.value;
            }
            return r0.copy(obj);
        }

        public final T component1() {
            return this.value;
        }

        public final Static<T> copy(T value) {
            return new Static<>(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Static) && AbstractC10379bz0.m10859k(this.value, ((Static) other).value);
        }

        public final T getValue() {
            return this.value;
        }

        public int hashCode() {
            T t = this.value;
            if (t == null) {
                return 0;
            }
            return t.hashCode();
        }

        public String toString() {
            return AbstractC9327Mm1.m4810q(this.value, "Static(value=", ")");
        }
    }

    public /* synthetic */ AnimationBehavior(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AnimationBehavior() {
    }
}
