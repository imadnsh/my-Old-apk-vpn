.class public final Lcom/ironsource/R9$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/zg$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/R9;->start()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/R9;


# direct methods
.method public constructor <init>(Lcom/ironsource/R9;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/R9$a;->a:Lcom/ironsource/R9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/R9$a;->a:Lcom/ironsource/R9;

    sget-object v1, Lcom/ironsource/K5;->a:Lcom/ironsource/K5;

    invoke-virtual {v1}, Lcom/ironsource/K5;->s()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/R9;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method
