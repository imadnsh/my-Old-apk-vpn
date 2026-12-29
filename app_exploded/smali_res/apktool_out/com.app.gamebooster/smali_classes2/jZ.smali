.class public final LjZ;
.super Lu91;
.source "SourceFile"


# instance fields
.field public final a:LzF0;

.field public final b:LzF0;

.field public final c:LzF0;

.field public final d:LzF0;

.field public final e:Llg2;

.field public final f:Llg2;

.field public final g:Llg2;

.field public final h:Llg2;

.field public final i:Lexpo/modules/kotlin/jni/ExpectedType;

.field public final j:Lexpo/modules/kotlin/jni/ExpectedType;

.field public final k:Lexpo/modules/kotlin/jni/ExpectedType;

.field public final l:Lexpo/modules/kotlin/jni/ExpectedType;


# direct methods
.method public constructor <init>(Log2;LzF0;)V
    .locals 6

    const-string v0, "eitherType"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGF0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, LGF0;->b:LzF0;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    const-string v2, "Required value was null."

    if-eqz v0, :cond_7

    iput-object v0, p0, LjZ;->a:LzF0;

    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object v3

    const/4 v4, 0x1

    invoke-static {v4, v3}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LGF0;

    if-eqz v3, :cond_1

    iget-object v3, v3, LGF0;->b:LzF0;

    goto :goto_1

    :cond_1
    move-object v3, v1

    :goto_1
    if-eqz v3, :cond_6

    iput-object v3, p0, LjZ;->b:LzF0;

    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object v4

    const/4 v5, 0x2

    invoke-static {v5, v4}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LGF0;

    if-eqz v4, :cond_2

    iget-object v4, v4, LGF0;->b:LzF0;

    goto :goto_2

    :cond_2
    move-object v4, v1

    :goto_2
    if-eqz v4, :cond_5

    iput-object v4, p0, LjZ;->c:LzF0;

    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object p2

    const/4 v5, 0x3

    invoke-static {v5, p2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LGF0;

    if-eqz p2, :cond_3

    iget-object v1, p2, LGF0;->b:LzF0;

    :cond_3
    if-eqz v1, :cond_4

    iput-object v1, p0, LjZ;->d:LzF0;

    invoke-virtual {p1, v0}, Log2;->a(LzF0;)Llg2;

    move-result-object p2

    iput-object p2, p0, LjZ;->e:Llg2;

    invoke-virtual {p1, v3}, Log2;->a(LzF0;)Llg2;

    move-result-object v0

    iput-object v0, p0, LjZ;->f:Llg2;

    invoke-virtual {p1, v4}, Log2;->a(LzF0;)Llg2;

    move-result-object v2

    iput-object v2, p0, LjZ;->g:Llg2;

    invoke-virtual {p1, v1}, Log2;->a(LzF0;)Llg2;

    move-result-object p1

    iput-object p1, p0, LjZ;->h:Llg2;

    invoke-interface {p2}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object p2

    iput-object p2, p0, LjZ;->i:Lexpo/modules/kotlin/jni/ExpectedType;

    invoke-interface {v0}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object p2

    iput-object p2, p0, LjZ;->j:Lexpo/modules/kotlin/jni/ExpectedType;

    invoke-interface {v2}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object p2

    iput-object p2, p0, LjZ;->k:Lexpo/modules/kotlin/jni/ExpectedType;

    invoke-interface {p1}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object p1

    iput-object p1, p0, LjZ;->l:Lexpo/modules/kotlin/jni/ExpectedType;

    return-void

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final b()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final c()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 4

    iget-object v0, p0, LjZ;->k:Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object v1, p0, LjZ;->l:Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object v2, p0, LjZ;->i:Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object v3, p0, LjZ;->j:Lexpo/modules/kotlin/jni/ExpectedType;

    filled-new-array {v2, v3, v0, v1}, [Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    invoke-static {v0}, Lfk0;->X([Lexpo/modules/kotlin/jni/ExpectedType;)Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    return-object v0
.end method

.method public final d(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x4

    new-array v3, v2, [LzF0;

    const/4 v4, 0x0

    iget-object v5, v0, LjZ;->a:LzF0;

    aput-object v5, v3, v4

    const/4 v6, 0x1

    iget-object v7, v0, LjZ;->b:LzF0;

    aput-object v7, v3, v6

    const/4 v8, 0x2

    iget-object v9, v0, LjZ;->c:LzF0;

    aput-object v9, v3, v8

    const/4 v10, 0x3

    iget-object v11, v0, LjZ;->d:LzF0;

    aput-object v11, v3, v10

    invoke-static {v3}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    new-instance v12, Lkotlin/Pair;

    iget-object v13, v0, LjZ;->i:Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object v14, v0, LjZ;->e:Llg2;

    invoke-direct {v12, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, Lkotlin/Pair;

    iget-object v14, v0, LjZ;->j:Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object v15, v0, LjZ;->f:Llg2;

    invoke-direct {v13, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, Lkotlin/Pair;

    iget-object v15, v0, LjZ;->k:Lexpo/modules/kotlin/jni/ExpectedType;

    move/from16 p3, v4

    iget-object v4, v0, LjZ;->g:Llg2;

    invoke-direct {v14, v15, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v4, Lkotlin/Pair;

    iget-object v15, v0, LjZ;->l:Lexpo/modules/kotlin/jni/ExpectedType;

    move/from16 v16, v6

    iget-object v6, v0, LjZ;->h:Llg2;

    invoke-direct {v4, v15, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v12, v13, v14, v4}, [Lkotlin/Pair;

    move-result-object v4

    invoke-static {v4}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    new-array v2, v2, [LzF0;

    aput-object v5, v2, p3

    aput-object v7, v2, v16

    aput-object v9, v2, v8

    aput-object v11, v2, v10

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    move-object/from16 v5, p2

    invoke-static {v1, v5, v4, v2}, Lqh2;->f(Ljava/lang/Object;Lhg;Ljava/util/List;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v2

    new-instance v4, Lexpo/modules/kotlin/types/EitherOfFour;

    invoke-static {v2}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-direct {v4, v1, v2, v3}, Lexpo/modules/kotlin/types/Either;-><init>(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/List;)V

    return-object v4
.end method
