.class Lcom/ironsource/ia$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/ia;->b(Lcom/ironsource/da;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/da;

.field final synthetic b:Lcom/ironsource/ia;


# direct methods
.method public constructor <init>(Lcom/ironsource/ia;Lcom/ironsource/da;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ironsource/ia$h;->b:Lcom/ironsource/ia;

    iput-object p2, p0, Lcom/ironsource/ia$h;->a:Lcom/ironsource/da;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    iget-object v0, p0, Lcom/ironsource/ia$h;->a:Lcom/ironsource/da;

    invoke-virtual {v0}, Lcom/ironsource/da;->i()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lcom/ironsource/F8$e;->a:Lcom/ironsource/F8$e;

    goto :goto_0

    :cond_0
    sget-object v0, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;

    :goto_0
    iget-object v1, p0, Lcom/ironsource/ia$h;->b:Lcom/ironsource/ia;

    invoke-static {v1}, Lcom/ironsource/ia;->d(Lcom/ironsource/ia;)Lcom/ironsource/j5;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/ia$h;->a:Lcom/ironsource/da;

    invoke-virtual {v1, v0, v2}, Lcom/ironsource/j5;->a(Lcom/ironsource/F8$e;Lcom/ironsource/da;)Lcom/ironsource/i5;

    move-result-object v1

    new-instance v2, Lcom/ironsource/H8;

    invoke-direct {v2}, Lcom/ironsource/H8;-><init>()V

    iget-object v3, p0, Lcom/ironsource/ia$h;->a:Lcom/ironsource/da;

    invoke-virtual {v3}, Lcom/ironsource/da;->j()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const-string v4, "isbiddinginstance"

    invoke-virtual {v2, v4, v3}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v3

    iget-object v4, p0, Lcom/ironsource/ia$h;->a:Lcom/ironsource/da;

    invoke-virtual {v4}, Lcom/ironsource/da;->g()Ljava/lang/String;

    move-result-object v4

    const-string v5, "demandsourcename"

    invoke-virtual {v3, v5, v4}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v3

    iget-object v4, p0, Lcom/ironsource/ia$h;->a:Lcom/ironsource/da;

    invoke-static {v4}, Lcom/ironsource/pa;->a(Lcom/ironsource/da;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "producttype"

    invoke-virtual {v3, v5, v4}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v3

    iget-object v4, p0, Lcom/ironsource/ia$h;->a:Lcom/ironsource/da;

    invoke-virtual {v4}, Lcom/ironsource/da;->l()Z

    move-result v4

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    const-string v5, "isMultipleAdObjects"

    invoke-virtual {v3, v5, v4}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    sget-object v3, Lcom/ironsource/Be;->m:Lcom/ironsource/Be$a;

    invoke-virtual {v2}, Lcom/ironsource/H8;->a()Ljava/util/HashMap;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/ironsource/M8;->a(Lcom/ironsource/Be$a;Ljava/util/Map;)V

    sget-object v2, Lcom/ironsource/F8$e;->a:Lcom/ironsource/F8$e;

    if-ne v0, v2, :cond_1

    iget-object v0, p0, Lcom/ironsource/ia$h;->b:Lcom/ironsource/ia;

    invoke-static {v0}, Lcom/ironsource/ia;->a(Lcom/ironsource/ia;)Lcom/ironsource/sdk/controller/e;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/ironsource/sdk/controller/e;->a(Lcom/ironsource/i5;)V

    return-void

    :cond_1
    const/4 v0, 0x0

    invoke-virtual {v1, v0}, Lcom/ironsource/i5;->a(Z)V

    iget-object v0, p0, Lcom/ironsource/ia$h;->b:Lcom/ironsource/ia;

    invoke-static {v0}, Lcom/ironsource/ia;->a(Lcom/ironsource/ia;)Lcom/ironsource/sdk/controller/e;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/ironsource/sdk/controller/e;->b(Lcom/ironsource/i5;)V

    return-void
.end method
