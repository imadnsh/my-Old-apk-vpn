.class public Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo$ICellListCallback;
    }
.end annotation


# instance fields
.field private CdmaNetworkId:I

.field private CdmaSystemId:I

.field private GSMBsic:I

.field private LAC:I

.field private LTEPci:I

.field private MCC:I

.field private MCCStr:Ljava/lang/String;

.field private MNC:I

.field private MNCStr:Ljava/lang/String;

.field private NrPci:I

.field private TAC:I

.field private TdscdmaCpid:I

.field private WcdmaPsc:I

.field public bands:[I

.field private cdmaDbm:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private cdmaEcio:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private cdmaLevel:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private cellId:J

.field private channelNumber:I

.field private connected:I

.field private evdoSnr:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private gsmBer:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private gsmLevel:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private gsmRssi:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private gsmTimingAdvance:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private lteCqi:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private lteENBId:J

.field private lteLevel:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private lteRsrp:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private lteRsrq:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private lteRssi:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private lteRssnr:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private lteSectorId:J

.field private lteTimingAdvance:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private nrCellId:J

.field private nrCsiRsrp:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private nrCsiRsrq:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private nrCsiSinr:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private nrENBId:J

.field private nrLevel:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private nrSsRsrp:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private nrSsRsrq:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private nrSsSinr:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private primaryServingConn:I

.field private secondaryServingConn:I

.field private tdscdmaLevel:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private tdscdmaRsrp:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public timeStamp:Ljava/lang/Long;

.field private type:Ljava/lang/String;

.field private vis:I

.field private wcdmaCellId:J

.field private wcdmaRnc:J

.field private wcdmaRscp:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 4

    const/4 v0, 0x0

    const v1, 0x7fffffff

    const-wide/32 v2, 0x7fffffff

    .line 1
    invoke-direct {p0, v2, v3, v0, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;-><init>(JLjava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(JLjava/lang/String;I)V
    .locals 5

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cellId:J

    .line 4
    iput-object p3, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->vis:I

    .line 6
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->connected:I

    .line 7
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->primaryServingConn:I

    .line 8
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->secondaryServingConn:I

    const v0, 0x7fffffff

    .line 9
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->TdscdmaCpid:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->WcdmaPsc:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->CdmaSystemId:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->CdmaNetworkId:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LTEPci:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->GSMBsic:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->TAC:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LAC:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNC:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCC:I

    .line 10
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->NrPci:I

    const/4 v1, 0x0

    .line 11
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNCStr:Ljava/lang/String;

    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCCStr:Ljava/lang/String;

    .line 12
    iput p4, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->channelNumber:I

    .line 13
    new-instance p4, Ljava/util/ArrayList;

    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    iput-object p4, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmRssi:Ljava/util/List;

    const-wide/32 v1, 0x7fffffff

    .line 14
    iput-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCellId:J

    iput-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrENBId:J

    iput-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteSectorId:J

    iput-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteENBId:J

    iput-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaCellId:J

    iput-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRnc:J

    if-eqz p3, :cond_2

    .line 15
    const-string p4, "Wcdma"

    invoke-virtual {p3, p4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p4

    if-eqz p4, :cond_2

    cmp-long p3, p1, v1

    const-wide/32 v1, 0xffff

    if-nez p3, :cond_0

    move p4, v0

    goto :goto_0

    :cond_0
    const/16 p4, 0x10

    shr-long v3, p1, p4

    and-long/2addr v3, v1

    long-to-int p4, v3

    :goto_0
    int-to-long v3, p4

    .line 16
    iput-wide v3, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRnc:J

    if-nez p3, :cond_1

    goto :goto_1

    :cond_1
    and-long/2addr p1, v1

    long-to-int v0, p1

    :goto_1
    int-to-long p1, v0

    .line 17
    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaCellId:J

    goto :goto_6

    :cond_2
    if-eqz p3, :cond_5

    .line 18
    const-string p4, "Lte"

    invoke-virtual {p3, p4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p4

    if-eqz p4, :cond_5

    cmp-long p3, p1, v1

    if-nez p3, :cond_3

    move-wide v3, v1

    goto :goto_2

    :cond_3
    const/16 p4, 0x8

    shr-long v3, p1, p4

    .line 19
    :goto_2
    iput-wide v3, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteENBId:J

    if-nez p3, :cond_4

    goto :goto_3

    :cond_4
    const-wide/16 p3, 0xff

    and-long v1, p1, p3

    .line 20
    :goto_3
    iput-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteSectorId:J

    goto :goto_6

    :cond_5
    if-eqz p3, :cond_8

    .line 21
    const-string p4, "Nr"

    invoke-virtual {p3, p4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p3

    if-eqz p3, :cond_8

    cmp-long p3, p1, v1

    if-nez p3, :cond_6

    move-wide v3, v1

    goto :goto_4

    :cond_6
    const/16 p4, 0xe

    shr-long v3, p1, p4

    .line 22
    :goto_4
    iput-wide v3, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrENBId:J

    if-nez p3, :cond_7

    goto :goto_5

    :cond_7
    const-wide/16 p3, 0x3fff

    and-long v1, p1, p3

    .line 23
    :goto_5
    iput-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCellId:J

    .line 24
    :cond_8
    :goto_6
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrp:Ljava/util/List;

    .line 25
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrp:Ljava/util/List;

    .line 26
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaRsrp:Ljava/util/List;

    .line 27
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaLevel:Ljava/util/List;

    .line 28
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmBer:Ljava/util/List;

    .line 29
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmLevel:Ljava/util/List;

    .line 30
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmTimingAdvance:Ljava/util/List;

    .line 31
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaDbm:Ljava/util/List;

    .line 32
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaEcio:Ljava/util/List;

    .line 33
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->evdoSnr:Ljava/util/List;

    .line 34
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaLevel:Ljava/util/List;

    .line 35
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrp:Ljava/util/List;

    .line 36
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrq:Ljava/util/List;

    .line 37
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssnr:Ljava/util/List;

    .line 38
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteCqi:Ljava/util/List;

    .line 39
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssi:Ljava/util/List;

    .line 40
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteLevel:Ljava/util/List;

    .line 41
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteTimingAdvance:Ljava/util/List;

    .line 42
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRscp:Ljava/util/List;

    .line 43
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsSinr:Ljava/util/List;

    .line 44
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrq:Ljava/util/List;

    .line 45
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiSinr:Ljava/util/List;

    .line 46
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrq:Ljava/util/List;

    .line 47
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrLevel:Ljava/util/List;

    return-void
.end method

.method private convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroid/util/SparseIntArray;"
        }
    .end annotation

    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    :try_start_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v2

    const v3, 0x7fffffff

    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->get(II)I

    move-result v2

    if-ne v2, v3, :cond_1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_1
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_2
    :goto_1
    return-object v0

    :goto_2
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public static copy(Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;)Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;
    .locals 5

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cellId:J

    iget-object v3, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    iget v4, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->channelNumber:I

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;-><init>(JLjava/lang/String;I)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->timeStamp:Ljava/lang/Long;

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->timeStamp:Ljava/lang/Long;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->vis:I

    iput v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->vis:I

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->connected:I

    iput v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->connected:I

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cellId:J

    iput-wide v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cellId:J

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->channelNumber:I

    iput v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->channelNumber:I

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCC:I

    iput v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCC:I

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNC:I

    iput v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNC:I

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LAC:I

    iput v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LAC:I

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->primaryServingConn:I

    iput v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->primaryServingConn:I

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->secondaryServingConn:I

    iput v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->secondaryServingConn:I

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->TAC:I

    iput v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->TAC:I

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCCStr:Ljava/lang/String;

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCCStr:Ljava/lang/String;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNCStr:Ljava/lang/String;

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNCStr:Ljava/lang/String;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->NrPci:I

    iput v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->NrPci:I

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmRssi:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmRssi:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaRsrp:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaRsrp:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaLevel:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaLevel:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmBer:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmBer:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmLevel:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmLevel:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmTimingAdvance:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmTimingAdvance:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaDbm:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaDbm:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaEcio:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaEcio:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->evdoSnr:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->evdoSnr:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaLevel:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaLevel:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrp:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrp:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrq:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrq:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssnr:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssnr:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteCqi:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteCqi:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssi:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssi:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteLevel:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteLevel:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteTimingAdvance:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteTimingAdvance:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRscp:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRscp:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsSinr:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsSinr:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrq:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrq:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiSinr:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiSinr:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrq:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrq:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrLevel:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrLevel:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrp:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrp:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrp:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrp:Ljava/util/List;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaCellId:J

    iput-wide v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaCellId:J

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRnc:J

    iput-wide v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRnc:J

    return-object v0
.end method

.method public static fillPCellInfo(Landroid/telephony/CellInfo;Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;)V
    .locals 5

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v0

    invoke-virtual {p0}, Landroid/telephony/CellInfo;->getTimeStamp()J

    move-result-wide v2

    sub-long/2addr v0, v2

    const-wide/32 v2, 0xf4240

    div-long/2addr v0, v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long/2addr v2, v0

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->timeStamp:Ljava/lang/Long;

    instance-of v0, p0, Landroid/telephony/CellInfoGsm;

    const/16 v1, 0x1d

    if-eqz v0, :cond_4

    check-cast p0, Landroid/telephony/CellInfoGsm;

    invoke-virtual {p0}, Landroid/telephony/CellInfoGsm;->getCellIdentity()Landroid/telephony/CellIdentityGsm;

    move-result-object v0

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v0}, Landroid/telephony/CellIdentityGsm;->getArfcn()I

    move-result v3

    invoke-virtual {p1, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setChannelNumber(I)V

    invoke-virtual {v0}, Landroid/telephony/CellIdentityGsm;->getBsic()I

    move-result v3

    invoke-virtual {p1, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setGSMBsic(I)V

    invoke-virtual {p0}, Landroid/telephony/CellInfoGsm;->getCellSignalStrength()Landroid/telephony/CellSignalStrengthGsm;

    move-result-object p0

    invoke-virtual {v0}, Landroid/telephony/CellIdentityGsm;->getLac()I

    move-result v3

    invoke-virtual {p1, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setLAC(I)V

    invoke-virtual {v0}, Landroid/telephony/CellIdentityGsm;->getMcc()I

    move-result v3

    invoke-virtual {p1, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setMCC(I)V

    invoke-virtual {v0}, Landroid/telephony/CellIdentityGsm;->getMnc()I

    move-result v3

    invoke-virtual {p1, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setMNC(I)V

    const-string v3, "Gsm"

    invoke-virtual {p1, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setType(Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/telephony/CellIdentityGsm;->getCid()I

    move-result v0

    int-to-long v3, v0

    invoke-virtual {p1, v3, v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setCellId(J)V

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthGsm;->getDbm()I

    move-result v0

    invoke-static {v0}, LNt2;->c(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthGsm;->getDbm()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putGsmRssi(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthGsm;->getAsuLevel()I

    move-result v0

    invoke-static {v0}, LNt2;->a(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthGsm;->getAsuLevel()I

    move-result v0

    invoke-static {v0}, LNt2;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putGsmRssi(I)V

    :cond_1
    :goto_0
    if-lt v2, v1, :cond_2

    invoke-static {p0}, LOX0;->d(Landroid/telephony/CellSignalStrengthGsm;)I

    move-result v0

    invoke-static {v0}, LNt2;->b(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {p0}, LOX0;->d(Landroid/telephony/CellSignalStrengthGsm;)I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putGsmBer(I)V

    :cond_2
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthGsm;->getLevel()I

    move-result v0

    invoke-static {v0}, LNt2;->d(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthGsm;->getLevel()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putGsmLevel(I)V

    :cond_3
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthGsm;->getTimingAdvance()I

    move-result v0

    invoke-static {v0}, LNt2;->e(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_23

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthGsm;->getTimingAdvance()I

    move-result p0

    invoke-virtual {p1, p0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putGsmTimingAdvance(I)V

    return-void

    :cond_4
    instance-of v0, p0, Landroid/telephony/CellInfoLte;

    if-eqz v0, :cond_d

    check-cast p0, Landroid/telephony/CellInfoLte;

    invoke-virtual {p0}, Landroid/telephony/CellInfoLte;->getCellIdentity()Landroid/telephony/CellIdentityLte;

    move-result-object v0

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v0}, Landroid/telephony/CellIdentityLte;->getEarfcn()I

    move-result v3

    invoke-virtual {p1, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setChannelNumber(I)V

    invoke-virtual {p0}, Landroid/telephony/CellInfoLte;->getCellSignalStrength()Landroid/telephony/CellSignalStrengthLte;

    move-result-object p0

    invoke-virtual {v0}, Landroid/telephony/CellIdentityLte;->getTac()I

    move-result v3

    invoke-virtual {p1, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setTAC(I)V

    invoke-virtual {v0}, Landroid/telephony/CellIdentityLte;->getMcc()I

    move-result v3

    invoke-virtual {p1, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setMCC(I)V

    invoke-virtual {v0}, Landroid/telephony/CellIdentityLte;->getMnc()I

    move-result v3

    invoke-virtual {p1, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setMNC(I)V

    const-string v3, "Lte"

    invoke-virtual {p1, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setType(Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/telephony/CellIdentityLte;->getCi()I

    move-result v3

    int-to-long v3, v3

    invoke-virtual {p1, v3, v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setCellId(J)V

    invoke-virtual {v0}, Landroid/telephony/CellIdentityLte;->getPci()I

    move-result v3

    invoke-virtual {p1, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setLTEPci(I)V

    const/16 v3, 0x1e

    if-lt v2, v3, :cond_5

    invoke-static {v0}, LS2;->x(Landroid/telephony/CellIdentityLte;)[I

    move-result-object v0

    iput-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->bands:[I

    :cond_5
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthLte;->getRsrp()I

    move-result v0

    invoke-static {v0}, LVt2;->b(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthLte;->getRsrp()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteRsrp(I)V

    goto :goto_1

    :cond_6
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthLte;->getAsuLevel()I

    move-result v0

    invoke-static {v0}, LVt2;->a(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthLte;->getAsuLevel()I

    move-result v0

    invoke-static {v0}, LVt2;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteRsrp(I)V

    :cond_7
    :goto_1
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthLte;->getRsrq()I

    move-result v0

    invoke-static {v0}, LVt2;->d(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_8

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthLte;->getRsrq()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteRsrq(I)V

    :cond_8
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthLte;->getRssnr()I

    move-result v0

    div-int/lit8 v0, v0, 0xa

    invoke-static {v0}, LVt2;->f(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_9

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthLte;->getRssnr()I

    move-result v0

    div-int/lit8 v0, v0, 0xa

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteRssnr(I)V

    :cond_9
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthLte;->getCqi()I

    move-result v0

    invoke-static {v0}, LVt2;->g(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_a

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthLte;->getCqi()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteCqi(I)V

    :cond_a
    if-lt v2, v1, :cond_b

    invoke-static {p0}, LOX0;->e(Landroid/telephony/CellSignalStrengthLte;)I

    move-result v0

    invoke-static {v0}, LVt2;->e(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_b

    invoke-static {p0}, LOX0;->e(Landroid/telephony/CellSignalStrengthLte;)I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteRssi(I)V

    :cond_b
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthLte;->getLevel()I

    move-result v0

    invoke-static {v0}, LVt2;->h(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_c

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthLte;->getLevel()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteLevel(I)V

    :cond_c
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthLte;->getTimingAdvance()I

    move-result v0

    invoke-static {v0}, LVt2;->j(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_23

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthLte;->getTimingAdvance()I

    move-result p0

    invoke-virtual {p1, p0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteTimingAdvance(I)V

    return-void

    :cond_d
    instance-of v0, p0, Landroid/telephony/CellInfoWcdma;

    if-eqz v0, :cond_f

    check-cast p0, Landroid/telephony/CellInfoWcdma;

    invoke-virtual {p0}, Landroid/telephony/CellInfoWcdma;->getCellIdentity()Landroid/telephony/CellIdentityWcdma;

    move-result-object v0

    invoke-virtual {v0}, Landroid/telephony/CellIdentityWcdma;->getUarfcn()I

    move-result v1

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setChannelNumber(I)V

    invoke-virtual {p0}, Landroid/telephony/CellInfoWcdma;->getCellSignalStrength()Landroid/telephony/CellSignalStrengthWcdma;

    move-result-object p0

    invoke-virtual {v0}, Landroid/telephony/CellIdentityWcdma;->getLac()I

    move-result v1

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setLAC(I)V

    invoke-virtual {v0}, Landroid/telephony/CellIdentityWcdma;->getMcc()I

    move-result v1

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setMCC(I)V

    invoke-virtual {v0}, Landroid/telephony/CellIdentityWcdma;->getMnc()I

    move-result v1

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setMNC(I)V

    const-string v1, "Wcdma"

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setType(Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/telephony/CellIdentityWcdma;->getCid()I

    move-result v1

    int-to-long v1, v1

    invoke-virtual {p1, v1, v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setCellId(J)V

    invoke-virtual {v0}, Landroid/telephony/CellIdentityWcdma;->getPsc()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setWcdmaPsc(I)V

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthWcdma;->getDbm()I

    move-result v0

    invoke-static {v0}, LKu2;->b(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_e

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthWcdma;->getDbm()I

    move-result p0

    invoke-virtual {p1, p0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putWcdmaRscp(I)V

    return-void

    :cond_e
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthWcdma;->getAsuLevel()I

    move-result v0

    invoke-static {v0}, LKu2;->a(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_23

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthWcdma;->getAsuLevel()I

    move-result p0

    invoke-static {p0}, LKu2;->a(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    invoke-virtual {p1, p0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putWcdmaRscp(I)V

    return-void

    :cond_f
    instance-of v0, p0, Landroid/telephony/CellInfoCdma;

    if-eqz v0, :cond_16

    check-cast p0, Landroid/telephony/CellInfoCdma;

    invoke-virtual {p0}, Landroid/telephony/CellInfoCdma;->getCellIdentity()Landroid/telephony/CellIdentityCdma;

    move-result-object v0

    const-string v1, "Cdma"

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setType(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/telephony/CellInfoCdma;->getCellSignalStrength()Landroid/telephony/CellSignalStrengthCdma;

    move-result-object p0

    invoke-virtual {v0}, Landroid/telephony/CellIdentityCdma;->getBasestationId()I

    move-result v1

    int-to-long v1, v1

    invoke-virtual {p1, v1, v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setCellId(J)V

    invoke-virtual {v0}, Landroid/telephony/CellIdentityCdma;->getNetworkId()I

    move-result v1

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setCdmaNetworkId(I)V

    invoke-virtual {v0}, Landroid/telephony/CellIdentityCdma;->getSystemId()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setCdmaSystemId(I)V

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthCdma;->getCdmaDbm()I

    move-result v0

    invoke-static {v0}, Lvt2;->a(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_10

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthCdma;->getCdmaDbm()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putCdmaDbm(I)V

    goto :goto_2

    :cond_10
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoDbm()I

    move-result v0

    invoke-static {v0}, Lvt2;->a(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_11

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoDbm()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putCdmaDbm(I)V

    goto :goto_2

    :cond_11
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthCdma;->getDbm()I

    move-result v0

    invoke-static {v0}, Lvt2;->a(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_12

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoDbm()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putCdmaDbm(I)V

    :cond_12
    :goto_2
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthCdma;->getCdmaEcio()I

    move-result v0

    invoke-static {v0}, Lvt2;->c(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_13

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthCdma;->getCdmaEcio()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putCdmaEcio(I)V

    goto :goto_3

    :cond_13
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoEcio()I

    move-result v0

    invoke-static {v0}, Lvt2;->c(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_14

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoEcio()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putCdmaEcio(I)V

    :cond_14
    :goto_3
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoSnr()I

    move-result v0

    invoke-static {v0}, Lvt2;->d(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_15

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoSnr()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putEvdoSnr(I)V

    :cond_15
    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthCdma;->getLevel()I

    move-result v0

    invoke-static {v0}, Lvt2;->b(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_23

    invoke-virtual {p0}, Landroid/telephony/CellSignalStrengthCdma;->getLevel()I

    move-result p0

    invoke-virtual {p1, p0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putCdmaLevel(I)V

    return-void

    :cond_16
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v0, v1, :cond_20

    invoke-static {p0}, LOj1;->v(Landroid/telephony/CellInfo;)Z

    move-result v2

    if-eqz v2, :cond_20

    invoke-static {p0}, LOj1;->i(Landroid/telephony/CellInfo;)Landroid/telephony/CellInfoNr;

    move-result-object v0

    invoke-static {v0}, LOj1;->g(Landroid/telephony/CellInfoNr;)Landroid/telephony/CellIdentity;

    move-result-object v0

    invoke-static {v0}, LOj1;->x(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_23

    invoke-static {v0}, LOj1;->h(Ljava/lang/Object;)Landroid/telephony/CellIdentityNr;

    move-result-object v1

    invoke-static {v1}, LOj1;->a(Landroid/telephony/CellIdentityNr;)I

    move-result v1

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setChannelNumber(I)V

    invoke-static {v0}, LOj1;->h(Ljava/lang/Object;)Landroid/telephony/CellIdentityNr;

    move-result-object v1

    invoke-static {v1}, LOj1;->y(Landroid/telephony/CellIdentityNr;)I

    move-result v1

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setTAC(I)V

    invoke-static {v0}, LOj1;->h(Ljava/lang/Object;)Landroid/telephony/CellIdentityNr;

    move-result-object v1

    invoke-static {v1}, LOj1;->o(Landroid/telephony/CellIdentityNr;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setMCCStr(Ljava/lang/String;)V

    invoke-static {v0}, LOj1;->h(Ljava/lang/Object;)Landroid/telephony/CellIdentityNr;

    move-result-object v1

    invoke-static {v1}, LOj1;->A(Landroid/telephony/CellIdentityNr;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setMNCStr(Ljava/lang/String;)V

    const-string v1, "Nr"

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setType(Ljava/lang/String;)V

    invoke-static {p0}, LOj1;->i(Landroid/telephony/CellInfo;)Landroid/telephony/CellInfoNr;

    move-result-object p0

    invoke-static {p0}, LOj1;->j(Landroid/telephony/CellInfoNr;)Landroid/telephony/CellSignalStrength;

    move-result-object p0

    invoke-static {p0}, LOX0;->m(Landroid/telephony/CellSignalStrength;)Landroid/telephony/CellSignalStrengthNr;

    move-result-object p0

    invoke-static {v0}, LOj1;->h(Ljava/lang/Object;)Landroid/telephony/CellIdentityNr;

    move-result-object v1

    invoke-static {v1}, LOX0;->g(Landroid/telephony/CellIdentityNr;)J

    move-result-wide v1

    invoke-virtual {p1, v1, v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setCellId(J)V

    invoke-static {v0}, LOj1;->h(Ljava/lang/Object;)Landroid/telephony/CellIdentityNr;

    move-result-object v0

    invoke-static {v0}, LOX0;->b(Landroid/telephony/CellIdentityNr;)I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setNrPci(I)V

    invoke-static {p0}, LOX0;->f(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    invoke-static {v0}, Ldu2;->g(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_17

    invoke-static {p0}, LOX0;->f(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrSsSinr(I)V

    :cond_17
    invoke-static {p0}, LOX0;->t(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    invoke-static {v0}, Ldu2;->f(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_18

    invoke-static {p0}, LOX0;->t(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrSsRsrq(I)V

    :cond_18
    invoke-static {p0}, LOX0;->w(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    invoke-static {v0}, Ldu2;->e(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_19

    invoke-static {p0}, LOX0;->w(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrSsRsrp(I)V

    goto :goto_4

    :cond_19
    invoke-static {p0}, LOX0;->y(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    invoke-static {v0}, Ldu2;->e(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_1a

    invoke-static {p0}, LOX0;->y(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrSsRsrp(I)V

    :cond_1a
    :goto_4
    invoke-static {p0}, LOX0;->A(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    invoke-static {v0}, Ldu2;->d(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_1b

    invoke-static {p0}, LOX0;->A(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrCsiSinr(I)V

    :cond_1b
    invoke-static {p0}, LOX0;->B(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    invoke-static {v0}, Ldu2;->c(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_1c

    invoke-static {p0}, LOX0;->B(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrCsiRsrq(I)V

    :cond_1c
    invoke-static {p0}, LOX0;->C(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    invoke-static {v0}, Ldu2;->e(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_1d

    invoke-static {p0}, LOX0;->C(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrCsiRsrp(I)V

    :cond_1d
    invoke-static {p0}, LOX0;->D(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    if-ltz v0, :cond_1f

    const/4 v1, 0x4

    if-le v0, v1, :cond_1e

    goto :goto_5

    :cond_1e
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_6

    :cond_1f
    :goto_5
    const/4 v0, 0x0

    :goto_6
    if-eqz v0, :cond_23

    invoke-static {p0}, LOX0;->D(Landroid/telephony/CellSignalStrengthNr;)I

    move-result p0

    invoke-virtual {p1, p0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrLevel(I)V

    return-void

    :cond_20
    if-lt v0, v1, :cond_23

    invoke-static {p0}, LOX0;->r(Landroid/telephony/CellInfo;)Z

    move-result v0

    if-eqz v0, :cond_23

    invoke-static {p0}, LOX0;->l(Landroid/telephony/CellInfo;)Landroid/telephony/CellInfoTdscdma;

    move-result-object v0

    invoke-static {v0}, LOX0;->k(Landroid/telephony/CellInfoTdscdma;)Landroid/telephony/CellIdentityTdscdma;

    move-result-object v0

    invoke-static {v0}, LOX0;->c(Landroid/telephony/CellIdentityTdscdma;)I

    move-result v1

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setChannelNumber(I)V

    invoke-static {v0}, Ldy;->a(Landroid/telephony/CellIdentityTdscdma;)I

    move-result v1

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setLAC(I)V

    invoke-static {v0}, Ldy;->n(Landroid/telephony/CellIdentityTdscdma;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setMCCStr(Ljava/lang/String;)V

    invoke-static {v0}, Ldy;->z(Landroid/telephony/CellIdentityTdscdma;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setMNCStr(Ljava/lang/String;)V

    const-string v1, "Tdscdma"

    invoke-virtual {p1, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setType(Ljava/lang/String;)V

    invoke-static {p0}, LOX0;->l(Landroid/telephony/CellInfo;)Landroid/telephony/CellInfoTdscdma;

    move-result-object p0

    invoke-static {p0}, LOj1;->k(Landroid/telephony/CellInfoTdscdma;)Landroid/telephony/CellSignalStrengthTdscdma;

    move-result-object p0

    invoke-static {v0}, Ldy;->w(Landroid/telephony/CellIdentityTdscdma;)I

    move-result v1

    int-to-long v1, v1

    invoke-virtual {p1, v1, v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setCellId(J)V

    invoke-static {v0}, Ldy;->B(Landroid/telephony/CellIdentityTdscdma;)I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setTdscdmaCpid(I)V

    invoke-static {p0}, LOj1;->b(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v0

    invoke-static {v0}, LGu2;->a(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_21

    invoke-static {p0}, LOj1;->b(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putTdscdmaRsrp(I)V

    goto :goto_7

    :cond_21
    invoke-static {p0}, LOj1;->z(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v0

    invoke-static {v0}, LGu2;->a(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_22

    invoke-static {p0}, LOj1;->z(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putTdscdmaRsrp(I)V

    :cond_22
    :goto_7
    invoke-static {p0}, LOj1;->D(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v0

    invoke-static {v0}, LGu2;->b(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_23

    invoke-static {p0}, LOj1;->D(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result p0

    invoke-virtual {p1, p0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putTdscdmaLevel(I)V

    :cond_23
    return-void
.end method

.method public static getCellListSupportBGAndroid10(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/telephony/TelephonyManager;",
            ")",
            "Ljava/util/List<",
            "Landroid/telephony/CellInfo;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x1

    new-array v1, v0, [Z

    const/4 v2, 0x0

    aput-boolean v2, v1, v2

    new-array v3, v0, [Ljava/util/List;

    const/4 v4, 0x0

    aput-object v4, v3, v2

    :try_start_0
    invoke-virtual {p1}, Landroid/telephony/TelephonyManager;->getAllCellInfo()Ljava/util/List;

    move-result-object v4

    aput-object v4, v3, v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :try_start_1
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1d

    if-ge v4, v5, :cond_0

    aget-object p0, v3, v2

    return-object p0

    :cond_0
    aget-object v5, v3, v2

    if-eqz v5, :cond_3

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    if-lt v5, v0, :cond_3

    const/16 v0, 0x1e

    if-lt v4, v0, :cond_1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    aget-object v0, v3, v2

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/telephony/CellInfo;

    invoke-static {v0}, LS2;->h(Landroid/telephony/CellInfo;)J

    move-result-wide v6

    sub-long/2addr v4, v6

    goto :goto_0

    :cond_1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v4

    aget-object v6, v3, v2

    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/telephony/CellInfo;

    invoke-virtual {v6}, Landroid/telephony/CellInfo;->getTimeStamp()J

    move-result-wide v6

    sub-long/2addr v4, v6

    sget-object v6, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v4, v5, v6}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    const-wide/16 v4, 0x0

    :goto_0
    const-wide/16 v6, 0xbb8

    cmp-long v0, v4, v6

    if-ltz v0, :cond_2

    goto :goto_1

    :cond_2
    aget-object p0, v3, v2

    return-object p0

    :cond_3
    :goto_1
    invoke-static {p0}, Ldy;->o(Landroid/content/Context;)Ljava/util/concurrent/Executor;

    move-result-object p0

    new-instance v0, LPj1;

    invoke-direct {v0, v3, v1}, LPj1;-><init>([Ljava/util/List;[Z)V

    invoke-static {p1, p0, v0}, LOX0;->o(Landroid/telephony/TelephonyManager;Ljava/util/concurrent/Executor;LPj1;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p0

    const-wide/16 v4, 0x1f4

    add-long/2addr p0, v4

    :goto_2
    :try_start_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    cmp-long v0, v4, p0

    if-gez v0, :cond_4

    aget-boolean v0, v1, v2

    if-nez v0, :cond_4

    const-wide/16 v4, 0x5

    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_2

    :catch_1
    :cond_4
    aget-object p0, v3, v2

    return-object p0

    :catch_2
    aget-object p0, v3, v2

    return-object p0
.end method

.method public static getDummyObject()Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;
    .locals 6

    new-instance v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-direct {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;-><init>()V

    const/4 v1, 0x2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->vis:I

    iput v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->connected:I

    const-wide/16 v3, 0x6f

    iput-wide v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cellId:J

    const/16 v3, 0xde

    iput v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->channelNumber:I

    const-string v3, "Lte"

    iput-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    const/16 v3, 0xc

    iput v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCC:I

    iput v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNC:I

    iput v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LAC:I

    const/16 v4, 0x16

    iput v4, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->primaryServingConn:I

    iput v4, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->secondaryServingConn:I

    iput v4, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->TAC:I

    const-string v4, "11"

    iput-object v4, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCCStr:Ljava/lang/String;

    const-string v4, "22"

    iput-object v4, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNCStr:Ljava/lang/String;

    const/16 v4, 0x7b

    iput v4, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->NrPci:I

    const-wide/16 v4, 0xc

    iput-wide v4, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRnc:J

    iput-wide v4, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaCellId:J

    iput-wide v4, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteENBId:J

    iput-wide v4, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteSectorId:J

    iput-wide v4, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrENBId:J

    iput-wide v4, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCellId:J

    iput v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->GSMBsic:I

    iput v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LTEPci:I

    iput v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->CdmaNetworkId:I

    iput v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->CdmaSystemId:I

    iput v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->WcdmaPsc:I

    iput v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->TdscdmaCpid:I

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmRssi:Ljava/util/List;

    const/4 v4, 0x1

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmRssi:Ljava/util/List;

    const/4 v5, 0x3

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaRsrp:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaRsrp:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaLevel:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaLevel:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmBer:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmBer:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmLevel:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmLevel:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmTimingAdvance:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmTimingAdvance:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaDbm:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaDbm:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaEcio:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaEcio:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->evdoSnr:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->evdoSnr:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaLevel:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaLevel:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrp:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrp:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrq:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrq:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssnr:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssnr:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteCqi:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteCqi:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssi:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssi:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteLevel:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteLevel:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteTimingAdvance:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteTimingAdvance:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRscp:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRscp:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrq:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrq:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiSinr:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiSinr:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrq:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrq:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrLevel:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrLevel:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrp:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrp:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrp:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrp:Ljava/util/List;

    invoke-interface {v3, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsSinr:Ljava/util/List;

    invoke-interface {v3, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v2, v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsSinr:Ljava/util/List;

    invoke-interface {v2, v1, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    return-object v0
.end method

.method public static getNeighborCellInfoList(Ljava/util/List;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/telephony/CellInfo;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    if-nez p0, :cond_0

    return-object v1

    :cond_0
    :try_start_0
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_1

    return-object v1

    :cond_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/telephony/CellInfo;

    invoke-virtual {v2}, Landroid/telephony/CellInfo;->isRegistered()Z

    move-result v3

    if-nez v3, :cond_2

    new-instance v3, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    const-wide/32 v4, 0x7fffffff

    const v6, 0x7fffffff

    invoke-direct {v3, v4, v5, v1, v6}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;-><init>(JLjava/lang/String;I)V

    invoke-static {v2, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->fillPCellInfo(Landroid/telephony/CellInfo;Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;)V

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    goto :goto_1

    :cond_3
    return-object v0

    :goto_1
    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public static getServingCellInfo(Ljava/util/List;)Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/telephony/CellInfo;",
            ">;)",
            "Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;"
        }
    .end annotation

    new-instance v0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    const-wide/32 v1, 0x7fffffff

    const/4 v3, 0x0

    const v4, 0x7fffffff

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;-><init>(JLjava/lang/String;I)V

    if-nez p0, :cond_0

    return-object v3

    :cond_0
    :try_start_0
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_1

    return-object v3

    :cond_1
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/telephony/CellInfo;

    invoke-virtual {v5}, Landroid/telephony/CellInfo;->isRegistered()Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-static {v5, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->fillPCellInfo(Landroid/telephony/CellInfo;Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;)V

    goto :goto_0

    :catch_0
    move-exception p0

    goto :goto_1

    :cond_3
    :goto_0
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getChannelNumber()I

    move-result p0

    if-ne p0, v4, :cond_4

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getCellId()J

    move-result-wide v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    cmp-long p0, v4, v1

    if-nez p0, :cond_4

    return-object v3

    :cond_4
    return-object v0

    :goto_1
    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-object v3
.end method


# virtual methods
.method public getCdmaDbm()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaDbm:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaDbm:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getCdmaDbmList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaDbm:Ljava/util/List;

    return-object v0
.end method

.method public getCdmaEcio()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaEcio:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaEcio:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getCdmaEcioList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaEcio:Ljava/util/List;

    return-object v0
.end method

.method public getCdmaLevel()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaLevel:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaLevel:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getCdmaLevelList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaLevel:Ljava/util/List;

    return-object v0
.end method

.method public getCellId()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cellId:J

    return-wide v0
.end method

.method public getChannelNumber()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->channelNumber:I

    return v0
.end method

.method public getConnected()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->connected:I

    return v0
.end method

.method public getEvdoSnr()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->evdoSnr:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->evdoSnr:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getEvdoSnrList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->evdoSnr:Ljava/util/List;

    return-object v0
.end method

.method public getGsmBer()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmBer:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmBer:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getGsmBerList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmBer:Ljava/util/List;

    return-object v0
.end method

.method public getGsmLevel()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmLevel:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmLevel:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getGsmLevelList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmLevel:Ljava/util/List;

    return-object v0
.end method

.method public getGsmRssi()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmRssi:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmRssi:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getGsmRssiList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmRssi:Ljava/util/List;

    return-object v0
.end method

.method public getGsmTimingAdvance()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmTimingAdvance:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmTimingAdvance:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getGsmTimingAdvanceList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmTimingAdvance:Ljava/util/List;

    return-object v0
.end method

.method public getHash()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cellId:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "-"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->channelNumber:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->TdscdmaCpid:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->NrPci:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->GSMBsic:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LTEPci:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->WcdmaPsc:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LSw2;->z(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getJsonObject()Lorg/json/JSONObject;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getJsonObject(Z)Lorg/json/JSONObject;

    move-result-object v0

    return-object v0
.end method

.method public getJsonObject(Z)Lorg/json/JSONObject;
    .locals 33

    move-object/from16 v1, p0

    .line 2
    iget-object v0, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    const-wide/32 v2, 0x7fffffff

    if-eqz v0, :cond_2

    const-string v5, "Wcdma"

    invoke-virtual {v0, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 3
    iget-wide v5, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cellId:J

    cmp-long v0, v5, v2

    const-wide/32 v7, 0xffff

    if-nez v0, :cond_0

    const v0, 0x7fffffff

    goto :goto_0

    :cond_0
    const/16 v0, 0x10

    shr-long v9, v5, v0

    and-long/2addr v9, v7

    long-to-int v0, v9

    :goto_0
    int-to-long v9, v0

    iput-wide v9, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRnc:J

    cmp-long v0, v5, v2

    if-nez v0, :cond_1

    const v0, 0x7fffffff

    goto :goto_1

    :cond_1
    and-long/2addr v5, v7

    long-to-int v0, v5

    :goto_1
    int-to-long v5, v0

    .line 4
    iput-wide v5, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaCellId:J

    goto :goto_6

    .line 5
    :cond_2
    iget-object v0, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    if-eqz v0, :cond_5

    const-string v5, "Lte"

    invoke-virtual {v0, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 6
    iget-wide v5, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cellId:J

    cmp-long v0, v5, v2

    if-nez v0, :cond_3

    move-wide v7, v2

    goto :goto_2

    :cond_3
    const/16 v0, 0x8

    shr-long v7, v5, v0

    :goto_2
    iput-wide v7, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteENBId:J

    cmp-long v0, v5, v2

    if-nez v0, :cond_4

    move-wide v5, v2

    goto :goto_3

    :cond_4
    const-wide/16 v7, 0xff

    and-long/2addr v5, v7

    .line 7
    :goto_3
    iput-wide v5, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteSectorId:J

    goto :goto_6

    .line 8
    :cond_5
    iget-object v0, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    if-eqz v0, :cond_8

    const-string v5, "Nr"

    invoke-virtual {v0, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_8

    .line 9
    iget-wide v5, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cellId:J

    cmp-long v0, v5, v2

    if-nez v0, :cond_6

    move-wide v7, v2

    goto :goto_4

    :cond_6
    const/16 v0, 0xe

    shr-long v7, v5, v0

    :goto_4
    iput-wide v7, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrENBId:J

    cmp-long v0, v5, v2

    if-nez v0, :cond_7

    move-wide v5, v2

    goto :goto_5

    :cond_7
    const-wide/16 v7, 0x3fff

    and-long/2addr v5, v7

    .line 10
    :goto_5
    iput-wide v5, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCellId:J

    .line 11
    :cond_8
    :goto_6
    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    .line 12
    iget-object v0, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmRssi:Ljava/util/List;

    invoke-direct {v1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v0

    invoke-static {v0}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v0

    .line 13
    iget-object v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrp:Ljava/util/List;

    invoke-direct {v1, v6}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v6

    invoke-static {v6}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v6

    .line 14
    iget-object v7, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrp:Ljava/util/List;

    invoke-direct {v1, v7}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v7

    invoke-static {v7}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v7

    .line 15
    iget-object v8, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaRsrp:Ljava/util/List;

    invoke-direct {v1, v8}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v8

    invoke-static {v8}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v8

    .line 16
    iget-object v9, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaLevel:Ljava/util/List;

    invoke-direct {v1, v9}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v9

    invoke-static {v9}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v9

    .line 17
    iget-object v10, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmBer:Ljava/util/List;

    invoke-direct {v1, v10}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v10

    invoke-static {v10}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v10

    .line 18
    iget-object v11, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmLevel:Ljava/util/List;

    invoke-direct {v1, v11}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v11

    invoke-static {v11}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v11

    .line 19
    iget-object v12, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmTimingAdvance:Ljava/util/List;

    invoke-direct {v1, v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v12

    invoke-static {v12}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v12

    .line 20
    iget-object v13, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaDbm:Ljava/util/List;

    invoke-direct {v1, v13}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v13

    invoke-static {v13}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v13

    .line 21
    iget-object v14, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaEcio:Ljava/util/List;

    invoke-direct {v1, v14}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v14

    invoke-static {v14}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v14

    .line 22
    iget-object v15, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->evdoSnr:Ljava/util/List;

    invoke-direct {v1, v15}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v15

    invoke-static {v15}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v15

    move-wide/from16 v16, v2

    .line 23
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaLevel:Ljava/util/List;

    invoke-direct {v1, v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v2

    invoke-static {v2}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v2

    .line 24
    iget-object v3, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrp:Ljava/util/List;

    invoke-direct {v1, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v3

    invoke-static {v3}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v3

    .line 25
    iget-object v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrq:Ljava/util/List;

    invoke-direct {v1, v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v4

    invoke-static {v4}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v4

    move-object/from16 v18, v7

    .line 26
    iget-object v7, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssnr:Ljava/util/List;

    invoke-direct {v1, v7}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v7

    invoke-static {v7}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v7

    move-object/from16 v19, v6

    .line 27
    iget-object v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteCqi:Ljava/util/List;

    invoke-direct {v1, v6}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v6

    invoke-static {v6}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v6

    move-object/from16 v20, v6

    .line 28
    iget-object v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssi:Ljava/util/List;

    invoke-direct {v1, v6}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v6

    invoke-static {v6}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v6

    move-object/from16 v21, v6

    .line 29
    iget-object v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteLevel:Ljava/util/List;

    invoke-direct {v1, v6}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v6

    invoke-static {v6}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v6

    move-object/from16 v22, v6

    .line 30
    iget-object v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteTimingAdvance:Ljava/util/List;

    invoke-direct {v1, v6}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v6

    invoke-static {v6}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v6

    move-object/from16 v23, v6

    .line 31
    iget-object v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRscp:Ljava/util/List;

    invoke-direct {v1, v6}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v6

    invoke-static {v6}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v6

    move-object/from16 v24, v6

    .line 32
    iget-object v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsSinr:Ljava/util/List;

    invoke-direct {v1, v6}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v6

    invoke-static {v6}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v6

    move-object/from16 v25, v6

    .line 33
    iget-object v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrq:Ljava/util/List;

    invoke-direct {v1, v6}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v6

    invoke-static {v6}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v6

    move-object/from16 v26, v6

    .line 34
    iget-object v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiSinr:Ljava/util/List;

    invoke-direct {v1, v6}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v6

    invoke-static {v6}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v6

    move-object/from16 v27, v6

    .line 35
    iget-object v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrq:Ljava/util/List;

    invoke-direct {v1, v6}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v6

    invoke-static {v6}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v6

    move-object/from16 v28, v6

    .line 36
    iget-object v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrLevel:Ljava/util/List;

    invoke-direct {v1, v6}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->convertListToSparseIntArray(Ljava/util/List;)Landroid/util/SparseIntArray;

    move-result-object v6

    invoke-static {v6}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v6

    move-object/from16 v30, v6

    move-object/from16 v29, v7

    .line 37
    :try_start_0
    iget-wide v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cellId:J

    cmp-long v31, v6, v16

    if-eqz v31, :cond_9

    const-wide/16 v31, -0x1

    cmp-long v31, v6, v31

    if-eqz v31, :cond_9

    move-object/from16 v31, v4

    .line 38
    const-string v4, "cellId"

    invoke-virtual {v5, v4, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    goto :goto_7

    :catch_0
    move-exception v0

    goto/16 :goto_20

    :cond_9
    move-object/from16 v31, v4

    :goto_7
    if-nez p1, :cond_a

    .line 39
    const-string v4, "vis"

    iget v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->vis:I

    invoke-virtual {v5, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 40
    :cond_a
    const-string v4, "type"

    iget-object v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    invoke-virtual {v5, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 41
    iget-wide v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaCellId:J

    cmp-long v4, v6, v16

    if-eqz v4, :cond_b

    .line 42
    const-string v4, "WcdmaCellId"

    invoke-virtual {v5, v4, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 43
    :cond_b
    iget-wide v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRnc:J

    cmp-long v4, v6, v16

    if-eqz v4, :cond_c

    .line 44
    const-string v4, "WcdmaRnc"

    invoke-virtual {v5, v4, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 45
    :cond_c
    iget-wide v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteSectorId:J

    cmp-long v4, v6, v16

    if-eqz v4, :cond_d

    .line 46
    const-string v4, "LteSectorId"

    invoke-virtual {v5, v4, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 47
    :cond_d
    iget-wide v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteENBId:J

    cmp-long v4, v6, v16

    if-eqz v4, :cond_e

    .line 48
    const-string v4, "LteENBId"

    invoke-virtual {v5, v4, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 49
    :cond_e
    iget-wide v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrENBId:J

    cmp-long v4, v6, v16

    if-eqz v4, :cond_f

    .line 50
    const-string v4, "NrENBId"

    invoke-virtual {v5, v4, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 51
    :cond_f
    iget-wide v6, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCellId:J

    cmp-long v4, v6, v16

    if-eqz v4, :cond_10

    .line 52
    const-string v4, "NrCellId"

    invoke-virtual {v5, v4, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 53
    :cond_10
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->connected:I

    if-eqz v4, :cond_11

    .line 54
    const-string v6, "connected"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 55
    :cond_11
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->GSMBsic:I

    const v6, 0x7fffffff

    if-eq v4, v6, :cond_12

    .line 56
    const-string v6, "GsmBsic"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 57
    :cond_12
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LTEPci:I

    const v6, 0x7fffffff

    if-eq v4, v6, :cond_13

    .line 58
    const-string v6, "LtePci"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 59
    :cond_13
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->CdmaNetworkId:I

    const v6, 0x7fffffff

    if-eq v4, v6, :cond_14

    .line 60
    const-string v6, "CdmaNetworkId"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 61
    :cond_14
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->CdmaSystemId:I

    const v6, 0x7fffffff

    if-eq v4, v6, :cond_15

    .line 62
    const-string v6, "CdmaSystemId"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 63
    :cond_15
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->WcdmaPsc:I

    const v6, 0x7fffffff

    if-eq v4, v6, :cond_16

    .line 64
    const-string v6, "WcdmaPsc"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 65
    :cond_16
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->TdscdmaCpid:I

    const v6, 0x7fffffff

    if-eq v4, v6, :cond_17

    .line 66
    const-string v6, "TdscdmaCpid"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 67
    :cond_17
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->channelNumber:I

    const v6, 0x7fffffff

    if-eq v4, v6, :cond_18

    .line 68
    const-string v6, "chNum"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 69
    :cond_18
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCC:I

    const v6, 0x7fffffff

    if-eq v4, v6, :cond_19

    .line 70
    const-string v6, "MCC"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 71
    :cond_19
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNC:I

    const v6, 0x7fffffff

    if-eq v4, v6, :cond_1a

    .line 72
    const-string v6, "MNC"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 73
    :cond_1a
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LAC:I

    const v6, 0x7fffffff

    if-eq v4, v6, :cond_1b

    .line 74
    const-string v6, "LAC"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 75
    :cond_1b
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->TAC:I

    const v6, 0x7fffffff

    if-eq v4, v6, :cond_1c

    .line 76
    const-string v6, "TAC"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 77
    :cond_1c
    iget-object v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCCStr:Ljava/lang/String;

    if-eqz v4, :cond_1d

    .line 78
    const-string v6, "MCCStr"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 79
    :cond_1d
    iget-object v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNCStr:Ljava/lang/String;

    if-eqz v4, :cond_1e

    .line 80
    const-string v6, "MNCStr"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 81
    :cond_1e
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->NrPci:I

    const v6, 0x7fffffff

    if-eq v4, v6, :cond_1f

    .line 82
    const-string v6, "NrPci"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 83
    :cond_1f
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->primaryServingConn:I

    if-eqz v4, :cond_20

    .line 84
    const-string v6, "primaryServingConn"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 85
    :cond_20
    iget v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->secondaryServingConn:I

    if-eqz v4, :cond_21

    .line 86
    const-string v6, "secondaryServingConn"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 87
    :cond_21
    invoke-virtual {v0}, Lorg/json/JSONObject;->length()I

    move-result v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-lez v4, :cond_23

    .line 88
    const-string v4, "GsmRssi"

    if-eqz p1, :cond_22

    .line 89
    :try_start_1
    iget-object v0, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmRssi:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v5, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_8

    .line 90
    :cond_22
    invoke-virtual {v5, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 91
    :cond_23
    :goto_8
    invoke-virtual {v8}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-lez v0, :cond_25

    .line 92
    const-string v0, "TdscdmaRsrp"

    if-eqz p1, :cond_24

    .line 93
    :try_start_2
    iget-object v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaRsrp:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v5, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_9

    .line 94
    :cond_24
    invoke-virtual {v5, v0, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 95
    :cond_25
    :goto_9
    invoke-virtual {v9}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    if-lez v0, :cond_27

    .line 96
    const-string v0, "TdscdmaLevel"

    if-eqz p1, :cond_26

    .line 97
    :try_start_3
    iget-object v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaLevel:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v5, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_a

    .line 98
    :cond_26
    invoke-virtual {v5, v0, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 99
    :cond_27
    :goto_a
    invoke-virtual {v10}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    if-lez v0, :cond_29

    .line 100
    const-string v0, "GsmBer"

    if-eqz p1, :cond_28

    .line 101
    :try_start_4
    iget-object v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmBer:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v5, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_b

    .line 102
    :cond_28
    invoke-virtual {v5, v0, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 103
    :cond_29
    :goto_b
    invoke-virtual {v11}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    if-lez v0, :cond_2b

    .line 104
    const-string v0, "GsmLevel"

    if-eqz p1, :cond_2a

    .line 105
    :try_start_5
    iget-object v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmLevel:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v5, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_c

    .line 106
    :cond_2a
    invoke-virtual {v5, v0, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 107
    :cond_2b
    :goto_c
    invoke-virtual {v12}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    if-lez v0, :cond_2d

    .line 108
    const-string v0, "GsmTimingAdvance"

    if-eqz p1, :cond_2c

    .line 109
    :try_start_6
    iget-object v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmTimingAdvance:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v5, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_d

    .line 110
    :cond_2c
    invoke-virtual {v5, v0, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 111
    :cond_2d
    :goto_d
    invoke-virtual {v13}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    if-lez v0, :cond_2f

    .line 112
    const-string v0, "CdmaDbm"

    if-eqz p1, :cond_2e

    .line 113
    :try_start_7
    iget-object v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaDbm:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v5, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_e

    .line 114
    :cond_2e
    invoke-virtual {v5, v0, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 115
    :cond_2f
    :goto_e
    invoke-virtual {v14}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    if-lez v0, :cond_31

    .line 116
    const-string v0, "CdmaEcio"

    if-eqz p1, :cond_30

    .line 117
    :try_start_8
    iget-object v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaEcio:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v5, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_f

    .line 118
    :cond_30
    invoke-virtual {v5, v0, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 119
    :cond_31
    :goto_f
    invoke-virtual {v15}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0

    if-lez v0, :cond_33

    .line 120
    const-string v0, "EvdoSnr"

    if-eqz p1, :cond_32

    .line 121
    :try_start_9
    iget-object v4, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->evdoSnr:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v5, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_10

    .line 122
    :cond_32
    invoke-virtual {v5, v0, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 123
    :cond_33
    :goto_10
    invoke-virtual {v2}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0

    if-lez v0, :cond_35

    .line 124
    const-string v0, "CdmaLevel"

    if-eqz p1, :cond_34

    .line 125
    :try_start_a
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaLevel:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v4

    add-int/lit8 v4, v4, -0x1

    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_11

    .line 126
    :cond_34
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 127
    :cond_35
    :goto_11
    invoke-virtual {v3}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_0

    if-lez v0, :cond_37

    .line 128
    const-string v0, "LteRsrp"

    if-eqz p1, :cond_36

    .line 129
    :try_start_b
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrp:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_12

    .line 130
    :cond_36
    invoke-virtual {v5, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 131
    :cond_37
    :goto_12
    invoke-virtual/range {v31 .. v31}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_0

    if-lez v0, :cond_39

    .line 132
    const-string v0, "LteRsrq"

    if-eqz p1, :cond_38

    .line 133
    :try_start_c
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrq:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_13

    :cond_38
    move-object/from16 v2, v31

    .line 134
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 135
    :cond_39
    :goto_13
    invoke-virtual/range {v29 .. v29}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_0

    if-lez v0, :cond_3b

    .line 136
    const-string v0, "LteRssnr"

    if-eqz p1, :cond_3a

    .line 137
    :try_start_d
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssnr:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_14

    :cond_3a
    move-object/from16 v2, v29

    .line 138
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 139
    :cond_3b
    :goto_14
    invoke-virtual/range {v20 .. v20}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_0

    if-lez v0, :cond_3d

    .line 140
    const-string v0, "LteCqi"

    if-eqz p1, :cond_3c

    .line 141
    :try_start_e
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteCqi:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_15

    :cond_3c
    move-object/from16 v2, v20

    .line 142
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 143
    :cond_3d
    :goto_15
    invoke-virtual/range {v21 .. v21}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_0

    if-lez v0, :cond_3f

    .line 144
    const-string v0, "LteRssi"

    if-eqz p1, :cond_3e

    .line 145
    :try_start_f
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssi:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_16

    :cond_3e
    move-object/from16 v2, v21

    .line 146
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 147
    :cond_3f
    :goto_16
    invoke-virtual/range {v22 .. v22}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_0

    if-lez v0, :cond_41

    .line 148
    const-string v0, "LteLevel"

    if-eqz p1, :cond_40

    .line 149
    :try_start_10
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteLevel:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_17

    :cond_40
    move-object/from16 v2, v22

    .line 150
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 151
    :cond_41
    :goto_17
    invoke-virtual/range {v23 .. v23}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_0

    if-lez v0, :cond_43

    .line 152
    const-string v0, "LteTimingAdvance"

    if-eqz p1, :cond_42

    .line 153
    :try_start_11
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteTimingAdvance:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_18

    :cond_42
    move-object/from16 v2, v23

    .line 154
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 155
    :cond_43
    :goto_18
    invoke-virtual/range {v24 .. v24}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_0

    if-lez v0, :cond_45

    .line 156
    const-string v0, "WcdmaRscp"

    if-eqz p1, :cond_44

    .line 157
    :try_start_12
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRscp:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_19

    :cond_44
    move-object/from16 v2, v24

    .line 158
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 159
    :cond_45
    :goto_19
    invoke-virtual/range {v25 .. v25}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_0

    if-lez v0, :cond_47

    .line 160
    const-string v0, "NrSsSinr"

    if-eqz p1, :cond_46

    .line 161
    :try_start_13
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsSinr:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1a

    :cond_46
    move-object/from16 v2, v25

    .line 162
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 163
    :cond_47
    :goto_1a
    invoke-virtual/range {v26 .. v26}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_0

    if-lez v0, :cond_49

    .line 164
    const-string v0, "NrSsRsrq"

    if-eqz p1, :cond_48

    .line 165
    :try_start_14
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrq:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1b

    :cond_48
    move-object/from16 v2, v26

    .line 166
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 167
    :cond_49
    :goto_1b
    invoke-virtual/range {v27 .. v27}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_0

    if-lez v0, :cond_4b

    .line 168
    const-string v0, "NrCsiSinr"

    if-eqz p1, :cond_4a

    .line 169
    :try_start_15
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiSinr:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1c

    :cond_4a
    move-object/from16 v2, v27

    .line 170
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 171
    :cond_4b
    :goto_1c
    invoke-virtual/range {v28 .. v28}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_0

    if-lez v0, :cond_4d

    .line 172
    const-string v0, "NrCsiRsrq"

    if-eqz p1, :cond_4c

    .line 173
    :try_start_16
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrq:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1d

    :cond_4c
    move-object/from16 v2, v28

    .line 174
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 175
    :cond_4d
    :goto_1d
    invoke-virtual/range {v30 .. v30}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_0

    if-lez v0, :cond_4f

    .line 176
    const-string v0, "NrLevel"

    if-eqz p1, :cond_4e

    .line 177
    :try_start_17
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrLevel:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1e

    :cond_4e
    move-object/from16 v2, v30

    .line 178
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 179
    :cond_4f
    :goto_1e
    invoke-virtual/range {v19 .. v19}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_0

    if-lez v0, :cond_51

    .line 180
    const-string v0, "NrCsiRsrp"

    if-eqz p1, :cond_50

    .line 181
    :try_start_18
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrp:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1f

    :cond_50
    move-object/from16 v2, v19

    .line 182
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 183
    :cond_51
    :goto_1f
    invoke-virtual/range {v18 .. v18}, Lorg/json/JSONObject;->length()I

    move-result v0
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_0

    if-lez v0, :cond_53

    .line 184
    const-string v0, "NrSsRsrp"

    if-eqz p1, :cond_52

    .line 185
    :try_start_19
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrp:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-object v5

    :cond_52
    move-object/from16 v2, v18

    .line 186
    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_0

    :cond_53
    return-object v5

    .line 187
    :goto_20
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-object v5
.end method

.method public getLAC()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LAC:I

    return v0
.end method

.method public getLteCqi()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteCqi:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteCqi:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getLteCqiList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteCqi:Ljava/util/List;

    return-object v0
.end method

.method public getLteLevel()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteLevel:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteLevel:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getLteLevelList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteLevel:Ljava/util/List;

    return-object v0
.end method

.method public getLteRsrp()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrp:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrp:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getLteRsrpList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrp:Ljava/util/List;

    return-object v0
.end method

.method public getLteRsrq()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrq:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrq:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getLteRsrqList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrq:Ljava/util/List;

    return-object v0
.end method

.method public getLteRssi()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssi:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssi:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getLteRssiList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssi:Ljava/util/List;

    return-object v0
.end method

.method public getLteRssnr()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssnr:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssnr:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getLteRssnrList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssnr:Ljava/util/List;

    return-object v0
.end method

.method public getLteTimingAdvance()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteTimingAdvance:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteTimingAdvance:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getLteTimingAdvanceList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteTimingAdvance:Ljava/util/List;

    return-object v0
.end method

.method public getMCC()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCC:I

    return v0
.end method

.method public getMCCStr()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCCStr:Ljava/lang/String;

    return-object v0
.end method

.method public getMNC()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNC:I

    return v0
.end method

.method public getMNCStr()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNCStr:Ljava/lang/String;

    return-object v0
.end method

.method public getNrCsiRsrp()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrp:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrp:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getNrCsiRsrpList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrp:Ljava/util/List;

    return-object v0
.end method

.method public getNrCsiRsrq()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrq:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrq:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getNrCsiRsrqList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrq:Ljava/util/List;

    return-object v0
.end method

.method public getNrCsiSinr()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiSinr:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiSinr:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getNrCsiSinrList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiSinr:Ljava/util/List;

    return-object v0
.end method

.method public getNrLevel()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrLevel:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrLevel:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getNrLevelList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrLevel:Ljava/util/List;

    return-object v0
.end method

.method public getNrSsRsrp()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrp:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrp:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getNrSsRsrpList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrp:Ljava/util/List;

    return-object v0
.end method

.method public getNrSsRsrq()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrq:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrq:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getNrSsRsrqList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrq:Ljava/util/List;

    return-object v0
.end method

.method public getNrSsSinr()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsSinr:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsSinr:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getNrSsSinrList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsSinr:Ljava/util/List;

    return-object v0
.end method

.method public getPCI()Ljava/lang/Integer;
    .locals 2

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LTEPci:I

    const v1, 0x7fffffff

    if-eq v0, v1, :cond_0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :cond_0
    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->NrPci:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public getTAC()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->TAC:I

    return v0
.end method

.method public getTdscdmaLevel()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaLevel:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaLevel:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getTdscdmaLevelList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaLevel:Ljava/util/List;

    return-object v0
.end method

.method public getTdscdmaRsrp()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaRsrp:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaRsrp:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getTdscdmaRsrpList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaRsrp:Ljava/util/List;

    return-object v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    return-object v0
.end method

.method public getWcdmaRscp()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRscp:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRscp:Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getWcdmaRscpList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRscp:Ljava/util/List;

    return-object v0
.end method

.method public incrementConnected()V
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->connected:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->connected:I

    return-void
.end method

.method public incrementPrimaryServingConn()V
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->primaryServingConn:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->primaryServingConn:I

    return-void
.end method

.method public incrementSecondaryServingConn()V
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->secondaryServingConn:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->secondaryServingConn:I

    return-void
.end method

.method public incrementVis()V
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->vis:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->vis:I

    return-void
.end method

.method public isEqual(Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;)Z
    .locals 1

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getHash()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getHash()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result p1

    return p1
.end method

.method public isValid()Z
    .locals 4

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cellId:J

    const-wide/32 v2, 0x7fffffff

    cmp-long v0, v0, v2

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    const-string v2, "Gsm"

    invoke-virtual {v0, v2}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v0

    const v2, 0x7fffffff

    if-eqz v0, :cond_2

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->GSMBsic:I

    if-ne v0, v2, :cond_1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->CdmaNetworkId:I

    if-ne v0, v2, :cond_1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->CdmaSystemId:I

    if-eq v0, v2, :cond_2

    :cond_1
    return v1

    :cond_2
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    const-string v3, "Wcdma"

    invoke-virtual {v0, v3}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->WcdmaPsc:I

    if-eq v0, v2, :cond_3

    return v1

    :cond_3
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    const-string v3, "Tdscdma"

    invoke-virtual {v0, v3}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_4

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->TdscdmaCpid:I

    if-eq v0, v2, :cond_4

    return v1

    :cond_4
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    const-string v3, "Lte"

    invoke-virtual {v0, v3}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_5

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LTEPci:I

    if-eq v0, v2, :cond_5

    return v1

    :cond_5
    const/4 v0, 0x0

    return v0
.end method

.method public putCdmaDbm(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaDbm:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putCdmaEcio(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaEcio:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putCdmaLevel(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cdmaLevel:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putEvdoSnr(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->evdoSnr:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putGsmBer(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmBer:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putGsmLevel(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmLevel:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putGsmRssi(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmRssi:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putGsmTimingAdvance(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmTimingAdvance:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putLteCqi(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteCqi:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putLteLevel(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteLevel:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putLteRsrp(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrp:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putLteRsrq(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRsrq:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putLteRssi(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssi:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putLteRssnr(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteRssnr:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putLteTimingAdvance(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->lteTimingAdvance:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putNrCsiRsrp(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrp:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putNrCsiRsrq(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiRsrq:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putNrCsiSinr(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrCsiSinr:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putNrLevel(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrLevel:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putNrSsRsrp(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrp:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putNrSsRsrq(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsRsrq:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putNrSsSinr(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->nrSsSinr:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putTdscdmaLevel(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaLevel:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putTdscdmaRsrp(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->tdscdmaRsrp:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public putWcdmaRscp(I)V
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->wcdmaRscp:Ljava/util/List;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public setCdmaNetworkId(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->CdmaNetworkId:I

    return-void
.end method

.method public setCdmaSystemId(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->CdmaSystemId:I

    return-void
.end method

.method public setCellId(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cellId:J

    return-void
.end method

.method public setChannelNumber(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->channelNumber:I

    return-void
.end method

.method public setGSMBsic(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->GSMBsic:I

    return-void
.end method

.method public setLAC(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LAC:I

    return-void
.end method

.method public setLTEPci(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LTEPci:I

    return-void
.end method

.method public setMCC(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCC:I

    return-void
.end method

.method public setMCCStr(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCCStr:Ljava/lang/String;

    return-void
.end method

.method public setMNC(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNC:I

    return-void
.end method

.method public setMNCStr(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNCStr:Ljava/lang/String;

    return-void
.end method

.method public setNrPci(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->NrPci:I

    return-void
.end method

.method public setTAC(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->TAC:I

    return-void
.end method

.method public setTdscdmaCpid(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->TdscdmaCpid:I

    return-void
.end method

.method public setType(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    return-void
.end method

.method public setWcdmaPsc(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->WcdmaPsc:I

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "PCellInfo{vis="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->vis:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", cellId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->cellId:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", channelNumber="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->channelNumber:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", type=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->type:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', GsmRssi="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->gsmRssi:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", MCC="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MCC:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", MNC="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->MNC:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", LAC="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->LAC:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", TAC="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->TAC:I

    const/16 v2, 0x7d

    invoke-static {v0, v1, v2}, Lvk;->o(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
