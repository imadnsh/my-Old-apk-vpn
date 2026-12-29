.class public final Lcom/ironsource/Va$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/f3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/Va;-><init>(Lcom/ironsource/x0;Lcom/ironsource/n3;JJLcom/ironsource/Sa;Lcom/ironsource/e3;Lcom/ironsource/Wf;Lcom/ironsource/E4;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/Va;


# direct methods
.method public constructor <init>(Lcom/ironsource/Va;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/Va$a;->a:Lcom/ironsource/Va;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va$a;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->m()Lcom/ironsource/Sa;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Sa;->onAdLeftApplication()V

    return-void
.end method

.method public b()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va$a;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->m()Lcom/ironsource/Sa;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Sa;->k()V

    return-void
.end method

.method public c()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va$a;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->m()Lcom/ironsource/Sa;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Sa;->i()V

    return-void
.end method

.method public e()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va$a;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->m()Lcom/ironsource/Sa;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Sa;->onAdClicked()V

    return-void
.end method

.method public bridge synthetic g()LTi2;
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/Va$a;->a()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public bridge synthetic h()LTi2;
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/Va$a;->c()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public bridge synthetic j()LTi2;
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/Va$a;->b()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
