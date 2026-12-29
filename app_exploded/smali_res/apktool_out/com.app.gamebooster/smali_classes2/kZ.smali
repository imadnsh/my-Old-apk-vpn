.class public final LkZ;
.super Lu91;
.source "SourceFile"


# instance fields
.field public final a:LzF0;

.field public final b:LzF0;

.field public final c:LzF0;

.field public final d:Llg2;

.field public final e:Llg2;

.field public final f:Llg2;

.field public final g:Lexpo/modules/kotlin/jni/ExpectedType;

.field public final h:Lexpo/modules/kotlin/jni/ExpectedType;

.field public final i:Lexpo/modules/kotlin/jni/ExpectedType;


# direct methods
.method public constructor <init>(Log2;LzF0;)V
    .locals 5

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

    if-eqz v0, :cond_5

    iput-object v0, p0, LkZ;->a:LzF0;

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
    if-eqz v3, :cond_4

    iput-object v3, p0, LkZ;->b:LzF0;

    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object p2

    const/4 v4, 0x2

    invoke-static {v4, p2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LGF0;

    if-eqz p2, :cond_2

    iget-object v1, p2, LGF0;->b:LzF0;

    :cond_2
    if-eqz v1, :cond_3

    iput-object v1, p0, LkZ;->c:LzF0;

    invoke-virtual {p1, v0}, Log2;->a(LzF0;)Llg2;

    move-result-object p2

    iput-object p2, p0, LkZ;->d:Llg2;

    invoke-virtual {p1, v3}, Log2;->a(LzF0;)Llg2;

    move-result-object v0

    iput-object v0, p0, LkZ;->e:Llg2;

    invoke-virtual {p1, v1}, Log2;->a(LzF0;)Llg2;

    move-result-object p1

    iput-object p1, p0, LkZ;->f:Llg2;

    invoke-interface {p2}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object p2

    iput-object p2, p0, LkZ;->g:Lexpo/modules/kotlin/jni/ExpectedType;

    invoke-interface {v0}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object p2

    iput-object p2, p0, LkZ;->h:Lexpo/modules/kotlin/jni/ExpectedType;

    invoke-interface {p1}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object p1

    iput-object p1, p0, LkZ;->i:Lexpo/modules/kotlin/jni/ExpectedType;

    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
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
    .locals 3

    iget-object v0, p0, LkZ;->h:Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object v1, p0, LkZ;->i:Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object v2, p0, LkZ;->g:Lexpo/modules/kotlin/jni/ExpectedType;

    filled-new-array {v2, v0, v1}, [Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    invoke-static {v0}, Lfk0;->X([Lexpo/modules/kotlin/jni/ExpectedType;)Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    return-object v0
.end method

.method public final d(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;
    .locals 5

    const/4 p3, 0x3

    new-array p3, p3, [LzF0;

    const/4 v0, 0x0

    iget-object v1, p0, LkZ;->a:LzF0;

    aput-object v1, p3, v0

    const/4 v0, 0x1

    iget-object v1, p0, LkZ;->b:LzF0;

    aput-object v1, p3, v0

    const/4 v0, 0x2

    iget-object v1, p0, LkZ;->c:LzF0;

    aput-object v1, p3, v0

    invoke-static {p3}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p3

    new-instance v0, Lkotlin/Pair;

    iget-object v1, p0, LkZ;->g:Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object v2, p0, LkZ;->d:Llg2;

    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    iget-object v2, p0, LkZ;->h:Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object v3, p0, LkZ;->e:Llg2;

    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lkotlin/Pair;

    iget-object v3, p0, LkZ;->i:Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object v4, p0, LkZ;->f:Llg2;

    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, v1, v2}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {p1, p2, v0, p3}, Lqh2;->f(Ljava/lang/Object;Lhg;Ljava/util/List;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object p2

    new-instance v0, Lexpo/modules/kotlin/types/EitherOfThree;

    invoke-static {p2}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p2

    invoke-direct {v0, p1, p2, p3}, Lexpo/modules/kotlin/types/Either;-><init>(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/List;)V

    return-object v0
.end method
