.class public final LQ31;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LWf0;

.field public g:LR31;

.field public h:[J

.field public i:I

.field public j:I

.field public k:I

.field public l:I

.field public m:J

.field public n:I

.field public synthetic o:Ljava/lang/Object;

.field public final synthetic p:LR31;

.field public final synthetic q:LWf0;


# direct methods
.method public constructor <init>(LR31;LWf0;LyF;)V
    .locals 0

    iput-object p1, p0, LQ31;->p:LR31;

    iput-object p2, p0, LQ31;->q:LWf0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LQ31;

    iget-object v1, p0, LQ31;->p:LR31;

    iget-object v2, p0, LQ31;->q:LWf0;

    invoke-direct {v0, v1, v2, p2}, LQ31;-><init>(LR31;LWf0;LyF;)V

    iput-object p1, v0, LQ31;->o:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LrQ1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LQ31;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LQ31;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LQ31;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v0, p0

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LQ31;->n:I

    const/4 v3, 0x0

    const/16 v4, 0x8

    const/4 v5, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v5, :cond_0

    iget v2, v0, LQ31;->l:I

    iget v6, v0, LQ31;->k:I

    iget-wide v7, v0, LQ31;->m:J

    iget v9, v0, LQ31;->j:I

    iget v10, v0, LQ31;->i:I

    iget-object v11, v0, LQ31;->h:[J

    iget-object v12, v0, LQ31;->g:LR31;

    iget-object v13, v0, LQ31;->f:LWf0;

    iget-object v14, v0, LQ31;->o:Ljava/lang/Object;

    check-cast v14, LrQ1;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v2, v0, LQ31;->o:Ljava/lang/Object;

    check-cast v2, LrQ1;

    iget-object v6, v0, LQ31;->p:LR31;

    iget-object v7, v6, LR31;->b:LP31;

    iget-object v7, v7, LP31;->a:[J

    array-length v8, v7

    add-int/lit8 v8, v8, -0x2

    if-ltz v8, :cond_5

    iget-object v9, v0, LQ31;->q:LWf0;

    move v10, v3

    :goto_0
    aget-wide v11, v7, v10

    not-long v13, v11

    const/4 v15, 0x7

    shl-long/2addr v13, v15

    and-long/2addr v13, v11

    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v13, v15

    cmp-long v13, v13, v15

    if-eqz v13, :cond_4

    sub-int v13, v10, v8

    not-int v13, v13

    ushr-int/lit8 v13, v13, 0x1f

    rsub-int/lit8 v13, v13, 0x8

    move-object v14, v2

    move v2, v3

    move-wide/from16 v19, v11

    move-object v12, v6

    move-object v11, v7

    move v6, v13

    move-object v13, v9

    move v9, v10

    move v10, v8

    move-wide/from16 v7, v19

    :goto_1
    if-ge v2, v6, :cond_3

    const-wide/16 v15, 0xff

    and-long/2addr v15, v7

    const-wide/16 v17, 0x80

    cmp-long v15, v15, v17

    if-gez v15, :cond_2

    shl-int/lit8 v3, v9, 0x3

    add-int/2addr v3, v2

    iput v3, v13, LWf0;->b:I

    iget-object v4, v12, LR31;->b:LP31;

    iget-object v4, v4, LP31;->b:[Ljava/lang/Object;

    aget-object v3, v4, v3

    iput-object v14, v0, LQ31;->o:Ljava/lang/Object;

    iput-object v13, v0, LQ31;->f:LWf0;

    iput-object v12, v0, LQ31;->g:LR31;

    iput-object v11, v0, LQ31;->h:[J

    iput v10, v0, LQ31;->i:I

    iput v9, v0, LQ31;->j:I

    iput-wide v7, v0, LQ31;->m:J

    iput v6, v0, LQ31;->k:I

    iput v2, v0, LQ31;->l:I

    iput v5, v0, LQ31;->n:I

    invoke-virtual {v14, v0, v3}, LrQ1;->b(LyF;Ljava/lang/Object;)V

    sget-object v2, LTG;->a:LTG;

    return-object v1

    :cond_2
    :goto_2
    shr-long/2addr v7, v4

    add-int/2addr v2, v5

    goto :goto_1

    :cond_3
    if-ne v6, v4, :cond_5

    move v8, v10

    move-object v7, v11

    move-object v6, v12

    move-object v2, v14

    move v10, v9

    move-object v9, v13

    :cond_4
    if-eq v10, v8, :cond_5

    add-int/lit8 v10, v10, 0x1

    goto :goto_0

    :cond_5
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
