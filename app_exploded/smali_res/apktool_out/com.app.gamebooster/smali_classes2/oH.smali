.class public final LoH;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/Map;

.field public final b:Lst1;

.field public final c:Ljava/util/List;

.field public final d:LuK1;


# direct methods
.method public constructor <init>(Ljava/util/Map;Lst1;Ljava/util/List;LuK1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lst1;",
            "Ljava/util/List<",
            "LA22;",
            ">;",
            "LuK1;",
            ")V"
        }
    .end annotation

    const-string v0, "identities"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "properties"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "subscriptions"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LoH;->a:Ljava/util/Map;

    .line 3
    iput-object p2, p0, LoH;->b:Lst1;

    .line 4
    iput-object p3, p0, LoH;->c:Ljava/util/List;

    .line 5
    iput-object p4, p0, LoH;->d:LuK1;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/Map;Lst1;Ljava/util/List;LuK1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, LoH;-><init>(Ljava/util/Map;Lst1;Ljava/util/List;LuK1;)V

    return-void
.end method
