.class public final LGK;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LHw0;

.field public final synthetic h:LZq1;

.field public final synthetic i:LEw;

.field public final synthetic j:LZq1;

.field public final synthetic k:LZq1;


# direct methods
.method public constructor <init>(LHw0;LZq1;LEw;LZq1;LZq1;LyF;)V
    .locals 0

    iput-object p1, p0, LGK;->g:LHw0;

    iput-object p2, p0, LGK;->h:LZq1;

    iput-object p3, p0, LGK;->i:LEw;

    iput-object p4, p0, LGK;->j:LZq1;

    iput-object p5, p0, LGK;->k:LZq1;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 7

    new-instance v0, LGK;

    iget-object v4, p0, LGK;->j:LZq1;

    iget-object v5, p0, LGK;->k:LZq1;

    iget-object v1, p0, LGK;->g:LHw0;

    iget-object v2, p0, LGK;->h:LZq1;

    iget-object v3, p0, LGK;->i:LEw;

    move-object v6, p1

    invoke-direct/range {v0 .. v6}, LGK;-><init>(LHw0;LZq1;LEw;LZq1;LZq1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LGK;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LGK;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LGK;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LGK;->f:I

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

    iget-object p1, p0, LGK;->g:LHw0;

    iget-object p1, p1, LHw0;->c:Ljava/lang/Object;

    check-cast p1, LTJ;

    new-instance v3, LFK;

    iget-object v7, p0, LGK;->k:LZq1;

    const/4 v8, 0x0

    iget-object v4, p0, LGK;->h:LZq1;

    iget-object v5, p0, LGK;->i:LEw;

    iget-object v6, p0, LGK;->j:LZq1;

    invoke-direct/range {v3 .. v8}, LFK;-><init>(LZq1;LEw;LZq1;LZq1;LyF;)V

    iput v2, p0, LGK;->f:I

    new-instance v1, Ldr1;

    const/4 v2, 0x0

    invoke-direct {v1, v3, v2}, Ldr1;-><init>(Lkotlin/jvm/functions/Function2;LyF;)V

    invoke-interface {p1, v1, p0}, LTJ;->a(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    return-object p1
.end method
