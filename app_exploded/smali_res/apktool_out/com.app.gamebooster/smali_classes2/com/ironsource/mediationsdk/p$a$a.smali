.class Lcom/ironsource/mediationsdk/p$a$a;
.super Lcom/ironsource/environment/thread/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/mediationsdk/p$a;->a()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic b:Ljava/lang/Boolean;

.field final synthetic c:Lcom/ironsource/mediationsdk/p$a;


# direct methods
.method public constructor <init>(Lcom/ironsource/mediationsdk/p$a;Ljava/lang/Boolean;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/mediationsdk/p$a$a;->c:Lcom/ironsource/mediationsdk/p$a;

    iput-object p2, p0, Lcom/ironsource/mediationsdk/p$a$a;->b:Ljava/lang/Boolean;

    invoke-direct {p0}, Lcom/ironsource/environment/thread/a;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 8

    new-instance v0, Lcom/ironsource/fg;

    invoke-direct {v0}, Lcom/ironsource/fg;-><init>()V

    iget-object v1, p0, Lcom/ironsource/mediationsdk/p$a$a;->c:Lcom/ironsource/mediationsdk/p$a;

    move-object v2, v1

    iget-object v1, v2, Lcom/ironsource/mediationsdk/p$a;->b:Landroid/content/Context;

    iget-object v2, v2, Lcom/ironsource/mediationsdk/p$a;->c:Lcom/ironsource/mediationsdk/p;

    invoke-virtual {v2}, Lcom/ironsource/mediationsdk/p;->h()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/ironsource/mediationsdk/p$a$a;->c:Lcom/ironsource/mediationsdk/p$a;

    iget-object v3, v3, Lcom/ironsource/mediationsdk/p$a;->c:Lcom/ironsource/mediationsdk/p;

    invoke-static {v3}, Lcom/ironsource/mediationsdk/p;->b(Lcom/ironsource/mediationsdk/p;)Lcom/ironsource/lf;

    move-result-object v3

    invoke-virtual {v3}, Lcom/ironsource/lf;->j()Lorg/json/JSONObject;

    move-result-object v3

    invoke-static {}, Lcom/unity3d/mediation/LevelPlay;->a()V

    iget-object v4, p0, Lcom/ironsource/mediationsdk/p$a$a;->c:Lcom/ironsource/mediationsdk/p$a;

    iget-object v4, v4, Lcom/ironsource/mediationsdk/p$a;->c:Lcom/ironsource/mediationsdk/p;

    invoke-static {v4}, Lcom/ironsource/mediationsdk/p;->b(Lcom/ironsource/mediationsdk/p;)Lcom/ironsource/lf;

    move-result-object v4

    invoke-virtual {v4}, Lcom/ironsource/lf;->c()Lcom/ironsource/d4;

    move-result-object v4

    invoke-virtual {v4}, Lcom/ironsource/d4;->g()Lcom/ironsource/rg;

    move-result-object v4

    invoke-virtual {v4}, Lcom/ironsource/rg;->b()Ljava/lang/String;

    move-result-object v5

    iget-object v6, p0, Lcom/ironsource/mediationsdk/p$a$a;->b:Ljava/lang/Boolean;

    iget-object v4, p0, Lcom/ironsource/mediationsdk/p$a$a;->c:Lcom/ironsource/mediationsdk/p$a;

    iget-object v4, v4, Lcom/ironsource/mediationsdk/p$a;->c:Lcom/ironsource/mediationsdk/p;

    invoke-static {v4}, Lcom/ironsource/mediationsdk/p;->a(Lcom/ironsource/mediationsdk/p;)Z

    move-result v7

    const-string v4, "9.8.0"

    invoke-virtual/range {v0 .. v7}, Lcom/ironsource/fg;->a(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)V

    iget-object v0, p0, Lcom/ironsource/mediationsdk/p$a$a;->c:Lcom/ironsource/mediationsdk/p$a;

    iget-object v0, v0, Lcom/ironsource/mediationsdk/p$a;->c:Lcom/ironsource/mediationsdk/p;

    invoke-static {v0}, Lcom/ironsource/mediationsdk/p;->c(Lcom/ironsource/mediationsdk/p;)V

    sget-object v0, Lcom/ironsource/eg;->a:Lcom/ironsource/eg;

    invoke-virtual {v0}, Lcom/ironsource/eg;->c()V

    return-void
.end method
