.class public final LaO1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LcO1;

.field public final synthetic h:F

.field public final synthetic i:F


# direct methods
.method public constructor <init>(LcO1;FFLyF;)V
    .locals 0

    iput-object p1, p0, LaO1;->g:LcO1;

    iput p2, p0, LaO1;->h:F

    iput p3, p0, LaO1;->i:F

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LaO1;

    iget v0, p0, LaO1;->h:F

    iget v1, p0, LaO1;->i:F

    iget-object v2, p0, LaO1;->g:LcO1;

    invoke-direct {p1, v2, v0, v1, p2}, LaO1;-><init>(LcO1;FFLyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LaO1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LaO1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LaO1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LaO1;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LaO1;->g:LcO1;

    iget-object p1, p1, LcO1;->z:LlO1;

    iget v1, p0, LaO1;->h:F

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v3, v1

    iget v1, p0, LaO1;->i:F

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v5, v1

    const/16 v1, 0x20

    shl-long/2addr v3, v1

    const-wide v7, 0xffffffffL

    and-long/2addr v5, v7

    or-long/2addr v3, v5

    iput v2, p0, LaO1;->f:I

    invoke-static {p1, v3, v4, p0}, LRN1;->a(LlO1;JLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
