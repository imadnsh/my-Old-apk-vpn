.class public Lcom/ironsource/e2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/A7;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/e2$a;
    }
.end annotation


# instance fields
.field private final a:Lcom/ironsource/U7;

.field private b:Lcom/ironsource/f2;


# direct methods
.method public constructor <init>(Lcom/ironsource/U7;)V
    .locals 1

    const-string v0, "featureAvailabilityService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/e2;->a:Lcom/ironsource/U7;

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/Ca;)V
    .locals 1

    const-string v0, "observer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/e2;->b:Lcom/ironsource/f2;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/ironsource/f2;->a(Lcom/ironsource/Ca;)V

    :cond_0
    return-void
.end method

.method public a(Lcom/ironsource/c2;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ironsource/e2;->b:Lcom/ironsource/f2;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/ironsource/e2$a;

    invoke-direct {v0}, Lcom/ironsource/e2$a;-><init>()V

    iget-object v1, p0, Lcom/ironsource/e2;->a:Lcom/ironsource/U7;

    invoke-virtual {v0, p1, v1}, Lcom/ironsource/e2$a;->a(Lcom/ironsource/c2;Lcom/ironsource/U7;)Lcom/ironsource/f2;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/e2;->b:Lcom/ironsource/f2;

    :cond_0
    return-void
.end method

.method public b(Lcom/ironsource/Ca;)V
    .locals 1

    const-string v0, "observer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/e2;->b:Lcom/ironsource/f2;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/ironsource/f2;->b(Lcom/ironsource/Ca;)V

    :cond_0
    return-void
.end method
