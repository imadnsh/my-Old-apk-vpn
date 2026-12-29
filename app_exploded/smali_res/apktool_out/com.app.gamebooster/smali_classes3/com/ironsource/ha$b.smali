.class public final Lcom/ironsource/ha$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Oe;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/ha;->a(Landroid/content/Context;Lrv0;Lqv0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Lcom/ironsource/w5;

.field final synthetic c:Lqv0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/ironsource/w5;Lqv0;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/ha$b;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/ironsource/ha$b;->b:Lcom/ironsource/w5;

    iput-object p3, p0, Lcom/ironsource/ha$b;->c:Lqv0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/He;)V
    .locals 4

    const-string v0, "sdkConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/ironsource/ha;->a:Lcom/ironsource/ha;

    .line 2
    iget-object v1, p0, Lcom/ironsource/ha$b;->a:Landroid/content/Context;

    invoke-virtual {p1}, Lcom/ironsource/He;->d()Lcom/ironsource/lf;

    move-result-object p1

    iget-object v2, p0, Lcom/ironsource/ha$b;->b:Lcom/ironsource/w5;

    iget-object v3, p0, Lcom/ironsource/ha$b;->c:Lqv0;

    .line 3
    invoke-static {v0, v1, p1, v2, v3}, Lcom/ironsource/ha;->a(Lcom/ironsource/ha;Landroid/content/Context;Lcom/ironsource/lf;Lcom/ironsource/w5;Lqv0;)V

    return-void
.end method

.method public a(Lcom/ironsource/Je;)V
    .locals 3

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Lcom/ironsource/ha;->a:Lcom/ironsource/ha;

    iget-object v1, p0, Lcom/ironsource/ha$b;->c:Lqv0;

    iget-object v2, p0, Lcom/ironsource/ha$b;->b:Lcom/ironsource/w5;

    invoke-static {v0, v1, v2, p1}, Lcom/ironsource/ha;->a(Lcom/ironsource/ha;Lqv0;Lcom/ironsource/w5;Lcom/ironsource/Je;)V

    return-void
.end method
