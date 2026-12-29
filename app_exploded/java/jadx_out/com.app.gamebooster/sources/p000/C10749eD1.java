package p000;

/* renamed from: eD1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10749eD1 extends AbstractC1148RB {

    /* renamed from: b */
    public final /* synthetic */ int f43892b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC11899lI0 f43893c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10749eD1(InterfaceC11899lI0 interfaceC11899lI0, int i) {
        super(1);
        this.f43892b = i;
        this.f43893c = interfaceC11899lI0;
    }

    @Override // p000.AbstractC1148RB
    /* renamed from: e */
    public final void mo6267e(String[] strArr) {
        switch (this.f43892b) {
            case 0:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1.visitEnd must not be null");
                }
                ((C11075gD1) ((Q71) this.f43893c).f12243a).f45442d = strArr;
                return;
            case 1:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2.visitEnd must not be null");
                }
                ((C11075gD1) ((Q71) this.f43893c).f12243a).f45443e = strArr;
                return;
            default:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1.visitEnd must not be null");
                }
                ((C11075gD1) ((C13893xZ1) this.f43893c).f60442b).f45446h = strArr;
                return;
        }
    }
}
