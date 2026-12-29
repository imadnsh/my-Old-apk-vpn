.class public final LsA;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public f:I

.field public synthetic g:LDr1;

.field public synthetic h:J

.field public final synthetic i:LtA;


# direct methods
.method public constructor <init>(LtA;LyF;)V
    .locals 0

    iput-object p1, p0, LsA;->i:LtA;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, LDr1;

    check-cast p2, Lsd1;

    iget-wide v0, p2, Lsd1;->a:J

    check-cast p3, LyF;

    new-instance p2, LsA;

    iget-object v2, p0, LsA;->i:LtA;

    invoke-direct {p2, v2, p3}, LsA;-><init>(LtA;LyF;)V

    iput-object p1, p2, LsA;->g:LDr1;

    iput-wide v0, p2, LsA;->h:J

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {p2, p1}, LsA;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LsA;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v4, p0, LsA;->g:LDr1;

    iget-wide v5, p0, LsA;->h:J

    iget-object v8, p0, LsA;->i:LtA;

    iget-boolean p1, v8, Lj0;->h:Z

    if-eqz p1, :cond_3

    iput v3, p0, LsA;->f:I

    iget-object v7, v8, Lj0;->c:Ls31;

    if-eqz v7, :cond_2

    new-instance v3, LX;

    const/4 v9, 0x0

    invoke-direct/range {v3 .. v9}, LX;-><init>(LDr1;JLs31;Lj0;LyF;)V

    invoke-static {v3, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    return-object v2
.end method
