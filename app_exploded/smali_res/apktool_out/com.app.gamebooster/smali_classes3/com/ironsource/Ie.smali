.class public final Lcom/ironsource/Ie;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Y8;
.implements Lcom/ironsource/Y8$a;


# instance fields
.field private a:Lcom/ironsource/He;

.field private b:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lcom/ironsource/mb;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ironsource/Ie;->a:Lcom/ironsource/He;

    if-eqz v0, :cond_0

    new-instance v1, Lcom/ironsource/mb;

    invoke-direct {v1, v0}, Lcom/ironsource/mb;-><init>(Lcom/ironsource/He;)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public a(Lcom/ironsource/He;)V
    .locals 1

    const-string v0, "sdkConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iput-object p1, p0, Lcom/ironsource/Ie;->a:Lcom/ironsource/He;

    return-void
.end method

.method public b()Lcom/ironsource/fa;
    .locals 2

    iget-object v0, p0, Lcom/ironsource/Ie;->a:Lcom/ironsource/He;

    if-eqz v0, :cond_0

    new-instance v1, Lcom/ironsource/fa;

    invoke-direct {v1, v0}, Lcom/ironsource/fa;-><init>(Lcom/ironsource/He;)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public c()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ironsource/Ie;->b:Z

    return v0
.end method

.method public d()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ironsource/Ie;->b:Z

    return-void
.end method
