.class public final LE52;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:J

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LUp1;


# direct methods
.method public constructor <init>(LUp1;LyF;)V
    .locals 0

    iput-object p1, p0, LE52;->i:LUp1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LE52;

    iget-object v1, p0, LE52;->i:LUp1;

    invoke-direct {v0, v1, p2}, LE52;-><init>(LUp1;LyF;)V

    iput-object p1, v0, LE52;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lql;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LE52;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LE52;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LE52;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LE52;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-wide v3, p0, LE52;->f:J

    iget-object v1, p0, LE52;->h:Ljava/lang/Object;

    check-cast v1, Lql;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LE52;->h:Ljava/lang/Object;

    check-cast p1, Lql;

    iget-object v1, p0, LE52;->i:LUp1;

    iget-wide v3, v1, LUp1;->b:J

    check-cast p1, LX32;

    invoke-virtual {p1}, LX32;->m()LBn2;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-wide/16 v5, 0x28

    add-long/2addr v5, v3

    move-object v1, p1

    move-wide v3, v5

    :cond_2
    iput-object v1, p0, LE52;->h:Ljava/lang/Object;

    iput-wide v3, p0, LE52;->f:J

    iput v2, p0, LE52;->g:I

    const/4 p1, 0x3

    invoke-static {v1, p0, p1}, Lc62;->c(Lql;LhI1;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    check-cast p1, LUp1;

    iget-wide v5, p1, LUp1;->b:J

    cmp-long v5, v5, v3

    if-ltz v5, :cond_2

    return-object p1
.end method
