.class public final Lcom/ironsource/fb$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/T0;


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

    iput-object p1, p0, Lcom/ironsource/fb$b;->a:Lcom/ironsource/fb;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/C0;)V
    .locals 1

    const-string v0, "adUnitCallback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/fb$b;->a:Lcom/ironsource/fb;

    invoke-virtual {v0}, Lcom/ironsource/fb;->l()Lcom/ironsource/kb;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/ironsource/kb;->a(Lcom/ironsource/C0;)V

    return-void
.end method

.method public b(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/fb$b;->a:Lcom/ironsource/fb;

    invoke-virtual {v0}, Lcom/ironsource/fb;->l()Lcom/ironsource/kb;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/ironsource/kb;->b(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method
