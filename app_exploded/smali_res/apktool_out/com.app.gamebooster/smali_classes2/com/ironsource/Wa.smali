.class public final Lcom/ironsource/Wa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/eb;


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final a:Lcom/ironsource/Va;

.field private b:Z


# direct methods
.method public constructor <init>(Lcom/ironsource/Va;Z)V
    .locals 1

    const-string v0, "strategy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/Wa;->a:Lcom/ironsource/Va;

    .line 3
    iput-boolean p2, p0, Lcom/ironsource/Wa;->b:Z

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/Va;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 4
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/ironsource/Wa;-><init>(Lcom/ironsource/Va;Z)V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/C0;)V
    .locals 1

    const-string v0, "adUnitCallback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/Wa;->a:Lcom/ironsource/Va;

    const-string v0, "Received load success before load"

    invoke-virtual {p1, v0}, Lcom/ironsource/Va;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ironsource/Wa;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->i()Lcom/ironsource/e3;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Lcom/ironsource/e3;->a(Z)Lcom/ironsource/c3;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/ironsource/Za;

    .line 3
    iget-object v2, p0, Lcom/ironsource/Wa;->a:Lcom/ironsource/Va;

    .line 4
    iget-boolean v3, p0, Lcom/ironsource/Wa;->b:Z

    .line 5
    invoke-direct {v1, v2, v0, v3}, Lcom/ironsource/Za;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Z)V

    .line 6
    iget-object v2, p0, Lcom/ironsource/Wa;->a:Lcom/ironsource/Va;

    invoke-virtual {v2, v1}, Lcom/ironsource/Va;->a(Lcom/ironsource/eb;)V

    .line 7
    iget-object v1, p0, Lcom/ironsource/Wa;->a:Lcom/ironsource/Va;

    invoke-virtual {v1}, Lcom/ironsource/Va;->g()Lcom/ironsource/T0;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/y0;->a(Lcom/ironsource/T0;)V

    return-void
.end method

.method public b(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    .line 8
    iget-object p1, p0, Lcom/ironsource/Wa;->a:Lcom/ironsource/Va;

    const-string v0, "Received load failed before load"

    invoke-virtual {p1, v0}, Lcom/ironsource/Va;->a(Ljava/lang/String;)V

    return-void
.end method

.method public c()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/Wa;->a:Lcom/ironsource/Va;

    new-instance v1, Lcom/ironsource/Xa;

    invoke-direct {v1, v0}, Lcom/ironsource/Xa;-><init>(Lcom/ironsource/Va;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Va;->a(Lcom/ironsource/eb;)V

    return-void
.end method

.method public d()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ironsource/Wa;->b:Z

    return-void
.end method

.method public f()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ironsource/Wa;->b:Z

    return-void
.end method
