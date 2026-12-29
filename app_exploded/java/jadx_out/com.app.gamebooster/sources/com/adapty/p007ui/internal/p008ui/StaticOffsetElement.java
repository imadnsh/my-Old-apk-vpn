package com.adapty.p007ui.internal.p008ui;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC11854l11;
import p000.C0432GV;
import p000.InterfaceC11202h11;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001a\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u0003HÂ\u0003ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u0003HÂ\u0003ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001d\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0004\u0010!R\u001d\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0005\u0010!\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m32050d2 = {"Lcom/adapty/ui/internal/ui/StaticOffsetElement;", "Ll11;", "Lcom/adapty/ui/internal/ui/StaticOffsetNode;", "LGV;", "offsetX", "offsetY", "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-D9Ej5fM", "()F", "component1", "component2-D9Ej5fM", "component2", "create", "()Lcom/adapty/ui/internal/ui/StaticOffsetNode;", "node", "LTi2;", "update", "(Lcom/adapty/ui/internal/ui/StaticOffsetNode;)V", "copy-YgX7TsA", "(FF)Lcom/adapty/ui/internal/ui/StaticOffsetElement;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", C5266r2.f37146d, "", "equals", "(Ljava/lang/Object;)Z", "F", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final /* data */ class StaticOffsetElement extends AbstractC11854l11 {
    private final float offsetX;
    private final float offsetY;

    public /* synthetic */ StaticOffsetElement(float f, float f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2);
    }

    /* renamed from: component1-D9Ej5fM, reason: not valid java name and from getter */
    private final float getOffsetX() {
        return this.offsetX;
    }

    /* renamed from: component2-D9Ej5fM, reason: not valid java name and from getter */
    private final float getOffsetY() {
        return this.offsetY;
    }

    /* renamed from: copy-YgX7TsA$default, reason: not valid java name */
    public static /* synthetic */ StaticOffsetElement m36544copyYgX7TsA$default(StaticOffsetElement staticOffsetElement, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = staticOffsetElement.offsetX;
        }
        if ((i & 2) != 0) {
            f2 = staticOffsetElement.offsetY;
        }
        return staticOffsetElement.m36545copyYgX7TsA(f, f2);
    }

    @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // p000.InterfaceC10876f11
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    /* renamed from: copy-YgX7TsA, reason: not valid java name */
    public final StaticOffsetElement m36545copyYgX7TsA(float offsetX, float offsetY) {
        return new StaticOffsetElement(offsetX, offsetY, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StaticOffsetElement)) {
            return false;
        }
        StaticOffsetElement staticOffsetElement = (StaticOffsetElement) other;
        return C0432GV.m2636b(this.offsetX, staticOffsetElement.offsetX) && C0432GV.m2636b(this.offsetY, staticOffsetElement.offsetY);
    }

    @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
    public Object foldIn(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public Object foldOut(Object obj, Function2 function2) {
        return function2.invoke(this, obj);
    }

    public int hashCode() {
        return Float.hashCode(this.offsetY) + (Float.hashCode(this.offsetX) * 31);
    }

    @Override // p000.InterfaceC11202h11
    public /* bridge */ /* synthetic */ InterfaceC11202h11 then(InterfaceC11202h11 interfaceC11202h11) {
        return super.then(interfaceC11202h11);
    }

    public String toString() {
        return AbstractC0804Lz.m4594k("StaticOffsetElement(offsetX=", C0432GV.m2637c(this.offsetX), ", offsetY=", C0432GV.m2637c(this.offsetY), ")");
    }

    private StaticOffsetElement(float f, float f2) {
        this.offsetX = f;
        this.offsetY = f2;
    }

    @Override // p000.AbstractC11854l11
    public StaticOffsetNode create() {
        return new StaticOffsetNode(this.offsetX, this.offsetY, null);
    }

    @Override // p000.AbstractC11854l11
    public void update(StaticOffsetNode node) {
        AbstractC10379bz0.m10865q(node, "node");
        node.m36548setOffsetX0680j_4(this.offsetX);
        node.m36549setOffsetY0680j_4(this.offsetY);
    }
}
