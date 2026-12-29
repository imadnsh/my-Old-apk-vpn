.class public final Lti2;
.super LPr1;
.source "SourceFile"


# static fields
.field public static final c:Lti2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lti2;

    sget-object v1, Lui2;->a:Lui2;

    invoke-direct {v0, v1}, LPr1;-><init>(LyF0;)V

    sput-object v0, Lti2;->c:Lti2;

    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)I
    .locals 1

    check-cast p1, Lri2;

    iget-object p1, p1, Lri2;->a:[S

    const-string v0, "$this$collectionSize"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length p1, p1

    return p1
.end method

.method public final f(LkC;ILjava/lang/Object;)V
    .locals 2

    check-cast p3, Lsi2;

    const-string v0, "builder"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LPr1;->b:LOr1;

    invoke-interface {p1, v0, p2}, LkC;->e(LOr1;I)LGM;

    move-result-object p1

    invoke-interface {p1}, LGM;->p()S

    move-result p1

    invoke-static {p3}, LNr1;->c(LNr1;)V

    iget-object p2, p3, Lsi2;->a:[S

    iget v0, p3, Lsi2;->b:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p3, Lsi2;->b:I

    aput-short p1, p2, v0

    return-void
.end method

.method public final g(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lri2;

    iget-object p1, p1, Lri2;->a:[S

    const-string v0, "$this$toBuilder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lsi2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p1, v0, Lsi2;->a:[S

    array-length p1, p1

    iput p1, v0, Lsi2;->b:I

    const/16 p1, 0xa

    invoke-virtual {v0, p1}, Lsi2;->b(I)V

    return-object v0
.end method

.method public final j()Ljava/lang/Object;
    .locals 2

    const/4 v0, 0x0

    new-array v0, v0, [S

    new-instance v1, Lri2;

    invoke-direct {v1, v0}, Lri2;-><init>([S)V

    return-object v1
.end method

.method public final k(LlC;Ljava/lang/Object;I)V
    .locals 3

    check-cast p2, Lri2;

    iget-object p2, p2, Lri2;->a:[S

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p3, :cond_0

    iget-object v1, p0, LPr1;->b:LOr1;

    invoke-interface {p1, v1, v0}, LlC;->s(LOr1;I)LI00;

    move-result-object v1

    aget-short v2, p2, v0

    invoke-interface {v1, v2}, LI00;->w(S)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method
