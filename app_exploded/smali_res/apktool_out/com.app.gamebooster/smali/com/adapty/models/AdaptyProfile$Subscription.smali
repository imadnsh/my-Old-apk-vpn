.class public final Lcom/adapty/models/AdaptyProfile$Subscription;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/models/AdaptyProfile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Subscription"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008)\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u00c5\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0019J\u0013\u0010,\u001a\u00020\u00032\u0008\u0010-\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0008\u0010.\u001a\u00020/H\u0016J\u0008\u00100\u001a\u00020\u0005H\u0016R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001a\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001c\u0010\u001bR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001d\u0010\u001bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001e\u0010\u001bR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001f\u0010\u001bR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008 \u0010\u001bR\u0013\u0010\u000c\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008!\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0002\u0010\"R\u0011\u0010\u0013\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\"R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\"R\u0011\u0010\u0017\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\"R\u0011\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\"R\u0013\u0010\u0008\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008#\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008$\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008%\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008&\u0010\u001bR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\'\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008(\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008)\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008*\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008+\u0010\"\u00a8\u00061"
    }
    d2 = {
        "Lcom/adapty/models/AdaptyProfile$Subscription;",
        "",
        "isActive",
        "",
        "vendorProductId",
        "",
        "vendorTransactionId",
        "vendorOriginalTransactionId",
        "offerId",
        "store",
        "activatedAt",
        "renewedAt",
        "expiresAt",
        "startsAt",
        "isLifetime",
        "activeIntroductoryOfferType",
        "activePromotionalOfferType",
        "activePromotionalOfferId",
        "willRenew",
        "isInGracePeriod",
        "unsubscribedAt",
        "billingIssueDetectedAt",
        "isSandbox",
        "isRefund",
        "cancellationReason",
        "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V",
        "getActivatedAt",
        "()Ljava/lang/String;",
        "getActiveIntroductoryOfferType",
        "getActivePromotionalOfferId",
        "getActivePromotionalOfferType",
        "getBillingIssueDetectedAt",
        "getCancellationReason",
        "getExpiresAt",
        "()Z",
        "getOfferId",
        "getRenewedAt",
        "getStartsAt",
        "getStore",
        "getUnsubscribedAt",
        "getVendorOriginalTransactionId",
        "getVendorProductId",
        "getVendorTransactionId",
        "getWillRenew",
        "equals",
        "other",
        "hashCode",
        "",
        "toString",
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
.field private final activatedAt:Ljava/lang/String;

.field private final activeIntroductoryOfferType:Ljava/lang/String;

.field private final activePromotionalOfferId:Ljava/lang/String;

.field private final activePromotionalOfferType:Ljava/lang/String;

.field private final billingIssueDetectedAt:Ljava/lang/String;

.field private final cancellationReason:Ljava/lang/String;

.field private final expiresAt:Ljava/lang/String;

.field private final isActive:Z

.field private final isInGracePeriod:Z

.field private final isLifetime:Z

.field private final isRefund:Z

.field private final isSandbox:Z

.field private final offerId:Ljava/lang/String;

.field private final renewedAt:Ljava/lang/String;

.field private final startsAt:Ljava/lang/String;

.field private final store:Ljava/lang/String;

.field private final unsubscribedAt:Ljava/lang/String;

.field private final vendorOriginalTransactionId:Ljava/lang/String;

.field private final vendorProductId:Ljava/lang/String;

.field private final vendorTransactionId:Ljava/lang/String;

.field private final willRenew:Z


# direct methods
.method public constructor <init>(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V
    .locals 1

    const-string v0, "vendorProductId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "store"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "activatedAt"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isActive:Z

    iput-object p2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorProductId:Ljava/lang/String;

    iput-object p3, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorTransactionId:Ljava/lang/String;

    iput-object p4, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorOriginalTransactionId:Ljava/lang/String;

    iput-object p5, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->offerId:Ljava/lang/String;

    iput-object p6, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->store:Ljava/lang/String;

    iput-object p7, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activatedAt:Ljava/lang/String;

    iput-object p8, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->renewedAt:Ljava/lang/String;

    iput-object p9, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->expiresAt:Ljava/lang/String;

    iput-object p10, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->startsAt:Ljava/lang/String;

    iput-boolean p11, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isLifetime:Z

    iput-object p12, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activeIntroductoryOfferType:Ljava/lang/String;

    iput-object p13, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activePromotionalOfferType:Ljava/lang/String;

    iput-object p14, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activePromotionalOfferId:Ljava/lang/String;

    move/from16 p1, p15

    iput-boolean p1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->willRenew:Z

    move/from16 p1, p16

    iput-boolean p1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isInGracePeriod:Z

    move-object/from16 p1, p17

    iput-object p1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->unsubscribedAt:Ljava/lang/String;

    move-object/from16 p1, p18

    iput-object p1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->billingIssueDetectedAt:Ljava/lang/String;

    move/from16 p1, p19

    iput-boolean p1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isSandbox:Z

    move/from16 p1, p20

    iput-boolean p1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isRefund:Z

    move-object/from16 p1, p21

    iput-object p1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->cancellationReason:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    const-class v2, Lcom/adapty/models/AdaptyProfile$Subscription;

    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_2

    return v2

    :cond_2
    const-string v1, "null cannot be cast to non-null type com.adapty.models.AdaptyProfile.Subscription"

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/adapty/models/AdaptyProfile$Subscription;

    iget-boolean v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isActive:Z

    iget-boolean v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->isActive:Z

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorProductId:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorProductId:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorTransactionId:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorTransactionId:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorOriginalTransactionId:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorOriginalTransactionId:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->offerId:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->offerId:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->store:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->store:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activatedAt:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->activatedAt:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->renewedAt:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->renewedAt:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->expiresAt:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->expiresAt:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->startsAt:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->startsAt:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    return v2

    :cond_c
    iget-boolean v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isLifetime:Z

    iget-boolean v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->isLifetime:Z

    if-eq v1, v3, :cond_d

    return v2

    :cond_d
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activeIntroductoryOfferType:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->activeIntroductoryOfferType:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    return v2

    :cond_e
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activePromotionalOfferType:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->activePromotionalOfferType:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    return v2

    :cond_f
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activePromotionalOfferId:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->activePromotionalOfferId:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    return v2

    :cond_10
    iget-boolean v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->willRenew:Z

    iget-boolean v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->willRenew:Z

    if-eq v1, v3, :cond_11

    return v2

    :cond_11
    iget-boolean v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isInGracePeriod:Z

    iget-boolean v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->isInGracePeriod:Z

    if-eq v1, v3, :cond_12

    return v2

    :cond_12
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->unsubscribedAt:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->unsubscribedAt:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    return v2

    :cond_13
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->billingIssueDetectedAt:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->billingIssueDetectedAt:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    return v2

    :cond_14
    iget-boolean v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isSandbox:Z

    iget-boolean v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->isSandbox:Z

    if-eq v1, v3, :cond_15

    return v2

    :cond_15
    iget-boolean v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isRefund:Z

    iget-boolean v3, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->isRefund:Z

    if-eq v1, v3, :cond_16

    return v2

    :cond_16
    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->cancellationReason:Ljava/lang/String;

    iget-object p1, p1, Lcom/adapty/models/AdaptyProfile$Subscription;->cancellationReason:Ljava/lang/String;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_17

    return v2

    :cond_17
    return v0
.end method

.method public final getActivatedAt()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activatedAt:Ljava/lang/String;

    return-object v0
.end method

.method public final getActiveIntroductoryOfferType()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activeIntroductoryOfferType:Ljava/lang/String;

    return-object v0
.end method

.method public final getActivePromotionalOfferId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activePromotionalOfferId:Ljava/lang/String;

    return-object v0
.end method

.method public final getActivePromotionalOfferType()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activePromotionalOfferType:Ljava/lang/String;

    return-object v0
.end method

.method public final getBillingIssueDetectedAt()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->billingIssueDetectedAt:Ljava/lang/String;

    return-object v0
.end method

.method public final getCancellationReason()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->cancellationReason:Ljava/lang/String;

    return-object v0
.end method

.method public final getExpiresAt()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->expiresAt:Ljava/lang/String;

    return-object v0
.end method

.method public final getOfferId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->offerId:Ljava/lang/String;

    return-object v0
.end method

.method public final getRenewedAt()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->renewedAt:Ljava/lang/String;

    return-object v0
.end method

.method public final getStartsAt()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->startsAt:Ljava/lang/String;

    return-object v0
.end method

.method public final getStore()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->store:Ljava/lang/String;

    return-object v0
.end method

.method public final getUnsubscribedAt()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->unsubscribedAt:Ljava/lang/String;

    return-object v0
.end method

.method public final getVendorOriginalTransactionId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorOriginalTransactionId:Ljava/lang/String;

    return-object v0
.end method

.method public final getVendorProductId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorProductId:Ljava/lang/String;

    return-object v0
.end method

.method public final getVendorTransactionId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorTransactionId:Ljava/lang/String;

    return-object v0
.end method

.method public final getWillRenew()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->willRenew:Z

    return v0
.end method

.method public hashCode()I
    .locals 4

    iget-boolean v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isActive:Z

    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorProductId:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorTransactionId:Ljava/lang/String;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorOriginalTransactionId:Ljava/lang/String;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    goto :goto_1

    :cond_1
    move v2, v3

    :goto_1
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->offerId:Ljava/lang/String;

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    goto :goto_2

    :cond_2
    move v2, v3

    :goto_2
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->store:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activatedAt:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->renewedAt:Ljava/lang/String;

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    goto :goto_3

    :cond_3
    move v2, v3

    :goto_3
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->expiresAt:Ljava/lang/String;

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    goto :goto_4

    :cond_4
    move v2, v3

    :goto_4
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->startsAt:Ljava/lang/String;

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    goto :goto_5

    :cond_5
    move v2, v3

    :goto_5
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-boolean v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isLifetime:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activeIntroductoryOfferType:Ljava/lang/String;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    goto :goto_6

    :cond_6
    move v2, v3

    :goto_6
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activePromotionalOfferType:Ljava/lang/String;

    if-eqz v2, :cond_7

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    goto :goto_7

    :cond_7
    move v2, v3

    :goto_7
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->activePromotionalOfferId:Ljava/lang/String;

    if-eqz v2, :cond_8

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    goto :goto_8

    :cond_8
    move v2, v3

    :goto_8
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-boolean v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->willRenew:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-boolean v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isInGracePeriod:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->unsubscribedAt:Ljava/lang/String;

    if-eqz v2, :cond_9

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    goto :goto_9

    :cond_9
    move v2, v3

    :goto_9
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->billingIssueDetectedAt:Ljava/lang/String;

    if-eqz v2, :cond_a

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    goto :goto_a

    :cond_a
    move v2, v3

    :goto_a
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-boolean v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isSandbox:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-boolean v2, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isRefund:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v1, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->cancellationReason:Ljava/lang/String;

    if-eqz v1, :cond_b

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v3

    :cond_b
    add-int/2addr v0, v3

    return v0
.end method

.method public final isActive()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isActive:Z

    return v0
.end method

.method public final isInGracePeriod()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isInGracePeriod:Z

    return v0
.end method

.method public final isLifetime()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isLifetime:Z

    return v0
.end method

.method public final isRefund()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isRefund:Z

    return v0
.end method

.method public final isSandbox()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/models/AdaptyProfile$Subscription;->isSandbox:Z

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 23

    move-object/from16 v0, p0

    iget-boolean v1, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->isActive:Z

    iget-object v2, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorProductId:Ljava/lang/String;

    iget-object v3, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorTransactionId:Ljava/lang/String;

    iget-object v4, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->vendorOriginalTransactionId:Ljava/lang/String;

    iget-object v5, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->offerId:Ljava/lang/String;

    iget-object v6, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->store:Ljava/lang/String;

    iget-object v7, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->activatedAt:Ljava/lang/String;

    iget-object v8, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->renewedAt:Ljava/lang/String;

    iget-object v9, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->expiresAt:Ljava/lang/String;

    iget-object v10, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->startsAt:Ljava/lang/String;

    iget-boolean v11, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->isLifetime:Z

    iget-object v12, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->activeIntroductoryOfferType:Ljava/lang/String;

    iget-object v13, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->activePromotionalOfferType:Ljava/lang/String;

    iget-object v14, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->activePromotionalOfferId:Ljava/lang/String;

    iget-boolean v15, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->willRenew:Z

    move/from16 v16, v15

    iget-boolean v15, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->isInGracePeriod:Z

    move/from16 v17, v15

    iget-object v15, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->unsubscribedAt:Ljava/lang/String;

    move-object/from16 v18, v15

    iget-object v15, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->billingIssueDetectedAt:Ljava/lang/String;

    move-object/from16 v19, v15

    iget-boolean v15, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->isSandbox:Z

    move/from16 v20, v15

    iget-boolean v15, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->isRefund:Z

    move/from16 v21, v15

    iget-object v15, v0, Lcom/adapty/models/AdaptyProfile$Subscription;->cancellationReason:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    move-object/from16 v22, v15

    const-string v15, "Subscription(isActive="

    invoke-direct {v0, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", vendorProductId=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', vendorTransactionId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", vendorOriginalTransactionId="

    const-string v2, ", offerId="

    invoke-static {v0, v3, v1, v4, v2}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", store=\'"

    const-string v2, "\', activatedAt="

    invoke-static {v0, v5, v1, v6, v2}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", renewedAt="

    const-string v2, ", expiresAt="

    invoke-static {v0, v7, v1, v8, v2}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", startsAt="

    const-string v2, ", isLifetime="

    invoke-static {v0, v9, v1, v10, v2}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", activeIntroductoryOfferType="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", activePromotionalOfferType="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", activePromotionalOfferId="

    const-string v2, ", willRenew="

    invoke-static {v0, v13, v1, v14, v2}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move/from16 v1, v16

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", isInGracePeriod="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v17

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", unsubscribedAt="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", billingIssueDetectedAt="

    const-string v2, ", isSandbox="

    move-object/from16 v3, v18

    move-object/from16 v4, v19

    invoke-static {v0, v3, v1, v4, v2}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move/from16 v1, v20

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", isRefund="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v21

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", cancellationReason="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    move-object/from16 v2, v22

    invoke-static {v2, v1, v0}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
