.class public final LbS;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Ljava/util/Set;

.field public static final c:Ljava/util/Set;

.field public static final d:Lo01;

.field public static final e:Lo01;


# instance fields
.field public a:LMR;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, LiI0;->e:LiI0;

    invoke-static {v0}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, LbS;->b:Ljava/util/Set;

    sget-object v0, LiI0;->f:LiI0;

    sget-object v1, LiI0;->i:LiI0;

    filled-new-array {v0, v1}, [LiI0;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, LbS;->c:Ljava/util/Set;

    new-instance v0, Lo01;

    const/4 v1, 0x2

    const/4 v2, 0x1

    filled-new-array {v2, v2, v1}, [I

    move-result-object v1

    const/4 v3, 0x0

    invoke-direct {v0, v1, v3}, Lo01;-><init>([IZ)V

    new-instance v0, Lo01;

    const/16 v1, 0xb

    filled-new-array {v2, v2, v1}, [I

    move-result-object v1

    invoke-direct {v0, v1, v3}, Lo01;-><init>([IZ)V

    sput-object v0, LbS;->d:Lo01;

    new-instance v0, Lo01;

    const/16 v1, 0xd

    filled-new-array {v2, v2, v1}, [I

    move-result-object v1

    invoke-direct {v0, v1, v3}, Lo01;-><init>([IZ)V

    sput-object v0, LbS;->e:Lo01;

    return-void
.end method


# virtual methods
.method public final a(LUj1;LEF1;)LiS;
    .locals 13

    const-string v1, "Could not read data from "

    const-string v0, "kotlinClass"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p2, LEF1;->b:LjI0;

    iget-object v2, v0, LjI0;->c:[Ljava/lang/String;

    if-nez v2, :cond_0

    iget-object v2, v0, LjI0;->d:[Ljava/lang/String;

    :cond_0
    const/4 v3, 0x0

    if-eqz v2, :cond_1

    iget-object v4, v0, LjI0;->a:LiI0;

    sget-object v5, LbS;->c:Ljava/util/Set;

    invoke-interface {v5, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_0

    :cond_1
    move-object v2, v3

    :goto_0
    if-nez v2, :cond_2

    goto :goto_3

    :cond_2
    iget-object v8, v0, LjI0;->b:Lo01;

    iget-object v0, v0, LjI0;->e:[Ljava/lang/String;

    if-nez v0, :cond_3

    goto :goto_3

    :cond_3
    :try_start_0
    invoke-static {v2, v0}, LFD0;->h([Ljava/lang/String;[Ljava/lang/String;)Lkotlin/Pair;

    move-result-object v0
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_1

    :catch_0
    move-exception v0

    :try_start_1
    new-instance v2, Ljava/lang/IllegalStateException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, LEF1;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    invoke-virtual {p0}, LbS;->c()LMR;

    move-result-object v1

    iget-object v1, v1, LMR;->c:Ljava/lang/Object;

    check-cast v1, LTA1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, LbS;->e()Lo01;

    move-result-object v1

    invoke-virtual {v8, v1}, Lo01;->b(Lo01;)Z

    move-result v1

    if-nez v1, :cond_5

    move-object v0, v3

    :goto_2
    if-nez v0, :cond_4

    :goto_3
    return-object v3

    :cond_4
    iget-object v1, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    move-object v5, v1

    check-cast v5, LkD0;

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lou1;

    new-instance v2, LlD0;

    invoke-virtual {p0, p2}, LbS;->d(LEF1;)Lvu0;

    invoke-virtual {p0, p2}, LbS;->f(LEF1;)Z

    move-result v6

    invoke-virtual {p0, p2}, LbS;->b(LEF1;)LYR;

    move-result-object v7

    move-object v3, p2

    invoke-direct/range {v2 .. v7}, LlD0;-><init>(LEF1;Lou1;LkD0;ZLYR;)V

    new-instance p2, LiS;

    invoke-virtual {p0}, LbS;->c()LMR;

    move-result-object v10

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "scope for "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " in "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    sget-object v12, LLH;->e:LLH;

    move-object v9, v2

    move-object v6, v4

    move-object v7, v5

    move-object v5, p1

    move-object v4, p2

    invoke-direct/range {v4 .. v12}, LiS;-><init>(LUj1;Lou1;Lq41;LRn;LlD0;LMR;Ljava/lang/String;Lte0;)V

    return-object v4

    :cond_5
    throw v0
.end method

.method public final b(LEF1;)LYR;
    .locals 1

    invoke-virtual {p0}, LbS;->c()LMR;

    move-result-object v0

    iget-object v0, v0, LMR;->c:Ljava/lang/Object;

    check-cast v0, LTA1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, LEF1;->b:LjI0;

    iget p1, p1, LjI0;->g:I

    and-int/lit8 v0, p1, 0x10

    if-eqz v0, :cond_1

    and-int/lit8 p1, p1, 0x20

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, LYR;->b:LYR;

    return-object p1

    :cond_1
    :goto_0
    sget-object p1, LYR;->a:LYR;

    return-object p1
.end method

.method public final c()LMR;
    .locals 1

    iget-object v0, p0, LbS;->a:LMR;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "components"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final d(LEF1;)Lvu0;
    .locals 8

    invoke-virtual {p0}, LbS;->c()LMR;

    move-result-object v0

    iget-object v0, v0, LMR;->c:Ljava/lang/Object;

    check-cast v0, LTA1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p1, LEF1;->b:LjI0;

    iget-object v0, v0, LjI0;->b:Lo01;

    invoke-virtual {p0}, LbS;->e()Lo01;

    move-result-object v1

    invoke-virtual {v0, v1}, Lo01;->b(Lo01;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance v0, Lvu0;

    iget-object v1, p1, LEF1;->b:LjI0;

    iget-object v1, v1, LjI0;->b:Lo01;

    sget-object v2, Lo01;->g:Lo01;

    invoke-virtual {p0}, LbS;->e()Lo01;

    move-result-object v3

    invoke-virtual {p0}, LbS;->e()Lo01;

    move-result-object v4

    iget-boolean v5, v1, Lo01;->f:Z

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v5, :cond_1

    move-object v5, v2

    goto :goto_0

    :cond_1
    sget-object v5, Lo01;->h:Lo01;

    :goto_0
    iget v6, v5, LRn;->b:I

    iget v7, v4, LRn;->b:I

    if-le v6, v7, :cond_2

    goto :goto_1

    :cond_2
    if-ge v6, v7, :cond_3

    goto :goto_2

    :cond_3
    iget v6, v5, LRn;->c:I

    iget v7, v4, LRn;->c:I

    if-le v6, v7, :cond_4

    :goto_1
    move-object v4, v5

    :cond_4
    :goto_2
    invoke-virtual {p1}, LEF1;->a()Ljava/lang/String;

    move-result-object v5

    invoke-direct/range {v0 .. v5}, Lvu0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lo01;Lo01;Ljava/lang/String;)V

    return-object v0
.end method

.method public final e()Lo01;
    .locals 1

    invoke-virtual {p0}, LbS;->c()LMR;

    move-result-object v0

    iget-object v0, v0, LMR;->c:Ljava/lang/Object;

    check-cast v0, LTA1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lo01;->g:Lo01;

    return-object v0
.end method

.method public final f(LEF1;)Z
    .locals 2

    invoke-virtual {p0}, LbS;->c()LMR;

    move-result-object v0

    iget-object v0, v0, LMR;->c:Ljava/lang/Object;

    check-cast v0, LTA1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, LbS;->c()LMR;

    move-result-object v0

    iget-object v0, v0, LMR;->c:Ljava/lang/Object;

    check-cast v0, LTA1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, LEF1;->b:LjI0;

    iget v0, p1, LjI0;->g:I

    and-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object p1, p1, LjI0;->b:Lo01;

    sget-object v0, LbS;->d:Lo01;

    invoke-virtual {p1, v0}, LRn;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    return v1
.end method

.method public final g(LEF1;)LZw;
    .locals 6

    const-string v0, "Could not read data from "

    iget-object v1, p1, LEF1;->b:LjI0;

    iget-object v2, v1, LjI0;->c:[Ljava/lang/String;

    if-nez v2, :cond_0

    iget-object v2, v1, LjI0;->d:[Ljava/lang/String;

    :cond_0
    const/4 v3, 0x0

    if-eqz v2, :cond_1

    iget-object v4, v1, LjI0;->a:LiI0;

    sget-object v5, LbS;->b:Ljava/util/Set;

    invoke-interface {v5, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_0

    :cond_1
    move-object v2, v3

    :goto_0
    if-nez v2, :cond_2

    goto :goto_3

    :cond_2
    iget-object v4, v1, LjI0;->b:Lo01;

    iget-object v1, v1, LjI0;->e:[Ljava/lang/String;

    if-nez v1, :cond_3

    goto :goto_3

    :cond_3
    :try_start_0
    invoke-static {v2, v1}, LFD0;->f([Ljava/lang/String;[Ljava/lang/String;)Lkotlin/Pair;

    move-result-object v0
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_1

    :catch_0
    move-exception v1

    :try_start_1
    new-instance v2, Ljava/lang/IllegalStateException;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, LEF1;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    invoke-virtual {p0}, LbS;->c()LMR;

    move-result-object v1

    iget-object v1, v1, LMR;->c:Ljava/lang/Object;

    check-cast v1, LTA1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, LbS;->e()Lo01;

    move-result-object v1

    invoke-virtual {v4, v1}, Lo01;->b(Lo01;)Z

    move-result v1

    if-nez v1, :cond_5

    move-object v0, v3

    :goto_2
    if-nez v0, :cond_4

    :goto_3
    return-object v3

    :cond_4
    iget-object v1, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v1, LkD0;

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v0, LUt1;

    new-instance v2, LoI0;

    invoke-virtual {p0, p1}, LbS;->d(LEF1;)Lvu0;

    new-instance v3, LFq1;

    invoke-virtual {p0, p1}, LbS;->f(LEF1;)Z

    move-result v5

    invoke-direct {v3, v5}, LFq1;-><init>(Z)V

    invoke-virtual {p0, p1}, LbS;->b(LEF1;)LYR;

    move-result-object v5

    invoke-direct {v2, p1, v3, v5}, LoI0;-><init>(LEF1;LFq1;LYR;)V

    new-instance p1, LZw;

    invoke-direct {p1, v1, v0, v4, v2}, LZw;-><init>(Lq41;LUt1;LRn;LIX1;)V

    return-object p1

    :cond_5
    throw v0
.end method
