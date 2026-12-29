.class public final Lcom/ironsource/tf;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Lcom/ironsource/uf;


# direct methods
.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 2

    const-string v0, "config"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lcom/ironsource/uf;->d:Lcom/ironsource/uf;

    invoke-virtual {v0}, Lcom/ironsource/uf;->c()I

    move-result v0

    const-string v1, "mode"

    invoke-virtual {p1, v1, v0}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result p1

    sget-object v0, Lcom/ironsource/uf;->b:Lcom/ironsource/uf$a;

    invoke-virtual {v0, p1}, Lcom/ironsource/uf$a;->a(I)Lcom/ironsource/uf;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/tf;->a:Lcom/ironsource/uf;

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/uf;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/tf;->a:Lcom/ironsource/uf;

    return-object v0
.end method
