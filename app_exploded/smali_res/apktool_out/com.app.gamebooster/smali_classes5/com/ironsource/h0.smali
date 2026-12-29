.class public final Lcom/ironsource/h0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/mediationsdk/impressionData/ImpressionDataListener;


# instance fields
.field private final a:Lcom/ironsource/mediationsdk/adquality/AdQualityBridge;

.field private final b:Lcom/ironsource/Kb;


# direct methods
.method public constructor <init>(Lcom/ironsource/mediationsdk/adquality/AdQualityBridge;Lcom/ironsource/Kb;)V
    .locals 1

    const-string v0, "adQualityBridge"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tools"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/h0;->a:Lcom/ironsource/mediationsdk/adquality/AdQualityBridge;

    .line 3
    iput-object p2, p0, Lcom/ironsource/h0;->b:Lcom/ironsource/Kb;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/mediationsdk/adquality/AdQualityBridge;Lcom/ironsource/Kb;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 4
    new-instance p2, Lcom/ironsource/Kb;

    invoke-direct {p2}, Lcom/ironsource/Kb;-><init>()V

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/ironsource/h0;-><init>(Lcom/ironsource/mediationsdk/adquality/AdQualityBridge;Lcom/ironsource/Kb;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/h0;Lcom/ironsource/o9;)V
    .locals 0

    iget-object p0, p0, Lcom/ironsource/h0;->a:Lcom/ironsource/mediationsdk/adquality/AdQualityBridge;

    invoke-virtual {p0, p1}, Lcom/ironsource/mediationsdk/adquality/AdQualityBridge;->sendCustomMediationRevenue$mediationsdk_release(Lcom/ironsource/o9;)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/h0;Lcom/ironsource/o9;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/h0;->a(Lcom/ironsource/h0;Lcom/ironsource/o9;)V

    return-void
.end method


# virtual methods
.method public onImpressionSuccess(Lcom/ironsource/o9;)V
    .locals 3

    const-string v0, "impressionData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/h0;->b:Lcom/ironsource/Kb;

    new-instance v1, Lhr2;

    const/16 v2, 0x15

    invoke-direct {v1, v2, p0, p1}, Lhr2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method
