.class public final LjM;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LSc;


# instance fields
.field public a:J

.field public final b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;

.field public final g:Ljava/lang/Object;

.field public final h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lio/sentry/android/core/internal/util/p;)V
    .locals 2

    .line 38
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 39
    iput-object v0, p0, LjM;->c:Ljava/lang/Object;

    .line 40
    iput-object v0, p0, LjM;->d:Ljava/lang/Object;

    .line 41
    iput-object v0, p0, LjM;->e:Ljava/lang/Object;

    .line 42
    new-instance v0, Ljava/util/concurrent/ConcurrentLinkedDeque;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentLinkedDeque;-><init>()V

    iput-object v0, p0, LjM;->f:Ljava/lang/Object;

    .line 43
    new-instance v0, Ljava/util/concurrent/ConcurrentLinkedDeque;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentLinkedDeque;-><init>()V

    iput-object v0, p0, LjM;->g:Ljava/lang/Object;

    .line 44
    new-instance v0, Ljava/util/concurrent/ConcurrentLinkedDeque;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentLinkedDeque;-><init>()V

    iput-object v0, p0, LjM;->h:Ljava/lang/Object;

    const-wide/16 v0, 0x0

    .line 45
    iput-wide v0, p0, LjM;->a:J

    .line 46
    iput-object p1, p0, LjM;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LkM;Lmf2;Ljava/lang/Object;Lpd;)V
    .locals 8

    .line 1
    new-instance v0, Lqm2;

    iget-object p1, p1, LkM;->a:Lr90;

    invoke-direct {v0, p1}, Lqm2;-><init>(Lr90;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object v0, p0, LjM;->b:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, LjM;->c:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, LjM;->d:Ljava/lang/Object;

    .line 6
    check-cast p2, Lnf2;

    .line 7
    iget-object p1, p2, Lnf2;->a:Lkotlin/jvm/functions/Function1;

    .line 8
    invoke-interface {p1, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lpd;

    iput-object p1, p0, LjM;->f:Ljava/lang/Object;

    .line 9
    invoke-static {p4}, LYI;->f(Lpd;)Lpd;

    move-result-object p3

    iput-object p3, p0, LjM;->g:Ljava/lang/Object;

    .line 10
    iget-object p2, p2, Lnf2;->b:Lkotlin/jvm/functions/Function1;

    .line 11
    iget-object p3, v0, Lqm2;->d:Lpd;

    if-nez p3, :cond_0

    .line 12
    invoke-virtual {p1}, Lpd;->c()Lpd;

    move-result-object p3

    .line 13
    iput-object p3, v0, Lqm2;->d:Lpd;

    .line 14
    :cond_0
    iget-object p3, v0, Lqm2;->d:Lpd;

    const/4 v1, 0x0

    const-string v2, "targetVector"

    if-eqz p3, :cond_8

    invoke-virtual {p3}, Lpd;->b()I

    move-result p3

    const/4 v3, 0x0

    :goto_0
    if-ge v3, p3, :cond_2

    .line 15
    iget-object v4, v0, Lqm2;->d:Lpd;

    if-eqz v4, :cond_1

    invoke-virtual {p1, v3}, Lpd;->a(I)F

    move-result v5

    invoke-virtual {p4, v3}, Lpd;->a(I)F

    move-result v6

    iget-object v7, v0, Lqm2;->a:Lr90;

    invoke-interface {v7, v5, v6}, Lr90;->k(FF)F

    move-result v5

    invoke-virtual {v4, v5, v3}, Lpd;->e(FI)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    .line 16
    :cond_2
    iget-object p3, v0, Lqm2;->d:Lpd;

    if-eqz p3, :cond_7

    .line 17
    invoke-interface {p2, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    iput-object p2, p0, LjM;->e:Ljava/lang/Object;

    .line 18
    iget-object p2, v0, Lqm2;->c:Lpd;

    if-nez p2, :cond_3

    .line 19
    invoke-virtual {p1}, Lpd;->c()Lpd;

    move-result-object p2

    .line 20
    iput-object p2, v0, Lqm2;->c:Lpd;

    .line 21
    :cond_3
    iget-object p2, v0, Lqm2;->c:Lpd;

    if-eqz p2, :cond_6

    invoke-virtual {p2}, Lpd;->b()I

    move-result p2

    const/4 p3, 0x0

    const-wide/16 v1, 0x0

    move v3, p3

    :goto_1
    if-ge v3, p2, :cond_4

    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p4, v3}, Lpd;->a(I)F

    move-result v4

    iget-object v5, v0, Lqm2;->a:Lr90;

    invoke-interface {v5, v4}, Lr90;->j(F)J

    move-result-wide v4

    invoke-static {v1, v2, v4, v5}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v1

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    .line 23
    :cond_4
    iput-wide v1, p0, LjM;->a:J

    .line 24
    iget-object p1, p0, LjM;->b:Ljava/lang/Object;

    check-cast p1, Lqm2;

    .line 25
    iget-object p2, p0, LjM;->f:Ljava/lang/Object;

    check-cast p2, Lpd;

    invoke-virtual {p1, v1, v2, p2, p4}, Lqm2;->a(JLpd;Lpd;)Lpd;

    move-result-object p1

    .line 26
    invoke-static {p1}, LYI;->f(Lpd;)Lpd;

    move-result-object p1

    .line 27
    iput-object p1, p0, LjM;->h:Ljava/lang/Object;

    .line 28
    invoke-virtual {p1}, Lpd;->b()I

    move-result p1

    :goto_2
    if-ge p3, p1, :cond_5

    .line 29
    iget-object p2, p0, LjM;->h:Ljava/lang/Object;

    check-cast p2, Lpd;

    .line 30
    invoke-virtual {p2, p3}, Lpd;->a(I)F

    move-result p4

    .line 31
    iget-object v0, p0, LjM;->b:Ljava/lang/Object;

    check-cast v0, Lqm2;

    .line 32
    iget v0, v0, Lqm2;->e:F

    neg-float v1, v0

    .line 33
    invoke-static {p4, v1, v0}, Lfk0;->q(FFF)F

    move-result p4

    .line 34
    invoke-virtual {p2, p4, p3}, Lpd;->e(FI)V

    add-int/lit8 p3, p3, 0x1

    goto :goto_2

    :cond_5
    return-void

    .line 35
    :cond_6
    const-string p1, "velocityVector"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    .line 36
    :cond_7
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    .line 37
    :cond_8
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method


# virtual methods
.method public a()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public b(J)Lpd;
    .locals 3

    invoke-interface {p0, p1, p2}, LSc;->c(J)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LjM;->b:Ljava/lang/Object;

    check-cast v0, Lqm2;

    iget-object v1, p0, LjM;->f:Ljava/lang/Object;

    check-cast v1, Lpd;

    iget-object v2, p0, LjM;->g:Ljava/lang/Object;

    check-cast v2, Lpd;

    invoke-virtual {v0, p1, p2, v1, v2}, Lqm2;->a(JLpd;Lpd;)Lpd;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object p1, p0, LjM;->h:Ljava/lang/Object;

    check-cast p1, Lpd;

    return-object p1
.end method

.method public d()J
    .locals 2

    iget-wide v0, p0, LjM;->a:J

    return-wide v0
.end method

.method public e()Lmf2;
    .locals 1

    iget-object v0, p0, LjM;->c:Ljava/lang/Object;

    check-cast v0, Lmf2;

    return-object v0
.end method

.method public f(J)Ljava/lang/Object;
    .locals 12

    invoke-interface {p0, p1, p2}, LSc;->c(J)Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, LjM;->c:Ljava/lang/Object;

    check-cast v0, Lmf2;

    check-cast v0, Lnf2;

    iget-object v0, v0, Lnf2;->b:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, LjM;->b:Ljava/lang/Object;

    check-cast v1, Lqm2;

    iget-object v2, p0, LjM;->f:Ljava/lang/Object;

    check-cast v2, Lpd;

    iget-object v3, p0, LjM;->g:Ljava/lang/Object;

    check-cast v3, Lpd;

    iget-object v4, v1, Lqm2;->b:Lpd;

    if-nez v4, :cond_0

    invoke-virtual {v2}, Lpd;->c()Lpd;

    move-result-object v4

    iput-object v4, v1, Lqm2;->b:Lpd;

    :cond_0
    iget-object v4, v1, Lqm2;->b:Lpd;

    const/4 v5, 0x0

    const-string v6, "valueVector"

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Lpd;->b()I

    move-result v4

    const/4 v7, 0x0

    :goto_0
    if-ge v7, v4, :cond_2

    iget-object v8, v1, Lqm2;->b:Lpd;

    if-eqz v8, :cond_1

    iget-object v9, v1, Lqm2;->a:Lr90;

    invoke-virtual {v2, v7}, Lpd;->a(I)F

    move-result v10

    invoke-virtual {v3, v7}, Lpd;->a(I)F

    move-result v11

    invoke-interface {v9, v10, v11, p1, p2}, Lr90;->e(FFJ)F

    move-result v9

    invoke-virtual {v8, v9, v7}, Lpd;->e(FI)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_1
    invoke-static {v6}, Lbz0;->d0(Ljava/lang/String;)V

    throw v5

    :cond_2
    iget-object p1, v1, Lqm2;->b:Lpd;

    if-eqz p1, :cond_3

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_3
    invoke-static {v6}, Lbz0;->d0(Ljava/lang/String;)V

    throw v5

    :cond_4
    invoke-static {v6}, Lbz0;->d0(Ljava/lang/String;)V

    throw v5

    :cond_5
    iget-object p1, p0, LjM;->e:Ljava/lang/Object;

    return-object p1
.end method

.method public g()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LjM;->e:Ljava/lang/Object;

    return-object v0
.end method
