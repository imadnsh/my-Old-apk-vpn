.class public final Lcom/ironsource/k3;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/k3$a;
    }
.end annotation


# instance fields
.field private final a:Lcom/ironsource/k3$a;

.field private final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ironsource/k3$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 2

    const-string v0, "bannerConfigurations"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ironsource/k3$a;

    invoke-direct {v0, p1}, Lcom/ironsource/k3$a;-><init>(Lorg/json/JSONObject;)V

    iput-object v0, p0, Lcom/ironsource/k3;->a:Lcom/ironsource/k3$a;

    new-instance v0, Lcom/ironsource/g1;

    invoke-direct {v0, p1}, Lcom/ironsource/g1;-><init>(Lorg/json/JSONObject;)V

    new-instance p1, LYt2;

    const/4 v1, 0x3

    invoke-direct {p1, v1}, LYt2;-><init>(I)V

    invoke-virtual {v0, p1}, Lcom/ironsource/g1;->a(Lkotlin/jvm/functions/Function1;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/k3;->b:Ljava/util/Map;

    return-void
.end method

.method private static final a(Lorg/json/JSONObject;)Lcom/ironsource/k3$a;
    .locals 1

    const-string v0, "it"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/ironsource/k3$a;

    invoke-direct {v0, p0}, Lcom/ironsource/k3$a;-><init>(Lorg/json/JSONObject;)V

    return-object v0
.end method

.method public static synthetic b(Lorg/json/JSONObject;)Lcom/ironsource/k3$a;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/k3;->a(Lorg/json/JSONObject;)Lcom/ironsource/k3$a;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ironsource/k3$a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ironsource/k3;->b:Ljava/util/Map;

    return-object v0
.end method

.method public final b()Lcom/ironsource/k3$a;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/k3;->a:Lcom/ironsource/k3$a;

    return-object v0
.end method
