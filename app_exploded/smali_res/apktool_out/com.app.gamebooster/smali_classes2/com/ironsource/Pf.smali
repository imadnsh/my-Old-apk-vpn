.class public Lcom/ironsource/Pf;
.super Lcom/ironsource/jh;
.source "SourceFile"


# instance fields
.field private final d:Lcom/ironsource/rd;

.field private final e:Lcom/ironsource/dh;

.field private final f:Lcom/ironsource/G;


# direct methods
.method public constructor <init>(Lcom/ironsource/b1;Lcom/ironsource/rd;Lcom/ironsource/dh;Lcom/ironsource/G;)V
    .locals 1

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "outcomeReporter"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "waterfallInstances"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInstanceLoadStrategy"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Lcom/ironsource/jh;-><init>(Lcom/ironsource/x0;Lcom/ironsource/rd;)V

    iput-object p2, p0, Lcom/ironsource/Pf;->d:Lcom/ironsource/rd;

    iput-object p3, p0, Lcom/ironsource/Pf;->e:Lcom/ironsource/dh;

    iput-object p4, p0, Lcom/ironsource/Pf;->f:Lcom/ironsource/G;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    .line 6
    iget-object v0, p0, Lcom/ironsource/Pf;->f:Lcom/ironsource/G;

    invoke-virtual {v0}, Lcom/ironsource/G;->c()Lcom/ironsource/G$c;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/G$c;->a()Lcom/ironsource/A;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 7
    iget-object v1, p0, Lcom/ironsource/Pf;->d:Lcom/ironsource/rd;

    iget-object v2, p0, Lcom/ironsource/Pf;->e:Lcom/ironsource/dh;

    invoke-virtual {v2}, Lcom/ironsource/dh;->b()Ljava/util/List;

    move-result-object v2

    invoke-interface {v1, v2, v0}, Lcom/ironsource/rd;->a(Ljava/util/List;Lcom/ironsource/A;)V

    :cond_0
    return-void
.end method

.method public a(Lcom/ironsource/A;)V
    .locals 2

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/Pf;->f:Lcom/ironsource/G;

    invoke-virtual {v0, p1}, Lcom/ironsource/G;->a(Lcom/ironsource/A;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/ironsource/Pf;->d:Lcom/ironsource/rd;

    iget-object v1, p0, Lcom/ironsource/Pf;->e:Lcom/ironsource/dh;

    invoke-virtual {v1}, Lcom/ironsource/dh;->b()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1, p1}, Lcom/ironsource/rd;->a(Ljava/util/List;Lcom/ironsource/A;)V

    return-void

    .line 3
    :cond_0
    iget-object p1, p0, Lcom/ironsource/Pf;->f:Lcom/ironsource/G;

    invoke-virtual {p1}, Lcom/ironsource/G;->a()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 4
    iget-object p1, p0, Lcom/ironsource/Pf;->f:Lcom/ironsource/G;

    invoke-virtual {p1}, Lcom/ironsource/G;->c()Lcom/ironsource/G$c;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/G$c;->a()Lcom/ironsource/A;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 5
    iget-object v0, p0, Lcom/ironsource/Pf;->d:Lcom/ironsource/rd;

    iget-object v1, p0, Lcom/ironsource/Pf;->e:Lcom/ironsource/dh;

    invoke-virtual {v1}, Lcom/ironsource/dh;->b()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1, p1}, Lcom/ironsource/rd;->a(Ljava/util/List;Lcom/ironsource/A;)V

    :cond_1
    return-void
.end method

.method public b(Lcom/ironsource/A;)V
    .locals 1

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public c(Lcom/ironsource/A;)V
    .locals 2

    const-string v0, "instanceToShow"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/Pf;->d:Lcom/ironsource/rd;

    iget-object v1, p0, Lcom/ironsource/Pf;->e:Lcom/ironsource/dh;

    invoke-virtual {v1}, Lcom/ironsource/dh;->b()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1, p1}, Lcom/ironsource/rd;->a(Ljava/util/List;Lcom/ironsource/A;)V

    return-void
.end method
