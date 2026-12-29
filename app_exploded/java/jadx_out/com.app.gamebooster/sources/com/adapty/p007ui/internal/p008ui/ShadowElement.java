package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.attributes.DpOffset;
import com.adapty.p007ui.internal.p008ui.attributes.Rotation;
import com.adapty.p007ui.internal.p008ui.attributes.Scale;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AS1;
import p000.AbstractC10379bz0;
import p000.AbstractC11854l11;
import p000.AbstractC8432xM;
import p000.C0432GV;
import p000.C8604zz;
import p000.InterfaceC11202h11;

@Metadata(m32049d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B:\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\rø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u0003HÂ\u0003ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u0007HÂ\u0003ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\tHÂ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÂ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\rHÂ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$JR\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b1\u00102R\u001d\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0004\u00103R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00104R\u001d\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0006\n\u0004\b\b\u00105R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00106R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00107R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00108\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00069"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/ShadowElement;", "Ll11;", "Lcom/adapty/ui/internal/ui/ShadowNode;", "Lzz;", C5126m4.i.f35949V, "LAS1;", "shape", "LGV;", "blurRadius", "Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "offset", "Lcom/adapty/ui/internal/ui/attributes/Rotation;", "rotation", "Lcom/adapty/ui/internal/ui/attributes/Scale;", "scale", "<init>", "(JLAS1;FLcom/adapty/ui/internal/ui/attributes/DpOffset;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-0d7_KjU", "()J", "component1", "component2", "()LAS1;", "component3-D9Ej5fM", "()F", "component3", "component4", "()Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "component5", "()Lcom/adapty/ui/internal/ui/attributes/Rotation;", "component6", "()Lcom/adapty/ui/internal/ui/attributes/Scale;", "create", "()Lcom/adapty/ui/internal/ui/ShadowNode;", "node", "LTi2;", "update", "(Lcom/adapty/ui/internal/ui/ShadowNode;)V", "copy-DxzAY5Q", "(JLAS1;FLcom/adapty/ui/internal/ui/attributes/DpOffset;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;)Lcom/adapty/ui/internal/ui/ShadowElement;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", C5266r2.f37146d, "", "equals", "(Ljava/lang/Object;)Z", "J", "LAS1;", "F", "Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "Lcom/adapty/ui/internal/ui/attributes/Rotation;", "Lcom/adapty/ui/internal/ui/attributes/Scale;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final /* data */ class ShadowElement extends AbstractC11854l11 {
    private final float blurRadius;
    private final long color;
    private final DpOffset offset;
    private final Rotation rotation;
    private final Scale scale;
    private final AS1 shape;

    public /* synthetic */ ShadowElement(long j, AS1 as1, float f, DpOffset dpOffset, Rotation rotation, Scale scale, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, as1, f, dpOffset, rotation, scale);
    }

    /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    private final long getColor() {
        return this.color;
    }

    /* renamed from: component2, reason: from getter */
    private final AS1 getShape() {
        return this.shape;
    }

    /* renamed from: component3-D9Ej5fM, reason: not valid java name and from getter */
    private final float getBlurRadius() {
        return this.blurRadius;
    }

    /* renamed from: component4, reason: from getter */
    private final DpOffset getOffset() {
        return this.offset;
    }

    /* renamed from: component5, reason: from getter */
    private final Rotation getRotation() {
        return this.rotation;
    }

    /* renamed from: component6, reason: from getter */
    private final Scale getScale() {
        return this.scale;
    }

    /* renamed from: copy-DxzAY5Q$default, reason: not valid java name */
    public static /* synthetic */ ShadowElement m36536copyDxzAY5Q$default(ShadowElement shadowElement, long j, AS1 as1, float f, DpOffset dpOffset, Rotation rotation, Scale scale, int i, Object obj) {
        if ((i & 1) != 0) {
            j = shadowElement.color;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            as1 = shadowElement.shape;
        }
        AS1 as12 = as1;
        if ((i & 4) != 0) {
            f = shadowElement.blurRadius;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            dpOffset = shadowElement.offset;
        }
        DpOffset dpOffset2 = dpOffset;
        if ((i & 16) != 0) {
            rotation = shadowElement.rotation;
        }
        Rotation rotation2 = rotation;
        if ((i & 32) != 0) {
            scale = shadowElement.scale;
        }
        return shadowElement.m36537copyDxzAY5Q(j2, as12, f2, dpOffset2, rotation2, scale);
    }

    @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // p000.InterfaceC10876f11
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    /* renamed from: copy-DxzAY5Q, reason: not valid java name */
    public final ShadowElement m36537copyDxzAY5Q(long color, AS1 shape, float blurRadius, DpOffset offset, Rotation rotation, Scale scale) {
        AbstractC10379bz0.m10865q(shape, "shape");
        AbstractC10379bz0.m10865q(offset, "offset");
        AbstractC10379bz0.m10865q(rotation, "rotation");
        AbstractC10379bz0.m10865q(scale, "scale");
        return new ShadowElement(color, shape, blurRadius, offset, rotation, scale, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShadowElement)) {
            return false;
        }
        ShadowElement shadowElement = (ShadowElement) other;
        return C8604zz.m36409c(this.color, shadowElement.color) && AbstractC10379bz0.m10859k(this.shape, shadowElement.shape) && C0432GV.m2636b(this.blurRadius, shadowElement.blurRadius) && AbstractC10379bz0.m10859k(this.offset, shadowElement.offset) && AbstractC10379bz0.m10859k(this.rotation, shadowElement.rotation) && AbstractC10379bz0.m10859k(this.scale, shadowElement.scale);
    }

    @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
    public Object foldIn(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public Object foldOut(Object obj, Function2 function2) {
        return function2.invoke(this, obj);
    }

    public int hashCode() {
        long j = this.color;
        int i = C8604zz.f62155h;
        return this.scale.hashCode() + ((this.rotation.hashCode() + ((this.offset.hashCode() + AbstractC8432xM.m35716b(this.blurRadius, (this.shape.hashCode() + (Long.hashCode(j) * 31)) * 31, 31)) * 31)) * 31);
    }

    @Override // p000.InterfaceC11202h11
    public /* bridge */ /* synthetic */ InterfaceC11202h11 then(InterfaceC11202h11 interfaceC11202h11) {
        return super.then(interfaceC11202h11);
    }

    public String toString() {
        return "ShadowElement(color=" + C8604zz.m36415i(this.color) + ", shape=" + this.shape + ", blurRadius=" + C0432GV.m2637c(this.blurRadius) + ", offset=" + this.offset + ", rotation=" + this.rotation + ", scale=" + this.scale + ")";
    }

    private ShadowElement(long j, AS1 as1, float f, DpOffset dpOffset, Rotation rotation, Scale scale) {
        this.color = j;
        this.shape = as1;
        this.blurRadius = f;
        this.offset = dpOffset;
        this.rotation = rotation;
        this.scale = scale;
    }

    @Override // p000.AbstractC11854l11
    public ShadowNode create() {
        return new ShadowNode(this.color, this.shape, this.blurRadius, this.offset, this.rotation, this.scale, null);
    }

    @Override // p000.AbstractC11854l11
    public void update(ShadowNode node) {
        AbstractC10379bz0.m10865q(node, "node");
        node.m36541setColor8_81llA(this.color);
        node.setShape(this.shape);
        node.m36540setBlurRadius0680j_4(this.blurRadius);
        node.setOffset(this.offset);
        node.setRotation(this.rotation);
        node.setScale(this.scale);
    }
}
