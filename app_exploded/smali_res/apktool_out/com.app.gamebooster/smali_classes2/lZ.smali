.class public final LlZ;
.super Lu91;
.source "SourceFile"


# instance fields
.field public final a:LzF0;

.field public final b:LzF0;

.field public final c:Llg2;

.field public final d:Llg2;

.field public final e:Lexpo/modules/kotlin/jni/ExpectedType;

.field public final f:Lexpo/modules/kotlin/jni/ExpectedType;


# direct methods
.method public constructor <init>(Log2;LzF0;)V
    .locals 4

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

    if-eqz v0, :cond_3

    iput-object v0, p0, LlZ;->a:LzF0;

    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object p2

    const/4 v3, 0x1

    invoke-static {v3, p2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LGF0;

    if-eqz p2, :cond_1

    iget-object v1, p2, LGF0;->b:LzF0;

    :cond_1
    if-eqz v1, :cond_2

    iput-object v1, p0, LlZ;->b:LzF0;

    invoke-virtual {p1, v0}, Log2;->a(LzF0;)Llg2;

    move-result-object p2

    iput-object p2, p0, LlZ;->c:Llg2;

    invoke-virtual {p1, v1}, Log2;->a(LzF0;)Llg2;

    move-result-object p1

    iput-object p1, p0, LlZ;->d:Llg2;

    invoke-interface {p2}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object p2

    iput-object p2, p0, LlZ;->e:Lexpo/modules/kotlin/jni/ExpectedType;

    invoke-interface {p1}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object p1

    iput-object p1, p0, LlZ;->f:Lexpo/modules/kotlin/jni/ExpectedType;

    return-void

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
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
    .locals 2

    iget-object v0, p0, LlZ;->e:Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object v1, p0, LlZ;->f:Lexpo/modules/kotlin/jni/ExpectedType;

    filled-new-array {v0, v1}, [Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    invoke-static {v0}, Lfk0;->X([Lexpo/modules/kotlin/jni/ExpectedType;)Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    return-object v0
.end method

.method public final d(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;
    .locals 4

    const/4 p3, 0x2

    new-array p3, p3, [LzF0;

    const/4 v0, 0x0

    iget-object v1, p0, LlZ;->a:LzF0;

    aput-object v1, p3, v0

    const/4 v0, 0x1

    iget-object v1, p0, LlZ;->b:LzF0;

    aput-object v1, p3, v0

    invoke-static {p3}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p3

    new-instance v0, Lkotlin/Pair;

    iget-object v1, p0, LlZ;->e:Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object v2, p0, LlZ;->c:Llg2;

    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    iget-object v2, p0, LlZ;->f:Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object v3, p0, LlZ;->d:Llg2;

    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, v1}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {p1, p2, v0, p3}, Lqh2;->f(Ljava/lang/Object;Lhg;Ljava/util/List;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object p2

    new-instance v0, Lexpo/modules/kotlin/types/Either;

    invoke-static {p2}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p2

    invoke-direct {v0, p1, p2, p3}, Lexpo/modules/kotlin/types/Either;-><init>(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/List;)V

    return-object v0
.end method
