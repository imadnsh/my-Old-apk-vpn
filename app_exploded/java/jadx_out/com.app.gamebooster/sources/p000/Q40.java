package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q40 extends AbstractC0000A {

    /* renamed from: c */
    public final AbstractC7800oM f12221c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Q40(InterfaceC7564kt interfaceC7564kt, AbstractC13206tI0 abstractC13206tI0) {
        super(abstractC13206tI0);
        if (abstractC13206tI0 == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "receiverType", "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver", "<init>"));
        }
        this.f12221c = (AbstractC7800oM) interfaceC7564kt;
    }

    @Override // p000.AbstractC0000A
    public final String toString() {
        return getType() + ": Ext {" + this.f12221c + "}";
    }
}
