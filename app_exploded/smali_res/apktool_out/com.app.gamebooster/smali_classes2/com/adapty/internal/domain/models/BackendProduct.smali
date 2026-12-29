.class public final Lcom/adapty/internal/domain/models/BackendProduct;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/domain/models/BackendProduct$SubscriptionData;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0017\u0008\u0007\u0018\u00002\u00020\u0001:\u0001#BV\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u000c\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0012\u001a\u0004\u0008\u0015\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u0012\u001a\u0004\u0008\u001f\u0010\u0014R\u0017\u0010\u000c\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u0012\u001a\u0004\u0008 \u0010\u0014R \u0010\u000e\u001a\u00020\r8\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u0019\u001a\u0004\u0008!\u0010\u001bR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0012\u001a\u0004\u0008\"\u0010\u0014\u0082\u0002\u000f\n\u0002\u0008\u0019\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008!\u00a8\u0006$"
    }
    d2 = {
        "Lcom/adapty/internal/domain/models/BackendProduct;",
        "",
        "",
        "id",
        "vendorProductId",
        "",
        "paywallProductIndex",
        "",
        "timestamp",
        "Lcom/adapty/internal/domain/models/ProductType;",
        "type",
        "accessLevelId",
        "declaredProductType",
        "LZX;",
        "duration",
        "flowProductId",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;IJLcom/adapty/internal/domain/models/ProductType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Ljava/lang/String;",
        "getId",
        "()Ljava/lang/String;",
        "getVendorProductId",
        "I",
        "getPaywallProductIndex",
        "()I",
        "J",
        "getTimestamp",
        "()J",
        "Lcom/adapty/internal/domain/models/ProductType;",
        "getType",
        "()Lcom/adapty/internal/domain/models/ProductType;",
        "getAccessLevelId",
        "getDeclaredProductType",
        "getDuration-UwyO8pc",
        "getFlowProductId",
        "SubscriptionData",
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


# instance fields
.field private final accessLevelId:Ljava/lang/String;

.field private final declaredProductType:Ljava/lang/String;

.field private final duration:J

.field private final flowProductId:Ljava/lang/String;

.field private final id:Ljava/lang/String;

.field private final paywallProductIndex:I

.field private final timestamp:J

.field private final type:Lcom/adapty/internal/domain/models/ProductType;

.field private final vendorProductId:Ljava/lang/String;


# direct methods
.method private constructor <init>(Ljava/lang/String;Ljava/lang/String;IJLcom/adapty/internal/domain/models/ProductType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/adapty/internal/domain/models/BackendProduct;->id:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/adapty/internal/domain/models/BackendProduct;->vendorProductId:Ljava/lang/String;

    .line 5
    iput p3, p0, Lcom/adapty/internal/domain/models/BackendProduct;->paywallProductIndex:I

    .line 6
    iput-wide p4, p0, Lcom/adapty/internal/domain/models/BackendProduct;->timestamp:J

    .line 7
    iput-object p6, p0, Lcom/adapty/internal/domain/models/BackendProduct;->type:Lcom/adapty/internal/domain/models/ProductType;

    .line 8
    iput-object p7, p0, Lcom/adapty/internal/domain/models/BackendProduct;->accessLevelId:Ljava/lang/String;

    .line 9
    iput-object p8, p0, Lcom/adapty/internal/domain/models/BackendProduct;->declaredProductType:Ljava/lang/String;

    .line 10
    iput-wide p9, p0, Lcom/adapty/internal/domain/models/BackendProduct;->duration:J

    .line 11
    iput-object p11, p0, Lcom/adapty/internal/domain/models/BackendProduct;->flowProductId:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;IJLcom/adapty/internal/domain/models/ProductType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p11}, Lcom/adapty/internal/domain/models/BackendProduct;-><init>(Ljava/lang/String;Ljava/lang/String;IJLcom/adapty/internal/domain/models/ProductType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final getAccessLevelId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/domain/models/BackendProduct;->accessLevelId:Ljava/lang/String;

    return-object v0
.end method

.method public final getDeclaredProductType()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/domain/models/BackendProduct;->declaredProductType:Ljava/lang/String;

    return-object v0
.end method

.method public final getDuration-UwyO8pc()J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/internal/domain/models/BackendProduct;->duration:J

    return-wide v0
.end method

.method public final getFlowProductId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/domain/models/BackendProduct;->flowProductId:Ljava/lang/String;

    return-object v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/domain/models/BackendProduct;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final getPaywallProductIndex()I
    .locals 1

    iget v0, p0, Lcom/adapty/internal/domain/models/BackendProduct;->paywallProductIndex:I

    return v0
.end method

.method public final getTimestamp()J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/internal/domain/models/BackendProduct;->timestamp:J

    return-wide v0
.end method

.method public final getType()Lcom/adapty/internal/domain/models/ProductType;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/domain/models/BackendProduct;->type:Lcom/adapty/internal/domain/models/ProductType;

    return-object v0
.end method

.method public final getVendorProductId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/domain/models/BackendProduct;->vendorProductId:Ljava/lang/String;

    return-object v0
.end method
