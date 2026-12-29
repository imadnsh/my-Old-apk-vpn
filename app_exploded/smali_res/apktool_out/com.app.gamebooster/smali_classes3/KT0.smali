.class public final LKT0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LYp1;

.field public final synthetic h:LB72;


# direct methods
.method public constructor <init>(LYp1;LB72;LyF;)V
    .locals 0

    iput-object p1, p0, LKT0;->g:LYp1;

    iput-object p2, p0, LKT0;->h:LB72;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LKT0;

    iget-object v0, p0, LKT0;->g:LYp1;

    iget-object v1, p0, LKT0;->h:LB72;

    invoke-direct {p1, v0, v1, p2}, LKT0;-><init>(LYp1;LB72;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LKT0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LKT0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LKT0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LKT0;->f:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v4, :cond_0

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v4, v0, LKT0;->f:I

    new-instance v2, LHT0;

    iget-object v5, v0, LKT0;->h:LB72;

    const/4 v6, 0x0

    invoke-direct {v2, v5, v6}, LHT0;-><init>(LB72;I)V

    new-instance v7, LIT0;

    invoke-direct {v7, v5, v6}, LIT0;-><init>(LB72;I)V

    new-instance v14, LIT0;

    invoke-direct {v14, v5, v4}, LIT0;-><init>(LB72;I)V

    new-instance v13, Lca;

    const/16 v8, 0x8

    invoke-direct {v13, v5, v8}, Lca;-><init>(Ljava/lang/Object;I)V

    sget v5, LgW;->a:F

    new-instance v12, Lmu;

    invoke-direct {v12, v2, v4}, Lmu;-><init>(Lkotlin/jvm/functions/Function1;I)V

    new-instance v15, LZV;

    invoke-direct {v15, v7, v6}, LZV;-><init>(Lte0;I)V

    new-instance v9, Ly2;

    const/16 v2, 0x15

    invoke-direct {v9, v2}, Ly2;-><init>(I)V

    new-instance v10, LXE1;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    new-instance v8, LeW;

    const/16 v16, 0x0

    const/4 v11, 0x0

    invoke-direct/range {v8 .. v16}, LeW;-><init>(Lte0;LXE1;LFg1;LHe0;Lkotlin/jvm/functions/Function2;Lte0;Lkotlin/jvm/functions/Function1;LyF;)V

    iget-object v2, v0, LKT0;->g:LYp1;

    invoke-static {v2, v8, v0}, LU51;->n(LYp1;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_2

    goto :goto_0

    :cond_2
    move-object v2, v3

    :goto_0
    if-ne v2, v1, :cond_3

    goto :goto_1

    :cond_3
    move-object v2, v3

    :goto_1
    if-ne v2, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v2, v3

    :goto_2
    if-ne v2, v1, :cond_5

    return-object v1

    :cond_5
    return-object v3
.end method
