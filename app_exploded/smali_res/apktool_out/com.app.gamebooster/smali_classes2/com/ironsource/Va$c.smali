.class public final Lcom/ironsource/Va$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/H0;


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

    iput-object p1, p0, Lcom/ironsource/Va$c;->a:Lcom/ironsource/Va;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/Va$c;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->m()Lcom/ironsource/Sa;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/ironsource/Sa;->onAdDisplayed(LoN0;)V

    return-void
.end method

.method public c(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va$c;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->m()Lcom/ironsource/Sa;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/ironsource/Sa;->e(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method
