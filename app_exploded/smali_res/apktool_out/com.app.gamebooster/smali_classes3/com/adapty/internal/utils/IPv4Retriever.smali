.class public final Lcom/adapty/internal/utils/IPv4Retriever;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0012R.\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018R0\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001e\"\u0004\u0008\u001f\u0010 \u00a8\u0006!"
    }
    d2 = {
        "Lcom/adapty/internal/utils/IPv4Retriever;",
        "",
        "",
        "disabled",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "cloudRepository",
        "Lcom/adapty/internal/utils/ConnectivityHelper;",
        "connectivityHelper",
        "<init>",
        "(ZLcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/utils/ConnectivityHelper;)V",
        "Ly90;",
        "",
        "getIPv4",
        "()Ly90;",
        "Z",
        "getDisabled",
        "()Z",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "Lcom/adapty/internal/utils/ConnectivityHelper;",
        "value",
        "Ljava/lang/String;",
        "getValue",
        "()Ljava/lang/String;",
        "setValue",
        "(Ljava/lang/String;)V",
        "Lkotlin/Function1;",
        "LTi2;",
        "onValueReceived",
        "Lkotlin/jvm/functions/Function1;",
        "getOnValueReceived",
        "()Lkotlin/jvm/functions/Function1;",
        "setOnValueReceived",
        "(Lkotlin/jvm/functions/Function1;)V",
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
.field private final cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

.field private final connectivityHelper:Lcom/adapty/internal/utils/ConnectivityHelper;

.field private final disabled:Z

.field private onValueReceived:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field private volatile value:Ljava/lang/String;


# direct methods
.method public constructor <init>(ZLcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/utils/ConnectivityHelper;)V
    .locals 1

    const-string v0, "cloudRepository"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "connectivityHelper"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/adapty/internal/utils/IPv4Retriever;->disabled:Z

    iput-object p2, p0, Lcom/adapty/internal/utils/IPv4Retriever;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    iput-object p3, p0, Lcom/adapty/internal/utils/IPv4Retriever;->connectivityHelper:Lcom/adapty/internal/utils/ConnectivityHelper;

    if-nez p1, :cond_0

    new-instance p1, Lcom/adapty/internal/utils/IPv4Retriever$1;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lcom/adapty/internal/utils/IPv4Retriever$1;-><init>(Lcom/adapty/internal/utils/IPv4Retriever;LyF;)V

    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    :cond_0
    return-void
.end method

.method public static final synthetic access$getCloudRepository$p(Lcom/adapty/internal/utils/IPv4Retriever;)Lcom/adapty/internal/data/cloud/CloudRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/IPv4Retriever;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    return-object p0
.end method

.method public static final synthetic access$getConnectivityHelper$p(Lcom/adapty/internal/utils/IPv4Retriever;)Lcom/adapty/internal/utils/ConnectivityHelper;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/IPv4Retriever;->connectivityHelper:Lcom/adapty/internal/utils/ConnectivityHelper;

    return-object p0
.end method

.method public static final synthetic access$getIPv4(Lcom/adapty/internal/utils/IPv4Retriever;)Ly90;
    .locals 0

    invoke-direct {p0}, Lcom/adapty/internal/utils/IPv4Retriever;->getIPv4()Ly90;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$setValue(Lcom/adapty/internal/utils/IPv4Retriever;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/internal/utils/IPv4Retriever;->setValue(Ljava/lang/String;)V

    return-void
.end method

.method private final getIPv4()Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/utils/IPv4Retriever$getIPv4$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/adapty/internal/utils/IPv4Retriever$getIPv4$1;-><init>(Lcom/adapty/internal/utils/IPv4Retriever;LyF;)V

    new-instance v1, LfK;

    invoke-direct {v1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object v1
.end method

.method private final setValue(Ljava/lang/String;)V
    .locals 1

    iput-object p1, p0, Lcom/adapty/internal/utils/IPv4Retriever;->value:Ljava/lang/String;

    if-eqz p1, :cond_0

    iget-object v0, p0, Lcom/adapty/internal/utils/IPv4Retriever;->onValueReceived:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method


# virtual methods
.method public final getDisabled()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/internal/utils/IPv4Retriever;->disabled:Z

    return v0
.end method

.method public final getOnValueReceived()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/utils/IPv4Retriever;->onValueReceived:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public final getValue()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/utils/IPv4Retriever;->value:Ljava/lang/String;

    return-object v0
.end method

.method public final setOnValueReceived(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/utils/IPv4Retriever;->onValueReceived:Lkotlin/jvm/functions/Function1;

    return-void
.end method
