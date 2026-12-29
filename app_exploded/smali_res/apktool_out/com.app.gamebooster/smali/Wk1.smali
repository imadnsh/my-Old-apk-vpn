.class public final LWk1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LXk1;

.field public final synthetic h:I


# direct methods
.method public constructor <init>(LXk1;ILyF;)V
    .locals 0

    iput-object p1, p0, LWk1;->g:LXk1;

    iput p2, p0, LWk1;->h:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LWk1;

    iget-object v0, p0, LWk1;->g:LXk1;

    iget v1, p0, LWk1;->h:I

    invoke-direct {p1, v0, v1, p2}, LWk1;-><init>(LXk1;ILyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LFN1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LWk1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LWk1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LWk1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LWk1;->f:I

    iget-object v2, p0, LWk1;->g:LXk1;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v3, p0, LWk1;->f:I

    invoke-virtual {v2, p0}, LXk1;->i(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    const/4 p1, 0x0

    float-to-double v0, p1

    const-wide/high16 v4, -0x4020000000000000L    # -0.5

    cmpg-double v4, v4, v0

    if-gtz v4, :cond_3

    const-wide/high16 v4, 0x3fe0000000000000L    # 0.5

    cmpg-double v0, v0, v4

    if-gtz v0, :cond_3

    goto :goto_1

    :cond_3
    const-string v0, "pageOffsetFraction 0.0 is not within the range -0.5 to 0.5"

    invoke-static {v0}, Lvw0;->a(Ljava/lang/String;)V

    :goto_1
    iget v0, p0, LWk1;->h:I

    invoke-virtual {v2, v0}, LXk1;->k(I)I

    move-result v0

    invoke-virtual {v2, v0, p1, v3}, LXk1;->u(IFZ)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
