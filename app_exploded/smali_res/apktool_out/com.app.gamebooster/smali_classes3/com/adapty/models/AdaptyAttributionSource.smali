.class public final Lcom/adapty/models/AdaptyAttributionSource;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/models/AdaptyAttributionSource$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0008\u0010\n\u001a\u00020\u000bH\u0016J\u0008\u0010\u000c\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adapty/models/AdaptyAttributionSource;",
        "",
        "value",
        "",
        "(Ljava/lang/String;)V",
        "getValue",
        "()Ljava/lang/String;",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "Companion",
        "adapty_release"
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
.field public static final ADJUST:Lcom/adapty/models/AdaptyAttributionSource;

.field public static final APPLE_ADS:Lcom/adapty/models/AdaptyAttributionSource;

.field public static final APPSFLYER:Lcom/adapty/models/AdaptyAttributionSource;

.field public static final BRANCH:Lcom/adapty/models/AdaptyAttributionSource;

.field public static final Companion:Lcom/adapty/models/AdaptyAttributionSource$Companion;

.field public static final TENJIN:Lcom/adapty/models/AdaptyAttributionSource;


# instance fields
.field private final value:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/models/AdaptyAttributionSource$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/models/AdaptyAttributionSource$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/models/AdaptyAttributionSource;->Companion:Lcom/adapty/models/AdaptyAttributionSource$Companion;

    new-instance v0, Lcom/adapty/models/AdaptyAttributionSource;

    const-string v1, "apple_search_ads"

    invoke-direct {v0, v1}, Lcom/adapty/models/AdaptyAttributionSource;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/adapty/models/AdaptyAttributionSource;->APPLE_ADS:Lcom/adapty/models/AdaptyAttributionSource;

    new-instance v0, Lcom/adapty/models/AdaptyAttributionSource;

    const-string v1, "adjust"

    invoke-direct {v0, v1}, Lcom/adapty/models/AdaptyAttributionSource;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/adapty/models/AdaptyAttributionSource;->ADJUST:Lcom/adapty/models/AdaptyAttributionSource;

    new-instance v0, Lcom/adapty/models/AdaptyAttributionSource;

    const-string v1, "appsflyer"

    invoke-direct {v0, v1}, Lcom/adapty/models/AdaptyAttributionSource;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/adapty/models/AdaptyAttributionSource;->APPSFLYER:Lcom/adapty/models/AdaptyAttributionSource;

    new-instance v0, Lcom/adapty/models/AdaptyAttributionSource;

    const-string v1, "branch"

    invoke-direct {v0, v1}, Lcom/adapty/models/AdaptyAttributionSource;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/adapty/models/AdaptyAttributionSource;->BRANCH:Lcom/adapty/models/AdaptyAttributionSource;

    new-instance v0, Lcom/adapty/models/AdaptyAttributionSource;

    const-string v1, "tenjin"

    invoke-direct {v0, v1}, Lcom/adapty/models/AdaptyAttributionSource;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/adapty/models/AdaptyAttributionSource;->TENJIN:Lcom/adapty/models/AdaptyAttributionSource;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/models/AdaptyAttributionSource;->value:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    const-class v1, Lcom/adapty/models/AdaptyAttributionSource;

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    const/4 p1, 0x0

    return p1

    :cond_2
    const-string v0, "null cannot be cast to non-null type com.adapty.models.AdaptyAttributionSource"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/adapty/models/AdaptyAttributionSource;

    iget-object v0, p0, Lcom/adapty/models/AdaptyAttributionSource;->value:Ljava/lang/String;

    iget-object p1, p1, Lcom/adapty/models/AdaptyAttributionSource;->value:Ljava/lang/String;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final getValue()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyAttributionSource;->value:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyAttributionSource;->value:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyAttributionSource;->value:Ljava/lang/String;

    return-object v0
.end method
