.class public final Lcom/ironsource/v;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/Df;

.field private final b:Ljava/lang/String;

.field private final c:Ljava/lang/String;

.field private final d:Ljava/lang/String;

.field private final e:Lcom/ironsource/i8;

.field private final f:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/ironsource/Df;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/i8;Ljava/lang/String;)V
    .locals 1

    const-string v0, "recordType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "advertiserBundleId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "networkInstanceId"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitId"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adProvider"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInstanceId"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/v;->a:Lcom/ironsource/Df;

    iput-object p2, p0, Lcom/ironsource/v;->b:Ljava/lang/String;

    iput-object p3, p0, Lcom/ironsource/v;->c:Ljava/lang/String;

    iput-object p4, p0, Lcom/ironsource/v;->d:Ljava/lang/String;

    iput-object p5, p0, Lcom/ironsource/v;->e:Lcom/ironsource/i8;

    iput-object p6, p0, Lcom/ironsource/v;->f:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Lcom/ironsource/cc;)Lcom/ironsource/N0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/cc<",
            "Lcom/ironsource/v;",
            "Lcom/ironsource/N0;",
            ">;)",
            "Lcom/ironsource/N0;"
        }
    .end annotation

    const-string v0, "mapper"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-interface {p1, p0}, Lcom/ironsource/cc;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/N0;

    return-object p1
.end method

.method public final a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/v;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final b()Lcom/ironsource/i8;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/v;->e:Lcom/ironsource/i8;

    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/v;->d:Ljava/lang/String;

    return-object v0
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/v;->b:Ljava/lang/String;

    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/v;->c:Ljava/lang/String;

    return-object v0
.end method

.method public final f()Lcom/ironsource/Df;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/v;->a:Lcom/ironsource/Df;

    return-object v0
.end method
