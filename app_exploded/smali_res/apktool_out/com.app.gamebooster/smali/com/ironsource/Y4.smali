.class public final Lcom/ironsource/Y4;
.super Lcom/ironsource/jh;
.source "SourceFile"


# instance fields
.field private final d:Lcom/ironsource/rd;

.field private final e:Lcom/ironsource/dh;


# direct methods
.method public constructor <init>(Lcom/ironsource/b1;Lcom/ironsource/rd;Lcom/ironsource/dh;)V
    .locals 1

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "outcomeReporter"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "waterfallInstances"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Lcom/ironsource/jh;-><init>(Lcom/ironsource/x0;Lcom/ironsource/rd;)V

    iput-object p2, p0, Lcom/ironsource/Y4;->d:Lcom/ironsource/rd;

    iput-object p3, p0, Lcom/ironsource/Y4;->e:Lcom/ironsource/dh;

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

    .line 2
    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public b(Lcom/ironsource/A;)V
    .locals 2

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/Y4;->d:Lcom/ironsource/rd;

    iget-object v1, p0, Lcom/ironsource/Y4;->e:Lcom/ironsource/dh;

    invoke-virtual {v1}, Lcom/ironsource/dh;->b()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1, p1}, Lcom/ironsource/rd;->a(Ljava/util/List;Lcom/ironsource/A;)V

    return-void
.end method

.method public c(Lcom/ironsource/A;)V
    .locals 1

    const-string v0, "instanceToShow"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
