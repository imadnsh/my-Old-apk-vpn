.class public final LO20;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LP20;

.field public final b:Ljava/util/Map;

.field public final c:Ljava/util/List;

.field public final d:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LP20;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "+",
            "LSf1;",
            ">;",
            "Ljava/lang/Integer;",
            ")V"
        }
    .end annotation

    const-string v0, "result"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LO20;->a:LP20;

    .line 3
    iput-object p2, p0, LO20;->b:Ljava/util/Map;

    .line 4
    iput-object p3, p0, LO20;->c:Ljava/util/List;

    .line 5
    iput-object p4, p0, LO20;->d:Ljava/lang/Integer;

    return-void
.end method

.method public synthetic constructor <init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    move-object p3, v0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    move-object p4, v0

    .line 6
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;)V

    return-void
.end method
