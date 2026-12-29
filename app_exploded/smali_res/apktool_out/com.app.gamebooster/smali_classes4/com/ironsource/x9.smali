.class public final Lcom/ironsource/x9;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Lcom/ironsource/e7;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    new-instance v1, Lcom/ironsource/u9;

    invoke-direct {v1}, Lcom/ironsource/u9;-><init>()V

    invoke-virtual {v1}, Lcom/ironsource/u9;->a()Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/ironsource/x9;->a:Ljava/util/ArrayList;

    new-instance v0, Lcom/ironsource/e7;

    invoke-direct {v0}, Lcom/ironsource/e7;-><init>()V

    iput-object v0, p0, Lcom/ironsource/x9;->b:Lcom/ironsource/e7;

    return-void
.end method


# virtual methods
.method public final a()Lorg/json/JSONObject;
    .locals 2

    iget-object v0, p0, Lcom/ironsource/x9;->b:Lcom/ironsource/e7;

    iget-object v1, p0, Lcom/ironsource/x9;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Lcom/ironsource/e7;->a(Ljava/util/List;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "getDataByKeys(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
