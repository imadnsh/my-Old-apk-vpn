.class public final Lcom/ironsource/tg$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/i9;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/tg;->a(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Lcom/ironsource/i9;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/tg;

.field final synthetic b:Lcom/ironsource/i9;


# direct methods
.method public constructor <init>(Lcom/ironsource/tg;Lcom/ironsource/i9;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/tg$b;->a:Lcom/ironsource/tg;

    iput-object p2, p0, Lcom/ironsource/tg$b;->b:Lcom/ironsource/i9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final a(Lcom/ironsource/tg$b;)V
    .locals 0

    invoke-virtual {p0}, Lcom/ironsource/tg$b;->onUIReady()V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/tg$b;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/tg$b;->a(Lcom/ironsource/tg$b;)V

    return-void
.end method


# virtual methods
.method public onClosed()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/tg$b;->b:Lcom/ironsource/i9;

    invoke-interface {v0}, Lcom/ironsource/i9;->onClosed()V

    return-void
.end method

.method public onUIReady()V
    .locals 4

    iget-object v0, p0, Lcom/ironsource/tg$b;->a:Lcom/ironsource/tg;

    invoke-static {v0}, Lcom/ironsource/tg;->d(Lcom/ironsource/tg;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/ironsource/tg$b;->b:Lcom/ironsource/i9;

    invoke-interface {v0}, Lcom/ironsource/i9;->onUIReady()V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/ironsource/tg$b;->a:Lcom/ironsource/tg;

    invoke-static {v0}, Lcom/ironsource/tg;->a(Lcom/ironsource/tg;)Landroid/os/Handler;

    move-result-object v0

    new-instance v1, Lio/sentry/android/core/t;

    const/16 v2, 0x1b

    invoke-direct {v1, p0, v2}, Lio/sentry/android/core/t;-><init>(Ljava/lang/Object;I)V

    const-wide/16 v2, 0x1f4

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
