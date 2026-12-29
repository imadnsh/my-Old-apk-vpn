.class public final LiA;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly90;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ly90;

.field public final synthetic d:LGe0;


# direct methods
.method public constructor <init>(Lkotlin/Pair;LJ90;LHe0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LiA;->a:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, LiA;->b:Ljava/lang/Object;

    iput-object p2, p0, LiA;->c:Ly90;

    iput-object p3, p0, LiA;->d:LGe0;

    return-void
.end method

.method public constructor <init>(Ly90;Lg02;LHe0;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LiA;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LiA;->b:Ljava/lang/Object;

    iput-object p2, p0, LiA;->c:Ly90;

    check-cast p3, LP32;

    iput-object p3, p0, LiA;->d:LGe0;

    return-void
.end method

.method public constructor <init>(Ly90;Ly90;LHe0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LiA;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LiA;->b:Ljava/lang/Object;

    iput-object p2, p0, LiA;->c:Ly90;

    check-cast p3, LP32;

    iput-object p3, p0, LiA;->d:LGe0;

    return-void
.end method


# virtual methods
.method public final collect(LA90;LyF;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, LiA;->a:I

    const/4 v1, 0x0

    iget-object v2, p0, LiA;->d:LGe0;

    const/4 v3, 0x1

    const/4 v4, 0x2

    sget-object v5, LTi2;->a:LTi2;

    iget-object v6, p0, LiA;->b:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v6, Ly90;

    iget-object v0, p0, LiA;->c:Ly90;

    check-cast v0, Lg02;

    new-array v4, v4, [Ly90;

    const/4 v7, 0x0

    aput-object v6, v4, v7

    aput-object v0, v4, v3

    sget-object v0, LLH;->u:LLH;

    new-instance v3, Lsa0;

    check-cast v2, LP32;

    invoke-direct {v3, v2, v1}, Lsa0;-><init>(LHe0;LyF;)V

    invoke-static {p2, p1, v0, v3, v4}, LYI;->e(LyF;LA90;Lte0;LHe0;[Ly90;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    move-object v5, p1

    :cond_0
    return-object v5

    :pswitch_0
    instance-of v0, p2, Lqa0;

    if-eqz v0, :cond_1

    move-object v0, p2

    check-cast v0, Lqa0;

    iget v2, v0, Lqa0;->g:I

    const/high16 v7, -0x80000000

    and-int v8, v2, v7

    if-eqz v8, :cond_1

    sub-int/2addr v2, v7

    iput v2, v0, Lqa0;->g:I

    goto :goto_0

    :cond_1
    new-instance v0, Lqa0;

    invoke-direct {v0, p0, p2}, Lqa0;-><init>(LiA;LyF;)V

    :goto_0
    iget-object p2, v0, Lqa0;->f:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v7, v0, Lqa0;->g:I

    if-eqz v7, :cond_4

    if-eq v7, v3, :cond_3

    if-ne v7, v4, :cond_2

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    iget-object p1, v0, Lqa0;->k:LYE1;

    iget-object v3, v0, Lqa0;->j:LA90;

    iget-object v6, v0, Lqa0;->i:LiA;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, LYE1;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    check-cast v6, Lkotlin/Pair;

    iput-object v6, p2, LYE1;->a:Ljava/lang/Object;

    iput-object p0, v0, Lqa0;->i:LiA;

    iput-object p1, v0, Lqa0;->j:LA90;

    iput-object p2, v0, Lqa0;->k:LYE1;

    iput v3, v0, Lqa0;->g:I

    invoke-interface {p1, v6, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v2, :cond_5

    goto :goto_2

    :cond_5
    move-object v6, p0

    move-object v3, p1

    move-object p1, p2

    :goto_1
    iget-object p2, v6, LiA;->c:Ly90;

    check-cast p2, LJ90;

    new-instance v7, LKc;

    iget-object v6, v6, LiA;->d:LGe0;

    check-cast v6, LHe0;

    const/4 v8, 0x3

    invoke-direct {v7, p1, v6, v3, v8}, LKc;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v1, v0, Lqa0;->i:LiA;

    iput-object v1, v0, Lqa0;->j:LA90;

    iput-object v1, v0, Lqa0;->k:LYE1;

    iput v4, v0, Lqa0;->g:I

    invoke-virtual {p2, v7, v0}, LJ90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_6

    :goto_2
    move-object v5, v2

    :cond_6
    :goto_3
    return-object v5

    :pswitch_1
    move-object v0, v6

    new-instance v6, LpA;

    move-object v7, v0

    check-cast v7, Ly90;

    move-object v10, v2

    check-cast v10, LP32;

    const/4 v11, 0x0

    iget-object v8, p0, LiA;->c:Ly90;

    move-object v9, p1

    invoke-direct/range {v6 .. v11}, LpA;-><init>(Ly90;Ly90;LA90;LHe0;LyF;)V

    invoke-static {v6, p2}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_7

    move-object v5, p1

    :cond_7
    return-object v5

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
