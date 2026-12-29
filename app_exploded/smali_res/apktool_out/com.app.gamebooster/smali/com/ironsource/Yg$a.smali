.class public final Lcom/ironsource/Yg$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/ch;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/Yg;->a(Lcom/ironsource/D;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/Yg;


# direct methods
.method public constructor <init>(Lcom/ironsource/Yg;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/Yg$a;->a:Lcom/ironsource/Yg;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(ILjava/lang/String;)V
    .locals 1

    const-string v0, "errorReason"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lcom/ironsource/Yg$a;->a:Lcom/ironsource/Yg;

    invoke-static {v0}, Lcom/ironsource/Yg;->b(Lcom/ironsource/Yg;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ironsource/Yg$a;->a:Lcom/ironsource/Yg;

    invoke-static {v0}, Lcom/ironsource/Yg;->a(Lcom/ironsource/Yg;)Lcom/ironsource/gh;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lcom/ironsource/gh;->a(ILjava/lang/String;)V

    return-void
.end method

.method public a(Lcom/ironsource/dh;)V
    .locals 3

    const-string v0, "waterfallInstances"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/Yg$a;->a:Lcom/ironsource/Yg;

    invoke-static {v0}, Lcom/ironsource/Yg;->b(Lcom/ironsource/Yg;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/ironsource/Yg$a;->a:Lcom/ironsource/Yg;

    invoke-virtual {p1}, Lcom/ironsource/dh;->b()Ljava/util/List;

    move-result-object v1

    .line 3
    instance-of v2, v1, Ljava/util/Collection;

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    .line 4
    :cond_1
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ironsource/A;

    .line 5
    invoke-virtual {v2}, Lcom/ironsource/A;->A()Z

    move-result v2

    if-eqz v2, :cond_2

    const/4 v1, 0x1

    goto :goto_1

    :cond_3
    :goto_0
    const/4 v1, 0x0

    :goto_1
    invoke-static {v0, v1}, Lcom/ironsource/Yg;->a(Lcom/ironsource/Yg;Z)V

    .line 6
    iget-object v0, p0, Lcom/ironsource/Yg$a;->a:Lcom/ironsource/Yg;

    invoke-static {v0, p1}, Lcom/ironsource/Yg;->a(Lcom/ironsource/Yg;Lcom/ironsource/dh;)V

    return-void
.end method
