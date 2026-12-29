.class public final LHR1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lbp0;
.implements Lam0;
.implements Lep0;
.implements LYl0;
.implements LVl0;


# instance fields
.field public final a:LWl0;

.field public final b:LpD;

.field public final c:LzR1;

.field public final d:Lkp0;

.field public final e:LF20;

.field public f:LyR1;

.field public g:LoD;

.field public h:Z

.field public i:Z


# direct methods
.method public constructor <init>(LWl0;LpD;LzR1;Lkp0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_sessionModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_time"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHR1;->a:LWl0;

    iput-object p2, p0, LHR1;->b:LpD;

    iput-object p3, p0, LHR1;->c:LzR1;

    iput-object p4, p0, LHR1;->d:Lkp0;

    new-instance p1, LF20;

    invoke-direct {p1}, LF20;-><init>()V

    iput-object p1, p0, LHR1;->e:LF20;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Long;
    .locals 3

    iget-object v0, p0, LHR1;->f:LyR1;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    iget-object v2, p0, LHR1;->g:LoD;

    if-nez v2, :cond_1

    return-object v1

    :cond_1
    invoke-virtual {v0}, LyR1;->isValid()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v2}, LoD;->getSessionFocusTimeout()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    return-object v0

    :cond_2
    return-object v1
.end method

.method public final b()V
    .locals 0

    invoke-virtual {p0}, LHR1;->c()V

    return-void
.end method

.method public final c()V
    .locals 6

    iget-object v0, p0, LHR1;->f:LyR1;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, LyR1;->isValid()Z

    move-result v1

    if-nez v1, :cond_1

    :goto_0
    return-void

    :cond_1
    invoke-virtual {v0}, LyR1;->getActiveDuration()J

    move-result-wide v1

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "SessionService.backgroundRun: Session ended. activeDuration: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    invoke-static {v3, v4}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    const-string v3, "isValid"

    const/16 v4, 0xc

    const/4 v5, 0x0

    invoke-static {v0, v3, v5, v4}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    new-instance v3, LCR1;

    invoke-direct {v3, v1, v2}, LCR1;-><init>(J)V

    iget-object v1, p0, LHR1;->e:LF20;

    invoke-virtual {v1, v3}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    const-wide/16 v1, 0x0

    const-string v3, "activeDuration"

    invoke-static {v0, v3, v1, v2}, LQ01;->D(LQ01;Ljava/lang/String;J)V

    return-void
.end method

.method public final e()V
    .locals 1

    iget-object v0, p0, LHR1;->c:LzR1;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LyR1;

    iput-object v0, p0, LHR1;->f:LyR1;

    iget-object v0, p0, LHR1;->b:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    iput-object v0, p0, LHR1;->g:LoD;

    return-void
.end method

.method public final g()V
    .locals 3

    iget-object v0, p0, LHR1;->d:Lkp0;

    check-cast v0, LHa2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    new-instance v2, LGR1;

    invoke-direct {v2, p0, v0, v1}, LGR1;-><init>(LHR1;J)V

    invoke-static {v2}, LLV1;->Z(Lte0;)V

    return-void
.end method

.method public final i(Ljava/lang/Object;)V
    .locals 1

    check-cast p1, LZo0;

    iget-object v0, p0, LHR1;->e:LF20;

    invoke-virtual {v0, p1}, LF20;->i(Ljava/lang/Object;)V

    iget-boolean v0, p0, LHR1;->h:Z

    if-eqz v0, :cond_0

    invoke-interface {p1}, LZo0;->q()V

    :cond_0
    return-void
.end method

.method public final p(Z)V
    .locals 3

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    new-instance v2, LFR1;

    invoke-direct {v2, p0, p1, v0, v1}, LFR1;-><init>(LHR1;ZJ)V

    invoke-static {v2}, LLV1;->Z(Lte0;)V

    return-void
.end method

.method public final start()V
    .locals 1

    iget-object v0, p0, LHR1;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v0, p0}, Lcom/onesignal/core/internal/application/impl/a;->b(LVl0;)V

    return-void
.end method
