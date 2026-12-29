.class public final LJb;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:Ljd;

.field public g:LTE1;

.field public h:I

.field public final synthetic i:LMb;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Lj62;

.field public final synthetic l:J


# direct methods
.method public constructor <init>(LMb;Ljava/lang/Object;Lj62;JLyF;)V
    .locals 0

    iput-object p1, p0, LJb;->i:LMb;

    iput-object p2, p0, LJb;->j:Ljava/lang/Object;

    iput-object p3, p0, LJb;->k:Lj62;

    iput-wide p4, p0, LJb;->l:J

    const/4 p1, 0x1

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 7

    new-instance v0, LJb;

    iget-object v3, p0, LJb;->k:Lj62;

    iget-wide v4, p0, LJb;->l:J

    iget-object v1, p0, LJb;->i:LMb;

    iget-object v2, p0, LJb;->j:Ljava/lang/Object;

    move-object v6, p1

    invoke-direct/range {v0 .. v6}, LJb;-><init>(LMb;Ljava/lang/Object;Lj62;JLyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LJb;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LJb;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LJb;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v5, p0

    iget-object v1, v5, LJb;->k:Lj62;

    sget-object v6, LTG;->a:LTG;

    iget v0, v5, LJb;->h:I

    const/4 v2, 0x1

    iget-object v7, v5, LJb;->i:LMb;

    if-eqz v0, :cond_1

    if-ne v0, v2, :cond_0

    iget-object v0, v5, LJb;->g:LTE1;

    iget-object v1, v5, LJb;->f:Ljd;

    :try_start_0
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    goto/16 :goto_2

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iget-object v0, v7, LMb;->c:Ljd;

    iget-object v3, v7, LMb;->a:Lmf2;

    check-cast v3, Lnf2;

    iget-object v3, v3, Lnf2;->a:Lkotlin/jvm/functions/Function1;

    iget-object v4, v5, LJb;->j:Ljava/lang/Object;

    invoke-interface {v3, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lpd;

    iput-object v3, v0, Ljd;->c:Lpd;

    iget-object v0, v1, Lj62;->c:Ljava/lang/Object;

    iget-object v3, v7, LMb;->e:LOl1;

    invoke-virtual {v3, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, v7, LMb;->d:LOl1;

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v3}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, v7, LMb;->c:Ljd;

    iget-object v3, v0, Ljd;->b:LOl1;

    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v10

    iget-object v3, v0, Ljd;->c:Lpd;

    invoke-static {v3}, LYI;->f(Lpd;)Lpd;

    move-result-object v11

    iget-wide v12, v0, Ljd;->d:J

    iget-boolean v3, v0, Ljd;->f:Z

    new-instance v8, Ljd;

    iget-object v9, v0, Ljd;->a:Lmf2;

    const-wide/high16 v14, -0x8000000000000000L

    move/from16 v16, v3

    invoke-direct/range {v8 .. v16}, Ljd;-><init>(Lmf2;Ljava/lang/Object;Lpd;JJZ)V

    move-object v0, v8

    new-instance v8, LTE1;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    iget-wide v3, v5, LJb;->l:J

    move-wide v9, v3

    new-instance v4, LIb;

    const/4 v3, 0x0

    invoke-direct {v4, v7, v0, v8, v3}, LIb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v0, v5, LJb;->f:Ljd;

    iput-object v8, v5, LJb;->g:LTE1;

    iput v2, v5, LJb;->h:I

    move-wide v2, v9

    invoke-static/range {v0 .. v5}, LeM;->d(Ljd;LSc;JLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v6, :cond_2

    return-object v6

    :cond_2
    move-object v1, v0

    move-object v0, v8

    :goto_0
    iget-boolean v0, v0, LTE1;->a:Z

    if-eqz v0, :cond_3

    sget-object v0, LXc;->a:LXc;

    goto :goto_1

    :cond_3
    sget-object v0, LXc;->b:LXc;

    :goto_1
    invoke-static {v7}, LMb;->b(LMb;)V

    new-instance v2, Lgd;

    invoke-direct {v2, v1, v0}, Lgd;-><init>(Ljd;LXc;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    return-object v2

    :goto_2
    invoke-static {v7}, LMb;->b(LMb;)V

    throw v0
.end method
