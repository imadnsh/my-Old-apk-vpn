.class public final Lcom/unity3d/ads/core/domain/CommonGetTokenTimeout;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/ads/core/domain/GetTokenTimeout;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0013\u0010\n\u001a\u00020\u000b2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\rH\u0096\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/CommonGetTokenTimeout;",
        "Lcom/unity3d/ads/core/domain/GetTokenTimeout;",
        "sessionRepository",
        "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
        "mediationRepository",
        "Lcom/unity3d/ads/core/data/repository/MediationRepository;",
        "mediationProviderParser",
        "Lcom/unity3d/ads/core/domain/MediationProviderParser;",
        "<init>",
        "(Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/MediationRepository;Lcom/unity3d/ads/core/domain/MediationProviderParser;)V",
        "invoke",
        "Lcom/unity3d/ads/core/domain/TokenTimeout;",
        "mediationInfo",
        "Lcom/unity3d/ads/MediationInfo;",
        "unity-ads_defaultRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final mediationProviderParser:Lcom/unity3d/ads/core/domain/MediationProviderParser;

.field private final mediationRepository:Lcom/unity3d/ads/core/data/repository/MediationRepository;

.field private final sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/MediationRepository;Lcom/unity3d/ads/core/domain/MediationProviderParser;)V
    .locals 1

    const-string v0, "sessionRepository"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mediationRepository"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mediationProviderParser"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/CommonGetTokenTimeout;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/CommonGetTokenTimeout;->mediationRepository:Lcom/unity3d/ads/core/data/repository/MediationRepository;

    iput-object p3, p0, Lcom/unity3d/ads/core/domain/CommonGetTokenTimeout;->mediationProviderParser:Lcom/unity3d/ads/core/domain/MediationProviderParser;

    return-void
.end method


# virtual methods
.method public invoke(Lcom/unity3d/ads/MediationInfo;)Lcom/unity3d/ads/core/domain/TokenTimeout;
    .locals 3

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/CommonGetTokenTimeout;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-interface {v0}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->getNativeConfiguration()Lg51;

    move-result-object v0

    if-eqz p1, :cond_0

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/CommonGetTokenTimeout;->mediationProviderParser:Lcom/unity3d/ads/core/domain/MediationProviderParser;

    invoke-virtual {p1}, Lcom/unity3d/ads/MediationInfo;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v1, p1}, Lcom/unity3d/ads/core/domain/MediationProviderParser;->invoke(Ljava/lang/String;)LUx;

    move-result-object p1

    if-nez p1, :cond_1

    :cond_0
    iget-object p1, p0, Lcom/unity3d/ads/core/domain/CommonGetTokenTimeout;->mediationRepository:Lcom/unity3d/ads/core/data/repository/MediationRepository;

    invoke-interface {p1}, Lcom/unity3d/ads/core/data/repository/MediationRepository;->getMediationProvider()Lte0;

    move-result-object p1

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LUx;

    :cond_1
    invoke-virtual {v0}, Lg51;->D()Le51;

    move-result-object v1

    invoke-virtual {v1}, Le51;->e()Lh51;

    move-result-object v1

    invoke-virtual {v1}, Lh51;->e()LX41;

    move-result-object v1

    invoke-virtual {v0}, Lg51;->n()LW41;

    move-result-object v0

    invoke-virtual {v0}, LW41;->i()I

    move-result v0

    invoke-virtual {v1}, LX41;->g()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v1}, LX41;->f()I

    move-result v2

    if-lez v2, :cond_2

    sget-object v2, LUx;->d:LUx;

    if-ne p1, v2, :cond_2

    new-instance p1, Lcom/unity3d/ads/core/domain/TokenTimeout;

    invoke-virtual {v1}, LX41;->f()I

    move-result v0

    sget-object v1, Lcom/unity3d/ads/core/domain/TokenTimeoutSource;->OVERRIDE:Lcom/unity3d/ads/core/domain/TokenTimeoutSource;

    invoke-direct {p1, v0, v1}, Lcom/unity3d/ads/core/domain/TokenTimeout;-><init>(ILcom/unity3d/ads/core/domain/TokenTimeoutSource;)V

    return-object p1

    :cond_2
    if-lez v0, :cond_3

    new-instance p1, Lcom/unity3d/ads/core/domain/TokenTimeout;

    sget-object v1, Lcom/unity3d/ads/core/domain/TokenTimeoutSource;->BASE:Lcom/unity3d/ads/core/domain/TokenTimeoutSource;

    invoke-direct {p1, v0, v1}, Lcom/unity3d/ads/core/domain/TokenTimeout;-><init>(ILcom/unity3d/ads/core/domain/TokenTimeoutSource;)V

    return-object p1

    :cond_3
    new-instance p1, Lcom/unity3d/ads/core/domain/TokenTimeout;

    const/16 v0, 0x2ee

    sget-object v1, Lcom/unity3d/ads/core/domain/TokenTimeoutSource;->DEFAULT:Lcom/unity3d/ads/core/domain/TokenTimeoutSource;

    invoke-direct {p1, v0, v1}, Lcom/unity3d/ads/core/domain/TokenTimeout;-><init>(ILcom/unity3d/ads/core/domain/TokenTimeoutSource;)V

    return-object p1
.end method
