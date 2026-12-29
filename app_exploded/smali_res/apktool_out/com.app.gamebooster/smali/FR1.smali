.class public final LFR1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:LHR1;

.field public final synthetic j:Z

.field public final synthetic k:J


# direct methods
.method public constructor <init>(LHR1;ZJ)V
    .locals 0

    iput-object p1, p0, LFR1;->i:LHR1;

    iput-boolean p2, p0, LFR1;->j:Z

    iput-wide p3, p0, LFR1;->k:J

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 10

    iget-object v0, p0, LFR1;->i:LHR1;

    iget-object v1, v0, LHR1;->e:LF20;

    sget-object v2, LfS0;->DEBUG:LfS0;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "SessionService.onFocus() - fired from start: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v4, p0, LFR1;->j:Z

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, LPS0;->d(LfS0;Ljava/lang/String;)V

    iget-object v2, v0, LHR1;->f:LyR1;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    const-string v0, "SessionService.onFocus called before bootstrap; ignoring."

    invoke-static {v0, v3}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_0
    iget-boolean v5, v0, LHR1;->i:Z

    const/4 v6, 0x1

    if-nez v5, :cond_1

    iput-boolean v6, v0, LHR1;->i:Z

    invoke-virtual {v0}, LHR1;->c()V

    :cond_1
    invoke-virtual {v2}, LyR1;->isValid()Z

    move-result v5

    const-string v7, "focusTime"

    iget-wide v8, p0, LFR1;->k:J

    if-nez v5, :cond_2

    iput-boolean v4, v0, LHR1;->h:Z

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v4, "toString(...)"

    invoke-static {v0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "sessionId"

    const/16 v5, 0xc

    invoke-static {v2, v4, v0, v5}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    const-string v0, "startTime"

    invoke-static {v2, v0, v8, v9}, LQ01;->D(LQ01;Ljava/lang/String;J)V

    invoke-virtual {v2}, LyR1;->getStartTime()J

    move-result-wide v8

    invoke-static {v2, v7, v8, v9}, LQ01;->D(LQ01;Ljava/lang/String;J)V

    const-string v0, "isValid"

    invoke-static {v2, v0, v6, v5}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v4, "SessionService: New session started at "

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, LyR1;->getStartTime()J

    move-result-wide v4

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v3}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, LDR1;->i:LDR1;

    invoke-virtual {v1, v0}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    goto :goto_0

    :cond_2
    invoke-static {v2, v7, v8, v9}, LQ01;->D(LQ01;Ljava/lang/String;J)V

    sget-object v0, LER1;->i:LER1;

    invoke-virtual {v1, v0}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    :goto_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
