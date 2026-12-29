.class public final LhA;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ltv;

.field public g:[B

.field public h:I

.field public i:I

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:[Ly90;

.field public final synthetic m:Lte0;

.field public final synthetic n:LP32;

.field public final synthetic o:LA90;


# direct methods
.method public constructor <init>(LyF;LA90;Lte0;LHe0;[Ly90;)V
    .locals 0

    iput-object p5, p0, LhA;->l:[Ly90;

    iput-object p3, p0, LhA;->m:Lte0;

    check-cast p4, LP32;

    iput-object p4, p0, LhA;->n:LP32;

    iput-object p2, p0, LhA;->o:LA90;

    const/4 p2, 0x2

    invoke-direct {p0, p2, p1}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LhA;

    iget-object v4, p0, LhA;->n:LP32;

    iget-object v2, p0, LhA;->o:LA90;

    iget-object v3, p0, LhA;->m:Lte0;

    iget-object v5, p0, LhA;->l:[Ly90;

    move-object v1, p2

    invoke-direct/range {v0 .. v5}, LhA;-><init>(LyF;LA90;Lte0;LHe0;[Ly90;)V

    iput-object p1, v0, LhA;->k:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LhA;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LhA;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LhA;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v0, p0

    sget-object v1, LY51;->h:LpV;

    sget-object v2, LTG;->a:LTG;

    iget v3, v0, LhA;->j:I

    const/4 v4, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v3, :cond_3

    if-eq v3, v7, :cond_2

    if-eq v3, v6, :cond_1

    if-ne v3, v5, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    iget v3, v0, LhA;->i:I

    iget v8, v0, LhA;->h:I

    iget-object v9, v0, LhA;->g:[B

    iget-object v10, v0, LhA;->f:Ltv;

    iget-object v11, v0, LhA;->k:Ljava/lang/Object;

    check-cast v11, [Ljava/lang/Object;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v18, v11

    move v11, v3

    move-object v3, v9

    move-object/from16 v9, v18

    goto :goto_2

    :cond_2
    iget v3, v0, LhA;->i:I

    iget v8, v0, LhA;->h:I

    iget-object v9, v0, LhA;->g:[B

    iget-object v10, v0, LhA;->f:Ltv;

    iget-object v11, v0, LhA;->k:Ljava/lang/Object;

    check-cast v11, [Ljava/lang/Object;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v12, p1

    check-cast v12, LNv;

    iget-object v12, v12, LNv;->a:Ljava/lang/Object;

    move-object/from16 v18, v11

    move v11, v3

    move-object v3, v9

    move-object/from16 v9, v18

    goto :goto_3

    :cond_3
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v3, v0, LhA;->k:Ljava/lang/Object;

    check-cast v3, LSG;

    iget-object v8, v0, LhA;->l:[Ly90;

    array-length v8, v8

    if-nez v8, :cond_4

    goto :goto_4

    :cond_4
    new-array v9, v8, [Ljava/lang/Object;

    invoke-static {v4, v8, v1, v9}, Lli;->q0(IILjava/lang/Object;[Ljava/lang/Object;)V

    const/4 v10, 0x6

    const/4 v11, 0x0

    invoke-static {v8, v10, v11}, Luh0;->a(IILcr;)Ljr;

    move-result-object v16

    new-instance v15, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v15, v8}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    move v14, v4

    :goto_1
    if-ge v14, v8, :cond_5

    new-instance v12, LgA;

    iget-object v13, v0, LhA;->l:[Ly90;

    const/16 v17, 0x0

    invoke-direct/range {v12 .. v17}, LgA;-><init>([Ly90;ILjava/util/concurrent/atomic/AtomicInteger;Ljr;LyF;)V

    invoke-static {v3, v11, v11, v12, v5}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    add-int/lit8 v14, v14, 0x1

    goto :goto_1

    :cond_5
    new-array v3, v8, [B

    move v11, v4

    move-object/from16 v10, v16

    :cond_6
    :goto_2
    add-int/2addr v11, v7

    int-to-byte v11, v11

    iput-object v9, v0, LhA;->k:Ljava/lang/Object;

    iput-object v10, v0, LhA;->f:Ltv;

    iput-object v3, v0, LhA;->g:[B

    iput v8, v0, LhA;->h:I

    iput v11, v0, LhA;->i:I

    iput v7, v0, LhA;->j:I

    invoke-interface {v10, v0}, LAD1;->m(LP32;)Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v2, :cond_7

    goto :goto_5

    :cond_7
    :goto_3
    invoke-static {v12}, LNv;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LGu0;

    if-nez v12, :cond_8

    :goto_4
    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :cond_8
    iget v13, v12, LGu0;->a:I

    aget-object v14, v9, v13

    iget-object v12, v12, LGu0;->b:Ljava/lang/Object;

    aput-object v12, v9, v13

    if-ne v14, v1, :cond_9

    add-int/lit8 v8, v8, -0x1

    :cond_9
    aget-byte v12, v3, v13

    if-eq v12, v11, :cond_a

    int-to-byte v12, v11

    aput-byte v12, v3, v13

    invoke-interface {v10}, LAD1;->n()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v12}, LNv;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LGu0;

    if-nez v12, :cond_8

    :cond_a
    if-nez v8, :cond_6

    iget-object v12, v0, LhA;->m:Lte0;

    invoke-interface {v12}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, [Ljava/lang/Object;

    iget-object v13, v0, LhA;->o:LA90;

    iget-object v14, v0, LhA;->n:LP32;

    if-nez v12, :cond_b

    iput-object v9, v0, LhA;->k:Ljava/lang/Object;

    iput-object v10, v0, LhA;->f:Ltv;

    iput-object v3, v0, LhA;->g:[B

    iput v8, v0, LhA;->h:I

    iput v11, v0, LhA;->i:I

    iput v6, v0, LhA;->j:I

    invoke-interface {v14, v13, v9, v0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v2, :cond_6

    goto :goto_5

    :cond_b
    const/16 v15, 0xe

    invoke-static {v9, v4, v12, v4, v15}, Lli;->m0([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    iput-object v9, v0, LhA;->k:Ljava/lang/Object;

    iput-object v10, v0, LhA;->f:Ltv;

    iput-object v3, v0, LhA;->g:[B

    iput v8, v0, LhA;->h:I

    iput v11, v0, LhA;->i:I

    iput v5, v0, LhA;->j:I

    invoke-interface {v14, v13, v12, v0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v2, :cond_6

    :goto_5
    return-object v2
.end method
