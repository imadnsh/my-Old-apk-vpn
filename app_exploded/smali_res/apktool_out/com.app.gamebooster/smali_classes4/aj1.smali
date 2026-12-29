.class public final Laj1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f:Landroid/content/Context;

.field public final synthetic g:Ljj1;


# direct methods
.method public constructor <init>(LyF;Ljj1;Landroid/content/Context;)V
    .locals 0

    iput-object p3, p0, Laj1;->f:Landroid/content/Context;

    iput-object p2, p0, Laj1;->g:Ljj1;

    const/4 p2, 0x1

    invoke-direct {p0, p2, p1}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, Laj1;

    iget-object v1, p0, Laj1;->f:Landroid/content/Context;

    iget-object v2, p0, Laj1;->g:Ljj1;

    invoke-direct {v0, p1, v2, v1}, Laj1;-><init>(LyF;Ljj1;Landroid/content/Context;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Laj1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Laj1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Laj1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 56

    move-object/from16 v1, p0

    const v0, 0x7f0600ed

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    sget-object v0, LTG;->a:LTG;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object v0, LV71;->a:Ljava/lang/String;

    iget-object v0, v1, Laj1;->f:Landroid/content/Context;

    const-string/jumbo v2, "\u2014"

    const-string v3, "context"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "connectivity"

    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    const-string v5, "null cannot be cast to non-null type android.net.ConnectivityManager"

    invoke-static {v3, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Landroid/net/ConnectivityManager;

    invoke-virtual {v3}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    move-result-object v5

    if-eqz v5, :cond_0

    invoke-virtual {v3, v5}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    move-result-object v3

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    const/4 v12, 0x5

    const/4 v13, 0x3

    const/4 v14, 0x2

    const/4 v15, 0x1

    if-nez v3, :cond_1

    new-instance v0, LW71;

    sget-object v3, LV71;->a:Ljava/lang/String;

    sget-object v5, Lq81;->a:Lq81;

    invoke-direct {v0, v5, v3, v2}, LW71;-><init>(Lq81;Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    move-object v2, v0

    goto/16 :goto_9

    :cond_1
    invoke-virtual {v3, v15}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v3, "wifi"

    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v3, "null cannot be cast to non-null type android.net.wifi.WifiManager"

    invoke-static {v0, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/net/wifi/WifiManager;

    sget-object v3, Lr81;->a:[Lr81;

    const-string v3, "Wi-fi"

    sput-object v3, LV71;->a:Ljava/lang/String;

    invoke-virtual {v0}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Landroid/net/wifi/WifiInfo;->getRssi()I

    move-result v0

    invoke-static {v0, v12}, Landroid/net/wifi/WifiManager;->calculateSignalLevel(II)I

    move-result v2

    new-instance v3, LW71;

    sget-object v5, LV71;->a:Ljava/lang/String;

    const-string v6, " dBm"

    invoke-static {v0, v6}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v2, :cond_4

    if-eq v2, v15, :cond_4

    if-eq v2, v14, :cond_3

    if-eq v2, v13, :cond_2

    sget-object v2, Lq81;->e:Lq81;

    goto :goto_2

    :cond_2
    sget-object v2, Lq81;->d:Lq81;

    goto :goto_2

    :cond_3
    sget-object v2, Lq81;->c:Lq81;

    goto :goto_2

    :cond_4
    sget-object v2, Lq81;->b:Lq81;

    :goto_2
    invoke-direct {v3, v2, v5, v0}, LW71;-><init>(Lq81;Ljava/lang/String;Ljava/lang/String;)V

    move-object v2, v3

    goto/16 :goto_9

    :cond_5
    new-instance v0, LW71;

    sget-object v3, LV71;->a:Ljava/lang/String;

    sget-object v5, Lq81;->a:Lq81;

    invoke-direct {v0, v5, v3, v2}, LW71;-><init>(Lq81;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_6
    const/4 v5, 0x0

    invoke-virtual {v3, v5}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v3

    if-eqz v3, :cond_11

    const-string v2, "level=0, ASU=0, dBm=0"

    const-string v3, "level="

    const-string v6, "phone"

    invoke-virtual {v0, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v6, "null cannot be cast to non-null type android.telephony.TelephonyManager"

    invoke-static {v0, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/telephony/TelephonyManager;

    :try_start_0
    invoke-virtual {v0}, Landroid/telephony/TelephonyManager;->getDataNetworkType()I

    move-result v6

    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v8, 0x1c

    if-lt v7, v8, :cond_7

    invoke-static {v0}, Ldy;->k(Landroid/telephony/TelephonyManager;)Landroid/telephony/SignalStrength;

    move-result-object v0

    goto :goto_3

    :cond_7
    const/4 v0, 0x0

    :goto_3
    if-nez v0, :cond_8

    new-instance v0, LW71;

    invoke-static {v6}, LV71;->a(I)Ljava/lang/String;

    move-result-object v3

    sget-object v5, Lq81;->a:Lq81;

    invoke-direct {v0, v5, v3, v2}, LW71;-><init>(Lq81;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_1

    :cond_8
    invoke-virtual {v0}, Landroid/telephony/SignalStrength;->getLevel()I

    move-result v9

    if-lt v7, v8, :cond_9

    invoke-static {v0}, LOX0;->n(Landroid/telephony/SignalStrength;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_4

    :cond_9
    sget-object v0, Ls00;->a:Ls00;

    :goto_4
    invoke-static {v0}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/telephony/CellSignalStrength;

    if-eqz v7, :cond_a

    invoke-virtual {v7}, Landroid/telephony/CellSignalStrength;->getAsuLevel()I

    move-result v7

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    goto :goto_5

    :cond_a
    const/4 v7, 0x0

    :goto_5
    invoke-static {v0}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/telephony/CellSignalStrength;

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Landroid/telephony/CellSignalStrength;->getDbm()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_6

    :cond_b
    const/4 v0, 0x0

    :goto_6
    invoke-static {v6}, LV71;->a(I)Ljava/lang/String;

    move-result-object v6

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ", ASU="

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v7, :cond_c

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v3

    goto :goto_7

    :cond_c
    move v3, v5

    :goto_7
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ", dBm="

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v5

    :cond_d
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v6, LV71;->a:Ljava/lang/String;

    new-instance v3, LW71;

    if-eqz v9, :cond_10

    if-eq v9, v15, :cond_10

    if-eq v9, v14, :cond_f

    if-eq v9, v13, :cond_e

    sget-object v5, Lq81;->e:Lq81;

    goto :goto_8

    :cond_e
    sget-object v5, Lq81;->d:Lq81;

    goto :goto_8

    :cond_f
    sget-object v5, Lq81;->c:Lq81;

    goto :goto_8

    :cond_10
    sget-object v5, Lq81;->b:Lq81;

    :goto_8
    invoke-direct {v3, v5, v6, v0}, LW71;-><init>(Lq81;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v0, v3

    goto/16 :goto_1

    :catch_0
    new-instance v0, LW71;

    sget-object v3, Lr81;->a:[Lr81;

    const-string v3, "Unknown"

    sget-object v5, Lq81;->a:Lq81;

    invoke-direct {v0, v5, v3, v2}, LW71;-><init>(Lq81;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_1

    :cond_11
    new-instance v0, LW71;

    sget-object v3, LV71;->a:Ljava/lang/String;

    sget-object v5, Lq81;->a:Lq81;

    invoke-direct {v0, v5, v3, v2}, LW71;-><init>(Lq81;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_1

    :goto_9
    iget-object v0, v2, LW71;->c:Lq81;

    sget-object v3, Lq81;->a:Lq81;

    const v5, 0x7f13013c

    if-ne v0, v3, :cond_13

    iget-object v0, v1, Laj1;->g:Ljj1;

    iget-object v0, v0, Ljj1;->b:Lg02;

    iget-object v3, v1, Laj1;->f:Landroid/content/Context;

    :goto_a
    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v16, v6

    check-cast v16, LXh1;

    const-string v7, "context"

    invoke-static {v3, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v17, Lvj1;

    const v7, 0x7f080186

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    move-object v8, v7

    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v7

    move-object v9, v3

    move-object v3, v8

    const/4 v8, 0x0

    const/16 v10, 0x2c

    move/from16 v18, v5

    const/4 v5, 0x0

    move-object/from16 v19, v6

    const/4 v6, 0x0

    move-object/from16 v20, v9

    move-object v9, v4

    move-object v11, v2

    move-object/from16 v2, v17

    move/from16 v36, v18

    move-object/from16 v13, v19

    move-object/from16 v35, v20

    invoke-direct/range {v2 .. v10}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    const/16 v33, 0x0

    const v34, 0x3fffe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    invoke-static/range {v16 .. v34}, LXh1;->a(LXh1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;ZLXn1;LwD;Ljava/util/LinkedHashMap;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;II)LXh1;

    move-result-object v2

    invoke-virtual {v0, v13, v2}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_12

    goto :goto_b

    :cond_12
    move-object v2, v11

    move-object/from16 v3, v35

    move/from16 v5, v36

    const/4 v13, 0x3

    goto :goto_a

    :cond_13
    move-object v11, v2

    move/from16 v36, v5

    :goto_b
    iget-object v0, v1, Laj1;->g:Ljj1;

    iget-object v0, v0, Ljj1;->b:Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXh1;

    iget-object v0, v0, LXh1;->i:LXn1;

    iget-object v2, v1, Laj1;->g:Ljj1;

    invoke-static {v2, v0}, Ljj1;->a(Ljj1;LXn1;)Ljava/lang/Integer;

    move-result-object v2

    if-nez v2, :cond_14

    iget-object v2, v1, Laj1;->g:Ljj1;

    iget-object v2, v2, Ljj1;->b:Lg02;

    invoke-virtual {v2}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LXh1;

    iget-object v2, v2, LXh1;->p:Ljava/lang/Integer;

    :cond_14
    iget-object v3, v1, Laj1;->g:Ljj1;

    iget-object v3, v3, Ljj1;->b:Lg02;

    invoke-virtual {v3}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LXh1;

    iget-object v3, v3, LXh1;->j:LwD;

    iget-object v3, v3, LwD;->a:Ljava/lang/String;

    iget v0, v0, LXn1;->g:I

    const v5, 0x7f13028a

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    iget-object v7, v11, LW71;->c:Lq81;

    iget-object v8, v11, LW71;->a:Ljava/lang/String;

    sget-object v9, Lr81;->a:[Lr81;

    const-string v9, "Wi-fi"

    invoke-static {v8, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    const v14, 0x7f1301aa

    const v15, 0x7f1301a8

    const v18, 0x7f1300b0

    const v19, 0x7f130289

    const v13, 0x7f130288

    const v20, 0x7f1301a9

    if-eqz v9, :cond_15

    sget-object v10, Lq81;->a:Lq81;

    if-ne v7, v10, :cond_15

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    goto :goto_c

    :cond_15
    if-nez v9, :cond_16

    sget-object v10, Lq81;->a:Lq81;

    if-ne v7, v10, :cond_16

    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    goto :goto_c

    :cond_16
    if-eqz v9, :cond_17

    sget-object v10, Lq81;->b:Lq81;

    if-ne v7, v10, :cond_17

    goto :goto_c

    :cond_17
    if-eqz v9, :cond_18

    sget-object v10, Lq81;->c:Lq81;

    if-ne v7, v10, :cond_18

    goto :goto_c

    :cond_18
    if-nez v9, :cond_19

    sget-object v6, Lq81;->b:Lq81;

    if-ne v7, v6, :cond_19

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    goto :goto_c

    :cond_19
    if-nez v9, :cond_1a

    sget-object v6, Lq81;->c:Lq81;

    if-ne v7, v6, :cond_1a

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    goto :goto_c

    :cond_1a
    if-eqz v9, :cond_1b

    if-eqz v2, :cond_1b

    const/16 v6, 0x32

    if-lt v0, v6, :cond_1b

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-lt v0, v12, :cond_1b

    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    goto :goto_c

    :cond_1b
    if-eqz v3, :cond_1c

    invoke-static {v8, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1c

    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    goto :goto_c

    :cond_1c
    const/4 v6, 0x0

    :goto_c
    sget-object v2, Llj1;->a:Llj1;

    iget-object v0, v1, Laj1;->f:Landroid/content/Context;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    monitor-enter v2

    :try_start_1
    const-string v3, "context"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, Llj1;->f:Ljava/lang/Integer;

    sput-object v6, Llj1;->f:Ljava/lang/Integer;

    sget-object v9, Llj1;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {v9}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v9

    check-cast v9, Ljava/lang/Iterable;

    invoke-static {v9}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v9

    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_1d
    :goto_d
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_1f

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    move-result v10

    if-nez v6, :cond_1e

    goto :goto_e

    :cond_1e
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v12

    if-eq v10, v12, :cond_1d

    :goto_e
    sget-object v12, Llj1;->e:Ljava/util/LinkedHashMap;

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-interface {v12, v10}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Long;

    if-eqz v10, :cond_1d

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    invoke-static {v13, v14, v7, v8}, Llj1;->a(JJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const v13, 0x7f130288

    const v14, 0x7f1301aa

    goto :goto_d

    :catchall_0
    move-exception v0

    goto/16 :goto_18

    :cond_1f
    if-nez v6, :cond_20

    monitor-exit v2

    goto/16 :goto_15

    :cond_20
    :try_start_2
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v9

    if-eq v9, v5, :cond_24

    if-eq v9, v15, :cond_24

    const v12, 0x7f1301aa

    if-eq v9, v12, :cond_24

    const v5, 0x7f130288

    if-eq v9, v5, :cond_24

    move/from16 v5, v20

    if-ne v9, v5, :cond_21

    goto :goto_11

    :cond_21
    const v5, 0x7f1300af

    if-eq v9, v5, :cond_23

    move/from16 v5, v19

    if-eq v9, v5, :cond_23

    move/from16 v5, v18

    if-ne v9, v5, :cond_22

    goto :goto_10

    :cond_22
    sget-object v5, Lmj1;->a:Lmj1;

    :goto_f
    move-object/from16 v29, v5

    goto :goto_12

    :cond_23
    :goto_10
    sget-object v5, Lmj1;->a:Lmj1;

    goto :goto_f

    :cond_24
    :goto_11
    sget-object v5, Lmj1;->b:Lmj1;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_f

    :goto_12
    :try_start_3
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_13

    :catchall_1
    move-exception v0

    :try_start_4
    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_13
    instance-of v5, v0, LiI1;

    if-eqz v5, :cond_25

    const/4 v0, 0x0

    :cond_25
    move-object/from16 v25, v0

    check-cast v25, Ljava/lang/String;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-nez v25, :cond_26

    monitor-exit v2

    goto :goto_15

    :cond_26
    :try_start_5
    invoke-virtual/range {v29 .. v29}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const-wide/16 v9, 0x3e8

    if-eqz v0, :cond_28

    const/4 v5, 0x1

    if-ne v0, v5, :cond_27

    sget-object v0, Llj1;->e:Ljava/util/LinkedHashMap;

    invoke-interface {v0, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_29

    mul-long v12, v7, v9

    sget-object v3, Llj1;->b:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    move-result-wide v14

    rem-long/2addr v14, v9

    add-long v22, v14, v12

    new-instance v21, Lkj1;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v24

    const/16 v28, 0x0

    move-wide/from16 v26, v7

    invoke-direct/range {v21 .. v29}, Lkj1;-><init>(JILjava/lang/String;JLjava/lang/Long;Lmj1;)V

    invoke-static/range {v21 .. v21}, Llj1;->b(Lkj1;)V

    invoke-static/range {v22 .. v23}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-interface {v0, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_14

    :cond_27
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_28
    move-wide/from16 v26, v7

    invoke-static {v3, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_29

    mul-long v7, v26, v9

    sget-object v0, Llj1;->b:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    move-result-wide v12

    rem-long/2addr v12, v9

    add-long v22, v12, v7

    new-instance v21, Lkj1;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v24

    const/16 v28, 0x0

    invoke-direct/range {v21 .. v29}, Lkj1;-><init>(JILjava/lang/String;JLjava/lang/Long;Lmj1;)V

    invoke-static/range {v21 .. v21}, Llj1;->b(Lkj1;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :cond_29
    :goto_14
    monitor-exit v2

    :goto_15
    iget-object v0, v1, Laj1;->g:Ljj1;

    iget-object v0, v0, Ljj1;->b:Lg02;

    iget-object v3, v1, Laj1;->f:Landroid/content/Context;

    :cond_2a
    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, LXh1;

    iget-object v7, v5, LXh1;->j:LwD;

    iget-object v7, v11, LW71;->a:Ljava/lang/String;

    iget-object v8, v11, LW71;->c:Lq81;

    if-eqz v6, :cond_2b

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v9

    invoke-virtual {v3, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    goto :goto_16

    :cond_2b
    const/4 v9, 0x0

    :goto_16
    new-instance v10, LwD;

    invoke-direct {v10, v8, v7, v9}, LwD;-><init>(Lq81;Ljava/lang/String;Ljava/lang/String;)V

    const/16 v54, 0x0

    const v55, 0x3fdff

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    move-object/from16 v37, v5

    move-object/from16 v47, v10

    invoke-static/range {v37 .. v55}, LXh1;->a(LXh1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;ZLXn1;LwD;Ljava/util/LinkedHashMap;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;II)LXh1;

    move-result-object v5

    invoke-virtual {v0, v2, v5}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2a

    iget-object v0, v1, Laj1;->f:Landroid/content/Context;

    iget-object v2, v11, LW71;->c:Lq81;

    iget-object v3, v11, LW71;->a:Ljava/lang/String;

    const v5, 0x7f0600ea

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const-string v6, "context"

    invoke-static {v0, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "networkType"

    invoke-static {v3, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    if-eqz v2, :cond_30

    const/4 v6, 0x1

    if-eq v2, v6, :cond_2f

    const/4 v7, 0x2

    if-eq v2, v7, :cond_2e

    const/4 v8, 0x3

    if-eq v2, v8, :cond_2d

    const/4 v4, 0x4

    if-ne v2, v4, :cond_2c

    new-instance v2, LUe2;

    const v4, 0x7f080176

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const v6, 0x7f1300c6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-direct {v2, v4, v6, v5}, LUe2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_17

    :cond_2c
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_2d
    new-instance v2, LUe2;

    const v4, 0x7f08017a

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const v6, 0x7f130113

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-direct {v2, v4, v6, v5}, LUe2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_17

    :cond_2e
    new-instance v2, LUe2;

    const v4, 0x7f080178

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const v5, 0x7f130101

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const v6, 0x7f0604ab

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-direct {v2, v4, v5, v6}, LUe2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_17

    :cond_2f
    new-instance v2, LUe2;

    const v4, 0x7f080174

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const v5, 0x7f1300c1

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const v6, 0x7f060469

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-direct {v2, v4, v5, v6}, LUe2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_17

    :cond_30
    new-instance v2, LUe2;

    const v5, 0x7f080182

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static/range {v36 .. v36}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-direct {v2, v5, v6, v4}, LUe2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_17
    iget-object v4, v2, LUe2;->a:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    iget-object v5, v2, LUe2;->b:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    iget-object v2, v2, LUe2;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    new-instance v6, Lvj1;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const-string v4, " "

    invoke-virtual {v3, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const v4, 0x7f1300c0

    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    const-string v8, "getString(...)"

    invoke-static {v4, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const/4 v10, 0x1

    invoke-static {v3, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v11

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const/16 v14, 0x22

    const/4 v8, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v6 .. v14}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    return-object v6

    :goto_18
    :try_start_6
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    throw v0
.end method
