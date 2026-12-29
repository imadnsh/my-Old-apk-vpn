.class public final Lcom/ironsource/M2$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/k2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/M2;->b(Lcom/ironsource/i2;Lcom/ironsource/N2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/N2;

.field final synthetic b:Lcom/ironsource/i2;

.field final synthetic c:Lcom/ironsource/x6;


# direct methods
.method public constructor <init>(Lcom/ironsource/N2;Lcom/ironsource/i2;Lcom/ironsource/x6;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/M2$c;->a:Lcom/ironsource/N2;

    iput-object p2, p0, Lcom/ironsource/M2$c;->b:Lcom/ironsource/i2;

    iput-object p3, p0, Lcom/ironsource/M2$c;->c:Lcom/ironsource/x6;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(ILjava/lang/String;ILjava/lang/String;J)V
    .locals 9

    const-string v0, "auctionFallback"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lcom/ironsource/M2$c;->a:Lcom/ironsource/N2;

    .line 8
    new-instance v1, Lcom/ironsource/q2;

    .line 9
    iget-object v8, p0, Lcom/ironsource/M2$c;->c:Lcom/ironsource/x6;

    move v2, p1

    move-object v3, p2

    move v4, p3

    move-object v5, p4

    move-wide v6, p5

    .line 10
    invoke-direct/range {v1 .. v8}, Lcom/ironsource/q2;-><init>(ILjava/lang/String;ILjava/lang/String;JLcom/ironsource/x6;)V

    .line 11
    invoke-interface {v0, v1}, Lcom/ironsource/N2;->a(Lcom/ironsource/q2;)V

    return-void
.end method

.method public a(Ljava/util/List;Ljava/lang/String;Lcom/ironsource/H2;Lorg/json/JSONObject;Lorg/json/JSONObject;IJILjava/lang/String;)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ironsource/H2;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/ironsource/H2;",
            "Lorg/json/JSONObject;",
            "Lorg/json/JSONObject;",
            "IJI",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "newWaterfall"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "auctionId"

    move-object/from16 v4, p2

    invoke-static {v4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/M2$c;->a:Lcom/ironsource/N2;

    .line 2
    new-instance v1, Lcom/ironsource/K2;

    .line 3
    iget-object v2, p0, Lcom/ironsource/M2$c;->b:Lcom/ironsource/i2;

    invoke-virtual {v2}, Lcom/ironsource/i2;->c()Ljava/util/Map;

    move-result-object v3

    .line 4
    iget-object v13, p0, Lcom/ironsource/M2$c;->c:Lcom/ironsource/x6;

    move-object v2, p1

    move-object/from16 v5, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move/from16 v8, p6

    move-wide/from16 v9, p7

    move/from16 v11, p9

    move-object/from16 v12, p10

    .line 5
    invoke-direct/range {v1 .. v13}, Lcom/ironsource/K2;-><init>(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/ironsource/H2;Lorg/json/JSONObject;Lorg/json/JSONObject;IJILjava/lang/String;Lcom/ironsource/x6;)V

    .line 6
    invoke-interface {v0, v1}, Lcom/ironsource/N2;->a(Lcom/ironsource/K2;)V

    return-void
.end method
