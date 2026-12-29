.class final Lcom/unity3d/ads/datastore/UniversalRequestStoreOuterClass$UniversalRequestStore$UniversalRequestMapDefaultEntryHolder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/unity3d/ads/datastore/UniversalRequestStoreOuterClass$UniversalRequestStore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "UniversalRequestMapDefaultEntryHolder"
.end annotation


# static fields
.field static final defaultEntry:LKV0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKV0;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, LAu2;->c:Lou2;

    sget-object v1, LAu2;->f:Lxu2;

    sget-object v2, Lus;->b:Lrs;

    new-instance v3, LKV0;

    invoke-direct {v3, v0, v1, v2}, LKV0;-><init>(LAu2;LAu2;Ljava/lang/Object;)V

    sput-object v3, Lcom/unity3d/ads/datastore/UniversalRequestStoreOuterClass$UniversalRequestStore$UniversalRequestMapDefaultEntryHolder;->defaultEntry:LKV0;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
