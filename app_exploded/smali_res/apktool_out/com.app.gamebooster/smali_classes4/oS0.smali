.class public final LoS0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LoS0$a;
    }
.end annotation


# static fields
.field public static final synthetic m:I


# instance fields
.field public final a:Lln0;

.field public final b:Lgn0;

.field public final c:LbS0;

.field public final d:LZR0;

.field public final e:LSG;

.field public final f:LJ40;

.field public final g:Lv42;

.field public final h:Lv42;

.field public final i:Lj41;

.field public j:Ljava/util/Map;

.field public final k:LQA;

.field public final l:LFR0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LoS0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LoS0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lln0;Lgn0;LbS0;LZR0;LSG;LJ40;)V
    .locals 7

    const-string v0, "platformProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "httpSender"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "topLevelFields"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "perEventFields"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "retrier"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LoS0;->a:Lln0;

    .line 3
    iput-object p2, p0, LoS0;->b:Lgn0;

    .line 4
    iput-object p3, p0, LoS0;->c:LbS0;

    .line 5
    iput-object p4, p0, LoS0;->d:LZR0;

    .line 6
    iput-object p5, p0, LoS0;->e:LSG;

    .line 7
    iput-object p6, p0, LoS0;->f:LJ40;

    .line 8
    new-instance p1, LoS0$c;

    invoke-direct {p1, p0}, LoS0$c;-><init>(LoS0;)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LoS0;->g:Lv42;

    .line 9
    new-instance p1, LoS0$d;

    invoke-direct {p1, p0}, LoS0$d;-><init>(LoS0;)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LoS0;->h:Lv42;

    .line 10
    new-instance p1, Lj41;

    invoke-direct {p1}, Lj41;-><init>()V

    .line 11
    iput-object p1, p0, LoS0;->i:Lj41;

    .line 12
    invoke-static {}, LC90;->a()LQA;

    move-result-object p1

    iput-object p1, p0, LoS0;->k:LQA;

    .line 13
    new-instance v0, LFR0;

    .line 14
    new-instance v6, LoS0$b;

    invoke-direct {v6, p0}, LoS0$b;-><init>(Ljava/lang/Object;)V

    const/16 v2, 0x64

    const/16 v3, 0x64

    const-wide/16 v4, 0x3e8

    move-object v1, p5

    .line 15
    invoke-direct/range {v0 .. v6}, LFR0;-><init>(LSG;IIJLkotlin/jvm/functions/Function2;)V

    iput-object v0, p0, LoS0;->l:LFR0;

    return-void
.end method

.method public constructor <init>(Lln0;Lgn0;LbS0;LZR0;LSG;LJ40;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 7

    and-int/lit8 p8, p7, 0x10

    if-eqz p8, :cond_0

    .line 16
    invoke-static {}, LYI;->b()Lk32;

    move-result-object p5

    .line 17
    sget-object p8, LJU;->a:LAP;

    .line 18
    invoke-static {p5, p8}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p5

    .line 19
    invoke-static {p5}, LZI;->b(LHG;)LuF;

    move-result-object p5

    :cond_0
    move-object v5, p5

    and-int/lit8 p5, p7, 0x20

    if-eqz p5, :cond_1

    .line 20
    new-instance p6, LJ40;

    const/4 p5, 0x3

    const/4 p7, 0x0

    invoke-direct {p6, p7, p7, p5, p7}, LJ40;-><init>(LtI1;Lte0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v6, p6

    .line 21
    invoke-direct/range {v0 .. v6}, LoS0;-><init>(Lln0;Lgn0;LbS0;LZR0;LSG;LJ40;)V

    return-void
.end method

.method public static final b(LoS0;[BLAF;)Ljava/lang/Enum;
    .locals 6

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p2, LpS0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LpS0;

    iget v1, v0, LpS0;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LpS0;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LpS0;

    invoke-direct {v0, p0, p2}, LpS0;-><init>(LoS0;LyF;)V

    :goto_0
    iget-object p2, v0, LpS0;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LpS0;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iget-object p2, p0, LoS0;->b:Lgn0;

    new-instance v2, LdS0;

    iget-object v4, p0, LoS0;->g:Lv42;

    invoke-virtual {v4}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    iget-object p0, p0, LoS0;->h:Lv42;

    invoke-virtual {p0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/Map;

    const-string v5, "application/x-protobuf"

    invoke-direct {v2, v4, p0, v5, p1}, LdS0;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;[B)V

    iput v3, v0, LpS0;->h:I

    check-cast p2, LYe1;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p0, LJU;->a:LAP;

    sget-object p0, LIO;->b:LIO;

    new-instance p1, LZe1;

    const/4 v3, 0x0

    invoke-direct {p1, v2, p2, v3}, LZe1;-><init>(LdS0;LYe1;LyF;)V

    invoke-static {p0, p1, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p2, LeS0;

    iget-boolean p0, p2, LeS0;->a:Z

    iget p1, p2, LeS0;->b:I

    invoke-static {p1, p0}, LXR0;->a(IZ)LI40;

    move-result-object p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object p0

    :catch_0
    sget-object p0, LI40;->RETRYABLE:LI40;

    return-object p0

    :catch_1
    move-exception p0

    throw p0
.end method

.method public static final c(LoS0;Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 7

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p2, LqS0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LqS0;

    iget v1, v0, LqS0;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LqS0;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LqS0;

    invoke-direct {v0, p0, p2}, LqS0;-><init>(LoS0;LyF;)V

    :goto_0
    iget-object p2, v0, LqS0;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LqS0;->k:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, LqS0;->h:LNg1;

    iget-object p1, v0, LqS0;->g:Ljava/util/List;

    check-cast p1, Ljava/util/List;

    iget-object v2, v0, LqS0;->f:LoS0;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p2, LNg1;->a:LNg1;

    iput-object p0, v0, LqS0;->f:LoS0;

    move-object v2, p1

    check-cast v2, Ljava/util/List;

    iput-object v2, v0, LqS0;->g:Ljava/util/List;

    iput-object p2, v0, LqS0;->h:LNg1;

    iput v4, v0, LqS0;->k:I

    invoke-virtual {p0, v0}, LoS0;->d(LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v6, v2

    move-object v2, p0

    move-object p0, p2

    move-object p2, v6

    :goto_1
    check-cast p2, Ljava/util/Map;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2, p1}, LNg1;->a(Ljava/util/Map;Ljava/util/List;)[B

    move-result-object p0

    iget-object p1, v2, LoS0;->f:LJ40;

    iget-object p2, v2, LoS0;->k:LQA;

    new-instance v4, LrS0;

    const/4 v5, 0x0

    invoke-direct {v4, v2, p0, v5}, LrS0;-><init>(LoS0;[BLyF;)V

    iput-object v5, v0, LqS0;->f:LoS0;

    iput-object v5, v0, LqS0;->g:Ljava/util/List;

    iput-object v5, v0, LqS0;->h:LNg1;

    iput v3, v0, LqS0;->k:I

    invoke-virtual {p1, p2, v4, v0}, LJ40;->a(LQA;LrS0;LAF;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public final a(LiS0;LyF;)Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, LoS0;->d:LZR0;

    invoke-virtual {v0}, LZR0;->a()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p1, LiS0;->c:Ljava/util/Map;

    invoke-static {v0, v1}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v5

    new-instance v2, LD00;

    iget-object v3, p1, LiS0;->a:LkS0;

    iget-object v4, p1, LiS0;->b:Ljava/lang/String;

    iget-object v0, p1, LiS0;->e:Ljava/lang/Long;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    :goto_0
    move-wide v6, v0

    goto :goto_1

    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const-wide/32 v6, 0xf4240

    mul-long/2addr v0, v6

    goto :goto_0

    :goto_1
    iget-object v8, p1, LiS0;->d:Ljava/util/Map;

    invoke-direct/range {v2 .. v8}, LD00;-><init>(LkS0;Ljava/lang/String;Ljava/util/Map;JLjava/util/Map;)V

    check-cast p2, LAF;

    iget-object p1, p0, LoS0;->l:LFR0;

    invoke-virtual {p1, v2, p2}, LFR0;->b(LD00;LAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_1

    return-object p1

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final d(LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p1, LsS0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LsS0;

    iget v1, v0, LsS0;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LsS0;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LsS0;

    invoke-direct {v0, p0, p1}, LsS0;-><init>(LoS0;LyF;)V

    :goto_0
    iget-object p1, v0, LsS0;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LsS0;->j:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v1, v0, LsS0;->g:Lkotlinx/coroutines/sync/Mutex;

    iget-object v0, v0, LsS0;->f:LoS0;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p1

    goto :goto_5

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, LsS0;->g:Lkotlinx/coroutines/sync/Mutex;

    iget-object v4, v0, LsS0;->f:LoS0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, v2

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, LsS0;->f:LoS0;

    iget-object p1, p0, LoS0;->i:Lj41;

    iput-object p1, v0, LsS0;->g:Lkotlinx/coroutines/sync/Mutex;

    iput v4, v0, LsS0;->j:I

    invoke-virtual {p1, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v4, p0

    :goto_1
    :try_start_1
    iget-object v2, v4, LoS0;->j:Ljava/util/Map;

    if-nez v2, :cond_6

    iget-object v2, v4, LoS0;->c:LbS0;

    iput-object v4, v0, LsS0;->f:LoS0;

    iput-object p1, v0, LsS0;->g:Lkotlinx/coroutines/sync/Mutex;

    iput v3, v0, LsS0;->j:I

    invoke-virtual {v2, v0}, LbS0;->a(LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v0, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    move-object v1, p1

    move-object p1, v0

    move-object v0, v4

    :goto_3
    :try_start_2
    move-object v2, p1

    check-cast v2, Ljava/util/Map;

    iput-object v2, v0, LoS0;->j:Ljava/util/Map;

    move-object v2, p1

    check-cast v2, Ljava/util/Map;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object p1, v1

    goto :goto_4

    :catchall_1
    move-exception v0

    move-object v1, p1

    move-object p1, v0

    goto :goto_5

    :cond_6
    :goto_4
    check-cast p1, Lj41;

    invoke-virtual {p1, v5}, Lj41;->g(Ljava/lang/Object;)V

    return-object v2

    :goto_5
    check-cast v1, Lj41;

    invoke-virtual {v1, v5}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method

.method public final e([BLAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, LtS0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LtS0;

    iget v1, v0, LtS0;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LtS0;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LtS0;

    invoke-direct {v0, p0, p2}, LtS0;-><init>(LoS0;LyF;)V

    :goto_0
    iget-object p2, v0, LtS0;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LtS0;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, LdS0;

    iget-object v2, p0, LoS0;->g:Lv42;

    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v4, p0, LoS0;->h:Lv42;

    invoke-virtual {v4}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map;

    const-string v5, "application/x-protobuf"

    invoke-direct {p2, v2, v4, v5, p1}, LdS0;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;[B)V

    iput v3, v0, LtS0;->h:I

    iget-object p1, p0, LoS0;->b:Lgn0;

    check-cast p1, LYe1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LJU;->a:LAP;

    sget-object v2, LIO;->b:LIO;

    new-instance v3, LZe1;

    const/4 v4, 0x0

    invoke-direct {v3, p2, p1, v4}, LZe1;-><init>(LdS0;LYe1;LyF;)V

    invoke-static {v2, v3, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p2, LeS0;

    iget-boolean p1, p2, LeS0;->a:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final f()V
    .locals 2

    iget-object v0, p0, LoS0;->k:LQA;

    sget-object v1, LTi2;->a:LTi2;

    invoke-virtual {v0, v1}, LnB0;->T(Ljava/lang/Object;)Z

    const/4 v0, 0x0

    :try_start_0
    new-instance v1, LvS0;

    invoke-direct {v1, p0, v0}, LvS0;-><init>(LoS0;LyF;)V

    invoke-static {v1}, Lth0;->U(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    iget-object v1, p0, LoS0;->e:LSG;

    invoke-static {v1, v0}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    return-void
.end method
