.class public final Lcom/ironsource/R8$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/pc$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/R8;->f()Lcom/ironsource/R8$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/R8;


# direct methods
.method public constructor <init>(Lcom/ironsource/R8;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/R8$b;->a:Lcom/ironsource/R8;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/ironsource/R8$b;->a:Lcom/ironsource/R8;

    invoke-virtual {v0}, Lcom/ironsource/R8;->b()Lcom/ironsource/V8$a;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/ironsource/V8$a;->onNativeAdShown()V

    :cond_0
    return-void
.end method

.method public a(Lcom/ironsource/T8;)V
    .locals 4

    const-string v0, "adData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/R8$b;->a:Lcom/ironsource/R8;

    invoke-static {v0, p1}, Lcom/ironsource/R8;->a(Lcom/ironsource/R8;Lcom/ironsource/T8;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/R8$b;->a:Lcom/ironsource/R8;

    invoke-static {v0}, Lcom/ironsource/R8;->c(Lcom/ironsource/R8;)Lcom/ironsource/I8;

    move-result-object v0

    sget-object v1, Lcom/ironsource/Be;->l:Lcom/ironsource/Be$a;

    const-string v2, "loadAdSuccess"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lcom/ironsource/R8$b;->a:Lcom/ironsource/R8;

    invoke-static {v2}, Lcom/ironsource/R8;->a(Lcom/ironsource/R8;)Lcom/ironsource/H8;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/H8;->a()Ljava/util/HashMap;

    move-result-object v2

    const-string v3, "getData(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, v1, v2}, Lcom/ironsource/I8;->a(Lcom/ironsource/Be$a;Ljava/util/Map;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/R8$b;->a:Lcom/ironsource/R8;

    invoke-virtual {v0}, Lcom/ironsource/R8;->b()Lcom/ironsource/V8$a;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/ironsource/V8$a;->onNativeAdLoadSuccess(Lcom/ironsource/T8;)V

    :cond_0
    return-void
.end method

.method public a(Ljava/lang/String;)V
    .locals 4

    const-string v0, "reason"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/ironsource/R8$b;->a:Lcom/ironsource/R8;

    invoke-static {v0}, Lcom/ironsource/R8;->a(Lcom/ironsource/R8;)Lcom/ironsource/H8;

    move-result-object v0

    const-string v1, "callfailreason"

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/ironsource/R8$b;->a:Lcom/ironsource/R8;

    invoke-static {v1}, Lcom/ironsource/R8;->c(Lcom/ironsource/R8;)Lcom/ironsource/I8;

    move-result-object v1

    sget-object v2, Lcom/ironsource/Be;->g:Lcom/ironsource/Be$a;

    const-string v3, "loadAdFailed"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Lcom/ironsource/H8;->a()Ljava/util/HashMap;

    move-result-object v0

    const-string v3, "getData(...)"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1, v2, v0}, Lcom/ironsource/I8;->a(Lcom/ironsource/Be$a;Ljava/util/Map;)V

    .line 6
    iget-object v0, p0, Lcom/ironsource/R8$b;->a:Lcom/ironsource/R8;

    invoke-virtual {v0}, Lcom/ironsource/R8;->b()Lcom/ironsource/V8$a;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/ironsource/V8$a;->onNativeAdLoadFailed(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public e()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/R8$b;->a:Lcom/ironsource/R8;

    invoke-virtual {v0}, Lcom/ironsource/R8;->b()Lcom/ironsource/V8$a;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/ironsource/V8$a;->onNativeAdClicked()V

    :cond_0
    return-void
.end method
