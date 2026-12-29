.class public final Lcom/ironsource/Rb$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/Rb;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ironsource/Rb$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(J)Lcom/ironsource/Rb;
    .locals 2

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-lez v0, :cond_0

    .line 3
    new-instance v0, Lcom/ironsource/Rb;

    invoke-direct {v0, p1, p2}, Lcom/ironsource/Rb;-><init>(J)V

    return-object v0

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final a(Lorg/json/JSONObject;)Lcom/ironsource/Rb;
    .locals 2

    if-eqz p1, :cond_0

    .line 1
    const-string v0, "duration"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;)J

    move-result-wide v0

    .line 2
    invoke-virtual {p0, v0, v1}, Lcom/ironsource/Rb$a;->a(J)Lcom/ironsource/Rb;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method
