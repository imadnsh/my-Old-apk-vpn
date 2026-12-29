.class public final Lcom/ironsource/i2$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/J3$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/i2;->b(Lcom/ironsource/i2$d;)Lcom/ironsource/J3$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/i2;

.field final synthetic b:Lcom/ironsource/i2$d;


# direct methods
.method public constructor <init>(Lcom/ironsource/i2;Lcom/ironsource/i2$d;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/i2$c;->a:Lcom/ironsource/i2;

    iput-object p2, p0, Lcom/ironsource/i2$c;->b:Lcom/ironsource/i2$d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final a(Lcom/ironsource/i2;JLjava/util/List;Ljava/util/List;Lcom/ironsource/i2$d;)V
    .locals 0

    .line 2
    invoke-static/range {p0 .. p5}, Lcom/ironsource/i2;->a(Lcom/ironsource/i2;JLjava/util/List;Ljava/util/List;Lcom/ironsource/i2$d;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/i2;Ljava/lang/String;Lcom/ironsource/i2$d;)V
    .locals 1

    .line 3
    invoke-static {p0}, Lcom/ironsource/i2;->a(Lcom/ironsource/i2;)Lcom/ironsource/b1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->g()Lcom/ironsource/Cg;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ironsource/Cg;->a(Ljava/lang/String;)V

    .line 4
    invoke-interface {p2, p0, p1}, Lcom/ironsource/i2$d;->a(Lcom/ironsource/i2;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/i2;JLjava/util/List;Ljava/util/List;Lcom/ironsource/i2$d;)V
    .locals 0

    invoke-static/range {p0 .. p5}, Lcom/ironsource/i2$c;->a(Lcom/ironsource/i2;JLjava/util/List;Ljava/util/List;Lcom/ironsource/i2$d;)V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/i2;Ljava/lang/String;Lcom/ironsource/i2$d;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ironsource/i2$c;->a(Lcom/ironsource/i2;Ljava/lang/String;Lcom/ironsource/i2$d;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;JLjava/util/List;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/ironsource/K3;",
            ">;J",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "biddingDataList"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reachedTimeout"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/i2$c;->a:Lcom/ironsource/i2;

    invoke-static {v0}, Lcom/ironsource/i2;->a(Lcom/ironsource/i2;)Lcom/ironsource/b1;

    move-result-object v0

    iget-object v2, p0, Lcom/ironsource/i2$c;->a:Lcom/ironsource/i2;

    iget-object v7, p0, Lcom/ironsource/i2$c;->b:Lcom/ironsource/i2$d;

    new-instance v1, LUz2;

    move-object v5, p1

    move-wide v3, p2

    move-object v6, p4

    invoke-direct/range {v1 .. v7}, LUz2;-><init>(Lcom/ironsource/i2;JLjava/util/List;Ljava/util/List;Lcom/ironsource/i2$d;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onFailure(Ljava/lang/String;)V
    .locals 5

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/i2$c;->a:Lcom/ironsource/i2;

    invoke-static {v0}, Lcom/ironsource/i2;->a(Lcom/ironsource/i2;)Lcom/ironsource/b1;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/i2$c;->a:Lcom/ironsource/i2;

    iget-object v2, p0, Lcom/ironsource/i2$c;->b:Lcom/ironsource/i2$d;

    new-instance v3, Lqs1;

    const/16 v4, 0x18

    invoke-direct {v3, v1, p1, v2, v4}, Lqs1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v3}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method
