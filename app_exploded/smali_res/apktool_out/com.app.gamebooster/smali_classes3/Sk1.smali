.class public final LSk1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LXk1;

.field public final synthetic i:I

.field public final synthetic j:F

.field public final synthetic k:Lid;


# direct methods
.method public constructor <init>(LXk1;IFLid;LyF;)V
    .locals 0

    iput-object p1, p0, LSk1;->h:LXk1;

    iput p2, p0, LSk1;->i:I

    iput p3, p0, LSk1;->j:F

    iput-object p4, p0, LSk1;->k:Lid;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LSk1;

    iget v3, p0, LSk1;->j:F

    iget-object v4, p0, LSk1;->k:Lid;

    iget-object v1, p0, LSk1;->h:LXk1;

    iget v2, p0, LSk1;->i:I

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LSk1;-><init>(LXk1;IFLid;LyF;)V

    iput-object p1, v0, LSk1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LFN1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LSk1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LSk1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LSk1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LSk1;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LSk1;->g:Ljava/lang/Object;

    check-cast p1, LFN1;

    new-instance v1, LrM0;

    iget-object v4, p0, LSk1;->h:LXk1;

    invoke-direct {v1, p1, v4, v3}, LrM0;-><init>(LFN1;LdO1;I)V

    iput v3, p0, LSk1;->f:I

    sget p1, LZk1;->a:F

    new-instance p1, Ljava/lang/Integer;

    iget v5, p0, LSk1;->i:I

    invoke-direct {p1, v5}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v4, p1}, LXk1;->k(I)I

    move-result p1

    iget-object v6, v4, LXk1;->s:LLl1;

    invoke-virtual {v6, p1}, LLl1;->i(I)V

    iget p1, v4, LXk1;->e:I

    if-le v5, p1, :cond_2

    move p1, v3

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {v1}, LrM0;->e()I

    move-result v6

    iget v7, v4, LXk1;->e:I

    sub-int/2addr v6, v7

    add-int/2addr v6, v3

    if-eqz p1, :cond_3

    invoke-virtual {v1}, LrM0;->e()I

    move-result v3

    if-gt v5, v3, :cond_4

    :cond_3
    if-nez p1, :cond_8

    iget v3, v4, LXk1;->e:I

    if-ge v5, v3, :cond_8

    :cond_4
    iget v3, v4, LXk1;->e:I

    sub-int v3, v5, v3

    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    move-result v3

    const/4 v7, 0x3

    if-lt v3, v7, :cond_8

    if-eqz p1, :cond_5

    sub-int p1, v5, v6

    iget v3, v4, LXk1;->e:I

    if-ge p1, v3, :cond_7

    move p1, v3

    goto :goto_1

    :cond_5
    add-int/2addr v6, v5

    iget p1, v4, LXk1;->e:I

    if-le v6, p1, :cond_6

    goto :goto_1

    :cond_6
    move p1, v6

    :cond_7
    :goto_1
    invoke-virtual {v1, p1}, LrM0;->f(I)V

    :cond_8
    invoke-virtual {v1, v5}, LrM0;->b(I)I

    move-result p1

    int-to-float p1, p1

    iget v3, p0, LSk1;->j:F

    add-float/2addr p1, v3

    new-instance v3, LVE1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    new-instance v4, Lhq;

    const/16 v5, 0xc

    invoke-direct {v4, v5, v3, v1}, Lhq;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const/4 v1, 0x4

    iget-object v3, p0, LSk1;->k:Lid;

    invoke-static {p1, v3, v4, p0, v1}, LeM;->g(FLid;Lkotlin/jvm/functions/Function2;LP32;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_9

    goto :goto_2

    :cond_9
    move-object p1, v2

    :goto_2
    if-ne p1, v0, :cond_a

    return-object v0

    :cond_a
    return-object v2
.end method
