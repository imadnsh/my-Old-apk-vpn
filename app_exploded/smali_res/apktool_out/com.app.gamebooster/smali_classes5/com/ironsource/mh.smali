.class public final Lcom/ironsource/mh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/ph;


# instance fields
.field private final a:Lcom/ironsource/ih;


# direct methods
.method public constructor <init>(Lcom/ironsource/ih;)V
    .locals 1

    const-string v0, "waterfallOperations"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/mh;->a:Lcom/ironsource/ih;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    return-void
.end method

.method public a(Lcom/ironsource/A;)V
    .locals 1

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/mh;->a:Lcom/ironsource/ih;

    invoke-interface {v0, p1}, Lcom/ironsource/ih;->a(Lcom/ironsource/A;)V

    .line 3
    iget-object p1, p0, Lcom/ironsource/mh;->a:Lcom/ironsource/ih;

    sget-object v0, Lcom/ironsource/k5$b;->b:Lcom/ironsource/k5$b;

    invoke-interface {p1, v0}, Lcom/ironsource/ih;->a(Lcom/ironsource/k5;)V

    return-void
.end method

.method public b()Lcom/ironsource/fe;
    .locals 1

    sget-object v0, Lcom/ironsource/fe;->e:Lcom/ironsource/fe;

    return-object v0
.end method

.method public c()Lcom/ironsource/A;
    .locals 2

    iget-object v0, p0, Lcom/ironsource/mh;->a:Lcom/ironsource/ih;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Lcom/ironsource/ih;->a(I)Lcom/ironsource/A;

    move-result-object v0

    return-object v0
.end method
