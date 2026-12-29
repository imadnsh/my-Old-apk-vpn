.class public final Lcom/ironsource/ha$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqv0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/ha;->a(Landroid/content/Context;Lcom/ironsource/lf;Lcom/ironsource/w5;Lqv0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onInitFailed(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onInitSuccess()V
    .locals 0

    return-void
.end method
