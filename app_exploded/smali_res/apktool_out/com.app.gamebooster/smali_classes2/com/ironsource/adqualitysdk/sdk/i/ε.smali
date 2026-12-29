.class public final Lcom/ironsource/adqualitysdk/sdk/i/ε;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public ﻐ:Ljava/util/ArrayList;

.field public ﻛ:Lcom/ironsource/adqualitysdk/sdk/i/ᒲ;

.field public final ｋ:Lcom/ironsource/adqualitysdk/sdk/i/ч;

.field public ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/לּ;

.field public final ﾒ:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(Lcom/ironsource/adqualitysdk/sdk/i/ч;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ｋ:Lcom/ironsource/adqualitysdk/sdk/i/ч;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﾒ:Ljava/util/HashMap;

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method

.method public static ﾒ(Z)Ljava/util/ArrayList;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    if-eqz p0, :cond_1

    .line 2
    sget-object p0, Lcom/ironsource/adqualitysdk/sdk/i/ᔉ;->ﾇ:Ljava/util/List;

    .line 3
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 4
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0

    .line 5
    :cond_1
    sget-object p0, Lcom/ironsource/adqualitysdk/sdk/i/ᔉ;->ﾒ:Ljava/lang/String;

    .line 6
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v0
.end method

.method public static ﾒ(Lcom/ironsource/adqualitysdk/sdk/i/ε;Ljava/lang/String;Lcom/ironsource/adqualitysdk/sdk/i/Һ;)V
    .locals 6

    .line 7
    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/לּ;

    const/4 v1, 0x0

    if-eqz v0, :cond_a

    .line 8
    iget-object p2, p2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﱡ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    sget-object v2, Lcom/ironsource/adqualitysdk/sdk/i/ӌ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    if-eq p2, v2, :cond_a

    sget-object v2, Lcom/ironsource/adqualitysdk/sdk/i/ӌ;->ｋ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    if-eq p2, v2, :cond_a

    sget-object v2, Lcom/ironsource/adqualitysdk/sdk/i/ӌ;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    if-ne p2, v2, :cond_0

    goto/16 :goto_3

    .line 9
    :cond_0
    iget-boolean p2, v0, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﻏ:Z

    if-eqz p2, :cond_1

    goto/16 :goto_3

    .line 10
    :cond_1
    sget-object p2, Lcom/ironsource/adqualitysdk/sdk/i/Ł;->ﾒ:Ljava/lang/String;

    .line 11
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v2

    .line 12
    iput-wide v2, v0, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﮐ:J

    .line 13
    iget-object p2, v0, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ｋ:Lcom/ironsource/adqualitysdk/sdk/i/κ;

    .line 14
    iget-object p2, p2, Lcom/ironsource/adqualitysdk/sdk/i/κ;->ﾒ:Landroid/content/Context;

    .line 15
    invoke-static {p2}, Lcom/ironsource/adqualitysdk/sdk/i/ｺ;->ﾒ(Landroid/content/Context;)I

    move-result p2

    .line 16
    iput p2, v0, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﮌ:I

    .line 17
    iget-boolean p2, v0, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﮉ:Z

    if-eqz p2, :cond_4

    iget-boolean p2, v0, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﭴ:Z

    if-nez p2, :cond_4

    .line 18
    iget-object p2, v0, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﻛ:Landroid/os/Handler;

    if-eqz p2, :cond_2

    const/4 v2, 0x0

    .line 19
    invoke-virtual {p2, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 20
    :cond_2
    iget-object p2, v0, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﻛ:Landroid/os/Handler;

    if-nez p2, :cond_3

    goto :goto_0

    .line 21
    :cond_3
    new-instance v2, Lcom/ironsource/adqualitysdk/sdk/i/ﮅ;

    invoke-direct {v2, v0}, Lcom/ironsource/adqualitysdk/sdk/i/ﮅ;-><init>(Lcom/ironsource/adqualitysdk/sdk/i/לּ;)V

    iget v3, v0, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﭸ:I

    int-to-long v3, v3

    invoke-virtual {p2, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 22
    :cond_4
    :goto_0
    iget-boolean p2, v0, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﺙ:Z

    if-nez p2, :cond_5

    goto :goto_3

    .line 23
    :cond_5
    iget-object p2, v0, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/Ч;

    .line 24
    iget-object p2, p2, Lcom/ironsource/adqualitysdk/sdk/i/Ч;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ε;

    .line 25
    iget-object p2, p2, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﾒ:Ljava/util/HashMap;

    if-eqz p2, :cond_7

    .line 26
    invoke-virtual {p2}, Ljava/util/HashMap;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_6

    goto :goto_1

    .line 27
    :cond_6
    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object p2

    invoke-direct {v2, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    goto :goto_2

    .line 28
    :cond_7
    :goto_1
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 29
    :goto_2
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_8
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;

    .line 30
    iget-object v2, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﱡ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    .line 31
    sget-object v3, Lcom/ironsource/adqualitysdk/sdk/i/ӌ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    if-eq v2, v3, :cond_a

    sget-object v3, Lcom/ironsource/adqualitysdk/sdk/i/ӌ;->ｋ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    if-eq v2, v3, :cond_a

    sget-object v3, Lcom/ironsource/adqualitysdk/sdk/i/ӌ;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    if-ne v2, v3, :cond_8

    goto :goto_3

    .line 32
    :cond_9
    invoke-virtual {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﾒ(Z)V

    .line 33
    :cond_a
    :goto_3
    iget-object p2, p0, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﻛ:Lcom/ironsource/adqualitysdk/sdk/i/ᒲ;

    if-eqz p2, :cond_13

    iget-object p2, p0, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﻐ:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_b

    goto/16 :goto_6

    .line 34
    :cond_b
    iget-object p1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﻐ:Ljava/util/ArrayList;

    .line 35
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_c
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    const/4 v0, 0x1

    if-eqz p2, :cond_11

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    .line 36
    invoke-virtual {p0, p2}, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﾒ(Ljava/lang/String;)Lcom/ironsource/adqualitysdk/sdk/i/Һ;

    move-result-object p2

    if-eqz p2, :cond_d

    .line 37
    iget-object p2, p2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﱡ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    .line 38
    sget-object v2, Lcom/ironsource/adqualitysdk/sdk/i/ӌ;->ﻛ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    if-eq p2, v2, :cond_c

    .line 39
    :cond_d
    iget-object p1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﻐ:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_e
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_13

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    .line 40
    invoke-virtual {p0, p2}, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﾒ(Ljava/lang/String;)Lcom/ironsource/adqualitysdk/sdk/i/Һ;

    move-result-object p2

    if-eqz p2, :cond_e

    .line 41
    iget-object p2, p2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﱡ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    .line 42
    sget-object v1, Lcom/ironsource/adqualitysdk/sdk/i/ӌ;->ﻏ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    if-eq p2, v1, :cond_f

    sget-object v1, Lcom/ironsource/adqualitysdk/sdk/i/ӌ;->ﻐ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    if-ne p2, v1, :cond_e

    .line 43
    :cond_f
    iget-object p0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﻛ:Lcom/ironsource/adqualitysdk/sdk/i/ᒲ;

    .line 44
    iput-boolean v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ᒲ;->ﻛ:Z

    .line 45
    new-instance p1, Ljava/util/ArrayList;

    iget-object p2, p0, Lcom/ironsource/adqualitysdk/sdk/i/ᒲ;->ﾇ:Ljava/util/ArrayList;

    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_10
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_13

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/ironsource/adqualitysdk/sdk/i/ᒳ;

    .line 46
    iget-boolean v1, p2, Lcom/ironsource/adqualitysdk/sdk/i/ᒳ;->ﻛ:Z

    if-nez v1, :cond_10

    .line 47
    iput-boolean v0, p2, Lcom/ironsource/adqualitysdk/sdk/i/ᒳ;->ﻛ:Z

    .line 48
    iget-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ᒲ;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ε;

    iget-object p2, p2, Lcom/ironsource/adqualitysdk/sdk/i/ᒳ;->ﾒ:Ljava/lang/String;

    sget-object v2, Lcom/ironsource/adqualitysdk/sdk/i/ԁ;->ﱡ:Lcom/ironsource/adqualitysdk/sdk/i/ԁ;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    new-instance v3, Lcom/ironsource/adqualitysdk/sdk/i/ү;

    invoke-direct {v3, v1, p2, v2}, Lcom/ironsource/adqualitysdk/sdk/i/ү;-><init>(Lcom/ironsource/adqualitysdk/sdk/i/ε;Ljava/lang/String;Lcom/ironsource/adqualitysdk/sdk/i/ԁ;)V

    invoke-static {v3}, Lcom/ironsource/adqualitysdk/sdk/i/n;->ﻛ(Lcom/ironsource/adqualitysdk/sdk/i/ι;)V

    goto :goto_4

    .line 50
    :cond_11
    iget-object p0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﻛ:Lcom/ironsource/adqualitysdk/sdk/i/ᒲ;

    .line 51
    iput-boolean v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ᒲ;->ｋ:Z

    .line 52
    iput-boolean v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ᒲ;->ﻛ:Z

    .line 53
    new-instance p1, Ljava/util/ArrayList;

    iget-object p2, p0, Lcom/ironsource/adqualitysdk/sdk/i/ᒲ;->ﾇ:Ljava/util/ArrayList;

    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 54
    iget-object p2, p0, Lcom/ironsource/adqualitysdk/sdk/i/ᒲ;->ﾇ:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->clear()V

    .line 55
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 56
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_13

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/ironsource/adqualitysdk/sdk/i/ᒳ;

    .line 57
    iget-object v2, p0, Lcom/ironsource/adqualitysdk/sdk/i/ᒲ;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ε;

    iget-object v3, p2, Lcom/ironsource/adqualitysdk/sdk/i/ᒳ;->ﾒ:Ljava/lang/String;

    iget-wide v4, p2, Lcom/ironsource/adqualitysdk/sdk/i/ᒳ;->ｋ:J

    sub-long v4, v0, v4

    .line 58
    invoke-virtual {v2, v3}, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﾒ(Ljava/lang/String;)Lcom/ironsource/adqualitysdk/sdk/i/Һ;

    move-result-object v2

    if-eqz v2, :cond_12

    .line 59
    iput-wide v4, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﭴ:J

    .line 60
    :cond_12
    iget-object p2, p2, Lcom/ironsource/adqualitysdk/sdk/i/ᒳ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ҷ;

    .line 61
    iget-object p2, p2, Lcom/ironsource/adqualitysdk/sdk/i/ҷ;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ব;

    invoke-static {p2}, Lcom/ironsource/adqualitysdk/sdk/i/n;->ﾒ(Lcom/ironsource/adqualitysdk/sdk/i/ι;)V

    goto :goto_5

    :cond_13
    :goto_6
    return-void
.end method


# virtual methods
.method public final declared-synchronized ﾇ(Z)Z
    .locals 3

    monitor-enter p0

    :try_start_0
    invoke-static {p1}, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﾒ(Z)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p0, v1}, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﾒ(Ljava/lang/String;)Lcom/ironsource/adqualitysdk/sdk/i/Һ;

    move-result-object v1

    if-eqz v1, :cond_5

    iget-object v1, v1, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﱡ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    sget-object v2, Lcom/ironsource/adqualitysdk/sdk/i/ӌ;->ﻛ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    if-eq v1, v2, :cond_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_1
    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﾒ:Ljava/util/HashMap;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    goto :goto_0

    :cond_4
    invoke-virtual {p0, v1}, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﾒ(Ljava/lang/String;)Lcom/ironsource/adqualitysdk/sdk/i/Һ;

    move-result-object v1

    if-eqz v1, :cond_3

    iget-object v1, v1, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﱡ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    sget-object v2, Lcom/ironsource/adqualitysdk/sdk/i/ӌ;->ﻛ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne v1, v2, :cond_3

    const/4 p1, 0x1

    goto :goto_2

    :cond_5
    :goto_1
    const/4 p1, 0x0

    :goto_2
    monitor-exit p0

    return p1

    :goto_3
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final ﾒ(Ljava/lang/String;)Lcom/ironsource/adqualitysdk/sdk/i/Һ;
    .locals 1

    .line 111
    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﾒ:Ljava/util/HashMap;

    if-eqz v0, :cond_0

    .line 112
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/adqualitysdk/sdk/i/Һ;

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final ﾒ()Lorg/json/JSONObject;
    .locals 13

    .line 62
    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v0

    .line 63
    iget-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ﾒ:Ljava/util/HashMap;

    if-eqz v1, :cond_1

    .line 64
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    .line 65
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    goto :goto_1

    .line 66
    :cond_1
    :goto_0
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 67
    :goto_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;

    .line 68
    iget-object v3, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﾒ:Ljava/lang/String;

    .line 69
    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v4

    .line 70
    :try_start_0
    sget-object v5, Lcom/ironsource/adqualitysdk/sdk/i/ﮆ;->ᖸ:Ljava/lang/String;

    .line 71
    iget-object v6, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ｋ:Ljava/lang/String;

    .line 72
    invoke-virtual {v4, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 73
    iget-boolean v5, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﮐ:Z

    if-eqz v5, :cond_2

    .line 74
    const-string v5, "kAFuHrlF\n"

    const-string v6, "82ANdtwh7os=\n"

    invoke-static {v5, v6}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x1

    invoke-virtual {v4, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 75
    :cond_2
    const-string v5, "BkdaLSD9\n"

    const-string v6, "dTM7WVWOeeY=\n"

    invoke-static {v5, v6}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 76
    iget-object v6, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﱡ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    invoke-virtual {v6}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v6

    .line 77
    invoke-virtual {v4, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 78
    iget-object v5, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﱟ:Lcom/ironsource/adqualitysdk/sdk/i/ԁ;

    .line 79
    sget-object v6, Lcom/ironsource/adqualitysdk/sdk/i/ԁ;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ԁ;

    if-eq v5, v6, :cond_5

    .line 80
    const-string v5, "1Wf4bYQ=\n"

    const-string v6, "sBWKAva8/rs=\n"

    invoke-static {v5, v6}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 81
    iget-object v6, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﱡ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    sget-object v7, Lcom/ironsource/adqualitysdk/sdk/i/ӌ;->ﻏ:Lcom/ironsource/adqualitysdk/sdk/i/ӌ;

    if-ne v6, v7, :cond_3

    .line 82
    iget-object v6, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﱟ:Lcom/ironsource/adqualitysdk/sdk/i/ԁ;

    invoke-virtual {v6}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v6

    goto :goto_3

    :cond_3
    const/4 v6, 0x0

    .line 83
    :goto_3
    invoke-virtual {v4, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 84
    iget-object v5, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﱟ:Lcom/ironsource/adqualitysdk/sdk/i/ԁ;

    .line 85
    sget-object v6, Lcom/ironsource/adqualitysdk/sdk/i/ԁ;->ｋ:Lcom/ironsource/adqualitysdk/sdk/i/ԁ;

    if-eq v5, v6, :cond_4

    .line 86
    sget-object v6, Lcom/ironsource/adqualitysdk/sdk/i/ԁ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ԁ;

    if-ne v5, v6, :cond_5

    .line 87
    :cond_4
    sget-object v5, Lcom/ironsource/adqualitysdk/sdk/i/ﮆ;->ᖭ:Ljava/lang/String;

    .line 88
    iget-object v6, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﻛ:Ljava/lang/String;

    .line 89
    invoke-virtual {v4, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 90
    iget-object v5, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﱟ:Lcom/ironsource/adqualitysdk/sdk/i/ԁ;

    .line 91
    sget-object v6, Lcom/ironsource/adqualitysdk/sdk/i/ԁ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ԁ;

    if-ne v5, v6, :cond_5

    .line 92
    const-string v5, "Hd0nwtpjYW4=\n"

    const-string v6, "b7hWtqoVBBw=\n"

    invoke-static {v5, v6}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 93
    iget-object v6, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﺙ:Ljava/lang/String;

    .line 94
    invoke-virtual {v4, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 95
    :cond_5
    iget-wide v5, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﮉ:J

    const-wide/16 v7, 0x0

    cmp-long v5, v5, v7

    if-lez v5, :cond_6

    .line 96
    iget-boolean v5, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﮐ:Z

    if-nez v5, :cond_6

    .line 97
    const-string v5, "qb8=\n"

    const-string/jumbo v6, "z8tw7sHgH78=\n"

    invoke-static {v5, v6}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 98
    iget-wide v9, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﮉ:J

    .line 99
    iget-wide v11, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﮌ:J

    sub-long/2addr v9, v11

    .line 100
    invoke-virtual {v4, v5, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 101
    :cond_6
    iget-wide v5, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﭸ:J

    cmp-long v5, v5, v7

    if-lez v5, :cond_7

    .line 102
    const-string v5, "KyY=\n"

    const-string v6, "QlLEgy2BJHM=\n"

    invoke-static {v5, v6}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 103
    iget-wide v9, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﭸ:J

    .line 104
    iget-wide v11, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﮉ:J

    sub-long/2addr v9, v11

    .line 105
    invoke-virtual {v4, v5, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 106
    :cond_7
    iget-wide v5, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﭴ:J

    cmp-long v5, v5, v7

    if-ltz v5, :cond_8

    .line 107
    const-string v5, "f/uY\n"

    const-string v6, "DIzsSDBz8VY=\n"

    invoke-static {v5, v6}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 108
    iget-wide v6, v2, Lcom/ironsource/adqualitysdk/sdk/i/Һ;->ﭴ:J

    .line 109
    invoke-virtual {v4, v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 110
    :catch_0
    :cond_8
    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_2

    :cond_9
    return-object v0
.end method
