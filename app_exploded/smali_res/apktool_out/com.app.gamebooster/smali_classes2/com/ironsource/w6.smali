.class public final Lcom/ironsource/w6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/E6;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/w6$a;
    }
.end annotation


# instance fields
.field private final a:Lcom/ironsource/ob;

.field private final b:Lcom/ironsource/w6$a;

.field private final c:LoN0;


# direct methods
.method public constructor <init>(Lcom/ironsource/ob;Lcom/ironsource/w6$a;)V
    .locals 9

    const-string v0, "adInternal"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "status"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    .line 3
    iput-object p2, p0, Lcom/ironsource/w6;->b:Lcom/ironsource/w6$a;

    .line 4
    new-instance v1, LoN0;

    .line 5
    invoke-virtual {p1}, Lcom/ironsource/ob;->e()Ljava/util/UUID;

    move-result-object p2

    invoke-virtual {p2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    const-string p2, "toString(...)"

    invoke-static {v2, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/ironsource/ob;->d()LmN0;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    .line 6
    sget-object v8, Lt00;->a:Lt00;

    const/4 v6, 0x0

    const/4 v7, 0x0

    .line 7
    invoke-direct/range {v1 .. v8}, LoN0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/H2;Lcom/unity3d/mediation/LevelPlayAdSize;Ljava/lang/String;Ljava/util/Map;)V

    .line 8
    iput-object v1, p0, Lcom/ironsource/w6;->c:LoN0;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/ob;Lcom/ironsource/w6$a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 9
    sget-object p2, Lcom/ironsource/w6$a;->a:Lcom/ironsource/w6$a;

    .line 10
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/ironsource/w6;-><init>(Lcom/ironsource/ob;Lcom/ironsource/w6$a;)V

    return-void
.end method

.method private final d()Z
    .locals 10

    iget-object v0, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    const-string v2, "toString(...)"

    if-nez v0, :cond_0

    iget-object v3, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    new-instance v4, LnN0;

    invoke-virtual {v3}, Lcom/ironsource/ob;->e()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    invoke-virtual {v2}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v2

    const/16 v5, 0x270

    const-string v6, "Ad unit ID should be specified"

    invoke-direct {v4, v5, v0, v2, v6}, LnN0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 v7, 0x2

    const/4 v8, 0x0

    const-wide/16 v5, 0x0

    invoke-static/range {v3 .. v8}, Lcom/ironsource/ob;->a(Lcom/ironsource/ob;LnN0;JILjava/lang/Object;)V

    return v1

    :cond_0
    iget-object v0, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->f()Lcom/ironsource/x0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/Kb;->a()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v3, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    new-instance v4, LnN0;

    invoke-virtual {v3}, Lcom/ironsource/ob;->e()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    invoke-virtual {v2}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v2

    const/16 v5, 0x271

    const-string v6, "Load must be called after init success callback"

    invoke-direct {v4, v5, v0, v2, v6}, LnN0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 v7, 0x2

    const/4 v8, 0x0

    const-wide/16 v5, 0x0

    invoke-static/range {v3 .. v8}, Lcom/ironsource/ob;->a(Lcom/ironsource/ob;LnN0;JILjava/lang/Object;)V

    return v1

    :cond_1
    iget-object v0, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->l()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->f()Lcom/ironsource/Y8;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y8;->a()Lcom/ironsource/mb;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v3, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    invoke-virtual {v3}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    invoke-virtual {v4}, Lcom/ironsource/ob;->d()LmN0;

    move-result-object v4

    invoke-virtual {v0, v3, v4}, Lcom/ironsource/mb;->a(Ljava/lang/String;LmN0;)Z

    move-result v0

    const/4 v3, 0x1

    if-ne v0, v3, :cond_2

    return v3

    :cond_2
    iget-object v4, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    new-instance v5, LnN0;

    invoke-virtual {v4}, Lcom/ironsource/ob;->e()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    invoke-virtual {v2}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0x272

    const-string v6, "Invalid ad unit id"

    invoke-direct {v5, v3, v0, v2, v6}, LnN0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 v8, 0x2

    const/4 v9, 0x0

    const-wide/16 v6, 0x0

    invoke-static/range {v4 .. v9}, Lcom/ironsource/ob;->a(Lcom/ironsource/ob;LnN0;JILjava/lang/Object;)V

    return v1
.end method


# virtual methods
.method public a()V
    .locals 4

    .line 8
    iget-object v0, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    iget-object v1, p0, Lcom/ironsource/w6;->b:Lcom/ironsource/w6$a;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "onAdExpired on "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " state"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public a(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 3

    const-string p2, "activity"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p1, p0, Lcom/ironsource/w6;->b:Lcom/ironsource/w6$a;

    sget-object p2, Lcom/ironsource/w6$a;->c:Lcom/ironsource/w6$a;

    if-ne p1, p2, :cond_0

    const-string p1, "Show called on expired ad"

    goto :goto_0

    .line 2
    :cond_0
    const-string p1, "Show called before load success"

    .line 3
    :goto_0
    new-instance p2, LnN0;

    .line 4
    iget-object v0, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->e()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "toString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object v1, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    invoke-virtual {v1}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0x274

    .line 6
    invoke-direct {p2, v2, v0, v1, p1}, LnN0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    iget-object p1, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    iget-object v0, p0, Lcom/ironsource/w6;->c:LoN0;

    invoke-virtual {p1, p2, v0}, Lcom/ironsource/ob;->a(LnN0;LoN0;)V

    return-void
.end method

.method public a(LnN0;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    iget-object v0, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    .line 10
    iget-object v1, p0, Lcom/ironsource/w6;->b:Lcom/ironsource/w6$a;

    invoke-virtual {p1}, LnN0;->a()Ljava/lang/String;

    move-result-object p1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "onAdFailedWhileShown on "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " state with error: "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 11
    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public b()LoN0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/w6;->c:LoN0;

    return-object v0
.end method

.method public b(LnN0;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    .line 3
    iget-object v1, p0, Lcom/ironsource/w6;->b:Lcom/ironsource/w6$a;

    invoke-virtual {p1}, LnN0;->a()Ljava/lang/String;

    move-result-object p1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "onAdDisplayFailed on "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " state with error: "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 4
    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public c()Lcom/ironsource/k0;
    .locals 2

    iget-object v0, p0, Lcom/ironsource/w6;->b:Lcom/ironsource/w6$a;

    sget-object v1, Lcom/ironsource/w6$a;->c:Lcom/ironsource/w6$a;

    if-ne v0, v1, :cond_0

    const-string v0, "ad is invalid due to loading time"

    goto :goto_0

    :cond_0
    const-string v0, "load ad was not called"

    :goto_0
    new-instance v1, Lcom/ironsource/k0$a;

    invoke-direct {v1, v0}, Lcom/ironsource/k0$a;-><init>(Ljava/lang/String;)V

    return-object v1
.end method

.method public loadAd()V
    .locals 1

    invoke-direct {p0}, Lcom/ironsource/w6;->d()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->o()V

    return-void
.end method

.method public onAdClicked()V
    .locals 4

    iget-object v0, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    iget-object v1, p0, Lcom/ironsource/w6;->b:Lcom/ironsource/w6$a;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "onAdClicked on "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " state"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdClosed()V
    .locals 4

    iget-object v0, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    iget-object v1, p0, Lcom/ironsource/w6;->b:Lcom/ironsource/w6$a;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "onAdClosed on "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " state"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdDisplayed(LoN0;)V
    .locals 3

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    iget-object v0, p0, Lcom/ironsource/w6;->b:Lcom/ironsource/w6$a;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "onAdDisplayed on "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " state"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdInfoChanged(LoN0;)V
    .locals 3

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    iget-object v0, p0, Lcom/ironsource/w6;->b:Lcom/ironsource/w6$a;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "onAdInfoChanged on "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " state"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdLoadFailed(LnN0;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    iget-object v1, p0, Lcom/ironsource/w6;->b:Lcom/ironsource/w6$a;

    invoke-virtual {p1}, LnN0;->a()Ljava/lang/String;

    move-result-object p1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "onAdLoadFailed on "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " state with error: "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdLoaded(LoN0;)V
    .locals 3

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/w6;->a:Lcom/ironsource/ob;

    iget-object v0, p0, Lcom/ironsource/w6;->b:Lcom/ironsource/w6$a;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "onAdLoaded on "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " state"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method
