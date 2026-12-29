package com.adapty.p007ui.internal.mapping.element;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.InterfaceC9148Je0;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/ui/internal/mapping/element/ElementMapper;", "", "Container", "Leaf", "Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;", "Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface ElementMapper {

    @Metadata(m32049d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012r\u0010\u000e\u001an\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t\u0012\u0004\u0012\u00020\n\u0012$\u0012\"\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bj\u0002`\r\u0012\u0004\u0012\u00020\f0\u0002¢\u0006\u0004\b\u000f\u0010\u0010J|\u0010\u0011\u001an\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t\u0012\u0004\u0012\u00020\n\u0012$\u0012\"\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bj\u0002`\r\u0012\u0004\u0012\u00020\f0\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0086\u0001\u0010\u0013\u001a\u00020\u00002t\b\u0002\u0010\u000e\u001an\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t\u0012\u0004\u0012\u00020\n\u0012$\u0012\"\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bj\u0002`\r\u0012\u0004\u0012\u00020\f0\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0083\u0001\u0010\u000e\u001an\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t\u0012\u0004\u0012\u00020\n\u0012$\u0012\"\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bj\u0002`\r\u0012\u0004\u0012\u00020\f0\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, m32050d2 = {"Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;", "Lcom/adapty/ui/internal/mapping/element/ElementMapper;", "Lkotlin/Function5;", "", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "", "", "Lcom/adapty/ui/internal/mapping/element/StateMap;", "", "Lkotlin/Function2;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/mapping/element/ChildMapperShrinkable;", "fn", "<init>", "(LJe0;)V", "component1", "()LJe0;", "copy", "(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;", "toString", "()Ljava/lang/String;", "hashCode", "()I", C5266r2.f37146d, "", "equals", "(Ljava/lang/Object;)Z", "LJe0;", "getFn", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class Container implements ElementMapper {
        public static final int $stable = 0;
        private final InterfaceC9148Je0 fn;

        public Container(InterfaceC9148Je0 interfaceC9148Je0) {
            AbstractC10379bz0.m10865q(interfaceC9148Je0, "fn");
            this.fn = interfaceC9148Je0;
        }

        public static /* synthetic */ Container copy$default(Container container, InterfaceC9148Je0 interfaceC9148Je0, int i, Object obj) {
            if ((i & 1) != 0) {
                interfaceC9148Je0 = container.fn;
            }
            return container.copy(interfaceC9148Je0);
        }

        /* renamed from: component1, reason: from getter */
        public final InterfaceC9148Je0 getFn() {
            return this.fn;
        }

        public final Container copy(InterfaceC9148Je0 fn) {
            AbstractC10379bz0.m10865q(fn, "fn");
            return new Container(fn);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Container) && AbstractC10379bz0.m10859k(this.fn, ((Container) other).fn);
        }

        public final InterfaceC9148Je0 getFn() {
            return this.fn;
        }

        public int hashCode() {
            return this.fn.hashCode();
        }

        public String toString() {
            return "Container(fn=" + this.fn + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u00120\u0010\u0002\u001a,\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0002\u0010\tJ3\u0010\f\u001a,\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J=\u0010\r\u001a\u00020\u000022\b\u0002\u0010\u0002\u001a,\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R;\u0010\u0002\u001a,\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;", "Lcom/adapty/ui/internal/mapping/element/ElementMapper;", "fn", "Lkotlin/Function2;", "", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "(Lkotlin/jvm/functions/Function2;)V", "getFn", "()Lkotlin/jvm/functions/Function2;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class Leaf implements ElementMapper {
        public static final int $stable = 0;
        private final Function2 fn;

        public Leaf(Function2 function2) {
            AbstractC10379bz0.m10865q(function2, "fn");
            this.fn = function2;
        }

        public static /* synthetic */ Leaf copy$default(Leaf leaf, Function2 function2, int i, Object obj) {
            if ((i & 1) != 0) {
                function2 = leaf.fn;
            }
            return leaf.copy(function2);
        }

        /* renamed from: component1, reason: from getter */
        public final Function2 getFn() {
            return this.fn;
        }

        public final Leaf copy(Function2 fn) {
            AbstractC10379bz0.m10865q(fn, "fn");
            return new Leaf(fn);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Leaf) && AbstractC10379bz0.m10859k(this.fn, ((Leaf) other).fn);
        }

        public final Function2 getFn() {
            return this.fn;
        }

        public int hashCode() {
            return this.fn.hashCode();
        }

        public String toString() {
            return "Leaf(fn=" + this.fn + ")";
        }
    }
}
