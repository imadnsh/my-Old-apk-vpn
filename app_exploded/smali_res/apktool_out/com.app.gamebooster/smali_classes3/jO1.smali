.class public final LjO1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:J

.field public g:I

.field public synthetic h:J

.field public final synthetic i:LlO1;


# direct methods
.method public constructor <init>(LlO1;LyF;)V
    .locals 0

    iput-object p1, p0, LjO1;->i:LlO1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LjO1;

    iget-object v1, p0, LjO1;->i:LlO1;

    invoke-direct {v0, v1, p2}, LjO1;-><init>(LlO1;LyF;)V

    check-cast p1, Ltm2;

    iget-wide p1, p1, Ltm2;->a:J

    iput-wide p1, v0, LjO1;->h:J

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Ltm2;

    iget-wide v0, p1, Ltm2;->a:J

    check-cast p2, LyF;

    new-instance p1, LjO1;

    iget-object v2, p0, LjO1;->i:LlO1;

    invoke-direct {p1, v2, p2}, LjO1;-><init>(LlO1;LyF;)V

    iput-wide v0, p1, LjO1;->h:J

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LjO1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LjO1;->g:I

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v5, p0, LjO1;->i:LlO1;

    if-eqz v1, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-wide v0, p0, LjO1;->f:J

    iget-wide v2, p0, LjO1;->h:J

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-wide v3, p0, LjO1;->f:J

    iget-wide v6, p0, LjO1;->h:J

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    iget-wide v6, p0, LjO1;->h:J

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-wide v6, p0, LjO1;->h:J

    iget-object p1, v5, LlO1;->f:Lv71;

    iput-wide v6, p0, LjO1;->h:J

    iput v4, p0, LjO1;->g:I

    invoke-virtual {p1, v6, v7, p0}, Lv71;->b(JLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_2

    :cond_4
    :goto_0
    check-cast p1, Ltm2;

    iget-wide v8, p1, Ltm2;->a:J

    invoke-static {v6, v7, v8, v9}, Ltm2;->d(JJ)J

    move-result-wide v8

    iput-wide v6, p0, LjO1;->h:J

    iput-wide v8, p0, LjO1;->f:J

    iput v3, p0, LjO1;->g:I

    invoke-virtual {v5, v8, v9, p0}, LlO1;->a(JLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_2

    :cond_5
    move-wide v3, v8

    :goto_1
    check-cast p1, Ltm2;

    iget-wide v11, p1, Ltm2;->a:J

    iget-object v8, v5, LlO1;->f:Lv71;

    invoke-static {v3, v4, v11, v12}, Ltm2;->d(JJ)J

    move-result-wide v9

    iput-wide v6, p0, LjO1;->h:J

    iput-wide v11, p0, LjO1;->f:J

    iput v2, p0, LjO1;->g:I

    move-object v13, p0

    invoke-virtual/range {v8 .. v13}, Lv71;->a(JJLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    :goto_2
    return-object v0

    :cond_6
    move-wide v2, v6

    move-wide v0, v11

    :goto_3
    check-cast p1, Ltm2;

    iget-wide v4, p1, Ltm2;->a:J

    invoke-static {v0, v1, v4, v5}, Ltm2;->d(JJ)J

    move-result-wide v0

    invoke-static {v2, v3, v0, v1}, Ltm2;->d(JJ)J

    move-result-wide v0

    new-instance p1, Ltm2;

    invoke-direct {p1, v0, v1}, Ltm2;-><init>(J)V

    return-object p1
.end method
