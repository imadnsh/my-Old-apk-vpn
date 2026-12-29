.class public final LbO1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:J

.field public final synthetic h:LcO1;


# direct methods
.method public constructor <init>(LcO1;LyF;)V
    .locals 0

    iput-object p1, p0, LbO1;->h:LcO1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LbO1;

    iget-object v1, p0, LbO1;->h:LcO1;

    invoke-direct {v0, v1, p2}, LbO1;-><init>(LcO1;LyF;)V

    check-cast p1, Lsd1;

    iget-wide p1, p1, Lsd1;->a:J

    iput-wide p1, v0, LbO1;->g:J

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lsd1;

    iget-wide v0, p1, Lsd1;->a:J

    check-cast p2, LyF;

    new-instance p1, LbO1;

    iget-object v2, p0, LbO1;->h:LcO1;

    invoke-direct {p1, v2, p2}, LbO1;-><init>(LcO1;LyF;)V

    iput-wide v0, p1, LbO1;->g:J

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LbO1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LbO1;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-wide v3, p0, LbO1;->g:J

    iget-object p1, p0, LbO1;->h:LcO1;

    iget-object p1, p1, LcO1;->z:LlO1;

    iput v2, p0, LbO1;->f:I

    invoke-static {p1, v3, v4, p0}, LRN1;->a(LlO1;JLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    return-object p1
.end method
