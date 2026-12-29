package p000;

/* renamed from: Ht1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC9071Ht1 extends AbstractC7854ot implements InterfaceC12711qF0 {
    private final boolean syntheticJavaProperty;

    public AbstractC9071Ht1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.syntheticJavaProperty = (i & 2) == 2;
    }

    @Override // p000.AbstractC7854ot
    public SD0 compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC9071Ht1) {
            AbstractC9071Ht1 abstractC9071Ht1 = (AbstractC9071Ht1) obj;
            return getOwner().equals(abstractC9071Ht1.getOwner()) && getName().equals(abstractC9071Ht1.getName()) && getSignature().equals(abstractC9071Ht1.getSignature()) && AbstractC10379bz0.m10859k(getBoundReceiver(), abstractC9071Ht1.getBoundReceiver());
        }
        if (obj instanceof InterfaceC12711qF0) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // p000.InterfaceC12711qF0
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // p000.InterfaceC12711qF0
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        SD0 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // p000.AbstractC7854ot
    public InterfaceC12711qF0 getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        SD0 compute = compute();
        if (compute != this) {
            return (InterfaceC12711qF0) compute;
        }
        throw new C12717qI0();
    }
}
