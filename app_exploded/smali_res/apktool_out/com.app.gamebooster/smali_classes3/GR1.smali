.class public final LGR1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:LHR1;

.field public final synthetic j:J


# direct methods
.method public constructor <init>(LHR1;J)V
    .locals 0

    iput-object p1, p0, LGR1;->i:LHR1;

    iput-wide p2, p0, LGR1;->j:J

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    iget-object v0, p0, LGR1;->i:LHR1;

    iget-object v0, v0, LHR1;->f:LyR1;

    if-nez v0, :cond_0

    const-string v0, "SessionService.onUnfocused called before bootstrap; ignoring."

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, LyR1;->getFocusTime()J

    move-result-wide v1

    iget-wide v3, p0, LGR1;->j:J

    sub-long/2addr v3, v1

    invoke-virtual {v0}, LyR1;->getActiveDuration()J

    move-result-wide v1

    add-long/2addr v1, v3

    const-string v5, "activeDuration"

    invoke-static {v0, v5, v1, v2}, LQ01;->D(LQ01;Ljava/lang/String;J)V

    sget-object v1, LfS0;->DEBUG:LfS0;

    const-string v2, "SessionService.onUnfocused adding time "

    const-string v5, " for total: "

    invoke-static {v3, v4, v2, v5}, LMm1;->v(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v0}, LyR1;->getActiveDuration()J

    move-result-wide v3

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, LPS0;->d(LfS0;Ljava/lang/String;)V

    :goto_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
