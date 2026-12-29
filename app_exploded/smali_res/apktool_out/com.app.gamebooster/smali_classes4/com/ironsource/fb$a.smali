.class public final Lcom/ironsource/fb$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/f3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/fb;-><init>(Lcom/ironsource/x0;Lcom/ironsource/n3;Lcom/ironsource/e3;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/fb;


# direct methods
.method public constructor <init>(Lcom/ironsource/fb;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/fb$a;->a:Lcom/ironsource/fb;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/fb$a;->a:Lcom/ironsource/fb;

    invoke-virtual {v0}, Lcom/ironsource/fb;->m()Lcom/ironsource/Sa;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/ironsource/Sa;->onAdLeftApplication()V

    :cond_0
    return-void
.end method

.method public b()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/fb$a;->a:Lcom/ironsource/fb;

    invoke-virtual {v0}, Lcom/ironsource/fb;->m()Lcom/ironsource/Sa;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/ironsource/Sa;->k()V

    :cond_0
    return-void
.end method

.method public c()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/fb$a;->a:Lcom/ironsource/fb;

    invoke-virtual {v0}, Lcom/ironsource/fb;->m()Lcom/ironsource/Sa;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/ironsource/Sa;->i()V

    :cond_0
    return-void
.end method

.method public e()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/fb$a;->a:Lcom/ironsource/fb;

    invoke-virtual {v0}, Lcom/ironsource/fb;->m()Lcom/ironsource/Sa;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/ironsource/Sa;->onAdClicked()V

    :cond_0
    return-void
.end method

.method public bridge synthetic g()LTi2;
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/fb$a;->a()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public bridge synthetic h()LTi2;
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/fb$a;->c()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public bridge synthetic j()LTi2;
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/fb$a;->b()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
