.class public final LIt0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:LPt0;


# direct methods
.method public constructor <init>(LPt0;)V
    .locals 0

    iput-object p1, p0, LIt0;->i:LPt0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, LIt0;->i:LPt0;

    iget-object v1, v0, LPt0;->r:Lkp0;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iget-object v0, v0, LPt0;->b:Lbp0;

    check-cast v0, LHR1;

    iget-object v0, v0, LHR1;->f:LyR1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LyR1;->getStartTime()J

    move-result-wide v3

    goto :goto_0

    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    :goto_0
    sub-long/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    return-object v0
.end method
