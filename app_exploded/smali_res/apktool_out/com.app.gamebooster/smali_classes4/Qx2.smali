.class public final LQx2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPw2;


# instance fields
.field public final synthetic a:I

.field public b:Landroid/location/Location;

.field public c:Ljava/lang/Object;

.field public d:Landroid/os/HandlerThread;

.field public volatile e:J

.field public f:Ljava/util/HashMap;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LQx2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 2

    iput p2, p0, LQx2;->a:I

    packed-switch p2, :pswitch_data_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p2, 0x0

    .line 3
    iput-object p2, p0, LQx2;->b:Landroid/location/Location;

    const-wide/16 v0, -0x1

    .line 4
    iput-wide v0, p0, LQx2;->e:J

    .line 5
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    iput-object p2, p0, LQx2;->f:Ljava/util/HashMap;

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LQx2;->c:Ljava/lang/Object;

    .line 7
    new-instance p1, LTi0;

    invoke-direct {p1}, LTi0;-><init>()V

    .line 8
    invoke-virtual {p0}, LQx2;->d()V

    return-void

    .line 9
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p2, 0x0

    .line 10
    iput-object p2, p0, LQx2;->b:Landroid/location/Location;

    const-wide/16 v0, -0x1

    .line 11
    iput-wide v0, p0, LQx2;->e:J

    .line 12
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    iput-object p2, p0, LQx2;->f:Ljava/util/HashMap;

    .line 13
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    invoke-virtual {p0}, LQx2;->d()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public static b(LQx2;Lwz2;Lcom/speedchecker/android/sdk/Models/Passive/PState;)V
    .locals 10

    .line 4
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    iput-object v0, p1, Lwz2;->a:Lorg/json/JSONObject;

    .line 5
    iget-object v0, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellInfoList:Ljava/util/List;

    if-eqz v0, :cond_34

    .line 6
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto/16 :goto_d

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    move v2, v1

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_32

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/telephony/CellInfo;

    .line 8
    new-instance v4, Lyz2;

    invoke-direct {v4}, Lyz2;-><init>()V

    .line 9
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1c

    if-lt v5, v6, :cond_4

    .line 10
    invoke-static {v3}, Li72;->d(Landroid/telephony/CellInfo;)I

    move-result v6

    const/4 v7, 0x1

    if-ne v6, v7, :cond_2

    move v6, v7

    goto :goto_1

    :cond_2
    move v6, v1

    :goto_1
    iput-boolean v6, v4, Lyz2;->J:Z

    .line 11
    invoke-static {v3}, Li72;->d(Landroid/telephony/CellInfo;)I

    move-result v6

    const/4 v8, 0x2

    if-ne v6, v8, :cond_3

    goto :goto_2

    :cond_3
    move v7, v1

    :goto_2
    iput-boolean v7, v4, Lyz2;->K:Z

    .line 12
    :cond_4
    invoke-virtual {v3}, Landroid/telephony/CellInfo;->isRegistered()Z

    move-result v6

    iput-boolean v6, v4, Lyz2;->L:Z

    .line 13
    instance-of v6, v3, Landroid/telephony/CellInfoGsm;

    const/16 v7, 0x1d

    if-eqz v6, :cond_9

    .line 14
    move-object v6, v3

    check-cast v6, Landroid/telephony/CellInfoGsm;

    invoke-virtual {v6}, Landroid/telephony/CellInfoGsm;->getCellIdentity()Landroid/telephony/CellIdentityGsm;

    move-result-object v6

    .line 15
    invoke-virtual {v6}, Landroid/telephony/CellIdentityGsm;->getArfcn()I

    move-result v8

    iput v8, v4, Lyz2;->b:I

    .line 16
    invoke-virtual {v6}, Landroid/telephony/CellIdentityGsm;->getBsic()I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iput-object v8, v4, Lyz2;->M:Ljava/lang/Integer;

    .line 17
    check-cast v3, Landroid/telephony/CellInfoGsm;

    invoke-virtual {v3}, Landroid/telephony/CellInfoGsm;->getCellSignalStrength()Landroid/telephony/CellSignalStrengthGsm;

    move-result-object v3

    .line 18
    invoke-virtual {v6}, Landroid/telephony/CellIdentityGsm;->getLac()I

    move-result v8

    iput v8, v4, Lyz2;->f:I

    .line 19
    invoke-virtual {v6}, Landroid/telephony/CellIdentityGsm;->getMcc()I

    move-result v8

    iput v8, v4, Lyz2;->d:I

    .line 20
    invoke-virtual {v6}, Landroid/telephony/CellIdentityGsm;->getMnc()I

    move-result v8

    iput v8, v4, Lyz2;->e:I

    .line 21
    const-string v8, "Gsm"

    iput-object v8, v4, Lyz2;->l:Ljava/lang/String;

    .line 22
    invoke-virtual {v6}, Landroid/telephony/CellIdentityGsm;->getCid()I

    move-result v6

    int-to-long v8, v6

    iput-wide v8, v4, Lyz2;->c:J

    .line 23
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthGsm;->getDbm()I

    move-result v6

    invoke-static {v6}, LNt2;->c(I)Ljava/lang/Integer;

    move-result-object v6

    if-eqz v6, :cond_5

    .line 24
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthGsm;->getDbm()I

    move-result v6

    iput v6, v4, Lyz2;->a:I

    goto :goto_3

    .line 25
    :cond_5
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthGsm;->getAsuLevel()I

    move-result v6

    invoke-static {v6}, LNt2;->a(I)Ljava/lang/Integer;

    move-result-object v6

    if-eqz v6, :cond_6

    .line 26
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthGsm;->getAsuLevel()I

    move-result v6

    invoke-static {v6}, LNt2;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    iput v6, v4, Lyz2;->a:I

    :cond_6
    :goto_3
    if-lt v5, v7, :cond_7

    .line 27
    invoke-static {v3}, LOX0;->d(Landroid/telephony/CellSignalStrengthGsm;)I

    move-result v5

    invoke-static {v5}, LNt2;->b(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_7

    .line 28
    invoke-static {v3}, LOX0;->d(Landroid/telephony/CellSignalStrengthGsm;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->o:Ljava/lang/Integer;

    .line 29
    :cond_7
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthGsm;->getLevel()I

    move-result v5

    invoke-static {v5}, LNt2;->d(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_8

    .line 30
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthGsm;->getLevel()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->p:Ljava/lang/Integer;

    .line 31
    :cond_8
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthGsm;->getTimingAdvance()I

    move-result v5

    invoke-static {v5}, LNt2;->e(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_27

    .line 32
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthGsm;->getTimingAdvance()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v4, Lyz2;->q:Ljava/lang/Integer;

    goto/16 :goto_b

    .line 33
    :cond_9
    instance-of v6, v3, Landroid/telephony/CellInfoLte;

    if-eqz v6, :cond_11

    .line 34
    move-object v6, v3

    check-cast v6, Landroid/telephony/CellInfoLte;

    invoke-virtual {v6}, Landroid/telephony/CellInfoLte;->getCellIdentity()Landroid/telephony/CellIdentityLte;

    move-result-object v6

    .line 35
    invoke-virtual {v6}, Landroid/telephony/CellIdentityLte;->getEarfcn()I

    move-result v8

    iput v8, v4, Lyz2;->b:I

    .line 36
    check-cast v3, Landroid/telephony/CellInfoLte;

    invoke-virtual {v3}, Landroid/telephony/CellInfoLte;->getCellSignalStrength()Landroid/telephony/CellSignalStrengthLte;

    move-result-object v3

    .line 37
    invoke-virtual {v6}, Landroid/telephony/CellIdentityLte;->getTac()I

    move-result v8

    iput v8, v4, Lyz2;->g:I

    .line 38
    invoke-virtual {v6}, Landroid/telephony/CellIdentityLte;->getMcc()I

    move-result v8

    iput v8, v4, Lyz2;->d:I

    .line 39
    invoke-virtual {v6}, Landroid/telephony/CellIdentityLte;->getMnc()I

    move-result v8

    iput v8, v4, Lyz2;->e:I

    .line 40
    const-string v8, "Lte"

    iput-object v8, v4, Lyz2;->l:Ljava/lang/String;

    .line 41
    invoke-virtual {v6}, Landroid/telephony/CellIdentityLte;->getCi()I

    move-result v8

    int-to-long v8, v8

    iput-wide v8, v4, Lyz2;->c:J

    .line 42
    invoke-virtual {v6}, Landroid/telephony/CellIdentityLte;->getPci()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    iput-object v6, v4, Lyz2;->N:Ljava/lang/Integer;

    .line 43
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthLte;->getRsrp()I

    move-result v6

    invoke-static {v6}, LVt2;->b(I)Ljava/lang/Integer;

    move-result-object v6

    if-eqz v6, :cond_a

    .line 44
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthLte;->getRsrp()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    iput-object v6, v4, Lyz2;->v:Ljava/lang/Integer;

    goto :goto_4

    .line 45
    :cond_a
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthLte;->getAsuLevel()I

    move-result v6

    invoke-static {v6}, LVt2;->a(I)Ljava/lang/Integer;

    move-result-object v6

    if-eqz v6, :cond_b

    .line 46
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthLte;->getAsuLevel()I

    move-result v6

    invoke-static {v6}, LVt2;->a(I)Ljava/lang/Integer;

    move-result-object v6

    iput-object v6, v4, Lyz2;->v:Ljava/lang/Integer;

    .line 47
    :cond_b
    :goto_4
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthLte;->getRsrq()I

    move-result v6

    invoke-static {v6}, LVt2;->d(I)Ljava/lang/Integer;

    move-result-object v6

    if-eqz v6, :cond_c

    .line 48
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthLte;->getRsrq()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    iput-object v6, v4, Lyz2;->w:Ljava/lang/Integer;

    .line 49
    :cond_c
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthLte;->getRssnr()I

    move-result v6

    div-int/lit8 v6, v6, 0xa

    invoke-static {v6}, LVt2;->f(I)Ljava/lang/Integer;

    move-result-object v6

    if-eqz v6, :cond_d

    .line 50
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthLte;->getRssnr()I

    move-result v6

    div-int/lit8 v6, v6, 0xa

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    iput-object v6, v4, Lyz2;->x:Ljava/lang/Integer;

    .line 51
    :cond_d
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthLte;->getCqi()I

    move-result v6

    invoke-static {v6}, LVt2;->g(I)Ljava/lang/Integer;

    move-result-object v6

    if-eqz v6, :cond_e

    .line 52
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthLte;->getCqi()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    iput-object v6, v4, Lyz2;->y:Ljava/lang/Integer;

    :cond_e
    if-lt v5, v7, :cond_f

    .line 53
    invoke-static {v3}, LOX0;->e(Landroid/telephony/CellSignalStrengthLte;)I

    move-result v5

    invoke-static {v5}, LVt2;->e(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_f

    .line 54
    invoke-static {v3}, LOX0;->e(Landroid/telephony/CellSignalStrengthLte;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->z:Ljava/lang/Integer;

    .line 55
    :cond_f
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthLte;->getLevel()I

    move-result v5

    invoke-static {v5}, LVt2;->h(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_10

    .line 56
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthLte;->getLevel()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->A:Ljava/lang/Integer;

    .line 57
    :cond_10
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthLte;->getTimingAdvance()I

    move-result v5

    invoke-static {v5}, LVt2;->j(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_27

    .line 58
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthLte;->getTimingAdvance()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v4, Lyz2;->B:Ljava/lang/Integer;

    goto/16 :goto_b

    .line 59
    :cond_11
    instance-of v6, v3, Landroid/telephony/CellInfoWcdma;

    if-eqz v6, :cond_13

    .line 60
    move-object v5, v3

    check-cast v5, Landroid/telephony/CellInfoWcdma;

    invoke-virtual {v5}, Landroid/telephony/CellInfoWcdma;->getCellIdentity()Landroid/telephony/CellIdentityWcdma;

    move-result-object v5

    .line 61
    invoke-virtual {v5}, Landroid/telephony/CellIdentityWcdma;->getUarfcn()I

    move-result v6

    iput v6, v4, Lyz2;->b:I

    .line 62
    check-cast v3, Landroid/telephony/CellInfoWcdma;

    invoke-virtual {v3}, Landroid/telephony/CellInfoWcdma;->getCellSignalStrength()Landroid/telephony/CellSignalStrengthWcdma;

    move-result-object v3

    .line 63
    invoke-virtual {v5}, Landroid/telephony/CellIdentityWcdma;->getLac()I

    move-result v6

    iput v6, v4, Lyz2;->f:I

    .line 64
    invoke-virtual {v5}, Landroid/telephony/CellIdentityWcdma;->getMcc()I

    move-result v6

    iput v6, v4, Lyz2;->d:I

    .line 65
    invoke-virtual {v5}, Landroid/telephony/CellIdentityWcdma;->getMnc()I

    move-result v6

    iput v6, v4, Lyz2;->e:I

    .line 66
    const-string v6, "Wcdma"

    iput-object v6, v4, Lyz2;->l:Ljava/lang/String;

    .line 67
    invoke-virtual {v5}, Landroid/telephony/CellIdentityWcdma;->getCid()I

    move-result v6

    int-to-long v6, v6

    iput-wide v6, v4, Lyz2;->c:J

    .line 68
    invoke-virtual {v5}, Landroid/telephony/CellIdentityWcdma;->getPsc()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->Q:Ljava/lang/Integer;

    .line 69
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthWcdma;->getDbm()I

    move-result v5

    invoke-static {v5}, LKu2;->b(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_12

    .line 70
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthWcdma;->getDbm()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v4, Lyz2;->C:Ljava/lang/Integer;

    goto/16 :goto_b

    .line 71
    :cond_12
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthWcdma;->getAsuLevel()I

    move-result v5

    invoke-static {v5}, LKu2;->a(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_27

    .line 72
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthWcdma;->getAsuLevel()I

    move-result v3

    invoke-static {v3}, LKu2;->a(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v4, Lyz2;->C:Ljava/lang/Integer;

    goto/16 :goto_b

    .line 73
    :cond_13
    instance-of v6, v3, Landroid/telephony/CellInfoCdma;

    if-eqz v6, :cond_1a

    .line 74
    move-object v5, v3

    check-cast v5, Landroid/telephony/CellInfoCdma;

    invoke-virtual {v5}, Landroid/telephony/CellInfoCdma;->getCellIdentity()Landroid/telephony/CellIdentityCdma;

    move-result-object v5

    .line 75
    const-string v6, "Cdma"

    iput-object v6, v4, Lyz2;->l:Ljava/lang/String;

    .line 76
    check-cast v3, Landroid/telephony/CellInfoCdma;

    invoke-virtual {v3}, Landroid/telephony/CellInfoCdma;->getCellSignalStrength()Landroid/telephony/CellSignalStrengthCdma;

    move-result-object v3

    .line 77
    invoke-virtual {v5}, Landroid/telephony/CellIdentityCdma;->getBasestationId()I

    move-result v6

    int-to-long v6, v6

    iput-wide v6, v4, Lyz2;->c:J

    .line 78
    invoke-virtual {v5}, Landroid/telephony/CellIdentityCdma;->getNetworkId()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    iput-object v6, v4, Lyz2;->O:Ljava/lang/Integer;

    .line 79
    invoke-virtual {v5}, Landroid/telephony/CellIdentityCdma;->getSystemId()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->P:Ljava/lang/Integer;

    .line 80
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthCdma;->getCdmaDbm()I

    move-result v5

    invoke-static {v5}, Lvt2;->a(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_14

    .line 81
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthCdma;->getCdmaDbm()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->r:Ljava/lang/Integer;

    goto :goto_5

    .line 82
    :cond_14
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoDbm()I

    move-result v5

    invoke-static {v5}, Lvt2;->a(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_15

    .line 83
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoDbm()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->r:Ljava/lang/Integer;

    goto :goto_5

    .line 84
    :cond_15
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthCdma;->getDbm()I

    move-result v5

    invoke-static {v5}, Lvt2;->a(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_16

    .line 85
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoDbm()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->r:Ljava/lang/Integer;

    .line 86
    :cond_16
    :goto_5
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthCdma;->getCdmaEcio()I

    move-result v5

    invoke-static {v5}, Lvt2;->c(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_17

    .line 87
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthCdma;->getCdmaEcio()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->s:Ljava/lang/Integer;

    goto :goto_6

    .line 88
    :cond_17
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoEcio()I

    move-result v5

    invoke-static {v5}, Lvt2;->c(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_18

    .line 89
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoEcio()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->s:Ljava/lang/Integer;

    .line 90
    :cond_18
    :goto_6
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoSnr()I

    move-result v5

    invoke-static {v5}, Lvt2;->d(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_19

    .line 91
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoSnr()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->t:Ljava/lang/Integer;

    .line 92
    :cond_19
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthCdma;->getLevel()I

    move-result v5

    invoke-static {v5}, Lvt2;->b(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_27

    .line 93
    invoke-virtual {v3}, Landroid/telephony/CellSignalStrengthCdma;->getLevel()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v4, Lyz2;->u:Ljava/lang/Integer;

    goto/16 :goto_b

    :cond_1a
    if-lt v5, v7, :cond_24

    .line 94
    invoke-static {v3}, LOj1;->v(Landroid/telephony/CellInfo;)Z

    move-result v6

    if-eqz v6, :cond_24

    .line 95
    invoke-static {v3}, LOj1;->i(Landroid/telephony/CellInfo;)Landroid/telephony/CellInfoNr;

    move-result-object v5

    invoke-static {v5}, LOj1;->g(Landroid/telephony/CellInfoNr;)Landroid/telephony/CellIdentity;

    move-result-object v5

    .line 96
    invoke-static {v5}, LOj1;->x(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_27

    .line 97
    invoke-static {v5}, LOj1;->h(Ljava/lang/Object;)Landroid/telephony/CellIdentityNr;

    move-result-object v6

    invoke-static {v6}, LOj1;->a(Landroid/telephony/CellIdentityNr;)I

    move-result v6

    iput v6, v4, Lyz2;->b:I

    .line 98
    invoke-static {v5}, LOj1;->h(Ljava/lang/Object;)Landroid/telephony/CellIdentityNr;

    move-result-object v6

    invoke-static {v6}, LOj1;->y(Landroid/telephony/CellIdentityNr;)I

    move-result v6

    iput v6, v4, Lyz2;->g:I

    .line 99
    invoke-static {v5}, LOj1;->h(Ljava/lang/Object;)Landroid/telephony/CellIdentityNr;

    move-result-object v6

    invoke-static {v6}, LOj1;->o(Landroid/telephony/CellIdentityNr;)Ljava/lang/String;

    move-result-object v6

    iput-object v6, v4, Lyz2;->j:Ljava/lang/String;

    .line 100
    invoke-static {v5}, LOj1;->h(Ljava/lang/Object;)Landroid/telephony/CellIdentityNr;

    move-result-object v6

    invoke-static {v6}, LOj1;->A(Landroid/telephony/CellIdentityNr;)Ljava/lang/String;

    move-result-object v6

    iput-object v6, v4, Lyz2;->k:Ljava/lang/String;

    .line 101
    const-string v6, "Nr"

    iput-object v6, v4, Lyz2;->l:Ljava/lang/String;

    .line 102
    invoke-static {v3}, LOj1;->i(Landroid/telephony/CellInfo;)Landroid/telephony/CellInfoNr;

    move-result-object v3

    invoke-static {v3}, LOj1;->j(Landroid/telephony/CellInfoNr;)Landroid/telephony/CellSignalStrength;

    move-result-object v3

    invoke-static {v3}, LOX0;->m(Landroid/telephony/CellSignalStrength;)Landroid/telephony/CellSignalStrengthNr;

    move-result-object v3

    .line 103
    invoke-static {v5}, LOj1;->h(Ljava/lang/Object;)Landroid/telephony/CellIdentityNr;

    move-result-object v6

    invoke-static {v6}, LOX0;->g(Landroid/telephony/CellIdentityNr;)J

    move-result-wide v6

    iput-wide v6, v4, Lyz2;->c:J

    .line 104
    invoke-static {v5}, LOj1;->h(Ljava/lang/Object;)Landroid/telephony/CellIdentityNr;

    move-result-object v5

    invoke-static {v5}, LOX0;->b(Landroid/telephony/CellIdentityNr;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->I:Ljava/lang/Integer;

    .line 105
    invoke-static {v3}, LOX0;->f(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    invoke-static {v5}, Ldu2;->g(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_1b

    .line 106
    invoke-static {v3}, LOX0;->f(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->D:Ljava/lang/Integer;

    .line 107
    :cond_1b
    invoke-static {v3}, LOX0;->t(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    invoke-static {v5}, Ldu2;->f(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_1c

    .line 108
    invoke-static {v3}, LOX0;->t(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->E:Ljava/lang/Integer;

    .line 109
    :cond_1c
    invoke-static {v3}, LOX0;->w(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    invoke-static {v5}, Ldu2;->e(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_1d

    .line 110
    invoke-static {v3}, LOX0;->w(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->h:Ljava/lang/Integer;

    goto :goto_7

    .line 111
    :cond_1d
    invoke-static {v3}, LOX0;->y(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    invoke-static {v5}, Ldu2;->e(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_1e

    .line 112
    invoke-static {v3}, LOX0;->y(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->h:Ljava/lang/Integer;

    .line 113
    :cond_1e
    :goto_7
    invoke-static {v3}, LOX0;->A(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    invoke-static {v5}, Ldu2;->d(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_1f

    .line 114
    invoke-static {v3}, LOX0;->A(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->F:Ljava/lang/Integer;

    .line 115
    :cond_1f
    invoke-static {v3}, LOX0;->B(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    invoke-static {v5}, Ldu2;->c(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_20

    .line 116
    invoke-static {v3}, LOX0;->B(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->G:Ljava/lang/Integer;

    .line 117
    :cond_20
    invoke-static {v3}, LOX0;->C(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    invoke-static {v5}, Ldu2;->e(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_21

    .line 118
    invoke-static {v3}, LOX0;->C(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->i:Ljava/lang/Integer;

    .line 119
    :cond_21
    invoke-static {v3}, LOX0;->D(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v5

    if-ltz v5, :cond_23

    const/4 v6, 0x4

    if-le v5, v6, :cond_22

    goto :goto_8

    .line 120
    :cond_22
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    goto :goto_9

    :cond_23
    :goto_8
    const/4 v5, 0x0

    :goto_9
    if-eqz v5, :cond_27

    .line 121
    invoke-static {v3}, LOX0;->D(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v4, Lyz2;->H:Ljava/lang/Integer;

    goto/16 :goto_b

    :cond_24
    if-lt v5, v7, :cond_27

    .line 122
    invoke-static {v3}, LOX0;->r(Landroid/telephony/CellInfo;)Z

    move-result v5

    if-eqz v5, :cond_27

    .line 123
    invoke-static {v3}, LOX0;->l(Landroid/telephony/CellInfo;)Landroid/telephony/CellInfoTdscdma;

    move-result-object v5

    invoke-static {v5}, LOX0;->k(Landroid/telephony/CellInfoTdscdma;)Landroid/telephony/CellIdentityTdscdma;

    move-result-object v5

    .line 124
    invoke-static {v5}, LOX0;->c(Landroid/telephony/CellIdentityTdscdma;)I

    move-result v6

    iput v6, v4, Lyz2;->b:I

    .line 125
    invoke-static {v5}, Ldy;->a(Landroid/telephony/CellIdentityTdscdma;)I

    move-result v6

    iput v6, v4, Lyz2;->f:I

    .line 126
    invoke-static {v5}, Ldy;->n(Landroid/telephony/CellIdentityTdscdma;)Ljava/lang/String;

    move-result-object v6

    iput-object v6, v4, Lyz2;->j:Ljava/lang/String;

    .line 127
    invoke-static {v5}, Ldy;->z(Landroid/telephony/CellIdentityTdscdma;)Ljava/lang/String;

    move-result-object v6

    iput-object v6, v4, Lyz2;->k:Ljava/lang/String;

    .line 128
    const-string v6, "Tdscdma"

    iput-object v6, v4, Lyz2;->l:Ljava/lang/String;

    .line 129
    invoke-static {v3}, LOX0;->l(Landroid/telephony/CellInfo;)Landroid/telephony/CellInfoTdscdma;

    move-result-object v3

    invoke-static {v3}, LOj1;->k(Landroid/telephony/CellInfoTdscdma;)Landroid/telephony/CellSignalStrengthTdscdma;

    move-result-object v3

    .line 130
    invoke-static {v5}, Ldy;->w(Landroid/telephony/CellIdentityTdscdma;)I

    move-result v6

    int-to-long v6, v6

    iput-wide v6, v4, Lyz2;->c:J

    .line 131
    invoke-static {v5}, Ldy;->B(Landroid/telephony/CellIdentityTdscdma;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->R:Ljava/lang/Integer;

    .line 132
    invoke-static {v3}, LOj1;->b(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v5

    invoke-static {v5}, LGu2;->a(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_25

    .line 133
    invoke-static {v3}, LOj1;->b(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->m:Ljava/lang/Integer;

    goto :goto_a

    .line 134
    :cond_25
    invoke-static {v3}, LOj1;->z(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v5

    invoke-static {v5}, LGu2;->a(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_26

    .line 135
    invoke-static {v3}, LOj1;->z(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v4, Lyz2;->m:Ljava/lang/Integer;

    .line 136
    :cond_26
    :goto_a
    invoke-static {v3}, LOj1;->D(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v5

    invoke-static {v5}, LGu2;->b(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_27

    .line 137
    invoke-static {v3}, LOj1;->D(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v4, Lyz2;->n:Ljava/lang/Integer;

    .line 138
    :cond_27
    :goto_b
    iget-wide v5, v4, Lyz2;->c:J

    const-wide/32 v7, 0x7fffffff

    cmp-long v3, v5, v7

    if-nez v3, :cond_2e

    iget-object v3, v4, Lyz2;->R:Ljava/lang/Integer;

    const v5, 0x7fffffff

    if-eqz v3, :cond_28

    .line 139
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v3, v5, :cond_2e

    :cond_28
    iget-object v3, v4, Lyz2;->I:Ljava/lang/Integer;

    if-eqz v3, :cond_29

    .line 140
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v3, v5, :cond_2e

    :cond_29
    iget-object v3, v4, Lyz2;->M:Ljava/lang/Integer;

    if-eqz v3, :cond_2a

    .line 141
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v3, v5, :cond_2e

    :cond_2a
    iget-object v3, v4, Lyz2;->O:Ljava/lang/Integer;

    if-eqz v3, :cond_2b

    .line 142
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v3, v5, :cond_2e

    :cond_2b
    iget-object v3, v4, Lyz2;->P:Ljava/lang/Integer;

    if-eqz v3, :cond_2c

    .line 143
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v3, v5, :cond_2e

    :cond_2c
    iget-object v3, v4, Lyz2;->N:Ljava/lang/Integer;

    if-eqz v3, :cond_2d

    .line 144
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v3, v5, :cond_2e

    :cond_2d
    iget-object v3, v4, Lyz2;->Q:Ljava/lang/Integer;

    if-eqz v3, :cond_31

    .line 145
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-eq v3, v5, :cond_31

    .line 146
    :cond_2e
    iget-wide v5, v4, Lyz2;->c:J

    const-wide/16 v7, -0x1

    cmp-long v3, v5, v7

    if-eqz v3, :cond_31

    iget-object v3, v4, Lyz2;->l:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_31

    .line 147
    new-instance v3, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    iget-wide v5, v4, Lyz2;->c:J

    iget-object v7, v4, Lyz2;->l:Ljava/lang/String;

    iget v8, v4, Lyz2;->b:I

    invoke-direct {v3, v5, v6, v7, v8}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;-><init>(JLjava/lang/String;I)V

    .line 148
    invoke-static {v4, v3}, LQx2;->c(Lyz2;Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;)V

    .line 149
    iget-object v5, p1, Lwz2;->b:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_2f
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_30

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    .line 150
    invoke-virtual {v6, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->isEqual(Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;)Z

    move-result v7

    if-eqz v7, :cond_2f

    .line 151
    invoke-static {v4, v6}, LQx2;->c(Lyz2;Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;)V

    goto :goto_c

    .line 152
    :cond_30
    iget-object v5, p1, Lwz2;->b:Ljava/util/ArrayList;

    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 153
    :cond_31
    :goto_c
    iget-object v3, p0, LQx2;->c:Ljava/lang/Object;

    check-cast v3, Landroid/content/Context;

    invoke-static {v3}, LSw2;->S(Landroid/content/Context;)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 154
    new-instance v3, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    iget-wide v5, v4, Lyz2;->c:J

    iget-object v7, v4, Lyz2;->l:Ljava/lang/String;

    iget v8, v4, Lyz2;->b:I

    invoke-direct {v3, v5, v6, v7, v8}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;-><init>(JLjava/lang/String;I)V

    .line 155
    invoke-static {v4, v3}, LQx2;->c(Lyz2;Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;)V

    .line 156
    iget-object v4, p1, Lwz2;->a:Lorg/json/JSONObject;

    add-int/lit8 v5, v2, 0x1

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getJsonObject()Lorg/json/JSONObject;

    move-result-object v3

    invoke-virtual {v4, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move v2, v5

    goto/16 :goto_0

    .line 157
    :cond_32
    iget-object v0, p0, LQx2;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, LSw2;->S(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_33

    .line 158
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 159
    const-string v1, "state"

    const-string v2, "NVM"

    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 160
    const-string v1, "data"

    iget-object p1, p1, Lwz2;->a:Lorg/json/JSONObject;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 161
    const-string p1, "subId"

    iget p2, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-virtual {v0, p1, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 162
    iget-object p0, p0, LQx2;->c:Ljava/lang/Object;

    check-cast p0, Landroid/content/Context;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    :cond_33
    return-void

    .line 163
    :cond_34
    :goto_d
    const-string p0, "@ NeighborVisibilityModule:: cellInfoList.isEmpty()"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    .line 164
    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method

.method public static c(Lyz2;Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;)V
    .locals 2

    .line 7
    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->incrementVis()V

    .line 8
    iget v0, p0, Lyz2;->f:I

    const v1, 0x7fffffff

    if-eq v0, v1, :cond_0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setLAC(I)V

    .line 9
    :cond_0
    iget v0, p0, Lyz2;->d:I

    if-eq v0, v1, :cond_1

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setMCC(I)V

    .line 10
    :cond_1
    iget v0, p0, Lyz2;->e:I

    if-eq v0, v1, :cond_2

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setMNC(I)V

    .line 11
    :cond_2
    iget v0, p0, Lyz2;->g:I

    if-eq v0, v1, :cond_3

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setTAC(I)V

    .line 12
    :cond_3
    iget-object v0, p0, Lyz2;->I:Ljava/lang/Integer;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setNrPci(I)V

    .line 13
    :cond_4
    iget-object v0, p0, Lyz2;->j:Ljava/lang/String;

    if-eqz v0, :cond_5

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setMCCStr(Ljava/lang/String;)V

    .line 14
    :cond_5
    iget-object v0, p0, Lyz2;->k:Ljava/lang/String;

    if-eqz v0, :cond_6

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setMNCStr(Ljava/lang/String;)V

    .line 15
    :cond_6
    iget-boolean v0, p0, Lyz2;->J:Z

    if-eqz v0, :cond_7

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->incrementPrimaryServingConn()V

    .line 16
    :cond_7
    iget-boolean v0, p0, Lyz2;->K:Z

    if-eqz v0, :cond_8

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->incrementSecondaryServingConn()V

    .line 17
    :cond_8
    iget-boolean v0, p0, Lyz2;->L:Z

    if-eqz v0, :cond_9

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->incrementConnected()V

    .line 18
    :cond_9
    iget v0, p0, Lyz2;->a:I

    if-eq v0, v1, :cond_a

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putGsmRssi(I)V

    .line 19
    :cond_a
    iget-object v0, p0, Lyz2;->h:Ljava/lang/Integer;

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrSsRsrp(I)V

    .line 20
    :cond_b
    iget-object v0, p0, Lyz2;->i:Ljava/lang/Integer;

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrCsiRsrp(I)V

    .line 21
    :cond_c
    iget-object v0, p0, Lyz2;->m:Ljava/lang/Integer;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putTdscdmaRsrp(I)V

    .line 22
    :cond_d
    iget-object v0, p0, Lyz2;->n:Ljava/lang/Integer;

    if-eqz v0, :cond_e

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putTdscdmaLevel(I)V

    .line 23
    :cond_e
    iget-object v0, p0, Lyz2;->o:Ljava/lang/Integer;

    if-eqz v0, :cond_f

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putGsmBer(I)V

    .line 24
    :cond_f
    iget-object v0, p0, Lyz2;->p:Ljava/lang/Integer;

    if-eqz v0, :cond_10

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putGsmLevel(I)V

    .line 25
    :cond_10
    iget-object v0, p0, Lyz2;->q:Ljava/lang/Integer;

    if-eqz v0, :cond_11

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putGsmTimingAdvance(I)V

    .line 26
    :cond_11
    iget-object v0, p0, Lyz2;->r:Ljava/lang/Integer;

    if-eqz v0, :cond_12

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putCdmaDbm(I)V

    .line 27
    :cond_12
    iget-object v0, p0, Lyz2;->s:Ljava/lang/Integer;

    if-eqz v0, :cond_13

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putCdmaEcio(I)V

    .line 28
    :cond_13
    iget-object v0, p0, Lyz2;->t:Ljava/lang/Integer;

    if-eqz v0, :cond_14

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putEvdoSnr(I)V

    .line 29
    :cond_14
    iget-object v0, p0, Lyz2;->u:Ljava/lang/Integer;

    if-eqz v0, :cond_15

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putCdmaLevel(I)V

    .line 30
    :cond_15
    iget-object v0, p0, Lyz2;->v:Ljava/lang/Integer;

    if-eqz v0, :cond_16

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteRsrp(I)V

    .line 31
    :cond_16
    iget-object v0, p0, Lyz2;->w:Ljava/lang/Integer;

    if-eqz v0, :cond_17

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteRsrq(I)V

    .line 32
    :cond_17
    iget-object v0, p0, Lyz2;->x:Ljava/lang/Integer;

    if-eqz v0, :cond_18

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteRssnr(I)V

    .line 33
    :cond_18
    iget-object v0, p0, Lyz2;->y:Ljava/lang/Integer;

    if-eqz v0, :cond_19

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteCqi(I)V

    .line 34
    :cond_19
    iget-object v0, p0, Lyz2;->z:Ljava/lang/Integer;

    if-eqz v0, :cond_1a

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteRssi(I)V

    .line 35
    :cond_1a
    iget-object v0, p0, Lyz2;->A:Ljava/lang/Integer;

    if-eqz v0, :cond_1b

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteLevel(I)V

    .line 36
    :cond_1b
    iget-object v0, p0, Lyz2;->B:Ljava/lang/Integer;

    if-eqz v0, :cond_1c

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putLteTimingAdvance(I)V

    .line 37
    :cond_1c
    iget-object v0, p0, Lyz2;->C:Ljava/lang/Integer;

    if-eqz v0, :cond_1d

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putWcdmaRscp(I)V

    .line 38
    :cond_1d
    iget-object v0, p0, Lyz2;->D:Ljava/lang/Integer;

    if-eqz v0, :cond_1e

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrSsSinr(I)V

    .line 39
    :cond_1e
    iget-object v0, p0, Lyz2;->E:Ljava/lang/Integer;

    if-eqz v0, :cond_1f

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrSsRsrq(I)V

    .line 40
    :cond_1f
    iget-object v0, p0, Lyz2;->F:Ljava/lang/Integer;

    if-eqz v0, :cond_20

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrCsiSinr(I)V

    .line 41
    :cond_20
    iget-object v0, p0, Lyz2;->G:Ljava/lang/Integer;

    if-eqz v0, :cond_21

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrCsiRsrq(I)V

    .line 42
    :cond_21
    iget-object v0, p0, Lyz2;->H:Ljava/lang/Integer;

    if-eqz v0, :cond_22

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->putNrLevel(I)V

    .line 43
    :cond_22
    iget-object v0, p0, Lyz2;->M:Ljava/lang/Integer;

    if-eqz v0, :cond_23

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setGSMBsic(I)V

    .line 44
    :cond_23
    iget-object v0, p0, Lyz2;->N:Ljava/lang/Integer;

    if-eqz v0, :cond_24

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setLTEPci(I)V

    .line 45
    :cond_24
    iget-object v0, p0, Lyz2;->O:Ljava/lang/Integer;

    if-eqz v0, :cond_25

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setCdmaNetworkId(I)V

    .line 46
    :cond_25
    iget-object v0, p0, Lyz2;->P:Ljava/lang/Integer;

    if-eqz v0, :cond_26

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setCdmaSystemId(I)V

    .line 47
    :cond_26
    iget-object v0, p0, Lyz2;->Q:Ljava/lang/Integer;

    if-eqz v0, :cond_27

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setWcdmaPsc(I)V

    .line 48
    :cond_27
    iget-object p0, p0, Lyz2;->R:Ljava/lang/Integer;

    if-eqz p0, :cond_28

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    invoke-virtual {p1, p0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->setTdscdmaCpid(I)V

    :cond_28
    return-void
.end method


# virtual methods
.method public final varargs a(Landroid/location/Location;[Lcom/speedchecker/android/sdk/Models/Passive/PState;)V
    .locals 3

    iget v0, p0, LQx2;->a:I

    packed-switch v0, :pswitch_data_0

    if-nez p2, :cond_0

    .line 123
    const-string p1, "@ PacketTrafficAndQualityModule::start(): pState == null"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_0

    .line 124
    :cond_0
    iget-object v0, p0, LQx2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object v0

    sget-object v1, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne v0, v1, :cond_2

    .line 125
    :cond_1
    new-instance v0, Landroid/os/HandlerThread;

    const-string v1, "PacketTrafficAndQuality"

    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, LQx2;->d:Landroid/os/HandlerThread;

    .line 126
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :cond_2
    if-eqz p1, :cond_3

    .line 127
    new-instance v0, Landroid/location/Location;

    invoke-direct {v0, p1}, Landroid/location/Location;-><init>(Landroid/location/Location;)V

    iput-object v0, p0, LQx2;->b:Landroid/location/Location;

    .line 128
    :cond_3
    new-instance p1, Landroid/os/Handler;

    iget-object v0, p0, LQx2;->d:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Lhy2;

    const/4 v1, 0x6

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2, p2, v1}, Lhy2;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_0
    return-void

    :pswitch_0
    if-nez p2, :cond_4

    .line 129
    const-string p1, "@ NeighborVisibilityModule::start(): pState == null"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_1

    .line 130
    :cond_4
    iget-object v0, p0, LQx2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object v0

    sget-object v1, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne v0, v1, :cond_6

    .line 131
    :cond_5
    new-instance v0, Landroid/os/HandlerThread;

    const-string v1, "NeighborVisibility"

    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, LQx2;->d:Landroid/os/HandlerThread;

    .line 132
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :cond_6
    if-eqz p1, :cond_7

    .line 133
    new-instance v0, Landroid/location/Location;

    invoke-direct {v0, p1}, Landroid/location/Location;-><init>(Landroid/location/Location;)V

    iput-object v0, p0, LQx2;->b:Landroid/location/Location;

    .line 134
    :cond_7
    new-instance p1, Landroid/os/Handler;

    iget-object v0, p0, LQx2;->d:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Lhy2;

    const/4 v1, 0x5

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2, p2, v1}, Lhy2;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_1
    return-void

    :pswitch_1
    if-nez p2, :cond_8

    .line 135
    const-string p1, "@ DominatingNetworksModule::start(): pState == null"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_2

    .line 136
    :cond_8
    iget-object v0, p0, LQx2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object v0

    sget-object v1, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne v0, v1, :cond_a

    .line 137
    :cond_9
    new-instance v0, Landroid/os/HandlerThread;

    const-string v1, "DominatingNetworks"

    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, LQx2;->d:Landroid/os/HandlerThread;

    .line 138
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :cond_a
    if-eqz p1, :cond_b

    .line 139
    new-instance v0, Landroid/location/Location;

    invoke-direct {v0, p1}, Landroid/location/Location;-><init>(Landroid/location/Location;)V

    iput-object v0, p0, LQx2;->b:Landroid/location/Location;

    .line 140
    :cond_b
    new-instance p1, Landroid/os/Handler;

    iget-object v0, p0, LQx2;->d:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Lp80;

    const/16 v1, 0x1c

    invoke-direct {v0, v1, p0, p2}, Lp80;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_2
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final a(Lorg/json/JSONObject;)V
    .locals 10

    iget v0, p0, LQx2;->a:I

    packed-switch v0, :pswitch_data_0

    .line 1
    const-string v0, "subId_"

    invoke-virtual {p0}, LQx2;->a()Z

    move-result v1

    if-nez v1, :cond_0

    .line 2
    const-string p1, "PacketTrafficAndQualityModule::getJsonResult: INVALID result"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_3

    .line 3
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 4
    :try_start_0
    iget-object v1, p0, LQx2;->f:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_10

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 5
    iget-object v3, p0, LQx2;->f:Ljava/util/HashMap;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LKz2;

    if-nez v3, :cond_2

    goto :goto_0

    .line 6
    :cond_2
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_3

    .line 7
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {p1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1

    :catch_0
    move-exception p1

    goto/16 :goto_2

    .line 8
    :cond_3
    :goto_1
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/json/JSONObject;

    .line 9
    iget v4, v3, LKz2;->a:I

    if-eqz v4, :cond_4

    .line 10
    const-string v5, "DL_MIP_Excel"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 11
    :cond_4
    iget v4, v3, LKz2;->b:I

    if-eqz v4, :cond_5

    .line 12
    const-string v5, "DL_MIP_Good"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 13
    :cond_5
    iget v4, v3, LKz2;->c:I

    if-eqz v4, :cond_6

    .line 14
    const-string v5, "DL_MIP_Mod"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 15
    :cond_6
    iget v4, v3, LKz2;->d:I

    if-eqz v4, :cond_7

    .line 16
    const-string v5, "DL_MIP_Poor"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 17
    :cond_7
    iget v4, v3, LKz2;->e:I

    if-eqz v4, :cond_8

    .line 18
    const-string v5, "UL_MIP_Excel"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 19
    :cond_8
    iget v4, v3, LKz2;->f:I

    if-eqz v4, :cond_9

    .line 20
    const-string v5, "UL_MIP_Good"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 21
    :cond_9
    iget v4, v3, LKz2;->g:I

    if-eqz v4, :cond_a

    .line 22
    const-string v5, "UL_MIP_Mod"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 23
    :cond_a
    iget v4, v3, LKz2;->h:I

    if-eqz v4, :cond_b

    .line 24
    const-string v5, "UL_MIP_Poor"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 25
    :cond_b
    iget v4, v3, LKz2;->i:I

    if-eqz v4, :cond_c

    .line 26
    const-string v5, "PS_Connected"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 27
    :cond_c
    iget v4, v3, LKz2;->j:I

    if-eqz v4, :cond_d

    .line 28
    const-string v5, "PS_Connecting"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 29
    :cond_d
    iget v4, v3, LKz2;->k:I

    if-eqz v4, :cond_e

    .line 30
    const-string v5, "PS_Disconnected"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 31
    :cond_e
    iget v4, v3, LKz2;->l:I

    if-eqz v4, :cond_f

    .line 32
    const-string v5, "PS_Suspended"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 33
    :cond_f
    iget v3, v3, LKz2;->m:I

    if-eqz v3, :cond_1

    .line 34
    const-string v4, "PS_Unknown"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_0

    .line 35
    :goto_2
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_10
    const-wide/16 v0, -0x1

    .line 36
    iput-wide v0, p0, LQx2;->e:J

    :goto_3
    return-void

    .line 37
    :pswitch_0
    const-string v0, "subId_"

    invoke-virtual {p0}, LQx2;->a()Z

    move-result v1

    if-nez v1, :cond_11

    .line 38
    const-string p1, "NeighborVisibilityModule::getJsonResult: INVALID result"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_9

    .line 39
    :cond_11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 40
    :try_start_1
    iget-object v1, p0, LQx2;->f:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_12
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_19

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 41
    iget-object v3, p0, LQx2;->f:Ljava/util/HashMap;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lwz2;

    if-nez v3, :cond_13

    goto :goto_4

    .line 42
    :cond_13
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_14

    .line 43
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {p1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_5

    :catch_1
    move-exception p1

    goto/16 :goto_8

    .line 44
    :cond_14
    :goto_5
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/json/JSONObject;

    .line 45
    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    .line 46
    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    .line 47
    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    .line 48
    iget-object v3, v3, Lwz2;->b:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const/4 v7, 0x0

    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_16

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    .line 49
    invoke-virtual {v8}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getConnected()I

    move-result v9

    if-lez v9, :cond_15

    add-int/lit8 v9, v7, 0x1

    .line 50
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v8}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getJsonObject()Lorg/json/JSONObject;

    move-result-object v8

    invoke-virtual {v5, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :goto_7
    move v7, v9

    goto :goto_6

    :cond_15
    add-int/lit8 v9, v7, 0x1

    .line 51
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v8}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getJsonObject()Lorg/json/JSONObject;

    move-result-object v8

    invoke-virtual {v6, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_7

    .line 52
    :cond_16
    invoke-virtual {v5}, Lorg/json/JSONObject;->length()I

    move-result v3

    if-lez v3, :cond_17

    .line 53
    const-string v3, "Servers"

    invoke-virtual {v4, v3, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 54
    :cond_17
    invoke-virtual {v6}, Lorg/json/JSONObject;->length()I

    move-result v3

    if-lez v3, :cond_18

    .line 55
    const-string v3, "Neighbours"

    invoke-virtual {v4, v3, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 56
    :cond_18
    invoke-virtual {v4}, Lorg/json/JSONObject;->length()I

    move-result v3

    if-lez v3, :cond_12

    .line 57
    const-string v3, "CellList"

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto/16 :goto_4

    .line 58
    :goto_8
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_19
    const-wide/16 v0, -0x1

    .line 59
    iput-wide v0, p0, LQx2;->e:J

    :goto_9
    return-void

    .line 60
    :pswitch_1
    const-string v0, "subId_"

    const-string v1, "DominatingNetworksModule::getJsonResult()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    .line 61
    invoke-virtual {p0}, LQx2;->a()Z

    move-result v1

    if-nez v1, :cond_1a

    .line 62
    const-string p1, "DominatingNetworksModule::getJsonResult: INVALID result"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_d

    .line 63
    :cond_1a
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 64
    :try_start_2
    iget-object v1, p0, LQx2;->f:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1b
    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_31

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 65
    iget-object v3, p0, LQx2;->f:Ljava/util/HashMap;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LIx2;

    if-nez v3, :cond_1c

    goto :goto_a

    .line 66
    :cond_1c
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_1d

    .line 67
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {p1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_b

    :catch_2
    move-exception p1

    goto/16 :goto_c

    .line 68
    :cond_1d
    :goto_b
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/json/JSONObject;

    .line 69
    iget v4, v3, LIx2;->a:I

    if-eqz v4, :cond_1e

    .line 70
    const-string v5, "access_netw_gsm_idle"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 71
    :cond_1e
    iget v4, v3, LIx2;->b:I

    if-eqz v4, :cond_1f

    .line 72
    const-string v5, "access_netw_gsm_voice"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 73
    :cond_1f
    iget v4, v3, LIx2;->c:I

    if-eqz v4, :cond_20

    .line 74
    const-string v5, "access_netw_gsm_data"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 75
    :cond_20
    iget v4, v3, LIx2;->e:I

    if-eqz v4, :cond_21

    .line 76
    const-string v5, "access_netw_3g_idle"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 77
    :cond_21
    iget v4, v3, LIx2;->f:I

    if-eqz v4, :cond_22

    .line 78
    const-string v5, "access_netw_3g_voice"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 79
    :cond_22
    iget v4, v3, LIx2;->g:I

    if-eqz v4, :cond_23

    .line 80
    const-string v5, "access_netw_3g_data"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 81
    :cond_23
    iget v4, v3, LIx2;->u:I

    if-eqz v4, :cond_24

    .line 82
    const-string v5, "access_netw_lte_idle"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 83
    :cond_24
    iget v4, v3, LIx2;->v:I

    if-eqz v4, :cond_25

    .line 84
    const-string v5, "access_netw_lte_voice"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 85
    :cond_25
    iget v4, v3, LIx2;->w:I

    if-eqz v4, :cond_26

    .line 86
    const-string v5, "access_netw_lte_data"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 87
    :cond_26
    iget v4, v3, LIx2;->y:I

    if-eqz v4, :cond_27

    .line 88
    const-string v5, "access_netw_wifi_idle"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 89
    :cond_27
    iget v4, v3, LIx2;->z:I

    if-eqz v4, :cond_28

    .line 90
    const-string v5, "access_netw_wifi_data"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 91
    :cond_28
    iget v4, v3, LIx2;->i:I

    if-eqz v4, :cond_29

    .line 92
    const-string v5, "access_netw_5g_idle"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 93
    :cond_29
    iget v4, v3, LIx2;->j:I

    if-eqz v4, :cond_2a

    .line 94
    const-string v5, "access_netw_5g_voice"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 95
    :cond_2a
    iget v4, v3, LIx2;->k:I

    if-eqz v4, :cond_2b

    .line 96
    const-string v5, "access_netw_5g_data"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 97
    :cond_2b
    iget v4, v3, LIx2;->x:I

    if-eqz v4, :cond_2c

    .line 98
    const-string v5, "access_netw_lte_voice_and_data"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 99
    :cond_2c
    iget v4, v3, LIx2;->t:I

    if-eqz v4, :cond_2d

    .line 100
    const-string v5, "access_netw_hspap_voice_and_data"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 101
    :cond_2d
    iget v4, v3, LIx2;->p:I

    if-eqz v4, :cond_2e

    .line 102
    const-string v5, "access_netw_hspa_voice_and_data"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 103
    :cond_2e
    iget v4, v3, LIx2;->l:I

    if-eqz v4, :cond_2f

    .line 104
    const-string v5, "access_netw_5g_voice_and_data"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 105
    :cond_2f
    iget v4, v3, LIx2;->h:I

    if-eqz v4, :cond_30

    .line 106
    const-string v5, "access_netw_3g_voice_and_data"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 107
    :cond_30
    iget v3, v3, LIx2;->d:I

    if-eqz v3, :cond_1b

    .line 108
    const-string v4, "access_netw_gsm_voice_and_data"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto/16 :goto_a

    .line 109
    :goto_c
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_31
    const-wide/16 v0, -0x1

    .line 110
    iput-wide v0, p0, LQx2;->e:J

    :goto_d
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final a()Z
    .locals 3

    iget v0, p0, LQx2;->a:I

    packed-switch v0, :pswitch_data_0

    .line 111
    iget-object v0, p0, LQx2;->f:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 112
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcz2;

    if-eqz v2, :cond_0

    .line 113
    invoke-interface {v2}, Lcz2;->a()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 114
    iget-object v0, p0, LQx2;->b:Landroid/location/Location;

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return v0

    .line 115
    :pswitch_0
    iget-object v0, p0, LQx2;->f:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 116
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcz2;

    if-eqz v2, :cond_2

    .line 117
    invoke-interface {v2}, Lcz2;->a()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 118
    iget-object v0, p0, LQx2;->b:Landroid/location/Location;

    if-eqz v0, :cond_3

    const/4 v0, 0x1

    goto :goto_1

    :cond_3
    const/4 v0, 0x0

    :goto_1
    return v0

    .line 119
    :pswitch_1
    iget-object v0, p0, LQx2;->f:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 120
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcz2;

    if-eqz v2, :cond_4

    .line 121
    invoke-interface {v2}, Lcz2;->a()Z

    move-result v2

    if-eqz v2, :cond_4

    .line 122
    iget-object v0, p0, LQx2;->b:Landroid/location/Location;

    if-eqz v0, :cond_5

    const/4 v0, 0x1

    goto :goto_2

    :cond_5
    const/4 v0, 0x0

    :goto_2
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    iget v0, p0, LQx2;->a:I

    packed-switch v0, :pswitch_data_0

    .line 1
    const-string v0, "PacketTrafficAndQuality"

    return-object v0

    .line 2
    :pswitch_0
    const-string v0, "NeighborVisibility"

    return-object v0

    .line 3
    :pswitch_1
    const-string v0, "DominatingNetworks"

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c()V
    .locals 1

    iget v0, p0, LQx2;->a:I

    packed-switch v0, :pswitch_data_0

    .line 1
    iget-object v0, p0, LQx2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    :cond_0
    return-void

    .line 3
    :pswitch_0
    iget-object v0, p0, LQx2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_1

    .line 4
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    :cond_1
    return-void

    .line 5
    :pswitch_1
    iget-object v0, p0, LQx2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_2

    .line 6
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    :cond_2
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d()V
    .locals 2

    iget v0, p0, LQx2;->a:I

    packed-switch v0, :pswitch_data_0

    const-wide/16 v0, -0x1

    iput-wide v0, p0, LQx2;->e:J

    iget-object v0, p0, LQx2;->f:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    return-void

    :pswitch_0
    const-wide/16 v0, -0x1

    iput-wide v0, p0, LQx2;->e:J

    iget-object v0, p0, LQx2;->f:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    return-void

    :pswitch_1
    const-wide/16 v0, -0x1

    iput-wide v0, p0, LQx2;->e:J

    iget-object v0, p0, LQx2;->f:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
