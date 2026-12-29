.class Lcom/ironsource/na$a;
.super Lcom/ironsource/environment/thread/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/na;->a(Lcom/ironsource/Pe;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic b:Lcom/ironsource/Pe;

.field final synthetic c:Lcom/ironsource/na;


# direct methods
.method public constructor <init>(Lcom/ironsource/na;Lcom/ironsource/Pe;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/na$a;->c:Lcom/ironsource/na;

    iput-object p2, p0, Lcom/ironsource/na$a;->b:Lcom/ironsource/Pe;

    invoke-direct {p0}, Lcom/ironsource/environment/thread/a;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    iget-object v0, p0, Lcom/ironsource/na$a;->c:Lcom/ironsource/na;

    iget-object v0, v0, Lcom/ironsource/na;->a:Lcom/ironsource/g7;

    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    iget-object v2, p0, Lcom/ironsource/na$a;->b:Lcom/ironsource/Pe;

    invoke-virtual {v2}, Lcom/ironsource/Pe;->c()I

    move-result v2

    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(I)Lorg/json/JSONArray;

    move-result-object v1

    const-string v2, "inm"

    invoke-virtual {v0, v2, v1}, Lcom/ironsource/g7;->a(Ljava/lang/String;Lorg/json/JSONArray;)V

    return-void
.end method
