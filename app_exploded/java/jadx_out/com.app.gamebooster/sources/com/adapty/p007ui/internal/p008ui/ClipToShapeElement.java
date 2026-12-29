package com.adapty.p007ui.internal.p008ui;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AS1;
import p000.AbstractC10379bz0;
import p000.AbstractC11854l11;
import p000.InterfaceC11202h11;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001c¨\u0006\u001d"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/ClipToShapeElement;", "Ll11;", "Lcom/adapty/ui/internal/ui/ClipToShapeNode;", "LAS1;", "shape", "<init>", "(LAS1;)V", "component1", "()LAS1;", "create", "()Lcom/adapty/ui/internal/ui/ClipToShapeNode;", "node", "LTi2;", "update", "(Lcom/adapty/ui/internal/ui/ClipToShapeNode;)V", "copy", "(LAS1;)Lcom/adapty/ui/internal/ui/ClipToShapeElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", C5266r2.f37146d, "", "equals", "(Ljava/lang/Object;)Z", "LAS1;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final /* data */ class ClipToShapeElement extends AbstractC11854l11 {
    private final AS1 shape;

    public ClipToShapeElement(AS1 as1) {
        AbstractC10379bz0.m10865q(as1, "shape");
        this.shape = as1;
    }

    /* renamed from: component1, reason: from getter */
    private final AS1 getShape() {
        return this.shape;
    }

    public static /* synthetic */ ClipToShapeElement copy$default(ClipToShapeElement clipToShapeElement, AS1 as1, int i, Object obj) {
        if ((i & 1) != 0) {
            as1 = clipToShapeElement.shape;
        }
        return clipToShapeElement.copy(as1);
    }

    @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // p000.InterfaceC10876f11
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final ClipToShapeElement copy(AS1 shape) {
        AbstractC10379bz0.m10865q(shape, "shape");
        return new ClipToShapeElement(shape);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ClipToShapeElement) && AbstractC10379bz0.m10859k(this.shape, ((ClipToShapeElement) other).shape);
    }

    @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
    public Object foldIn(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public Object foldOut(Object obj, Function2 function2) {
        return function2.invoke(this, obj);
    }

    public int hashCode() {
        return this.shape.hashCode();
    }

    @Override // p000.InterfaceC11202h11
    public /* bridge */ /* synthetic */ InterfaceC11202h11 then(InterfaceC11202h11 interfaceC11202h11) {
        return super.then(interfaceC11202h11);
    }

    public String toString() {
        return "ClipToShapeElement(shape=" + this.shape + ")";
    }

    @Override // p000.AbstractC11854l11
    public ClipToShapeNode create() {
        return new ClipToShapeNode(this.shape);
    }

    @Override // p000.AbstractC11854l11
    public void update(ClipToShapeNode node) {
        AbstractC10379bz0.m10865q(node, "node");
        node.setShape(this.shape);
    }
}
