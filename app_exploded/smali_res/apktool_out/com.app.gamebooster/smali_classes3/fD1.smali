.class public final LfD1;
.super LRB;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lsr2;


# direct methods
.method public synthetic constructor <init>(Lsr2;I)V
    .locals 0

    iput p2, p0, LfD1;->b:I

    iput-object p1, p0, LfD1;->c:Lsr2;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LRB;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final e([Ljava/lang/String;)V
    .locals 1

    iget v0, p0, LfD1;->b:I

    packed-switch v0, :pswitch_data_0

    if-eqz p1, :cond_0

    iget-object v0, p0, LfD1;->c:Lsr2;

    iget-object v0, v0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, LgD1;

    iput-object p1, v0, LgD1;->e:[Ljava/lang/String;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Argument for @NotNull parameter \'data\' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2.visitEnd must not be null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    if-eqz p1, :cond_1

    iget-object v0, p0, LfD1;->c:Lsr2;

    iget-object v0, v0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, LgD1;

    iput-object p1, v0, LgD1;->d:[Ljava/lang/String;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Argument for @NotNull parameter \'data\' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1.visitEnd must not be null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
