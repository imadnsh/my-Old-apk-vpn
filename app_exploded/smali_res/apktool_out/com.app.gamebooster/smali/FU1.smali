.class public LFU1;
.super Lc11;
.source "SourceFile"


# instance fields
.field public final f:Lte0;


# direct methods
.method public constructor <init>(Lte0;Ljava/lang/String;LCo0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            "Ljava/lang/String;",
            "LCo0;",
            ")V"
        }
    .end annotation

    const-string v0, "_create"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p2, p3}, Lc11;-><init>(Ljava/lang/String;LCo0;)V

    .line 3
    iput-object p1, p0, LFU1;->f:Lte0;

    .line 4
    invoke-virtual {p0}, Lc11;->g()V

    return-void
.end method

.method public synthetic constructor <init>(Lte0;Ljava/lang/String;LCo0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    move-object p3, v0

    .line 1
    :cond_1
    invoke-direct {p0, p1, p2, p3}, LFU1;-><init>(Lte0;Ljava/lang/String;LCo0;)V

    return-void
.end method


# virtual methods
.method public final j(Lorg/json/JSONObject;)LQ01;
    .locals 1

    iget-object v0, p0, LFU1;->f:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LQ01;

    if-eqz p1, :cond_0

    invoke-virtual {v0, p1}, LQ01;->t(Lorg/json/JSONObject;)V

    :cond_0
    return-object v0
.end method
