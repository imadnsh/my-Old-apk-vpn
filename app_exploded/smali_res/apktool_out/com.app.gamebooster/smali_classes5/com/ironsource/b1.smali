.class public Lcom/ironsource/b1;
.super Lcom/ironsource/x0;
.source "SourceFile"


# instance fields
.field private final f:Lcom/ironsource/x0;

.field private final g:Lcom/ironsource/Y0;

.field private h:Lcom/ironsource/B2;


# direct methods
.method public constructor <init>(Lcom/ironsource/b1;Lcom/ironsource/M0$b;)V
    .locals 1

    const-string v0, "adUnitTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "level"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0, p1, p2}, Lcom/ironsource/x0;-><init>(Lcom/ironsource/x0;Lcom/ironsource/M0$b;)V

    .line 7
    iget-object p2, p1, Lcom/ironsource/b1;->f:Lcom/ironsource/x0;

    iput-object p2, p0, Lcom/ironsource/b1;->f:Lcom/ironsource/x0;

    .line 8
    iget-object p2, p1, Lcom/ironsource/b1;->g:Lcom/ironsource/Y0;

    iput-object p2, p0, Lcom/ironsource/b1;->g:Lcom/ironsource/Y0;

    .line 9
    iget-object p1, p1, Lcom/ironsource/b1;->h:Lcom/ironsource/B2;

    iput-object p1, p0, Lcom/ironsource/b1;->h:Lcom/ironsource/B2;

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/x0;Lcom/ironsource/F0;Lcom/ironsource/M0$b;)V
    .locals 1

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "level"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p3}, Lcom/ironsource/x0;-><init>(Lcom/ironsource/x0;Lcom/ironsource/M0$b;)V

    .line 2
    iput-object p1, p0, Lcom/ironsource/b1;->f:Lcom/ironsource/x0;

    .line 3
    invoke-virtual {p2}, Lcom/ironsource/F0;->e()Lcom/ironsource/J2;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/J2;->c()I

    move-result p1

    .line 4
    invoke-static {p2, p1}, Lcom/ironsource/Zf;->a(Lcom/ironsource/F0;I)Lcom/ironsource/Y0;

    move-result-object p1

    const-string p2, "getAdUnitPerformance(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iput-object p1, p0, Lcom/ironsource/b1;->g:Lcom/ironsource/Y0;

    return-void
.end method


# virtual methods
.method public final a(Lcom/ironsource/B;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/B;",
            ")",
            "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter<",
            "**>;"
        }
    .end annotation

    const-string v0, "instanceData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object v0

    .line 4
    invoke-virtual {p1}, Lcom/ironsource/B;->v()Lcom/ironsource/mediationsdk/model/NetworkSettings;

    move-result-object v1

    .line 5
    invoke-virtual {p1}, Lcom/ironsource/B;->i()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v2

    .line 6
    invoke-virtual {p1}, Lcom/ironsource/B;->j()Lcom/ironsource/F0;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/g0;->b()Ljava/util/UUID;

    move-result-object p1

    .line 7
    invoke-virtual {v0, v1, v2, p1}, Lcom/ironsource/mediationsdk/c;->a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    move-result-object p1

    return-object p1
.end method

.method public final a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/mediationsdk/model/NetworkSettings;",
            "Lcom/ironsource/mediationsdk/IronSource$a;",
            "Ljava/util/UUID;",
            ")",
            "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter<",
            "**>;"
        }
    .end annotation

    const-string v0, "providerSettings"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adFormat"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adId"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3}, Lcom/ironsource/mediationsdk/c;->a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    move-result-object p1

    return-object p1
.end method

.method public final a(JLjava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "instanceName"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-static {p1, p2, p3}, Lcom/ironsource/mediationsdk/utils/IronSourceUtils;->a(JLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "getTransId(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public final a(Lcom/ironsource/B2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ironsource/b1;->h:Lcom/ironsource/B2;

    return-void
.end method

.method public final a(Lcom/ironsource/environment/thread/a;)V
    .locals 1

    const-string v0, "task"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/ironsource/ag;->a:Lcom/ironsource/ag;

    invoke-virtual {v0, p1}, Lcom/ironsource/ag;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final e(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "serverData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/ironsource/mediationsdk/d;->b()Lcom/ironsource/mediationsdk/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/d;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "getDynamicDemandSourceIdFromServerData(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public final h()Lcom/ironsource/Y0;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/b1;->g:Lcom/ironsource/Y0;

    return-object v0
.end method

.method public final i()Lcom/ironsource/B2;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/b1;->h:Lcom/ironsource/B2;

    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1

    invoke-static {}, Lcom/ironsource/mediationsdk/p;->g()Lcom/ironsource/mediationsdk/p;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/mediationsdk/p;->f()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final k()Lcom/ironsource/ua;
    .locals 1

    invoke-static {}, Lcom/ironsource/Zf;->a()Lcom/ironsource/ua;

    move-result-object v0

    return-object v0
.end method

.method public final l()Lcom/ironsource/c9$a;
    .locals 1

    sget-object v0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v0}, Lcom/ironsource/dc$a;->a()Lcom/ironsource/X7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/X7;->i()Lcom/ironsource/c9$a;

    move-result-object v0

    return-object v0
.end method
