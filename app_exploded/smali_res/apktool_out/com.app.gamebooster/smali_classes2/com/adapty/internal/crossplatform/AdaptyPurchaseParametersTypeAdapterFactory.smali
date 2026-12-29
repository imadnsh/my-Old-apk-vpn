.class public final Lcom/adapty/internal/crossplatform/AdaptyPurchaseParametersTypeAdapterFactory;
.super Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/AdaptyPurchaseParametersTypeAdapterFactory$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory<",
        "Lcom/adapty/models/AdaptyPurchaseParameters;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u0000 \r2\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J3\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00072\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0007H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/AdaptyPurchaseParametersTypeAdapterFactory;",
        "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;",
        "Lcom/adapty/models/AdaptyPurchaseParameters;",
        "<init>",
        "()V",
        "LpC0;",
        "in",
        "Lpf2;",
        "delegateAdapter",
        "LPB0;",
        "elementAdapter",
        "read",
        "(LpC0;Lpf2;Lpf2;)Lcom/adapty/models/AdaptyPurchaseParameters;",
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
.field private static final Companion:Lcom/adapty/internal/crossplatform/AdaptyPurchaseParametersTypeAdapterFactory$Companion;

.field public static final IS_OFFER_PERSONALIZED:Ljava/lang/String; = "is_offer_personalized"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/AdaptyPurchaseParametersTypeAdapterFactory$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyPurchaseParametersTypeAdapterFactory$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/AdaptyPurchaseParametersTypeAdapterFactory;->Companion:Lcom/adapty/internal/crossplatform/AdaptyPurchaseParametersTypeAdapterFactory$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const-class v0, Lcom/adapty/models/AdaptyPurchaseParameters;

    invoke-direct {p0, v0}, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public read(LpC0;Lpf2;Lpf2;)Lcom/adapty/models/AdaptyPurchaseParameters;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LpC0;",
            "Lpf2;",
            "Lpf2;",
            ")",
            "Lcom/adapty/models/AdaptyPurchaseParameters;"
        }
    .end annotation

    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "delegateAdapter"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "elementAdapter"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p3, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1

    .line 3
    iget-object p3, p1, LgC0;->a:LRO0;

    .line 4
    iget v0, p3, LRO0;->d:I

    if-nez v0, :cond_0

    .line 5
    sget-object p1, Lcom/adapty/models/AdaptyPurchaseParameters;->Empty:Lcom/adapty/models/AdaptyPurchaseParameters;

    return-object p1

    .line 6
    :cond_0
    const-string v0, "is_offer_personalized"

    invoke-virtual {p3, v0}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_1

    .line 7
    sget-object p3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p1, v0, p3}, LgC0;->r(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 8
    :cond_1
    invoke-virtual {p2, p1}, Lpf2;->fromJsonTree(LPB0;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "delegateAdapter.fromJsonTree(jsonObject)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/adapty/models/AdaptyPurchaseParameters;

    return-object p1
.end method

.method public bridge synthetic read(LpC0;Lpf2;Lpf2;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptyPurchaseParametersTypeAdapterFactory;->read(LpC0;Lpf2;Lpf2;)Lcom/adapty/models/AdaptyPurchaseParameters;

    move-result-object p1

    return-object p1
.end method
