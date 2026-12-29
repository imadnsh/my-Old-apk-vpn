.class public final Lcom/ironsource/P5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/L0;


# instance fields
.field private final a:Lcom/ironsource/mediationsdk/IronSource$a;

.field private final b:Lcom/ironsource/M0;

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ironsource/L0;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Lcom/ironsource/q9;

.field private final e:Lcom/ironsource/Pb;

.field private final f:Lcom/ironsource/Cg;

.field private final g:Lcom/ironsource/j2;

.field private final h:Lcom/ironsource/N;

.field private final i:Lcom/ironsource/Gg;

.field private final j:Lcom/ironsource/pd;


# direct methods
.method public constructor <init>(Lcom/ironsource/mediationsdk/IronSource$a;Lcom/ironsource/M0$b;Ljava/util/List;Lcom/ironsource/B3;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/mediationsdk/IronSource$a;",
            "Lcom/ironsource/M0$b;",
            "Ljava/util/List<",
            "+",
            "Lcom/ironsource/L0;",
            ">;",
            "Lcom/ironsource/B3;",
            ")V"
        }
    .end annotation

    const-string v0, "adFormat"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "level"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventsInterfaces"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/P5;->a:Lcom/ironsource/mediationsdk/IronSource$a;

    .line 3
    new-instance v0, Lcom/ironsource/M0;

    invoke-direct {v0, p1, p2, p0, p4}, Lcom/ironsource/M0;-><init>(Lcom/ironsource/mediationsdk/IronSource$a;Lcom/ironsource/M0$b;Lcom/ironsource/L0;Lcom/ironsource/B3;)V

    iput-object v0, p0, Lcom/ironsource/P5;->b:Lcom/ironsource/M0;

    .line 4
    invoke-static {p3}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/P5;->c:Ljava/util/List;

    .line 5
    iget-object p1, v0, Lcom/ironsource/M0;->e:Lcom/ironsource/q9;

    const-string p2, "init"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ironsource/P5;->d:Lcom/ironsource/q9;

    .line 6
    iget-object p1, v0, Lcom/ironsource/M0;->f:Lcom/ironsource/Pb;

    const-string p2, "load"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ironsource/P5;->e:Lcom/ironsource/Pb;

    .line 7
    iget-object p1, v0, Lcom/ironsource/M0;->g:Lcom/ironsource/Cg;

    const-string p2, "token"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ironsource/P5;->f:Lcom/ironsource/Cg;

    .line 8
    iget-object p1, v0, Lcom/ironsource/M0;->h:Lcom/ironsource/j2;

    const-string p2, "auction"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ironsource/P5;->g:Lcom/ironsource/j2;

    .line 9
    iget-object p1, v0, Lcom/ironsource/M0;->i:Lcom/ironsource/N;

    const-string p2, "adInteraction"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ironsource/P5;->h:Lcom/ironsource/N;

    .line 10
    iget-object p1, v0, Lcom/ironsource/M0;->j:Lcom/ironsource/Gg;

    const-string p2, "troubleshoot"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ironsource/P5;->i:Lcom/ironsource/Gg;

    .line 11
    iget-object p1, v0, Lcom/ironsource/M0;->k:Lcom/ironsource/pd;

    const-string p2, "operational"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ironsource/P5;->j:Lcom/ironsource/pd;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/mediationsdk/IronSource$a;Lcom/ironsource/M0$b;Ljava/util/List;Lcom/ironsource/B3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_0

    .line 12
    sget-object p3, Ls00;->a:Ls00;

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    const/4 p4, 0x0

    .line 13
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ironsource/P5;-><init>(Lcom/ironsource/mediationsdk/IronSource$a;Lcom/ironsource/M0$b;Ljava/util/List;Lcom/ironsource/B3;)V

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/P5;->h:Lcom/ironsource/N;

    return-object v0
.end method

.method public a(Lcom/ironsource/J0;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/J0;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 3
    iget-object v1, p0, Lcom/ironsource/P5;->c:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    .line 4
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ironsource/L0;

    .line 5
    invoke-interface {v2, p1}, Lcom/ironsource/L0;->a(Lcom/ironsource/J0;)Ljava/util/Map;

    move-result-object v2

    const-string v3, "getEventsAdditionalDataMap(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final a(Lcom/ironsource/L0;)V
    .locals 1

    const-string v0, "eventInterface"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/ironsource/P5;->c:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final a(Z)V
    .locals 1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    .line 7
    iget-object p1, p0, Lcom/ironsource/P5;->e:Lcom/ironsource/Pb;

    invoke-virtual {p1, v0}, Lcom/ironsource/Pb;->a(Z)V

    return-void

    :cond_0
    if-nez p1, :cond_2

    .line 8
    iget-object p1, p0, Lcom/ironsource/P5;->a:Lcom/ironsource/mediationsdk/IronSource$a;

    sget-object v0, Lcom/ironsource/mediationsdk/IronSource$a;->d:Lcom/ironsource/mediationsdk/IronSource$a;

    if-ne p1, v0, :cond_1

    iget-object p1, p0, Lcom/ironsource/P5;->e:Lcom/ironsource/Pb;

    invoke-virtual {p1}, Lcom/ironsource/Pb;->d()V

    return-void

    :cond_1
    iget-object p1, p0, Lcom/ironsource/P5;->e:Lcom/ironsource/Pb;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/ironsource/Pb;->a(Z)V

    return-void

    .line 9
    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public final b()Lcom/ironsource/j2;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/P5;->g:Lcom/ironsource/j2;

    return-object v0
.end method

.method public final c()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ironsource/L0;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ironsource/P5;->c:Ljava/util/List;

    return-object v0
.end method

.method public final d()Lcom/ironsource/q9;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/P5;->d:Lcom/ironsource/q9;

    return-object v0
.end method

.method public final e()Lcom/ironsource/Pb;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/P5;->e:Lcom/ironsource/Pb;

    return-object v0
.end method

.method public final f()Lcom/ironsource/pd;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/P5;->j:Lcom/ironsource/pd;

    return-object v0
.end method

.method public final g()Lcom/ironsource/Cg;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/P5;->f:Lcom/ironsource/Cg;

    return-object v0
.end method

.method public final h()Lcom/ironsource/Gg;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/P5;->i:Lcom/ironsource/Gg;

    return-object v0
.end method
