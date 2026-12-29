.class public final Lcom/ironsource/og$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/tb;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/og;->d()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/og;


# direct methods
.method public constructor <init>(Lcom/ironsource/og;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/og$a;->a:Lcom/ironsource/og;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ironsource/og$a;->a:Lcom/ironsource/og;

    .line 2
    sget-object v1, LmN0;->c:LmN0;

    sget-object v2, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v2, p1}, Lcom/ironsource/sg;->a([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 3
    const-string v2, "onAdReady"

    invoke-static {v0, v2, v1, p1}, Lcom/ironsource/og;->a(Lcom/ironsource/og;Ljava/lang/String;LmN0;Ljava/util/List;)V

    return-void
.end method

.method public a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 3

    .line 4
    iget-object v0, p0, Lcom/ironsource/og$a;->a:Lcom/ironsource/og;

    .line 5
    sget-object v1, LmN0;->c:LmN0;

    .line 6
    sget-object v2, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v2, p1}, Lcom/ironsource/sg;->a([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 7
    const-string v2, "onAdLoadFailed"

    invoke-static {v0, v2, v1, p1}, Lcom/ironsource/og;->a(Lcom/ironsource/og;Ljava/lang/String;LmN0;Ljava/util/List;)V

    return-void
.end method

.method public a(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V
    .locals 3

    .line 8
    iget-object v0, p0, Lcom/ironsource/og$a;->a:Lcom/ironsource/og;

    .line 9
    sget-object v1, LmN0;->c:LmN0;

    .line 10
    sget-object v2, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v2, p1}, Lcom/ironsource/sg;->a([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 11
    const-string p2, "onAdShowFailed"

    invoke-static {v0, p2, v1, p1}, Lcom/ironsource/og;->a(Lcom/ironsource/og;Ljava/lang/String;LmN0;Ljava/util/List;)V

    return-void
.end method

.method public b(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V
    .locals 3

    iget-object v0, p0, Lcom/ironsource/og$a;->a:Lcom/ironsource/og;

    sget-object v1, LmN0;->c:LmN0;

    sget-object v2, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v2, p1}, Lcom/ironsource/sg;->a([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    const-string v2, "onAdClosed"

    invoke-static {v0, v2, v1, p1}, Lcom/ironsource/og;->a(Lcom/ironsource/og;Ljava/lang/String;LmN0;Ljava/util/List;)V

    return-void
.end method

.method public c(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V
    .locals 3

    iget-object v0, p0, Lcom/ironsource/og$a;->a:Lcom/ironsource/og;

    sget-object v1, LmN0;->c:LmN0;

    sget-object v2, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v2, p1}, Lcom/ironsource/sg;->a([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    const-string v2, "onAdOpened"

    invoke-static {v0, v2, v1, p1}, Lcom/ironsource/og;->a(Lcom/ironsource/og;Ljava/lang/String;LmN0;Ljava/util/List;)V

    return-void
.end method

.method public d(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V
    .locals 3

    iget-object v0, p0, Lcom/ironsource/og$a;->a:Lcom/ironsource/og;

    sget-object v1, LmN0;->c:LmN0;

    sget-object v2, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v2, p1}, Lcom/ironsource/sg;->a([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    const-string v2, "onAdClicked"

    invoke-static {v0, v2, v1, p1}, Lcom/ironsource/og;->a(Lcom/ironsource/og;Ljava/lang/String;LmN0;Ljava/util/List;)V

    return-void
.end method

.method public e(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V
    .locals 3

    iget-object v0, p0, Lcom/ironsource/og$a;->a:Lcom/ironsource/og;

    sget-object v1, LmN0;->c:LmN0;

    sget-object v2, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v2, p1}, Lcom/ironsource/sg;->a([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    const-string v2, "onAdShowSucceeded"

    invoke-static {v0, v2, v1, p1}, Lcom/ironsource/og;->a(Lcom/ironsource/og;Ljava/lang/String;LmN0;Ljava/util/List;)V

    return-void
.end method
