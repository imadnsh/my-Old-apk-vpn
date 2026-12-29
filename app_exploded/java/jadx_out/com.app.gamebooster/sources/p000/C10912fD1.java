package p000;

/* renamed from: fD1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10912fD1 extends AbstractC1148RB {

    /* renamed from: b */
    public final /* synthetic */ int f44823b;

    /* renamed from: c */
    public final /* synthetic */ C13132sr2 f44824c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10912fD1(C13132sr2 c13132sr2, int i) {
        super(1);
        this.f44823b = i;
        this.f44824c = c13132sr2;
    }

    @Override // p000.AbstractC1148RB
    /* renamed from: e */
    public final void mo6267e(String[] strArr) {
        switch (this.f44823b) {
            case 0:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1.visitEnd must not be null");
                }
                ((C11075gD1) this.f44824c.f57279b).f45442d = strArr;
                return;
            default:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2.visitEnd must not be null");
                }
                ((C11075gD1) this.f44824c.f57279b).f45443e = strArr;
                return;
        }
    }
}
