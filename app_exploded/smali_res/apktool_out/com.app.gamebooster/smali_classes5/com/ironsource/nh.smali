.class public final Lcom/ironsource/nh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/ph;


# instance fields
.field private final a:Lcom/ironsource/ih;

.field private b:I


# direct methods
.method public constructor <init>(Lcom/ironsource/ih;)V
    .locals 1

    const-string v0, "waterfallOperations"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/nh;->a:Lcom/ironsource/ih;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/ironsource/nh;->a:Lcom/ironsource/ih;

    sget-object v1, Lcom/ironsource/k5$c;->b:Lcom/ironsource/k5$c;

    invoke-interface {v0, v1}, Lcom/ironsource/ih;->a(Lcom/ironsource/k5;)V

    return-void
.end method

.method public a(Lcom/ironsource/A;)V
    .locals 1

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget v0, p0, Lcom/ironsource/nh;->b:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/ironsource/nh;->b:I

    .line 2
    iget-object v0, p0, Lcom/ironsource/nh;->a:Lcom/ironsource/ih;

    invoke-interface {v0, p1}, Lcom/ironsource/ih;->a(Lcom/ironsource/A;)V

    return-void
.end method

.method public b()Lcom/ironsource/fe;
    .locals 2

    iget v0, p0, Lcom/ironsource/nh;->b:I

    const/4 v1, 0x2

    if-lt v0, v1, :cond_0

    sget-object v0, Lcom/ironsource/fe;->d:Lcom/ironsource/fe;

    return-object v0

    :cond_0
    iget-object v0, p0, Lcom/ironsource/nh;->a:Lcom/ironsource/ih;

    invoke-interface {v0}, Lcom/ironsource/ih;->a()Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lcom/ironsource/fe;->c:Lcom/ironsource/fe;

    return-object v0

    :cond_1
    sget-object v0, Lcom/ironsource/fe;->b:Lcom/ironsource/fe;

    return-object v0
.end method

.method public c()Lcom/ironsource/A;
    .locals 2

    iget-object v0, p0, Lcom/ironsource/nh;->a:Lcom/ironsource/ih;

    iget v1, p0, Lcom/ironsource/nh;->b:I

    invoke-interface {v0, v1}, Lcom/ironsource/ih;->a(I)Lcom/ironsource/A;

    move-result-object v0

    return-object v0
.end method
