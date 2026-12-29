.class public final Lcom/adapty/models/AdaptyIntegrationIdentifier;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;,
        Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0018\u0000 \u00112\u00020\u0001:\u0002\u0011\u0012B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\u000c2\u0008\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0008\u0010\u000e\u001a\u00020\u000fH\u0016J\u0008\u0010\u0010\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adapty/models/AdaptyIntegrationIdentifier;",
        "",
        "key",
        "Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;",
        "value",
        "",
        "(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V",
        "getKey",
        "()Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;",
        "getValue",
        "()Ljava/lang/String;",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "Companion",
        "Key",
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
.field public static final Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;


# instance fields
.field private final key:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

.field private final value:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->key:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-static {p2}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->value:Ljava/lang/String;

    return-void
.end method

.method public static final adjustDeviceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->adjustDeviceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final airbridgeDeviceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->airbridgeDeviceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final amplitudeDeviceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->amplitudeDeviceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final amplitudeUserId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->amplitudeUserId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final appmetricaDeviceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->appmetricaDeviceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final appmetricaProfileId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->appmetricaProfileId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final appsflyerId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->appsflyerId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final branchId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->branchId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final facebookAnonymousId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->facebookAnonymousId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final firebaseAppInstanceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->firebaseAppInstanceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final mixpanelUserId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->mixpanelUserId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final oneSignalPlayerId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->oneSignalPlayerId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final oneSignalSubscriptionId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->oneSignalSubscriptionId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final posthogDistinctUserId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->posthogDistinctUserId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final pushwooshHWID(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->pushwooshHWID(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
.end method

.method public static final tenjinAnalyticsInstallationId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 1

    sget-object v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->Companion:Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;->tenjinAnalyticsInstallationId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;

    move-result-object p0

    return-object p0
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
    const-class v2, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_2

    return v2

    :cond_2
    const-string v1, "null cannot be cast to non-null type com.adapty.models.AdaptyIntegrationIdentifier"

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    iget-object v1, p0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->key:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    iget-object v3, p1, Lcom/adapty/models/AdaptyIntegrationIdentifier;->key:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->value:Ljava/lang/String;

    iget-object p1, p1, Lcom/adapty/models/AdaptyIntegrationIdentifier;->value:Ljava/lang/String;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getKey()Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->key:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    return-object v0
.end method

.method public final getValue()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->value:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->key:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-virtual {v0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->value:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->key:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    iget-object v1, p0, Lcom/adapty/models/AdaptyIntegrationIdentifier;->value:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "AdaptyIntegrationIdentifier(key="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", value="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
