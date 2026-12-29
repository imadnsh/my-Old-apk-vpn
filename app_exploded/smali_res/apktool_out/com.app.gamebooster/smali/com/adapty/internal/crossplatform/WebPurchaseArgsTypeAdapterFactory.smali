.class public final Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqf2;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u0000 \u000c2\u00020\u0001:\u0001\u000cB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J3\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\u0004\u0008\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0007H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory;",
        "Lqf2;",
        "<init>",
        "()V",
        "T",
        "LTi0;",
        "gson",
        "LRg2;",
        "type",
        "Lpf2;",
        "create",
        "(LTi0;LRg2;)Lpf2;",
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
.field public static final BROWSER_IN_APP:Ljava/lang/String; = "browser_in_app"

.field public static final BROWSER_OUT_APP:Ljava/lang/String; = "browser_out_app"

.field public static final Companion:Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$Companion;

.field public static final OPEN_IN:Ljava/lang/String; = "open_in"

.field public static final PAYWALL:Ljava/lang/String; = "paywall"

.field public static final PRODUCT:Ljava/lang/String; = "product"


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory;->Companion:Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public create(LTi0;LRg2;)Lpf2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LTi0;",
            "LRg2<",
            "TT;>;)",
            "Lpf2;"
        }
    .end annotation

    const-string v0, "gson"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-class v0, Lcom/adapty/internal/crossplatform/WebPaywallArgs;

    invoke-virtual {p2}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p2

    if-nez p2, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    const-class p2, Lcom/adapty/models/AdaptyFlowPaywall;

    invoke-static {p2}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object p2

    invoke-virtual {p1, p0, p2}, LTi0;->h(Lqf2;LRg2;)Lpf2;

    move-result-object p2

    const-class v0, Lcom/adapty/models/AdaptyPaywallProduct;

    invoke-static {v0}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v0

    invoke-virtual {p1, p0, v0}, LTi0;->h(Lqf2;LRg2;)Lpf2;

    move-result-object v0

    const-class v1, LPB0;

    invoke-virtual {p1, v1}, LTi0;->g(Ljava/lang/Class;)Lpf2;

    move-result-object p1

    new-instance v1, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$create$result$1;

    invoke-direct {v1, p1, p2, v0}, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$create$result$1;-><init>(Lpf2;Lpf2;Lpf2;)V

    invoke-virtual {v1}, Lpf2;->nullSafe()Lpf2;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.crossplatform.WebPurchaseArgsTypeAdapterFactory.create>"

    invoke-static {p1, p2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method
