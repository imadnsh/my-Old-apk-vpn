.class public final Lcom/ironsource/Xe$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Oe;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/Xe;->a(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/Oe;


# direct methods
.method public constructor <init>(Lcom/ironsource/Oe;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/Xe$a;->a:Lcom/ironsource/Oe;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final a(Lcom/ironsource/He;Lcom/ironsource/Oe;)V
    .locals 1

    .line 2
    sget-object v0, Lcom/ironsource/Xe;->a:Lcom/ironsource/Xe;

    invoke-static {v0, p0, p1}, Lcom/ironsource/Xe;->a(Lcom/ironsource/Xe;Lcom/ironsource/He;Lcom/ironsource/Oe;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/Oe;Lcom/ironsource/Je;)V
    .locals 0

    .line 4
    invoke-interface {p0, p1}, Lcom/ironsource/Oe;->a(Lcom/ironsource/Je;)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/He;Lcom/ironsource/Oe;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/Xe$a;->a(Lcom/ironsource/He;Lcom/ironsource/Oe;)V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/Oe;Lcom/ironsource/Je;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/Xe$a;->a(Lcom/ironsource/Oe;Lcom/ironsource/Je;)V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/He;)V
    .locals 3

    const-string v0, "sdkConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/ironsource/Xe;->a()Lcom/ironsource/bf;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/Xe$a;->a:Lcom/ironsource/Oe;

    new-instance v2, Lfr2;

    invoke-direct {v2, p1, v1}, Lfr2;-><init>(Lcom/ironsource/He;Lcom/ironsource/Oe;)V

    invoke-interface {v0, v2}, Lcom/ironsource/bf;->c(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Lcom/ironsource/Je;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-static {}, Lcom/ironsource/Xe;->a()Lcom/ironsource/bf;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/Xe$a;->a:Lcom/ironsource/Oe;

    new-instance v2, Lgr2;

    const/4 v3, 0x1

    invoke-direct {v2, v1, p1, v3}, Lgr2;-><init>(Lcom/ironsource/Oe;Lcom/ironsource/Je;I)V

    invoke-interface {v0, v2}, Lcom/ironsource/bf;->b(Ljava/lang/Runnable;)V

    return-void
.end method
