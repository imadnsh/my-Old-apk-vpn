.class public final Lcom/unity3d/ads/core/data/repository/OperativeEventRepository;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001a\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u001d\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/unity3d/ads/core/data/repository/OperativeEventRepository;",
        "",
        "<init>",
        "()V",
        "Lsg1;",
        "operativeEventRequest",
        "LTi2;",
        "addOperativeEvent",
        "(Lsg1;)V",
        "LS31;",
        "_operativeEvents",
        "LS31;",
        "LmT1;",
        "operativeEvents",
        "LmT1;",
        "getOperativeEvents",
        "()LmT1;",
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
.field private final _operativeEvents:LS31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS31;"
        }
    .end annotation
.end field

.field private final operativeEvents:LmT1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LmT1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0xa

    sget-object v1, Lcr;->b:Lcr;

    invoke-static {v0, v0, v1}, LU51;->c(IILcr;)LpT1;

    move-result-object v0

    iput-object v0, p0, Lcom/unity3d/ads/core/data/repository/OperativeEventRepository;->_operativeEvents:LS31;

    new-instance v1, LsD1;

    invoke-direct {v1, v0}, LsD1;-><init>(LpT1;)V

    iput-object v1, p0, Lcom/unity3d/ads/core/data/repository/OperativeEventRepository;->operativeEvents:LmT1;

    return-void
.end method


# virtual methods
.method public final addOperativeEvent(Lsg1;)V
    .locals 1

    const-string v0, "operativeEventRequest"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/unity3d/ads/core/data/repository/OperativeEventRepository;->_operativeEvents:LS31;

    invoke-interface {v0, p1}, LS31;->b(Ljava/lang/Object;)Z

    return-void
.end method

.method public final getOperativeEvents()LmT1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LmT1;"
        }
    .end annotation

    iget-object v0, p0, Lcom/unity3d/ads/core/data/repository/OperativeEventRepository;->operativeEvents:LmT1;

    return-object v0
.end method
