.class public final Lcom/ironsource/m0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/m0$a;
    }
.end annotation


# static fields
.field private static final b:Lcom/ironsource/m0$a;

.field public static final c:Ljava/lang/String; = "impression start while ad showing"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final d:Ljava/lang/String; = "impression end while no ad showing"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final a:Lcom/ironsource/O1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/m0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/m0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/m0;->b:Lcom/ironsource/m0$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 1
    invoke-direct {p0, v0, v1, v0}, Lcom/ironsource/m0;-><init>(Lcom/ironsource/O1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/O1;)V
    .locals 1

    const-string v0, "appEventsManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/ironsource/m0;->a:Lcom/ironsource/O1;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/O1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 4
    sget-object p1, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {p1}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object p1

    invoke-interface {p1}, Lcom/ironsource/Y7;->q()Lcom/ironsource/O1;

    move-result-object p1

    .line 5
    :cond_0
    invoke-direct {p0, p1}, Lcom/ironsource/m0;-><init>(Lcom/ironsource/O1;)V

    return-void
.end method

.method private final a(Ljava/lang/String;)V
    .locals 3

    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lcom/ironsource/mediationsdk/utils/IronSourceUtils;->b(Z)Lorg/json/JSONObject;

    move-result-object v0

    .line 3
    const-string v1, "reason"

    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 4
    iget-object p1, p0, Lcom/ironsource/m0;->a:Lcom/ironsource/O1;

    new-instance v1, Lcom/ironsource/N5;

    sget-object v2, Lcom/ironsource/O5;->Q3:Lcom/ironsource/O5;

    invoke-direct {v1, v2, v0}, Lcom/ironsource/N5;-><init>(Lcom/ironsource/O5;Lorg/json/JSONObject;)V

    invoke-virtual {p1, v1}, Lcom/ironsource/B3;->a(Lcom/ironsource/N5;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    const-string v0, "impression end while no ad showing"

    invoke-direct {p0, v0}, Lcom/ironsource/m0;->a(Ljava/lang/String;)V

    return-void
.end method

.method public final b()V
    .locals 1

    const-string v0, "impression start while ad showing"

    invoke-direct {p0, v0}, Lcom/ironsource/m0;->a(Ljava/lang/String;)V

    return-void
.end method
