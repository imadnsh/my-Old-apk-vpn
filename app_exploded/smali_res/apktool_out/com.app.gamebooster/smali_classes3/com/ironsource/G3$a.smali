.class Lcom/ironsource/G3$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/mediationsdk/bidding/BiddingDataCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/G3;->a()Lcom/ironsource/K3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/w5;

.field final synthetic b:Ljava/util/concurrent/BlockingQueue;

.field final synthetic c:Lcom/ironsource/G3;


# direct methods
.method public constructor <init>(Lcom/ironsource/G3;Lcom/ironsource/w5;Ljava/util/concurrent/BlockingQueue;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ironsource/G3$a;->c:Lcom/ironsource/G3;

    iput-object p2, p0, Lcom/ironsource/G3$a;->a:Lcom/ironsource/w5;

    iput-object p3, p0, Lcom/ironsource/G3$a;->b:Ljava/util/concurrent/BlockingQueue;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFailure(Ljava/lang/String;)V
    .locals 7

    new-instance v0, Lcom/ironsource/K3;

    iget-object v1, p0, Lcom/ironsource/G3$a;->c:Lcom/ironsource/G3;

    invoke-virtual {v1}, Lcom/ironsource/G3;->d()I

    move-result v1

    iget-object v2, p0, Lcom/ironsource/G3$a;->c:Lcom/ironsource/G3;

    invoke-virtual {v2}, Lcom/ironsource/G3;->c()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/ironsource/G3$a;->a:Lcom/ironsource/w5;

    invoke-static {v3}, Lcom/ironsource/w5;->a(Lcom/ironsource/w5;)J

    move-result-wide v4

    const/4 v3, 0x0

    move-object v6, p1

    invoke-direct/range {v0 .. v6}, Lcom/ironsource/K3;-><init>(ILjava/lang/String;Ljava/util/Map;JLjava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/G3$a;->b:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {p1, v0}, Ljava/util/concurrent/BlockingQueue;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public onSuccess(Ljava/util/Map;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    new-instance v0, Lcom/ironsource/K3;

    iget-object v1, p0, Lcom/ironsource/G3$a;->c:Lcom/ironsource/G3;

    invoke-virtual {v1}, Lcom/ironsource/G3;->d()I

    move-result v1

    iget-object v2, p0, Lcom/ironsource/G3$a;->c:Lcom/ironsource/G3;

    invoke-virtual {v2}, Lcom/ironsource/G3;->c()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/ironsource/G3$a;->a:Lcom/ironsource/w5;

    invoke-static {v3}, Lcom/ironsource/w5;->a(Lcom/ironsource/w5;)J

    move-result-wide v4

    const/4 v6, 0x0

    move-object v3, p1

    invoke-direct/range {v0 .. v6}, Lcom/ironsource/K3;-><init>(ILjava/lang/String;Ljava/util/Map;JLjava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/G3$a;->b:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {p1, v0}, Ljava/util/concurrent/BlockingQueue;->add(Ljava/lang/Object;)Z

    return-void
.end method
