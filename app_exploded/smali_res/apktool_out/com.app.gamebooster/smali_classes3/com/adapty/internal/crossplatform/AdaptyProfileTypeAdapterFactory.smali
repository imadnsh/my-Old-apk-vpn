.class public final Lcom/adapty/internal/crossplatform/AdaptyProfileTypeAdapterFactory;
.super Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/AdaptyProfileTypeAdapterFactory$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory<",
        "Lcom/adapty/models/AdaptyProfile;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u0000 \u000f2\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J;\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00082\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0008H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/AdaptyProfileTypeAdapterFactory;",
        "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;",
        "Lcom/adapty/models/AdaptyProfile;",
        "<init>",
        "()V",
        "LHC0;",
        "out",
        "value",
        "Lpf2;",
        "delegateAdapter",
        "LPB0;",
        "elementAdapter",
        "LTi2;",
        "write",
        "(LHC0;Lcom/adapty/models/AdaptyProfile;Lpf2;Lpf2;)V",
        "Companion",
        "crossplatform_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final APPLIED_ATTRIBUTION_SOURCES:Ljava/lang/String; = "applied_attribution_sources"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final Companion:Lcom/adapty/internal/crossplatform/AdaptyProfileTypeAdapterFactory$Companion;

.field public static final SEGMENT_HASH:Ljava/lang/String; = "segment_hash"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final TIMESTAMP:Ljava/lang/String; = "timestamp"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/AdaptyProfileTypeAdapterFactory$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyProfileTypeAdapterFactory$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/AdaptyProfileTypeAdapterFactory;->Companion:Lcom/adapty/internal/crossplatform/AdaptyProfileTypeAdapterFactory$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const-class v0, Lcom/adapty/models/AdaptyProfile;

    invoke-direct {p0, v0}, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public write(LHC0;Lcom/adapty/models/AdaptyProfile;Lpf2;Lpf2;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LHC0;",
            "Lcom/adapty/models/AdaptyProfile;",
            "Lpf2;",
            "Lpf2;",
            ")V"
        }
    .end annotation

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "delegateAdapter"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "elementAdapter"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p3, p2}, Lpf2;->toJsonTree(Ljava/lang/Object;)LPB0;

    move-result-object p2

    invoke-virtual {p2}, LPB0;->j()LgC0;

    move-result-object p2

    .line 3
    const-string p3, "segment_hash"

    const-string v0, "not implemented"

    invoke-virtual {p2, p3, v0}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p3, -0x1

    .line 4
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    const-string v0, "timestamp"

    invoke-virtual {p2, p3, v0}, LgC0;->q(Ljava/lang/Number;Ljava/lang/String;)V

    .line 5
    const-string p3, "applied_attribution_sources"

    invoke-virtual {p2, p3}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v0

    .line 6
    instance-of v1, v0, LzB0;

    if-eqz v1, :cond_0

    check-cast v0, LzB0;

    .line 7
    iget-object v0, v0, LzB0;->a:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p2, p3}, LgC0;->x(Ljava/lang/String;)LPB0;

    .line 10
    :cond_0
    invoke-virtual {p4, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic write(LHC0;Ljava/lang/Object;Lpf2;Lpf2;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adapty/models/AdaptyProfile;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adapty/internal/crossplatform/AdaptyProfileTypeAdapterFactory;->write(LHC0;Lcom/adapty/models/AdaptyProfile;Lpf2;Lpf2;)V

    return-void
.end method
