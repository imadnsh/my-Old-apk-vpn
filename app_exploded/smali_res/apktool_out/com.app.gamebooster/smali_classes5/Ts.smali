.class public final LTs;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LUs;
.implements LnI0;
.implements LYk;
.implements LlI0;
.implements LmI0;
.implements LxY0;
.implements LsX;
.implements LX22;
.implements Lax;
.implements Lfi0;
.implements Lbo2;
.implements LB32;


# static fields
.field public static final f:[Ljava/lang/String;

.field public static final g:LTA1;

.field public static final h:LUi2;

.field public static final i:Lu12;


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    const-string v0, "key"

    const-string v1, "metadata"

    const-string v2, "id"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, LTs;->f:[Ljava/lang/String;

    new-instance v0, LTA1;

    const/16 v1, 0x1c

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    sput-object v0, LTs;->g:LTA1;

    new-instance v0, LUi2;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LUi2;-><init>(I)V

    sput-object v0, LTs;->h:LUi2;

    new-instance v0, Lu12;

    const-string v1, "_root_"

    invoke-direct {v0, v1}, Lu12;-><init>(Ljava/lang/String;)V

    sput-object v0, LTs;->i:Lu12;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    iput p1, p0, LTs;->a:I

    sparse-switch p1, :sswitch_data_0

    .line 24
    new-instance p1, LV3;

    const/4 v0, 0x0

    .line 25
    invoke-direct {p1, v0}, LV3;-><init>(I)V

    .line 26
    invoke-static {p1}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LTs;->c:Ljava/lang/Object;

    .line 29
    new-instance v0, Ljava/lang/ref/ReferenceQueue;

    invoke-direct {v0}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    iput-object v0, p0, LTs;->d:Ljava/lang/Object;

    .line 30
    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    .line 31
    new-instance v0, LW3;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LW3;-><init>(Ljava/lang/Object;I)V

    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void

    .line 32
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    .line 34
    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, LTs;->c:Ljava/lang/Object;

    .line 35
    new-instance p1, LIn1;

    invoke-direct {p1}, LIn1;-><init>()V

    iput-object p1, p0, LTs;->d:Ljava/lang/Object;

    return-void

    .line 36
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    new-instance p1, Landroidx/core/util/Pools$SimplePool;

    const/16 v0, 0xa

    invoke-direct {p1, v0}, Landroidx/core/util/Pools$SimplePool;-><init>(I)V

    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    .line 38
    new-instance p1, LcU1;

    const/4 v0, 0x0

    .line 39
    invoke-direct {p1, v0}, LcU1;-><init>(I)V

    .line 40
    iput-object p1, p0, LTs;->c:Ljava/lang/Object;

    .line 41
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LTs;->d:Ljava/lang/Object;

    .line 42
    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    return-void

    .line 43
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void

    :sswitch_data_0
    .sparse-switch
        0xb -> :sswitch_2
        0xf -> :sswitch_1
        0x16 -> :sswitch_0
    .end sparse-switch
.end method

.method public constructor <init>(LAK;Ljava/util/List;)V
    .locals 1

    const/16 v0, 0xd

    iput v0, p0, LTs;->a:I

    .line 360
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 361
    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    .line 362
    new-instance p1, Lj41;

    invoke-direct {p1}, Lj41;-><init>()V

    .line 363
    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    .line 364
    invoke-static {}, LC90;->a()LQA;

    move-result-object p1

    iput-object p1, p0, LTs;->c:Ljava/lang/Object;

    .line 365
    check-cast p2, Ljava/lang/Iterable;

    invoke-static {p2}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LTs;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LAZ1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LTs;->a:I

    .line 366
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 367
    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    .line 368
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LTs;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LBS;)V
    .locals 1

    const/16 v0, 0x1c

    iput v0, p0, LTs;->a:I

    .line 44
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    .line 45
    new-instance p1, LCU1;

    .line 46
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 47
    iput-object p1, p0, LTs;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LOk;LTs;Ljava/util/ArrayList;)V
    .locals 1

    const/16 v0, 0x8

    iput v0, p0, LTs;->a:I

    .line 294
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 295
    iput-object p1, p0, LTs;->c:Ljava/lang/Object;

    iput-object p2, p0, LTs;->d:Ljava/lang/Object;

    iput-object p3, p0, LTs;->e:Ljava/lang/Object;

    .line 296
    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LV91;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/16 v2, 0x14

    iput v2, v0, LTs;->a:I

    .line 81
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 82
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 83
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    iput-object v2, v0, LTs;->e:Ljava/lang/Object;

    .line 84
    iput-object v1, v0, LTs;->d:Ljava/lang/Object;

    .line 85
    iget-object v2, v1, LV91;->a:Landroid/content/Context;

    iget-object v3, v1, LV91;->x:Ljava/util/ArrayList;

    iget-object v4, v1, LV91;->c:Ljava/util/ArrayList;

    iget-object v5, v1, LV91;->d:Ljava/util/ArrayList;

    iput-object v2, v0, LTs;->b:Ljava/lang/Object;

    .line 86
    iget-object v6, v1, LV91;->t:Ljava/lang/String;

    .line 87
    new-instance v7, Landroid/app/Notification$Builder;

    invoke-direct {v7, v2, v6}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 88
    iput-object v7, v0, LTs;->c:Ljava/lang/Object;

    .line 89
    iget-object v6, v1, LV91;->w:Landroid/app/Notification;

    .line 90
    iget-wide v8, v6, Landroid/app/Notification;->when:J

    invoke-virtual {v7, v8, v9}, Landroid/app/Notification$Builder;->setWhen(J)Landroid/app/Notification$Builder;

    move-result-object v8

    iget v9, v6, Landroid/app/Notification;->icon:I

    iget v10, v6, Landroid/app/Notification;->iconLevel:I

    .line 91
    invoke-virtual {v8, v9, v10}, Landroid/app/Notification$Builder;->setSmallIcon(II)Landroid/app/Notification$Builder;

    move-result-object v8

    iget-object v9, v6, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 92
    invoke-virtual {v8, v9}, Landroid/app/Notification$Builder;->setContent(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    move-result-object v8

    iget-object v9, v6, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    const/4 v10, 0x0

    .line 93
    invoke-virtual {v8, v9, v10}, Landroid/app/Notification$Builder;->setTicker(Ljava/lang/CharSequence;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    move-result-object v8

    iget-object v9, v6, Landroid/app/Notification;->vibrate:[J

    .line 94
    invoke-virtual {v8, v9}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    move-result-object v8

    iget v9, v6, Landroid/app/Notification;->ledARGB:I

    iget v11, v6, Landroid/app/Notification;->ledOnMS:I

    iget v12, v6, Landroid/app/Notification;->ledOffMS:I

    .line 95
    invoke-virtual {v8, v9, v11, v12}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    move-result-object v8

    iget v9, v6, Landroid/app/Notification;->flags:I

    and-int/lit8 v9, v9, 0x2

    const/4 v11, 0x1

    const/4 v12, 0x0

    if-eqz v9, :cond_0

    move v9, v11

    goto :goto_0

    :cond_0
    move v9, v12

    .line 96
    :goto_0
    invoke-virtual {v8, v9}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    move-result-object v8

    iget v9, v6, Landroid/app/Notification;->flags:I

    and-int/lit8 v9, v9, 0x8

    if-eqz v9, :cond_1

    move v9, v11

    goto :goto_1

    :cond_1
    move v9, v12

    .line 97
    :goto_1
    invoke-virtual {v8, v9}, Landroid/app/Notification$Builder;->setOnlyAlertOnce(Z)Landroid/app/Notification$Builder;

    move-result-object v8

    iget v9, v6, Landroid/app/Notification;->flags:I

    and-int/lit8 v9, v9, 0x10

    if-eqz v9, :cond_2

    move v9, v11

    goto :goto_2

    :cond_2
    move v9, v12

    .line 98
    :goto_2
    invoke-virtual {v8, v9}, Landroid/app/Notification$Builder;->setAutoCancel(Z)Landroid/app/Notification$Builder;

    move-result-object v8

    iget v9, v6, Landroid/app/Notification;->defaults:I

    .line 99
    invoke-virtual {v8, v9}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    move-result-object v8

    iget-object v9, v1, LV91;->e:Ljava/lang/CharSequence;

    .line 100
    invoke-virtual {v8, v9}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v8

    iget-object v9, v1, LV91;->f:Ljava/lang/CharSequence;

    .line 101
    invoke-virtual {v8, v9}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v8

    .line 102
    invoke-virtual {v8, v10}, Landroid/app/Notification$Builder;->setContentInfo(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v8

    iget-object v9, v1, LV91;->g:Landroid/app/PendingIntent;

    .line 103
    invoke-virtual {v8, v9}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v8

    iget-object v9, v6, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    .line 104
    invoke-virtual {v8, v9}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v8

    iget v9, v6, Landroid/app/Notification;->flags:I

    and-int/lit16 v9, v9, 0x80

    if-eqz v9, :cond_3

    goto :goto_3

    :cond_3
    move v11, v12

    .line 105
    :goto_3
    invoke-virtual {v8, v10, v11}, Landroid/app/Notification$Builder;->setFullScreenIntent(Landroid/app/PendingIntent;Z)Landroid/app/Notification$Builder;

    move-result-object v8

    iget v9, v1, LV91;->i:I

    .line 106
    invoke-virtual {v8, v9}, Landroid/app/Notification$Builder;->setNumber(I)Landroid/app/Notification$Builder;

    move-result-object v8

    .line 107
    invoke-virtual {v8, v12, v12, v12}, Landroid/app/Notification$Builder;->setProgress(IIZ)Landroid/app/Notification$Builder;

    .line 108
    iget-object v8, v1, LV91;->h:Landroidx/core/graphics/drawable/IconCompat;

    if-nez v8, :cond_4

    move-object v2, v10

    goto :goto_4

    :cond_4
    invoke-virtual {v8, v2}, Landroidx/core/graphics/drawable/IconCompat;->e(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    move-result-object v2

    .line 109
    :goto_4
    invoke-virtual {v7, v2}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/drawable/Icon;)Landroid/app/Notification$Builder;

    .line 110
    invoke-virtual {v7, v10}, Landroid/app/Notification$Builder;->setSubText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v2

    .line 111
    invoke-virtual {v2, v12}, Landroid/app/Notification$Builder;->setUsesChronometer(Z)Landroid/app/Notification$Builder;

    move-result-object v2

    .line 112
    iget v7, v1, LV91;->j:I

    invoke-virtual {v2, v7}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    .line 113
    iget-object v2, v1, LV91;->b:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    const-string v9, "android.support.allowGeneratedReplies"

    if-eqz v7, :cond_b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LP91;

    .line 114
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 115
    iget-object v14, v7, LP91;->b:Landroidx/core/graphics/drawable/IconCompat;

    if-nez v14, :cond_5

    .line 116
    iget v14, v7, LP91;->e:I

    if-eqz v14, :cond_5

    .line 117
    invoke-static {v14}, Landroidx/core/graphics/drawable/IconCompat;->a(I)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v14

    iput-object v14, v7, LP91;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 118
    :cond_5
    iget-object v14, v7, LP91;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 119
    iget-boolean v15, v7, LP91;->c:Z

    iget-object v8, v7, LP91;->a:Landroid/os/Bundle;

    if-eqz v14, :cond_6

    .line 120
    invoke-virtual {v14, v10}, Landroidx/core/graphics/drawable/IconCompat;->e(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    move-result-object v14

    goto :goto_6

    :cond_6
    move-object v14, v10

    .line 121
    :goto_6
    iget-object v10, v7, LP91;->f:Ljava/lang/CharSequence;

    .line 122
    iget-object v11, v7, LP91;->g:Landroid/app/PendingIntent;

    .line 123
    new-instance v12, Landroid/app/Notification$Action$Builder;

    invoke-direct {v12, v14, v10, v11}, Landroid/app/Notification$Action$Builder;-><init>(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    if-eqz v8, :cond_7

    .line 124
    new-instance v10, Landroid/os/Bundle;

    invoke-direct {v10, v8}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    goto :goto_7

    .line 125
    :cond_7
    new-instance v10, Landroid/os/Bundle;

    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    .line 126
    :goto_7
    invoke-virtual {v10, v9, v15}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 127
    invoke-virtual {v12, v15}, Landroid/app/Notification$Action$Builder;->setAllowGeneratedReplies(Z)Landroid/app/Notification$Action$Builder;

    .line 128
    const-string v8, "android.support.action.semanticAction"

    const/4 v9, 0x0

    invoke-virtual {v10, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const/16 v8, 0x1c

    if-lt v13, v8, :cond_8

    .line 129
    invoke-static {v12}, LlF;->s(Landroid/app/Notification$Action$Builder;)V

    :cond_8
    const/16 v8, 0x1d

    if-lt v13, v8, :cond_9

    .line 130
    invoke-static {v12}, LIg;->z(Landroid/app/Notification$Action$Builder;)V

    :cond_9
    const/16 v8, 0x1f

    if-lt v13, v8, :cond_a

    .line 131
    invoke-static {v12}, Lwe;->e(Landroid/app/Notification$Action$Builder;)V

    .line 132
    :cond_a
    const-string v8, "android.support.action.showsUserInterface"

    .line 133
    iget-boolean v7, v7, LP91;->d:Z

    .line 134
    invoke-virtual {v10, v8, v7}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 135
    invoke-virtual {v12, v10}, Landroid/app/Notification$Action$Builder;->addExtras(Landroid/os/Bundle;)Landroid/app/Notification$Action$Builder;

    .line 136
    iget-object v7, v0, LTs;->c:Ljava/lang/Object;

    check-cast v7, Landroid/app/Notification$Builder;

    .line 137
    invoke-virtual {v12}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    move-result-object v8

    .line 138
    invoke-virtual {v7, v8}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    const/4 v10, 0x0

    const/4 v12, 0x0

    goto :goto_5

    .line 139
    :cond_b
    iget-object v2, v1, LV91;->q:Landroid/os/Bundle;

    if-eqz v2, :cond_c

    .line 140
    iget-object v7, v0, LTs;->e:Ljava/lang/Object;

    check-cast v7, Landroid/os/Bundle;

    invoke-virtual {v7, v2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 141
    :cond_c
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 142
    iget-object v7, v0, LTs;->c:Ljava/lang/Object;

    check-cast v7, Landroid/app/Notification$Builder;

    iget-boolean v8, v1, LV91;->k:Z

    invoke-virtual {v7, v8}, Landroid/app/Notification$Builder;->setShowWhen(Z)Landroid/app/Notification$Builder;

    .line 143
    iget-object v7, v0, LTs;->c:Ljava/lang/Object;

    check-cast v7, Landroid/app/Notification$Builder;

    iget-boolean v8, v1, LV91;->o:Z

    .line 144
    invoke-virtual {v7, v8}, Landroid/app/Notification$Builder;->setLocalOnly(Z)Landroid/app/Notification$Builder;

    .line 145
    iget-object v7, v0, LTs;->c:Ljava/lang/Object;

    check-cast v7, Landroid/app/Notification$Builder;

    iget-object v8, v1, LV91;->m:Ljava/lang/String;

    .line 146
    invoke-virtual {v7, v8}, Landroid/app/Notification$Builder;->setGroup(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 147
    iget-object v7, v0, LTs;->c:Ljava/lang/Object;

    check-cast v7, Landroid/app/Notification$Builder;

    const/4 v8, 0x0

    .line 148
    invoke-virtual {v7, v8}, Landroid/app/Notification$Builder;->setSortKey(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 149
    iget-object v7, v0, LTs;->c:Ljava/lang/Object;

    check-cast v7, Landroid/app/Notification$Builder;

    iget-boolean v8, v1, LV91;->n:Z

    .line 150
    invoke-virtual {v7, v8}, Landroid/app/Notification$Builder;->setGroupSummary(Z)Landroid/app/Notification$Builder;

    .line 151
    iget-object v7, v0, LTs;->c:Ljava/lang/Object;

    check-cast v7, Landroid/app/Notification$Builder;

    iget-object v8, v1, LV91;->p:Ljava/lang/String;

    .line 152
    invoke-virtual {v7, v8}, Landroid/app/Notification$Builder;->setCategory(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 153
    iget-object v7, v0, LTs;->c:Ljava/lang/Object;

    check-cast v7, Landroid/app/Notification$Builder;

    iget v8, v1, LV91;->r:I

    .line 154
    invoke-virtual {v7, v8}, Landroid/app/Notification$Builder;->setColor(I)Landroid/app/Notification$Builder;

    .line 155
    iget-object v7, v0, LTs;->c:Ljava/lang/Object;

    check-cast v7, Landroid/app/Notification$Builder;

    iget v8, v1, LV91;->s:I

    .line 156
    invoke-virtual {v7, v8}, Landroid/app/Notification$Builder;->setVisibility(I)Landroid/app/Notification$Builder;

    .line 157
    iget-object v7, v0, LTs;->c:Ljava/lang/Object;

    check-cast v7, Landroid/app/Notification$Builder;

    const/4 v8, 0x0

    .line 158
    invoke-virtual {v7, v8}, Landroid/app/Notification$Builder;->setPublicVersion(Landroid/app/Notification;)Landroid/app/Notification$Builder;

    .line 159
    iget-object v7, v0, LTs;->c:Ljava/lang/Object;

    check-cast v7, Landroid/app/Notification$Builder;

    iget-object v8, v6, Landroid/app/Notification;->sound:Landroid/net/Uri;

    iget-object v6, v6, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    .line 160
    invoke-virtual {v7, v8, v6}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)Landroid/app/Notification$Builder;

    const/16 v8, 0x1c

    if-ge v2, v8, :cond_11

    if-nez v4, :cond_d

    const/4 v2, 0x0

    goto :goto_8

    .line 161
    :cond_d
    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v6

    invoke-direct {v2, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 162
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-nez v7, :cond_10

    :goto_8
    if-nez v2, :cond_e

    goto :goto_9

    :cond_e
    if-nez v3, :cond_f

    move-object v3, v2

    goto :goto_9

    .line 163
    :cond_f
    new-instance v6, Lgi;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v7

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v8

    add-int/2addr v8, v7

    invoke-direct {v6, v8}, Lgi;-><init>(I)V

    .line 164
    invoke-virtual {v6, v2}, Lgi;->addAll(Ljava/util/Collection;)Z

    .line 165
    invoke-virtual {v6, v3}, Lgi;->addAll(Ljava/util/Collection;)Z

    .line 166
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    goto :goto_9

    .line 167
    :cond_10
    invoke-static {v6}, LGD0;->d(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    move-result-object v1

    .line 168
    throw v1

    :cond_11
    :goto_9
    if-eqz v3, :cond_12

    .line 169
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_12

    .line 170
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_12

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 171
    iget-object v6, v0, LTs;->c:Ljava/lang/Object;

    check-cast v6, Landroid/app/Notification$Builder;

    .line 172
    invoke-virtual {v6, v3}, Landroid/app/Notification$Builder;->addPerson(Ljava/lang/String;)Landroid/app/Notification$Builder;

    goto :goto_a

    .line 173
    :cond_12
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-lez v2, :cond_1a

    .line 174
    iget-object v2, v1, LV91;->q:Landroid/os/Bundle;

    if-nez v2, :cond_13

    .line 175
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    iput-object v2, v1, LV91;->q:Landroid/os/Bundle;

    .line 176
    :cond_13
    iget-object v2, v1, LV91;->q:Landroid/os/Bundle;

    .line 177
    const-string v3, "android.car.EXTENSIONS"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v2

    if-nez v2, :cond_14

    .line 178
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 179
    :cond_14
    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6, v2}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 180
    new-instance v7, Landroid/os/Bundle;

    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    const/4 v8, 0x0

    .line 181
    :goto_b
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v10

    if-ge v8, v10, :cond_18

    .line 182
    invoke-static {v8}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v10

    .line 183
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LP91;

    .line 184
    new-instance v12, Landroid/os/Bundle;

    invoke-direct {v12}, Landroid/os/Bundle;-><init>()V

    .line 185
    iget-object v13, v11, LP91;->b:Landroidx/core/graphics/drawable/IconCompat;

    if-nez v13, :cond_15

    .line 186
    iget v13, v11, LP91;->e:I

    if-eqz v13, :cond_15

    .line 187
    invoke-static {v13}, Landroidx/core/graphics/drawable/IconCompat;->a(I)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v13

    iput-object v13, v11, LP91;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 188
    :cond_15
    iget-object v13, v11, LP91;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 189
    iget-object v14, v11, LP91;->a:Landroid/os/Bundle;

    if-eqz v13, :cond_16

    .line 190
    invoke-virtual {v13}, Landroidx/core/graphics/drawable/IconCompat;->b()I

    move-result v13

    goto :goto_c

    :cond_16
    const/4 v13, 0x0

    :goto_c
    const-string v15, "icon"

    invoke-virtual {v12, v15, v13}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 191
    const-string v13, "title"

    .line 192
    iget-object v15, v11, LP91;->f:Ljava/lang/CharSequence;

    .line 193
    invoke-virtual {v12, v13, v15}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 194
    const-string v13, "actionIntent"

    .line 195
    iget-object v15, v11, LP91;->g:Landroid/app/PendingIntent;

    .line 196
    invoke-virtual {v12, v13, v15}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    if-eqz v14, :cond_17

    .line 197
    new-instance v13, Landroid/os/Bundle;

    invoke-direct {v13, v14}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    goto :goto_d

    .line 198
    :cond_17
    new-instance v13, Landroid/os/Bundle;

    invoke-direct {v13}, Landroid/os/Bundle;-><init>()V

    .line 199
    :goto_d
    iget-boolean v14, v11, LP91;->c:Z

    .line 200
    invoke-virtual {v13, v9, v14}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 201
    const-string v14, "extras"

    invoke-virtual {v12, v14, v13}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 202
    const-string v13, "remoteInputs"

    const/4 v14, 0x0

    invoke-virtual {v12, v13, v14}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 203
    const-string v13, "showsUserInterface"

    .line 204
    iget-boolean v11, v11, LP91;->d:Z

    .line 205
    invoke-virtual {v12, v13, v11}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 206
    const-string v11, "semanticAction"

    const/4 v13, 0x0

    invoke-virtual {v12, v11, v13}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 207
    invoke-virtual {v7, v10, v12}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    add-int/lit8 v8, v8, 0x1

    goto :goto_b

    .line 208
    :cond_18
    const-string v5, "invisible_actions"

    invoke-virtual {v2, v5, v7}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 209
    invoke-virtual {v6, v5, v7}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 210
    iget-object v5, v1, LV91;->q:Landroid/os/Bundle;

    if-nez v5, :cond_19

    .line 211
    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    iput-object v5, v1, LV91;->q:Landroid/os/Bundle;

    .line 212
    :cond_19
    iget-object v5, v1, LV91;->q:Landroid/os/Bundle;

    .line 213
    invoke-virtual {v5, v3, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 214
    iget-object v2, v0, LTs;->e:Ljava/lang/Object;

    check-cast v2, Landroid/os/Bundle;

    invoke-virtual {v2, v3, v6}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 215
    :cond_1a
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 216
    iget-object v3, v0, LTs;->c:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    iget-object v5, v1, LV91;->q:Landroid/os/Bundle;

    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setExtras(Landroid/os/Bundle;)Landroid/app/Notification$Builder;

    .line 217
    iget-object v3, v0, LTs;->c:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    const/4 v8, 0x0

    .line 218
    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setRemoteInputHistory([Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 219
    iget-object v3, v0, LTs;->c:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    const/4 v9, 0x0

    .line 220
    invoke-virtual {v3, v9}, Landroid/app/Notification$Builder;->setBadgeIconType(I)Landroid/app/Notification$Builder;

    .line 221
    iget-object v3, v0, LTs;->c:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    .line 222
    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setSettingsText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 223
    iget-object v3, v0, LTs;->c:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    .line 224
    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setShortcutId(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 225
    iget-object v3, v0, LTs;->c:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    const-wide/16 v5, 0x0

    .line 226
    invoke-virtual {v3, v5, v6}, Landroid/app/Notification$Builder;->setTimeoutAfter(J)Landroid/app/Notification$Builder;

    .line 227
    iget-object v3, v0, LTs;->c:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    iget v5, v1, LV91;->u:I

    .line 228
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setGroupAlertBehavior(I)Landroid/app/Notification$Builder;

    .line 229
    iget-object v3, v1, LV91;->t:Ljava/lang/String;

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_1b

    .line 230
    iget-object v3, v0, LTs;->c:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    const/4 v8, 0x0

    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;)Landroid/app/Notification$Builder;

    move-result-object v3

    const/4 v9, 0x0

    .line 231
    invoke-virtual {v3, v9}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    move-result-object v3

    .line 232
    invoke-virtual {v3, v9, v9, v9}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    move-result-object v3

    .line 233
    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    :cond_1b
    const/16 v8, 0x1c

    if-lt v2, v8, :cond_1c

    .line 234
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_1d

    :cond_1c
    const/16 v8, 0x1d

    goto :goto_e

    .line 235
    :cond_1d
    invoke-static {v3}, LGD0;->d(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    move-result-object v1

    .line 236
    throw v1

    :goto_e
    if-lt v2, v8, :cond_1e

    .line 237
    iget-object v3, v0, LTs;->c:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    iget-boolean v1, v1, LV91;->v:Z

    invoke-static {v3, v1}, LIg;->w(Landroid/app/Notification$Builder;Z)V

    .line 238
    iget-object v1, v0, LTs;->c:Ljava/lang/Object;

    check-cast v1, Landroid/app/Notification$Builder;

    invoke-static {v1}, LIg;->y(Landroid/app/Notification$Builder;)V

    :cond_1e
    const/16 v1, 0x24

    if-lt v2, v1, :cond_1f

    .line 239
    iget-object v1, v0, LTs;->c:Ljava/lang/Object;

    check-cast v1, Landroid/app/Notification$Builder;

    invoke-static {v1}, LW2;->e(Landroid/app/Notification$Builder;)V

    :cond_1f
    return-void
.end method

.method public constructor <init>(LXR;)V
    .locals 5

    const/16 v0, 0xe

    iput v0, p0, LTs;->a:I

    .line 329
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    .line 330
    iget-object v0, p1, LXR;->e:LUt1;

    .line 331
    iget-object v0, v0, LUt1;->t:Ljava/util/List;

    .line 332
    const-string v1, "getEnumEntryList(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    const/16 v1, 0xa

    .line 333
    invoke-static {v0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-static {v1}, LgW0;->e0(I)I

    move-result v1

    const/16 v2, 0x10

    if-ge v1, v2, :cond_0

    move v1, v2

    .line 334
    :cond_0
    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 335
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 336
    move-object v3, v1

    check-cast v3, Lfu1;

    .line 337
    iget-object v4, p1, LXR;->l:LBL0;

    .line 338
    iget-object v4, v4, LBL0;->b:Ljava/lang/Object;

    check-cast v4, Lq41;

    .line 339
    iget v3, v3, Lfu1;->d:I

    .line 340
    invoke-static {v4, v3}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v3

    .line 341
    invoke-interface {v2, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 342
    :cond_1
    iput-object v2, p0, LTs;->b:Ljava/lang/Object;

    .line 343
    iget-object p1, p0, LTs;->e:Ljava/lang/Object;

    check-cast p1, LXR;

    .line 344
    iget-object v0, p1, LXR;->l:LBL0;

    .line 345
    iget-object v0, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    .line 346
    iget-object v0, v0, LMR;->a:Ljava/lang/Object;

    check-cast v0, LyR0;

    .line 347
    new-instance v1, Ld2;

    const/4 v2, 0x4

    invoke-direct {v1, v2, p0, p1}, Ld2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, LyR0;->c(Lkotlin/jvm/functions/Function1;)LwR0;

    move-result-object p1

    iput-object p1, p0, LTs;->c:Ljava/lang/Object;

    .line 348
    iget-object p1, p0, LTs;->e:Ljava/lang/Object;

    check-cast p1, LXR;

    .line 349
    iget-object p1, p1, LXR;->l:LBL0;

    .line 350
    iget-object p1, p1, LBL0;->a:Ljava/lang/Object;

    check-cast p1, LMR;

    .line 351
    iget-object p1, p1, LMR;->a:Ljava/lang/Object;

    check-cast p1, LyR0;

    .line 352
    new-instance v0, Li2;

    const/16 v1, 0x8

    invoke-direct {v0, p0, v1}, Li2;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 353
    new-instance v1, LvR0;

    .line 354
    invoke-direct {v1, p1, v0}, LuR0;-><init>(LyR0;Lte0;)V

    .line 355
    iput-object v1, p0, LTs;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LXx2;Lo41;LOk;)V
    .locals 1

    const/16 v0, 0x9

    iput v0, p0, LTs;->a:I

    .line 291
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 292
    iput-object p1, p0, LTs;->c:Ljava/lang/Object;

    iput-object p2, p0, LTs;->d:Ljava/lang/Object;

    iput-object p3, p0, LTs;->e:Ljava/lang/Object;

    .line 293
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LYc;LbH;)V
    .locals 1

    const/4 v0, 0x7

    iput v0, p0, LTs;->a:I

    .line 278
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 279
    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    .line 280
    iput-object p2, p0, LTs;->c:Ljava/lang/Object;

    .line 281
    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    .line 282
    new-instance p1, LT41;

    const/4 p2, 0x4

    invoke-direct {p1, p0, p2}, LT41;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LTs;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/16 v0, 0x15

    iput v0, p0, LTs;->a:I

    const-string v0, "appContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    .line 3
    invoke-static {p1}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "getDefaultSharedPreferences(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, LTs;->c:Ljava/lang/Object;

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    const-string v0, "getPackageName(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LTs;->d:Ljava/lang/Object;

    .line 5
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/graphics/Typeface;Lj01;)V
    .locals 7

    const/16 v0, 0x12

    iput v0, p0, LTs;->a:I

    .line 248
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 249
    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    .line 250
    iput-object p2, p0, LTs;->b:Ljava/lang/Object;

    .line 251
    new-instance p1, Lm01;

    const/16 v0, 0x400

    invoke-direct {p1, v0}, Lm01;-><init>(I)V

    iput-object p1, p0, LTs;->d:Ljava/lang/Object;

    const/4 p1, 0x6

    .line 252
    invoke-virtual {p2, p1}, LFV0;->a(I)I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 253
    iget v2, p2, LFV0;->a:I

    add-int/2addr v0, v2

    .line 254
    iget-object v2, p2, LFV0;->d:Ljava/lang/Object;

    check-cast v2, Ljava/nio/ByteBuffer;

    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v2

    add-int/2addr v2, v0

    .line 255
    iget-object v0, p2, LFV0;->d:Ljava/lang/Object;

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    mul-int/lit8 v0, v0, 0x2

    .line 256
    new-array v0, v0, [C

    iput-object v0, p0, LTs;->c:Ljava/lang/Object;

    .line 257
    invoke-virtual {p2, p1}, LFV0;->a(I)I

    move-result p1

    if-eqz p1, :cond_1

    .line 258
    iget v0, p2, LFV0;->a:I

    add-int/2addr p1, v0

    .line 259
    iget-object v0, p2, LFV0;->d:Ljava/lang/Object;

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v0

    add-int/2addr v0, p1

    .line 260
    iget-object p1, p2, LFV0;->d:Ljava/lang/Object;

    check-cast p1, Ljava/nio/ByteBuffer;

    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result p1

    goto :goto_1

    :cond_1
    move p1, v1

    :goto_1
    move p2, v1

    :goto_2
    if-ge p2, p1, :cond_6

    .line 261
    new-instance v0, Lhh2;

    invoke-direct {v0, p0, p2}, Lhh2;-><init>(LTs;I)V

    .line 262
    invoke-virtual {v0}, Lhh2;->b()Li01;

    move-result-object v2

    const/4 v3, 0x4

    .line 263
    invoke-virtual {v2, v3}, LFV0;->a(I)I

    move-result v3

    if-eqz v3, :cond_2

    iget-object v4, v2, LFV0;->d:Ljava/lang/Object;

    check-cast v4, Ljava/nio/ByteBuffer;

    iget v2, v2, LFV0;->a:I

    add-int/2addr v3, v2

    invoke-virtual {v4, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v2

    goto :goto_3

    :cond_2
    move v2, v1

    .line 264
    :goto_3
    iget-object v3, p0, LTs;->c:Ljava/lang/Object;

    check-cast v3, [C

    mul-int/lit8 v4, p2, 0x2

    invoke-static {v2, v3, v4}, Ljava/lang/Character;->toChars(I[CI)I

    .line 265
    invoke-virtual {v0}, Lhh2;->b()Li01;

    move-result-object v2

    const/16 v3, 0x10

    .line 266
    invoke-virtual {v2, v3}, LFV0;->a(I)I

    move-result v4

    if-eqz v4, :cond_3

    .line 267
    iget v5, v2, LFV0;->a:I

    add-int/2addr v4, v5

    .line 268
    iget-object v5, v2, LFV0;->d:Ljava/lang/Object;

    check-cast v5, Ljava/nio/ByteBuffer;

    invoke-virtual {v5, v4}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v5

    add-int/2addr v5, v4

    .line 269
    iget-object v2, v2, LFV0;->d:Ljava/lang/Object;

    check-cast v2, Ljava/nio/ByteBuffer;

    invoke-virtual {v2, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v2

    goto :goto_4

    :cond_3
    move v2, v1

    :goto_4
    const/4 v4, 0x1

    if-lez v2, :cond_4

    move v2, v4

    goto :goto_5

    :cond_4
    move v2, v1

    .line 270
    :goto_5
    const-string v5, "invalid metadata codepoint length"

    invoke-static {v2, v5}, Lqh2;->n(ZLjava/lang/String;)V

    .line 271
    iget-object v2, p0, LTs;->d:Ljava/lang/Object;

    check-cast v2, Lm01;

    .line 272
    invoke-virtual {v0}, Lhh2;->b()Li01;

    move-result-object v5

    .line 273
    invoke-virtual {v5, v3}, LFV0;->a(I)I

    move-result v3

    if-eqz v3, :cond_5

    .line 274
    iget v6, v5, LFV0;->a:I

    add-int/2addr v3, v6

    .line 275
    iget-object v6, v5, LFV0;->d:Ljava/lang/Object;

    check-cast v6, Ljava/nio/ByteBuffer;

    invoke-virtual {v6, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v6

    add-int/2addr v6, v3

    .line 276
    iget-object v3, v5, LFV0;->d:Ljava/lang/Object;

    check-cast v3, Ljava/nio/ByteBuffer;

    invoke-virtual {v3, v6}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v3

    goto :goto_6

    :cond_5
    move v3, v1

    :goto_6
    sub-int/2addr v3, v4

    .line 277
    invoke-virtual {v2, v0, v1, v3}, Lm01;->a(Lhh2;II)V

    add-int/lit8 p2, p2, 0x1

    goto :goto_2

    :cond_6
    return-void
.end method

.method public constructor <init>(Landroid/security/identity/IdentityCredential;)V
    .locals 1

    const/16 v0, 0xa

    iput v0, p0, LTs;->a:I

    .line 324
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 325
    iput-object v0, p0, LTs;->b:Ljava/lang/Object;

    .line 326
    iput-object v0, p0, LTs;->c:Ljava/lang/Object;

    .line 327
    iput-object v0, p0, LTs;->d:Ljava/lang/Object;

    .line 328
    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;Lcl;)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, LTs;->a:I

    .line 61
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 62
    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    .line 63
    iput-object p2, p0, LTs;->c:Ljava/lang/Object;

    .line 64
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    const-class v0, Landroid/view/autofill/AutofillManager;

    invoke-virtual {p2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/view/autofill/AutofillManager;

    if-eqz p2, :cond_1

    iput-object p2, p0, LTs;->d:Ljava/lang/Object;

    const/4 p2, 0x1

    .line 65
    invoke-virtual {p1, p2}, Landroid/view/View;->setImportantForAutofill(I)V

    .line 66
    invoke-virtual {p1}, Landroid/view/View;->getAutofillId()Landroid/view/autofill/AutofillId;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 67
    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    return-void

    .line 68
    :cond_0
    const-string p1, "Required value was null."

    .line 69
    invoke-static {p1}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object p1

    .line 70
    throw p1

    .line 71
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 72
    const-string p2, "Autofill service could not be located."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(LbA2;LcZ0;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, LTs;->a:I

    .line 283
    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    iput v0, p0, LTs;->a:I

    .line 284
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTs;->d:Ljava/lang/Object;

    iput-object p2, p0, LTs;->b:Ljava/lang/Object;

    .line 285
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LTs;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lbq1;)V
    .locals 1

    const/16 v0, 0x17

    iput v0, p0, LTs;->a:I

    .line 78
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 79
    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    .line 80
    sget-object p1, LZp1;->a:LZp1;

    iput-object p1, p0, LTs;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LjU;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LTs;->a:I

    .line 56
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 57
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LTs;->b:Ljava/lang/Object;

    .line 58
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LTs;->d:Ljava/lang/Object;

    .line 59
    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    .line 60
    sget-object p1, LTs;->g:LTA1;

    iput-object p1, p0, LTs;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LjU;B)V
    .locals 5

    const/4 p2, 0x2

    iput p2, p0, LTs;->a:I

    .line 48
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    .line 49
    new-instance p2, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    invoke-static {p2}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object p2

    const-string v0, "newSetFromMap(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    iput-object p2, p0, LTs;->c:Ljava/lang/Object;

    .line 51
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 52
    iput-object v0, p0, LTs;->d:Ljava/lang/Object;

    .line 53
    new-instance v1, LsM1;

    const/4 v2, 0x1

    sget-object v3, LTs;->i:Lu12;

    const-string v4, "_root_"

    invoke-direct {v1, v3, v4, v2, p1}, LsM1;-><init>(LLv1;Ljava/lang/String;ZLjU;)V

    iput-object v1, p0, LTs;->e:Ljava/lang/Object;

    .line 54
    invoke-interface {p2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 55
    invoke-virtual {v0, v4, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, LTs;->a:I

    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    iput-object p2, p0, LTs;->c:Ljava/lang/Object;

    iput-object p3, p0, LTs;->d:Ljava/lang/Object;

    iput-object p4, p0, LTs;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/security/Signature;)V
    .locals 1

    const/16 v0, 0xa

    iput v0, p0, LTs;->a:I

    .line 309
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 310
    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 311
    iput-object p1, p0, LTs;->c:Ljava/lang/Object;

    .line 312
    iput-object p1, p0, LTs;->d:Ljava/lang/Object;

    .line 313
    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;LCa2;LtK0;Landroid/content/ContentResolver;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LTs;->a:I

    .line 73
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 74
    iput-object p2, p0, LTs;->b:Ljava/lang/Object;

    .line 75
    iput-object p3, p0, LTs;->c:Ljava/lang/Object;

    .line 76
    iput-object p4, p0, LTs;->d:Ljava/lang/Object;

    .line 77
    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;Lsq;)V
    .locals 1

    const/16 v0, 0x1b

    iput v0, p0, LTs;->a:I

    .line 356
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 357
    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    .line 358
    iput-object p2, p0, LTs;->c:Ljava/lang/Object;

    .line 359
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LTs;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljavax/crypto/Cipher;)V
    .locals 1

    const/16 v0, 0xa

    iput v0, p0, LTs;->a:I

    .line 314
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 315
    iput-object v0, p0, LTs;->b:Ljava/lang/Object;

    .line 316
    iput-object p1, p0, LTs;->c:Ljava/lang/Object;

    .line 317
    iput-object v0, p0, LTs;->d:Ljava/lang/Object;

    .line 318
    iput-object v0, p0, LTs;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljavax/crypto/Mac;)V
    .locals 1

    const/16 v0, 0xa

    iput v0, p0, LTs;->a:I

    .line 319
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 320
    iput-object v0, p0, LTs;->b:Ljava/lang/Object;

    .line 321
    iput-object v0, p0, LTs;->c:Ljava/lang/Object;

    .line 322
    iput-object p1, p0, LTs;->d:Ljava/lang/Object;

    .line 323
    iput-object v0, p0, LTs;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LoC;Ljava/lang/Object;)V
    .locals 4

    const/16 v0, 0xc

    iput v0, p0, LTs;->a:I

    .line 297
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    .line 298
    iget-object v0, p1, LAm;->c:LwY0;

    .line 299
    new-instance v1, LwY0;

    .line 300
    iget-object v0, v0, LwY0;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    const/4 v2, 0x0

    const/4 v3, 0x0

    .line 301
    invoke-direct {v1, v0, v2, v3}, LwY0;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILrY0;)V

    .line 302
    iput-object v1, p0, LTs;->c:Ljava/lang/Object;

    .line 303
    iget-object p1, p1, LAm;->d:LrX;

    .line 304
    new-instance v0, LrX;

    .line 305
    iget-object p1, p1, LrX;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 306
    invoke-direct {v0, p1, v2, v3}, LrX;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILrY0;)V

    .line 307
    iput-object v0, p0, LTs;->d:Ljava/lang/Object;

    .line 308
    iput-object p2, p0, LTs;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lqu1;LbA2;Lvr;LMH;)V
    .locals 1

    const/16 v0, 0x18

    iput v0, p0, LTs;->a:I

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p2, p0, LTs;->b:Ljava/lang/Object;

    .line 11
    iput-object p3, p0, LTs;->c:Ljava/lang/Object;

    .line 12
    iput-object p4, p0, LTs;->d:Ljava/lang/Object;

    .line 13
    iget-object p1, p1, Lqu1;->g:Ljava/util/List;

    .line 14
    const-string p2, "getClass_List(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Iterable;

    const/16 p2, 0xa

    .line 15
    invoke-static {p1, p2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result p2

    invoke-static {p2}, LgW0;->e0(I)I

    move-result p2

    const/16 p3, 0x10

    if-ge p2, p3, :cond_0

    move p2, p3

    .line 16
    :cond_0
    new-instance p3, Ljava/util/LinkedHashMap;

    invoke-direct {p3, p2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 17
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    .line 18
    move-object p4, p2

    check-cast p4, LUt1;

    .line 19
    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LbA2;

    .line 20
    iget p4, p4, LUt1;->e:I

    .line 21
    invoke-static {v0, p4}, Lbv2;->u(Lq41;I)Lkx;

    move-result-object p4

    .line 22
    invoke-interface {p3, p4, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 23
    :cond_1
    iput-object p3, p0, LTs;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LsA0;LGg2;Lkotlin/Lazy;)V
    .locals 1

    const/16 v0, 0x11

    iput v0, p0, LTs;->a:I

    const-string v0, "typeParameterResolver"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 286
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 287
    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    .line 288
    iput-object p2, p0, LTs;->c:Ljava/lang/Object;

    .line 289
    iput-object p3, p0, LTs;->d:Ljava/lang/Object;

    .line 290
    new-instance p1, LjU;

    invoke-direct {p1, p0, p2}, LjU;-><init>(LTs;LGg2;)V

    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LyR0;Ls11;)V
    .locals 1

    const/16 v0, 0x13

    iput v0, p0, LTs;->a:I

    const-string v0, "module"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTs;->b:Ljava/lang/Object;

    iput-object p2, p0, LTs;->c:Ljava/lang/Object;

    .line 7
    new-instance p2, Lx91;

    const/4 v0, 0x0

    invoke-direct {p2, p0, v0}, Lx91;-><init>(LTs;I)V

    invoke-virtual {p1, p2}, LyR0;->b(Lkotlin/jvm/functions/Function1;)LsR0;

    move-result-object p2

    iput-object p2, p0, LTs;->d:Ljava/lang/Object;

    .line 8
    new-instance p2, Lx91;

    const/4 v0, 0x1

    invoke-direct {p2, p0, v0}, Lx91;-><init>(LTs;I)V

    invoke-virtual {p1, p2}, LyR0;->b(Lkotlin/jvm/functions/Function1;)LsR0;

    move-result-object p1

    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public A(LSs;Z)V
    .locals 1

    iget p1, p1, LSs;->a:I

    iget-object v0, p0, LTs;->c:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseArray;

    if-eqz p2, :cond_0

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->delete(I)V

    return-void

    :cond_0
    const/4 p2, 0x0

    invoke-virtual {v0, p1, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void
.end method

.method public B(Lo41;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LOk;

    invoke-virtual {v0, p1, p2}, LOk;->B(Lo41;Ljava/lang/Object;)V

    return-void
.end method

.method public C(ILrY0;LYP0;LhY0;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LTs;->d0(ILrY0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LTs;->c:Ljava/lang/Object;

    check-cast p1, LwY0;

    invoke-virtual {p0, p4, p2}, LTs;->e0(LhY0;LrY0;)LhY0;

    move-result-object p2

    invoke-virtual {p1, p3, p2}, LwY0;->e(LYP0;LhY0;)V

    :cond_0
    return-void
.end method

.method public D(Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    iget-object v1, p0, LTs;->c:Ljava/lang/Object;

    check-cast v1, LXx2;

    iget-object v2, p0, LTs;->d:Ljava/lang/Object;

    check-cast v2, Lo41;

    invoke-static {v1, v2, p1}, LXx2;->u(LXx2;Lo41;Ljava/lang/Object;)LKD;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public E(Lkx;Lo41;)V
    .locals 2

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    new-instance v1, LB10;

    invoke-direct {v1, p1, p2}, LB10;-><init>(Lkx;Lo41;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public F()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, LTs;->e:Ljava/lang/Object;

    return-void
.end method

.method public G(Ljava/lang/String;)Lcom/facebook/react/uimanager/ViewManager;
    .locals 3

    const-string v0, "viewManagerName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LTs;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LTs;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/uimanager/ViewManager;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :try_start_1
    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LmB1;

    instance-of v2, v1, LVn2;

    if-eqz v2, :cond_1

    check-cast v1, LVn2;

    iget-object v2, p0, LTs;->c:Ljava/lang/Object;

    check-cast v2, Lsq;

    invoke-interface {v1, v2, p1}, LVn2;->createViewManager(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;)Lcom/facebook/react/uimanager/ViewManager;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v0, p0, LTs;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    move-object v0, v1

    goto :goto_0

    :cond_2
    monitor-exit p0

    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_3

    return-object v0

    :cond_3
    invoke-virtual {p0}, LTs;->Z()Ljava/util/Map;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/uimanager/ViewManager;

    return-object p1

    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public H(ILrY0;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LTs;->d0(ILrY0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LTs;->d:Ljava/lang/Object;

    check-cast p1, LrX;

    invoke-virtual {p1}, LrX;->e()V

    :cond_0
    return-void
.end method

.method public I()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public J(Lkx;)LZw;
    .locals 5

    const-string v0, "classId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LTs;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LUt1;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance v1, LZw;

    iget-object v2, p0, LTs;->b:Ljava/lang/Object;

    check-cast v2, LbA2;

    iget-object v3, p0, LTs;->c:Ljava/lang/Object;

    check-cast v3, Lvr;

    iget-object v4, p0, LTs;->d:Ljava/lang/Object;

    check-cast v4, LMH;

    invoke-virtual {v4, p1}, LMH;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LIX1;->j9:Ltd1;

    invoke-direct {v1, v2, v0, v3, p1}, LZw;-><init>(Lq41;LUt1;LRn;LIX1;)V

    return-object v1
.end method

.method public K(Ljava/util/HashMap;Landroid/util/SparseArray;)V
    .locals 12

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LAZ1;

    iget-object v1, p0, LTs;->c:Ljava/lang/Object;

    check-cast v1, Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-nez v1, :cond_0

    move v1, v3

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    :try_start_0
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v1

    iget-object v4, p0, LTs;->d:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-static {v1, v4, v3}, LCm2;->a(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;I)I

    move-result v1

    if-eq v1, v3, :cond_1

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v1

    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {p0, v1}, LTs;->c0(Landroid/database/sqlite/SQLiteDatabase;)V

    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_5

    :catchall_0
    move-exception v0

    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    throw v0

    :cond_1
    :goto_1
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v4

    iget-object v0, p0, LTs;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Ljava/lang/String;

    sget-object v6, LTs;->f:[Ljava/lang/String;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-virtual/range {v4 .. v11}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v1
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0

    :goto_2
    :try_start_3
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v1, v2}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    invoke-interface {v1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    const/4 v5, 0x2

    invoke-interface {v1, v5}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v5

    new-instance v6, Ljava/io/ByteArrayInputStream;

    invoke-direct {v6, v5}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    new-instance v5, Ljava/io/DataInputStream;

    invoke-direct {v5, v6}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    invoke-static {v5}, LXx2;->o(Ljava/io/DataInputStream;)LEN;

    move-result-object v5

    new-instance v6, LSs;

    invoke-direct {v6, v0, v4, v5}, LSs;-><init>(ILjava/lang/String;LEN;)V

    invoke-virtual {p1, v4, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2, v0, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    move-object v2, v0

    goto :goto_3

    :cond_2
    :try_start_4
    invoke-interface {v1}, Landroid/database/Cursor;->close()V
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_0

    return-void

    :goto_3
    if-eqz v1, :cond_3

    :try_start_5
    invoke-interface {v1}, Landroid/database/Cursor;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception v0

    :try_start_6
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_3
    :goto_4
    throw v2
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_0

    :goto_5
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    invoke-virtual {p2}, Landroid/util/SparseArray;->clear()V

    new-instance p1, Landroidx/media3/database/DatabaseIOException;

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw p1
.end method

.method public L(Lkx;LbF1;)LlI0;
    .locals 2

    iget-object v0, p0, LTs;->d:Ljava/lang/Object;

    check-cast v0, LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LXx2;

    iget-object v1, p0, LTs;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v0, p1, p2, v1}, LXx2;->V(Lkx;LbF1;Ljava/util/List;)LOk;

    move-result-object p1

    return-object p1
.end method

.method public M(Lnx;)V
    .locals 3

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    new-instance v1, LjE0;

    new-instance v2, LhE0;

    invoke-direct {v2, p1}, LhE0;-><init>(Lnx;)V

    invoke-direct {v1, v2}, LKD;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public N()V
    .locals 3

    :try_start_0
    iget-object v0, p0, LTs;->d:Ljava/lang/Object;

    check-cast v0, LIR0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "ReactNative"

    const-string v2, "RedBoxDialogSurfaceDelegate: error while dismissing dialog: "

    invoke-static {v1, v2, v0}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LTs;->e:Ljava/lang/Object;

    iput-object v0, p0, LTs;->d:Ljava/lang/Object;

    return-void
.end method

.method public declared-synchronized O(LKF0;La10;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    new-instance v0, LX3;

    iget-object v1, p0, LTs;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/ref/ReferenceQueue;

    invoke-direct {v0, p1, p2, v1}, LX3;-><init>(LKF0;La10;Ljava/lang/ref/ReferenceQueue;)V

    iget-object p2, p0, LTs;->c:Ljava/lang/Object;

    check-cast p2, Ljava/util/HashMap;

    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LX3;

    if-eqz p1, :cond_0

    const/4 p2, 0x0

    iput-object p2, p1, LX3;->c:LJH1;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public P(Landroid/database/sqlite/SQLiteDatabase;LSs;)V
    .locals 4

    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    iget-object v1, p2, LSs;->e:LEN;

    new-instance v2, Ljava/io/DataOutputStream;

    invoke-direct {v2, v0}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    invoke-static {v1, v2}, LXx2;->r(LEN;Ljava/io/DataOutputStream;)V

    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0

    new-instance v1, Landroid/content/ContentValues;

    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    iget v2, p2, LSs;->a:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const-string v3, "id"

    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    const-string v2, "key"

    iget-object p2, p2, LSs;->b:Ljava/lang/String;

    invoke-virtual {v1, v2, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    const-string p2, "metadata"

    invoke-virtual {v1, p2, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    iget-object p2, p0, LTs;->e:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->replaceOrThrow(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    return-void
.end method

.method public declared-synchronized Q(Ljava/lang/Class;Ljava/lang/Class;)LV01;
    .locals 7

    monitor-enter p0

    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LTs;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    move v3, v2

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x1

    if-eqz v4, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LR21;

    iget-object v6, p0, LTs;->d:Ljava/lang/Object;

    check-cast v6, Ljava/util/HashSet;

    invoke-virtual {v6, v4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    move v3, v5

    goto :goto_0

    :cond_1
    iget-object v5, v4, LR21;->a:Ljava/lang/Class;

    invoke-virtual {v5, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v5

    if-eqz v5, :cond_0

    iget-object v5, v4, LR21;->b:Ljava/lang/Class;

    invoke-virtual {v5, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v5

    if-eqz v5, :cond_0

    iget-object v5, p0, LTs;->d:Ljava/lang/Object;

    check-cast v5, Ljava/util/HashSet;

    invoke-virtual {v5, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v5, v4, LR21;->c:LW01;

    invoke-interface {v5, p0}, LW01;->G(LTs;)LV01;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v5, p0, LTs;->d:Ljava/lang/Object;

    check-cast v5, Ljava/util/HashSet;

    invoke-virtual {v5, v4}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-le v1, v5, :cond_3

    iget-object p1, p0, LTs;->c:Ljava/lang/Object;

    check-cast p1, LTA1;

    iget-object p2, p0, LTs;->e:Ljava/lang/Object;

    check-cast p2, LjU;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Lzi;

    const/4 v1, 0x2

    invoke-direct {p1, v1, v0, p2}, Lzi;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :cond_3
    :try_start_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ne v1, v5, :cond_4

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LV01;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-object p1

    :cond_4
    if-eqz v3, :cond_5

    :try_start_2
    sget-object p1, LTs;->h:LUi2;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-object p1

    :cond_5
    :try_start_3
    new-instance v0, Lcom/bumptech/glide/Registry$NoModelLoaderAvailableException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Failed to find any ModelLoaders for model: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " and data: "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_1
    :try_start_4
    iget-object p2, p0, LTs;->d:Ljava/lang/Object;

    check-cast p2, Ljava/util/HashSet;

    invoke-virtual {p2}, Ljava/util/HashSet;->clear()V

    throw p1

    :catchall_1
    move-exception p1

    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw p1
.end method

.method public declared-synchronized R(Ljava/lang/Class;)Ljava/util/ArrayList;
    .locals 4

    monitor-enter p0

    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LTs;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LR21;

    iget-object v3, p0, LTs;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/HashSet;

    invoke-virtual {v3, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_1
    iget-object v3, v2, LR21;->a:Ljava/lang/Class;

    invoke-virtual {v3, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, p0, LTs;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/HashSet;

    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v3, v2, LR21;->c:LW01;

    invoke-interface {v3, p0}, LW01;->G(LTs;)LV01;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v3, p0, LTs;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/HashSet;

    invoke-virtual {v3, v2}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_2
    monitor-exit p0

    return-object v0

    :goto_1
    :try_start_1
    iget-object v0, p0, LTs;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    throw p1

    :catchall_1
    move-exception p1

    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    throw p1
.end method

.method public S(LX3;)V
    .locals 7

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LTs;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    iget-object v1, p1, LX3;->a:LKF0;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-boolean v0, p1, LX3;->b:Z

    if-eqz v0, :cond_1

    iget-object v2, p1, LX3;->c:LJH1;

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    new-instance v1, La10;

    iget-object v5, p1, LX3;->a:LKF0;

    iget-object v0, p0, LTs;->e:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, LS00;

    const/4 v3, 0x1

    const/4 v4, 0x0

    invoke-direct/range {v1 .. v6}, La10;-><init>(LJH1;ZZLKF0;LZ00;)V

    iget-object v0, p0, LTs;->e:Ljava/lang/Object;

    check-cast v0, LS00;

    iget-object p1, p1, LX3;->a:LKF0;

    invoke-virtual {v0, p1, v1}, LS00;->e(LKF0;La10;)V

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_1
    :goto_0
    :try_start_1
    monitor-exit p0

    return-void

    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public T(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/HashSet;)V
    .locals 4

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p3, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p3, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LTs;->c:Ljava/lang/Object;

    check-cast v0, LcU1;

    invoke-virtual {v0, p1}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p0, v3, p2, p3}, LTs;->T(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/HashSet;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p3, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "This graph contains cyclic dependencies"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public U(LLp1;Z)V
    .locals 8

    iget-object v0, p0, LTs;->e:Ljava/lang/Object;

    check-cast v0, Lbq1;

    iget-object v1, p1, LLp1;->a:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v5, v3, :cond_1

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LUp1;

    invoke-virtual {v6}, LUp1;->b()Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-virtual {p0, p1}, LTs;->j0(LLp1;)V

    return-void

    :cond_0
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_1
    iget-object v3, p0, LTs;->b:Ljava/lang/Object;

    check-cast v3, Lk91;

    if-eqz v3, :cond_4

    const-wide/16 v5, 0x0

    invoke-virtual {v3, v5, v6}, Lk91;->W(J)J

    move-result-wide v5

    new-instance v3, Le3;

    const/16 v7, 0x10

    invoke-direct {v3, v7, p0, v0}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p1, v5, v6, v3, v4}, La61;->E0(LLp1;JLkotlin/jvm/functions/Function1;Z)V

    iget-object v3, p0, LTs;->c:Ljava/lang/Object;

    check-cast v3, LZp1;

    sget-object v5, LZp1;->b:LZp1;

    if-ne v3, v5, :cond_3

    if-eqz p2, :cond_2

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result p2

    :goto_1
    if-ge v4, p2, :cond_2

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LUp1;

    invoke-virtual {v2}, LUp1;->a()V

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_2
    iget-object p1, p1, LLp1;->b:LiV1;

    if-eqz p1, :cond_3

    iget-boolean p2, v0, Lbq1;->c:Z

    xor-int/lit8 p2, p2, 0x1

    iput-boolean p2, p1, LiV1;->b:Z

    :cond_3
    return-void

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "layoutCoordinates not set"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public V(LAF;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p0, LTs;->e:Ljava/lang/Object;

    check-cast v0, LAK;

    instance-of v1, p1, LUJ;

    if-eqz v1, :cond_0

    move-object v1, p1

    check-cast v1, LUJ;

    iget v2, v1, LUJ;->i:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LUJ;->i:I

    goto :goto_0

    :cond_0
    new-instance v1, LUJ;

    invoke-direct {v1, p0, p1}, LUJ;-><init>(LTs;LAF;)V

    :goto_0
    iget-object p1, v1, LUJ;->g:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, LUJ;->i:I

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v3, :cond_3

    if-eq v3, v5, :cond_2

    if-ne v3, v4, :cond_1

    iget-object v0, v1, LUJ;->f:LTs;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v0, v1, LUJ;->f:LTs;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_4

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LTs;->d:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    if-eqz p1, :cond_6

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v0}, LAK;->g()LVU1;

    move-result-object p1

    new-instance v3, LXJ;

    const/4 v5, 0x0

    invoke-direct {v3, v0, p0, v5}, LXJ;-><init>(LAK;LTs;LyF;)V

    iput-object p0, v1, LUJ;->f:LTs;

    iput v4, v1, LUJ;->i:I

    invoke-virtual {p1, v3, v1}, LVU1;->b(Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_5

    goto :goto_3

    :cond_5
    move-object v0, p0

    :goto_1
    check-cast p1, LtJ;

    goto :goto_5

    :cond_6
    :goto_2
    iput-object p0, v1, LUJ;->f:LTs;

    iput v5, v1, LUJ;->i:I

    const/4 p1, 0x0

    invoke-static {v0, p1, v1}, LAK;->f(LAK;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_7

    :goto_3
    return-object v2

    :cond_7
    move-object v0, p0

    :goto_4
    check-cast p1, LtJ;

    :goto_5
    iget-object v0, v0, LTs;->e:Ljava/lang/Object;

    check-cast v0, LAK;

    iget-object v0, v0, LAK;->h:LQ71;

    invoke-virtual {v0, p1}, LQ71;->K(Lb02;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public W(Lkx;Ljava/util/List;)Ldx;
    .locals 2

    const-string v0, "classId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LTs;->e:Ljava/lang/Object;

    check-cast v0, LsR0;

    new-instance v1, Ly91;

    invoke-direct {v1, p1, p2}, Ly91;-><init>(Lkx;Ljava/util/List;)V

    invoke-virtual {v0, v1}, LsR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ldx;

    return-object p1
.end method

.method public declared-synchronized X(Ljava/lang/Class;)Ljava/util/ArrayList;
    .locals 4

    monitor-enter p0

    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LTs;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LR21;

    iget-object v3, v2, LR21;->b:Ljava/lang/Class;

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    iget-object v3, v2, LR21;->a:Ljava/lang/Class;

    invoke-virtual {v3, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v2, v2, LR21;->b:Ljava/lang/Class;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    monitor-exit p0

    return-object v0

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public Y()Ljava/lang/String;
    .locals 6

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iget-object v1, p0, LTs;->c:Ljava/lang/Object;

    check-cast v1, Landroid/content/SharedPreferences;

    const-string v2, "debug_http_host"

    const/4 v3, 0x0

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    return-object v1

    :cond_1
    :goto_0
    sget-object v1, LV81;->c:LV81;

    const-string v1, "context"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LV81;->c:LV81;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0b004d

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v2

    invoke-virtual {v1}, LV81;->m()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    const-string v4, "localhost"

    if-lez v3, :cond_2

    invoke-virtual {v1}, LV81;->m()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    :cond_2
    sget-object v1, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    const-string v3, "FINGERPRINT"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "vbox"

    const/4 v5, 0x0

    invoke-static {v1, v3, v5}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-eqz v3, :cond_3

    const-string v1, "10.0.3.2"

    goto :goto_2

    :cond_3
    const-string v3, "generic"

    invoke-static {v1, v3, v5}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_5

    const-string v3, "google/sdk_gphone"

    invoke-static {v1, v3, v5}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_1

    :cond_4
    move-object v1, v4

    goto :goto_2

    :cond_5
    :goto_1
    const-string v1, "10.0.2.2"

    :goto_2
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v1, v2}, [Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x2

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    const-string v2, "%s:%d"

    invoke-static {v3, v2, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-static {v0}, LV81;->j(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "You seem to be running on device. Run \'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\' to forward the debug server\'s port to the device."

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "Ts"

    invoke-static {v2, v0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_6
    return-object v1
.end method

.method public declared-synchronized Z()Ljava/util/Map;
    .locals 5

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LTs;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-object v0

    :cond_0
    :try_start_1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iget-object v1, p0, LTs;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LmB1;

    instance-of v3, v2, LVn2;

    if-eqz v3, :cond_2

    goto :goto_0

    :cond_2
    iget-object v3, p0, LTs;->c:Ljava/lang/Object;

    check-cast v3, Lsq;

    invoke-interface {v2, v3}, LmB1;->createViewManagers(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/facebook/react/uimanager/ViewManager;

    invoke-virtual {v3}, Lcom/facebook/react/uimanager/ViewManager;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_3
    iput-object v0, p0, LTs;->e:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-object v0

    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method public a()V
    .locals 5

    iget v0, p0, LTs;->a:I

    sparse-switch v0, :sswitch_data_0

    iget-object v0, p0, LTs;->e:Ljava/lang/Object;

    check-cast v0, LOk;

    iget-object v1, p0, LTs;->d:Ljava/lang/Object;

    check-cast v1, Lo41;

    iget-object v2, p0, LTs;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "elements"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez v1, :cond_0

    goto/16 :goto_2

    :cond_0
    iget-object v3, v0, LOk;->d:Ljava/lang/Object;

    check-cast v3, Ldx;

    invoke-static {v1, v3}, LUv2;->C(Lo41;Ldx;)LMl2;

    move-result-object v3

    if-eqz v3, :cond_1

    iget-object v0, v0, LOk;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-static {v2}, Lbv2;->n(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object v2

    check-cast v3, LQl2;

    invoke-virtual {v3}, LQl2;->getType()LtI0;

    move-result-object v3

    const-string v4, "getType(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Lbh2;

    invoke-direct {v4, v2, v3}, Lbh2;-><init>(Ljava/util/List;LtI0;)V

    invoke-virtual {v0, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_1
    iget-object v3, v0, LOk;->c:Ljava/lang/Object;

    check-cast v3, LXx2;

    iget-object v4, v0, LOk;->e:Ljava/lang/Object;

    check-cast v4, Lkx;

    invoke-virtual {v3, v4}, LXx2;->S(Lkx;)Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-virtual {v1}, Lo41;->b()Ljava/lang/String;

    move-result-object v1

    const-string v3, "value"

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, LSd;

    if-eqz v4, :cond_2

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    iget-object v0, v0, LOk;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    check-cast v0, Ljava/util/Collection;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSd;

    iget-object v2, v2, LKD;->a:Ljava/lang/Object;

    check-cast v2, LId;

    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    :goto_2
    return-void

    :sswitch_0
    iget-object v0, p0, LTs;->c:Ljava/lang/Object;

    check-cast v0, LOk;

    invoke-virtual {v0}, LOk;->a()V

    iget-object v0, p0, LTs;->d:Ljava/lang/Object;

    check-cast v0, LTs;

    iget-object v0, v0, LTs;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    new-instance v1, LSd;

    iget-object v2, p0, LTs;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-static {v2}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LId;

    invoke-direct {v1, v2}, LSd;-><init>(LId;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :sswitch_1
    iget-object v0, p0, LTs;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_5

    iget-object v1, p0, LTs;->d:Ljava/lang/Object;

    check-cast v1, LbA2;

    iget-object v1, v1, LbA2;->a:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    iget-object v2, p0, LTs;->b:Ljava/lang/Object;

    check-cast v2, LcZ0;

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x4 -> :sswitch_1
        0x8 -> :sswitch_0
    .end sparse-switch
.end method

.method public a0()LAN;
    .locals 6

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LTs;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashSet;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LOs;

    invoke-interface {v0}, Ljava/util/Iterator;->remove()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_1
    move-object v1, v2

    :goto_0
    monitor-exit p0

    if-nez v1, :cond_2

    return-object v2

    :cond_2
    iget-object v0, p0, LTs;->c:Ljava/lang/Object;

    check-cast v0, LbH;

    check-cast v0, LZU0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    monitor-enter v0

    :try_start_1
    iget-object v3, v0, LZU0;->b:Ljava/lang/Object;

    check-cast v3, LH9;

    invoke-virtual {v3, v1}, LH9;->u(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LaH;

    const/4 v4, 0x0

    if-eqz v3, :cond_4

    iget-object v2, v0, LZU0;->c:Ljava/lang/Object;

    check-cast v2, LH9;

    invoke-virtual {v2, v1}, LH9;->u(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LaH;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v2, v1, LaH;->c:I

    const/4 v5, 0x1

    if-nez v2, :cond_3

    move v4, v5

    :cond_3
    invoke-static {v4}, LGa2;->o(Z)V

    iget-object v2, v1, LaH;->b:LAN;

    move v4, v5

    goto :goto_1

    :catchall_1
    move-exception v1

    goto :goto_2

    :cond_4
    :goto_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v4, :cond_5

    invoke-static {v3}, LZU0;->i(LaH;)V

    :cond_5
    if-eqz v2, :cond_0

    return-object v2

    :goto_2
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v1

    :goto_3
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0
.end method

.method public b(ILrY0;Ljava/lang/Exception;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LTs;->d0(ILrY0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LTs;->d:Ljava/lang/Object;

    check-cast p1, LrX;

    invoke-virtual {p1, p3}, LrX;->d(Ljava/lang/Exception;)V

    :cond_0
    return-void
.end method

.method public declared-synchronized b0()Ljava/util/HashSet;
    .locals 6

    monitor-enter p0

    :try_start_0
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iget-object v1, p0, LTs;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LmB1;

    instance-of v3, v2, LVn2;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, LVn2;

    iget-object v4, p0, LTs;->c:Ljava/lang/Object;

    check-cast v4, Lsq;

    invoke-interface {v3, v4}, LVn2;->getViewManagerNames(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/Collection;

    move-result-object v3

    if-nez v3, :cond_1

    iget-object v3, p0, LTs;->c:Ljava/lang/Object;

    check-cast v3, Lsq;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "The ReactPackage called: `"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "` is returning null for getViewManagerNames(). This is violating the signature of the method. That method should be updated to return an empty collection."

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v3, v2}, LGz0;->g0(Lcom/facebook/react/bridge/ReactContext;Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    invoke-interface {v0, v3}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_2
    monitor-exit p0

    return-object v0

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public c()Z
    .locals 1

    iget-object v0, p0, LTs;->e:Ljava/lang/Object;

    check-cast v0, LQE1;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public c0(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 3

    iget-object v0, p0, LTs;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x1

    invoke-static {p1, v0, v1}, LCm2;->b(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;I)V

    iget-object v0, p0, LTs;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DROP TABLE IF EXISTS "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "CREATE TABLE "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LTs;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    return-void
.end method

.method public d(ILrY0;LhY0;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LTs;->d0(ILrY0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LTs;->c:Ljava/lang/Object;

    check-cast p1, LwY0;

    invoke-virtual {p0, p3, p2}, LTs;->e0(LhY0;LrY0;)LhY0;

    move-result-object p2

    invoke-virtual {p1, p2}, LwY0;->j(LhY0;)V

    :cond_0
    return-void
.end method

.method public d0(ILrY0;)Z
    .locals 3

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    iget-object v1, p0, LTs;->e:Ljava/lang/Object;

    check-cast v1, LoC;

    if-eqz p2, :cond_0

    invoke-virtual {v1, v0, p2}, LoC;->v(Ljava/lang/Object;LrY0;)LrY0;

    move-result-object p2

    if-nez p2, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_0
    const/4 p2, 0x0

    :cond_1
    invoke-virtual {v1, p1, v0}, LoC;->x(ILjava/lang/Object;)I

    move-result p1

    iget-object v0, p0, LTs;->c:Ljava/lang/Object;

    check-cast v0, LwY0;

    iget v2, v0, LwY0;->a:I

    if-ne v2, p1, :cond_2

    iget-object v0, v0, LwY0;->b:LrY0;

    invoke-static {v0, p2}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    iget-object v0, v1, LAm;->c:LwY0;

    new-instance v2, LwY0;

    iget-object v0, v0, LwY0;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v2, v0, p1, p2}, LwY0;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILrY0;)V

    iput-object v2, p0, LTs;->c:Ljava/lang/Object;

    :cond_3
    iget-object v0, p0, LTs;->d:Ljava/lang/Object;

    check-cast v0, LrX;

    iget v2, v0, LrX;->a:I

    if-ne v2, p1, :cond_4

    iget-object v0, v0, LrX;->b:LrY0;

    invoke-static {v0, p2}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :cond_4
    iget-object v0, v1, LAm;->d:LrX;

    new-instance v1, LrX;

    iget-object v0, v0, LrX;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v1, v0, p1, p2}, LrX;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILrY0;)V

    iput-object v1, p0, LTs;->d:Ljava/lang/Object;

    :cond_5
    const/4 p1, 0x1

    return p1
.end method

.method public delete()V
    .locals 6

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LAZ1;

    iget-object v1, p0, LTs;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    :try_start_0
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "ExoPlayerCacheIndex"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_0
    .catch Landroid/database/SQLException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    sget v3, LCm2;->a:I

    const-string v3, "ExoPlayerVersions"
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-static {v0, v3}, Landroidx/media3/common/util/Util;->tableExists(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    const-string v4, "feature = ? AND instance_uid = ?"

    const/4 v5, 0x1

    invoke-static {v5}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v5

    filled-new-array {v5, v1}, [Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v3, v4, v1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_2
    .catch Landroid/database/SQLException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_0
    :try_start_3
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "DROP TABLE IF EXISTS "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_4
    .catch Landroid/database/SQLException; {:try_start_4 .. :try_end_4} :catch_0

    return-void

    :catch_0
    move-exception v0

    goto :goto_2

    :catchall_0
    move-exception v1

    goto :goto_1

    :catch_1
    move-exception v1

    :try_start_5
    new-instance v2, Landroidx/media3/database/DatabaseIOException;

    invoke-direct {v2, v1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_1
    :try_start_6
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    throw v1
    :try_end_6
    .catch Landroid/database/SQLException; {:try_start_6 .. :try_end_6} :catch_0

    :goto_2
    new-instance v1, Landroidx/media3/database/DatabaseIOException;

    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method

.method public e(ILrY0;I)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LTs;->d0(ILrY0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LTs;->d:Ljava/lang/Object;

    check-cast p1, LrX;

    invoke-virtual {p1, p3}, LrX;->c(I)V

    :cond_0
    return-void
.end method

.method public e0(LhY0;LrY0;)LhY0;
    .locals 13

    iget-object p2, p0, LTs;->e:Ljava/lang/Object;

    check-cast p2, LoC;

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    iget-wide v1, p1, LhY0;->f:J

    invoke-virtual {p2, v1, v2, v0}, LoC;->w(JLjava/lang/Object;)J

    move-result-wide v9

    iget-wide v3, p1, LhY0;->g:J

    invoke-virtual {p2, v3, v4, v0}, LoC;->w(JLjava/lang/Object;)J

    move-result-wide v11

    cmp-long p2, v9, v1

    if-nez p2, :cond_0

    cmp-long p2, v11, v3

    if-nez p2, :cond_0

    return-object p1

    :cond_0
    new-instance v3, LhY0;

    iget v4, p1, LhY0;->a:I

    iget v5, p1, LhY0;->b:I

    iget-object v6, p1, LhY0;->c:Landroidx/media3/common/Format;

    iget v7, p1, LhY0;->d:I

    iget-object v8, p1, LhY0;->e:Ljava/lang/Object;

    invoke-direct/range {v3 .. v12}, LhY0;-><init>(IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    return-object v3
.end method

.method public f0(FFFFLYx1;)Lkotlin/Pair;
    .locals 12

    new-instance v0, Lkotlin/Pair;

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-direct {v0, v2, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lkotlin/Pair;

    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-direct {v3, v4, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v4, Lkotlin/Pair;

    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-static/range {p4 .. p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, Lkotlin/Pair;

    invoke-static/range {p4 .. p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-direct {v5, v2, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, v3, v4, v5}, [Lkotlin/Pair;

    move-result-object v0

    const/4 v3, 0x0

    aget-object v4, v0, v3

    iget-object v4, v4, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    sub-float v4, p1, v4

    float-to-double v4, v4

    const/4 v6, 0x2

    int-to-double v6, v6

    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v4

    double-to-float v4, v4

    aget-object v5, v0, v3

    iget-object v5, v5, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    sub-float v5, p2, v5

    float-to-double v8, v5

    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v8

    double-to-float v5, v8

    add-float/2addr v4, v5

    float-to-double v4, v4

    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v4

    double-to-float v4, v4

    sget-object v5, LYx1;->e:LYx1;

    const/4 v8, 0x1

    move-object/from16 v9, p5

    if-ne v9, v5, :cond_0

    move v5, v8

    goto :goto_0

    :cond_0
    move v5, v3

    :goto_0
    const/4 v9, 0x4

    if-ge v8, v9, :cond_3

    aget-object v9, v0, v8

    iget-object v9, v9, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v9

    sub-float v9, p1, v9

    float-to-double v9, v9

    invoke-static {v9, v10, v6, v7}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v9

    double-to-float v9, v9

    aget-object v10, v0, v8

    iget-object v10, v10, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    move-result v10

    sub-float v10, p2, v10

    float-to-double v10, v10

    invoke-static {v10, v11, v6, v7}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v10

    double-to-float v10, v10

    add-float/2addr v9, v10

    float-to-double v9, v9

    invoke-static {v9, v10}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v9

    double-to-float v9, v9

    if-eqz v5, :cond_1

    cmpg-float v10, v9, v4

    if-gez v10, :cond_2

    goto :goto_1

    :cond_1
    cmpl-float v10, v9, v4

    if-lez v10, :cond_2

    :goto_1
    move v3, v8

    move v4, v9

    :cond_2
    add-int/lit8 v8, v8, 0x1

    goto :goto_0

    :cond_3
    iget-object v6, p0, LTs;->b:Ljava/lang/Object;

    check-cast v6, LZx1;

    sget-object v7, LZx1;->b:LZx1;

    if-ne v6, v7, :cond_4

    new-instance v0, Lkotlin/Pair;

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    :cond_4
    if-eqz v5, :cond_5

    sget-object v4, LYx1;->c:LYx1;

    :goto_2
    move-object v5, p0

    move v6, p1

    move v7, p2

    move v8, p3

    move/from16 v9, p4

    move-object v10, v4

    goto :goto_3

    :cond_5
    sget-object v4, LYx1;->d:LYx1;

    goto :goto_2

    :goto_3
    invoke-virtual/range {v5 .. v10}, LTs;->g0(FFFFLYx1;)Lkotlin/Pair;

    move-result-object v4

    aget-object v5, v0, v3

    iget-object v5, v5, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    sub-float/2addr v5, p1

    aget-object v0, v0, v3

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    sub-float/2addr v0, p2

    iget-object v3, v4, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    iget-object v4, v4, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    div-float/2addr v3, v4

    cmpg-float v1, v3, v1

    if-nez v1, :cond_6

    goto :goto_4

    :cond_6
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v1

    const v4, 0x7f7fffff    # Float.MAX_VALUE

    cmpg-float v1, v1, v4

    if-gtz v1, :cond_7

    mul-float/2addr v5, v5

    mul-float/2addr v0, v0

    mul-float/2addr v0, v3

    mul-float/2addr v0, v3

    add-float/2addr v0, v5

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v0

    double-to-float v0, v0

    new-instance v1, Lkotlin/Pair;

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    div-float/2addr v0, v3

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v1

    :cond_7
    :goto_4
    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, v2, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method

.method public g(LSs;)V
    .locals 2

    iget-object v0, p0, LTs;->c:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseArray;

    iget v1, p1, LSs;->a:I

    invoke-virtual {v0, v1, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void
.end method

.method public g0(FFFFLYx1;)Lkotlin/Pair;
    .locals 1

    sub-float/2addr p3, p1

    sub-float/2addr p4, p2

    sget-object v0, LYx1;->c:LYx1;

    if-ne p5, v0, :cond_0

    invoke-static {p1, p3}, Ljava/lang/Math;->min(FF)F

    move-result p1

    invoke-static {p2, p4}, Ljava/lang/Math;->min(FF)F

    move-result p2

    goto :goto_0

    :cond_0
    invoke-static {p1, p3}, Ljava/lang/Math;->max(FF)F

    move-result p1

    invoke-static {p2, p4}, Ljava/lang/Math;->max(FF)F

    move-result p2

    :goto_0
    iget-object p3, p0, LTs;->b:Ljava/lang/Object;

    check-cast p3, LZx1;

    sget-object p4, LZx1;->b:LZx1;

    if-ne p3, p4, :cond_2

    if-ne p5, v0, :cond_1

    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    move-result p1

    goto :goto_1

    :cond_1
    invoke-static {p1, p2}, Ljava/lang/Math;->max(FF)F

    move-result p1

    :goto_1
    new-instance p2, Lkotlin/Pair;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p3

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-direct {p2, p3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p2

    :cond_2
    new-instance p3, Lkotlin/Pair;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p3
.end method

.method public h()Z
    .locals 3

    :try_start_0
    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LAZ1;

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    iget-object v1, p0, LTs;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, LCm2;->a(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;I)I

    move-result v0
    :try_end_0
    .catch Landroid/database/SQLException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v2

    :cond_0
    const/4 v0, 0x0

    return v0

    :catch_0
    move-exception v0

    new-instance v1, Landroidx/media3/database/DatabaseIOException;

    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method

.method public h0(LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, LpK1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LpK1;

    iget v1, v0, LpK1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LpK1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LpK1;

    invoke-direct {v0, p0, p1}, LpK1;-><init>(LTs;LAF;)V

    :goto_0
    iget-object p1, v0, LpK1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LpK1;->j:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v1, v0, LpK1;->g:Lkotlinx/coroutines/sync/Mutex;

    iget-object v0, v0, LpK1;->f:LTs;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, LpK1;->g:Lkotlinx/coroutines/sync/Mutex;

    iget-object v4, v0, LpK1;->f:LTs;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, v2

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LTs;->c:Ljava/lang/Object;

    check-cast p1, LQA;

    invoke-virtual {p1}, LnB0;->R()Z

    move-result p1

    if-eqz p1, :cond_4

    return-object v5

    :cond_4
    iget-object p1, p0, LTs;->b:Ljava/lang/Object;

    check-cast p1, Lj41;

    iput-object p0, v0, LpK1;->f:LTs;

    iput-object p1, v0, LpK1;->g:Lkotlinx/coroutines/sync/Mutex;

    iput v4, v0, LpK1;->j:I

    invoke-virtual {p1, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_5

    goto :goto_2

    :cond_5
    move-object v4, p0

    :goto_1
    :try_start_1
    iget-object v2, v4, LTs;->c:Ljava/lang/Object;

    check-cast v2, LQA;

    invoke-virtual {v2}, LnB0;->R()Z

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v2, :cond_6

    check-cast p1, Lj41;

    invoke-virtual {p1, v6}, Lj41;->g(Ljava/lang/Object;)V

    return-object v5

    :cond_6
    :try_start_2
    iput-object v4, v0, LpK1;->f:LTs;

    iput-object p1, v0, LpK1;->g:Lkotlinx/coroutines/sync/Mutex;

    iput v3, v0, LpK1;->j:I

    invoke-virtual {v4, v0}, LTs;->V(LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-ne v0, v1, :cond_7

    :goto_2
    return-object v1

    :cond_7
    move-object v1, p1

    move-object v0, v4

    :goto_3
    :try_start_3
    iget-object p1, v0, LTs;->c:Ljava/lang/Object;

    check-cast p1, LQA;

    invoke-virtual {p1, v5}, LnB0;->T(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    check-cast v1, Lj41;

    invoke-virtual {v1, v6}, Lj41;->g(Ljava/lang/Object;)V

    return-object v5

    :catchall_1
    move-exception v0

    move-object v1, p1

    move-object p1, v0

    :goto_4
    check-cast v1, Lj41;

    invoke-virtual {v1, v6}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method

.method public i(ILrY0;LYP0;LhY0;Ljava/io/IOException;Z)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LTs;->d0(ILrY0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LTs;->c:Ljava/lang/Object;

    check-cast p1, LwY0;

    invoke-virtual {p0, p4, p2}, LTs;->e0(LhY0;LrY0;)LhY0;

    move-result-object p2

    invoke-virtual {p1, p3, p2, p5, p6}, LwY0;->g(LYP0;LhY0;Ljava/io/IOException;Z)V

    :cond_0
    return-void
.end method

.method public i0(Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, LTs;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/SharedPreferences;

    const-string v1, "host"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const-string v2, "debug_http_host"

    if-nez v1, :cond_0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1, v2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void

    :cond_0
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0, v2, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public j(ILrY0;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LTs;->d0(ILrY0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LTs;->d:Ljava/lang/Object;

    check-cast p1, LrX;

    invoke-virtual {p1}, LrX;->b()V

    :cond_0
    return-void
.end method

.method public j0(LLp1;)V
    .locals 5

    iget-object v0, p0, LTs;->c:Ljava/lang/Object;

    check-cast v0, LZp1;

    sget-object v1, LZp1;->b:LZp1;

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, Lk91;

    if-eqz v0, :cond_0

    const-wide/16 v1, 0x0

    invoke-virtual {v0, v1, v2}, Lk91;->W(J)J

    move-result-wide v0

    new-instance v2, Laq1;

    iget-object v3, p0, LTs;->e:Ljava/lang/Object;

    check-cast v3, Lbq1;

    const/4 v4, 0x1

    invoke-direct {v2, v3, v4}, Laq1;-><init>(Lbq1;I)V

    const/4 v3, 0x1

    invoke-static {p1, v0, v1, v2, v3}, La61;->E0(LLp1;JLkotlin/jvm/functions/Function1;Z)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "layoutCoordinates not set"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    sget-object p1, LZp1;->c:LZp1;

    iput-object p1, p0, LTs;->c:Ljava/lang/Object;

    return-void
.end method

.method public k(Ljava/util/HashMap;)V
    .locals 5

    iget-object p1, p0, LTs;->c:Ljava/lang/Object;

    check-cast p1, Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    :try_start_0
    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LAZ1;

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_0
    .catch Landroid/database/SQLException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v1, 0x0

    :goto_0
    :try_start_1
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v2

    if-ge v1, v2, :cond_2

    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSs;

    if-nez v2, :cond_1

    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v2

    iget-object v3, p0, LTs;->e:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    const-string v4, "id = ?"

    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v3, v4, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    invoke-virtual {p0, v0, v2}, LTs;->P(Landroid/database/sqlite/SQLiteDatabase;LSs;)V

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    return-void

    :catch_0
    move-exception p1

    goto :goto_3

    :goto_2
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    throw p1
    :try_end_2
    .catch Landroid/database/SQLException; {:try_start_2 .. :try_end_2} :catch_0

    :goto_3
    new-instance v0, Landroidx/media3/database/DatabaseIOException;

    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public k0(ILkx;LbF1;)LOk;
    .locals 3

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LcZ0;

    new-instance v1, LcZ0;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v0, v0, LcZ0;->a:Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x40

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, LcZ0;-><init>(Ljava/lang/String;)V

    iget-object p1, p0, LTs;->e:Ljava/lang/Object;

    check-cast p1, LbA2;

    iget-object v0, p1, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-nez v2, :cond_0

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iget-object p1, p1, LbA2;->b:Ljava/lang/Object;

    check-cast p1, LXx2;

    invoke-virtual {p1, p2, p3, v2}, LXx2;->V(Lkx;LbF1;Ljava/util/List;)LOk;

    move-result-object p1

    return-object p1
.end method

.method public l(ILrY0;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LTs;->d0(ILrY0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LTs;->d:Ljava/lang/Object;

    check-cast p1, LrX;

    invoke-virtual {p1}, LrX;->a()V

    :cond_0
    return-void
.end method

.method public m(Lo41;Lnx;)V
    .locals 1

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LOk;

    invoke-virtual {v0, p1, p2}, LOk;->m(Lo41;Lnx;)V

    return-void
.end method

.method public n(J)V
    .locals 0

    invoke-static {p1, p2}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LTs;->d:Ljava/lang/Object;

    const-string p2, "ExoPlayerCacheIndex"

    invoke-static {p2, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LTs;->e:Ljava/lang/Object;

    return-void
.end method

.method public o(Lo41;)LmI0;
    .locals 1

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LOk;

    invoke-virtual {v0, p1}, LOk;->o(Lo41;)LmI0;

    move-result-object p1

    return-object p1
.end method

.method public p(Ljava/lang/String;)V
    .locals 3

    iget-object p1, p0, LTs;->b:Ljava/lang/Object;

    check-cast p1, LBS;

    invoke-interface {p1}, LBS;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, LQE1;

    invoke-direct {v1, v0, p1}, LQE1;-><init>(Landroid/app/Activity;LBS;)V

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    const v0, 0x7f0d034b

    invoke-virtual {p1, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    const p1, 0x7f0a02b1

    invoke-virtual {v1, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ListView;

    invoke-virtual {p1, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    iput-object p1, v1, LQE1;->b:Landroid/widget/ListView;

    const p1, 0x7f0a02ae

    invoke-virtual {v1, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    new-instance v0, LME1;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LME1;-><init>(LQE1;I)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f0a02ab

    invoke-virtual {v1, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    new-instance v0, LME1;

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LME1;-><init>(LQE1;I)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iput-object v1, p0, LTs;->e:Ljava/lang/Object;

    return-void

    :cond_1
    :goto_0
    invoke-interface {p1}, LBS;->b()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_2

    const-string p1, "N/A"

    :cond_2
    const-string v0, "Unable to launch redbox because react activity is not available, here is the error that redbox would\'ve displayed: "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "ReactNative"

    invoke-static {v0, p1}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public q(Lo41;Lkx;Lo41;)V
    .locals 1

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LOk;

    invoke-virtual {v0, p1, p2, p3}, LOk;->q(Lo41;Lkx;Lo41;)V

    return-void
.end method

.method public r([BIILW22;Landroidx/media3/common/util/Consumer;)V
    .locals 24

    move-object/from16 v0, p0

    move/from16 v1, p2

    iget-object v2, v0, LTs;->d:Ljava/lang/Object;

    check-cast v2, LIn1;

    iget-object v3, v0, LTs;->b:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/common/util/ParsableByteArray;

    add-int v4, v1, p3

    move-object/from16 v5, p1

    invoke-virtual {v3, v5, v4}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    invoke-virtual {v3, v1}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-object v1, v0, LTs;->c:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v4

    if-lez v4, :cond_1

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->peekUnsignedByte()I

    move-result v4

    const/16 v5, 0x78

    if-ne v4, v5, :cond_1

    iget-object v4, v0, LTs;->e:Ljava/lang/Object;

    check-cast v4, Ljava/util/zip/Inflater;

    if-nez v4, :cond_0

    new-instance v4, Ljava/util/zip/Inflater;

    invoke-direct {v4}, Ljava/util/zip/Inflater;-><init>()V

    iput-object v4, v0, LTs;->e:Ljava/lang/Object;

    :cond_0
    iget-object v4, v0, LTs;->e:Ljava/lang/Object;

    check-cast v4, Ljava/util/zip/Inflater;

    invoke-static {v3, v1, v4}, Landroidx/media3/common/util/Util;->inflate(Landroidx/media3/common/util/ParsableByteArray;Landroidx/media3/common/util/ParsableByteArray;Ljava/util/zip/Inflater;)Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v4

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v1

    invoke-virtual {v3, v4, v1}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    :cond_1
    const/4 v1, 0x0

    iput v1, v2, LIn1;->d:I

    iget-object v4, v2, LIn1;->b:[I

    iget-object v5, v2, LIn1;->a:Landroidx/media3/common/util/ParsableByteArray;

    iput v1, v2, LIn1;->e:I

    iput v1, v2, LIn1;->f:I

    iput v1, v2, LIn1;->g:I

    iput v1, v2, LIn1;->h:I

    iput v1, v2, LIn1;->i:I

    invoke-virtual {v5, v1}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    iput-boolean v1, v2, LIn1;->c:Z

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    :goto_0
    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v6

    const/4 v8, 0x3

    if-lt v6, v8, :cond_15

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v6

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v9

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v10

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v11

    add-int/2addr v11, v10

    if-le v11, v6, :cond_2

    invoke-virtual {v3, v6}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    move-object/from16 p1, v7

    const/4 v12, 0x0

    move v7, v1

    goto/16 :goto_d

    :cond_2
    const/16 v6, 0x80

    if-eq v9, v6, :cond_c

    packed-switch v9, :pswitch_data_0

    :cond_3
    :goto_1
    move-object/from16 p1, v7

    goto/16 :goto_4

    :pswitch_0
    const/16 v6, 0x13

    if-ge v10, v6, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v6

    iput v6, v2, LIn1;->d:I

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v6

    iput v6, v2, LIn1;->e:I

    const/16 v6, 0xb

    invoke-virtual {v3, v6}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v6

    iput v6, v2, LIn1;->f:I

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v6

    iput v6, v2, LIn1;->g:I

    goto :goto_1

    :pswitch_1
    const/4 v9, 0x4

    if-ge v10, v9, :cond_5

    goto :goto_1

    :cond_5
    invoke-virtual {v3, v8}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v8

    and-int/2addr v6, v8

    if-eqz v6, :cond_6

    const/4 v13, 0x1

    goto :goto_2

    :cond_6
    move v13, v1

    :goto_2
    add-int/lit8 v6, v10, -0x4

    if-eqz v13, :cond_9

    const/4 v8, 0x7

    if-ge v6, v8, :cond_7

    goto :goto_1

    :cond_7
    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt24()I

    move-result v6

    if-ge v6, v9, :cond_8

    goto :goto_1

    :cond_8
    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v8

    iput v8, v2, LIn1;->h:I

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v8

    iput v8, v2, LIn1;->i:I

    add-int/lit8 v6, v6, -0x4

    invoke-virtual {v5, v6}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    add-int/lit8 v6, v10, -0xb

    :cond_9
    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v8

    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v9

    if-ge v8, v9, :cond_3

    if-lez v6, :cond_3

    sub-int/2addr v9, v8

    invoke-static {v6, v9}, Ljava/lang/Math;->min(II)I

    move-result v6

    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v9

    invoke-virtual {v3, v9, v8, v6}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    add-int/2addr v8, v6

    invoke-virtual {v5, v8}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto :goto_1

    :pswitch_2
    rem-int/lit8 v8, v10, 0x5

    const/4 v9, 0x2

    if-eq v8, v9, :cond_a

    goto :goto_1

    :cond_a
    invoke-virtual {v3, v9}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-static {v4, v1}, Ljava/util/Arrays;->fill([II)V

    div-int/lit8 v10, v10, 0x5

    move v8, v1

    :goto_3
    if-ge v8, v10, :cond_b

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v9

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v14

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v15

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v16

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v17

    move/from16 p2, v6

    move-object/from16 p1, v7

    int-to-double v6, v14

    add-int/lit8 v15, v15, -0x80

    int-to-double v14, v15

    const-wide v18, 0x3ff66e978d4fdf3bL    # 1.402

    mul-double v18, v18, v14

    add-double v12, v18, v6

    double-to-int v12, v12

    add-int/lit8 v13, v16, -0x80

    move-object/from16 v16, v2

    int-to-double v1, v13

    const-wide v19, 0x3fd60663c74fb54aL    # 0.34414

    mul-double v19, v19, v1

    sub-double v19, v6, v19

    const-wide v21, 0x3fe6da3c21187e7cL    # 0.71414

    mul-double v14, v14, v21

    sub-double v13, v19, v14

    double-to-int v13, v13

    const-wide v14, 0x3ffc5a1cac083127L    # 1.772

    mul-double/2addr v1, v14

    add-double/2addr v1, v6

    double-to-int v1, v1

    shl-int/lit8 v2, v17, 0x18

    const/16 v6, 0xff

    const/4 v7, 0x0

    invoke-static {v12, v7, v6}, Landroidx/media3/common/util/Util;->constrainValue(III)I

    move-result v12

    shl-int/lit8 v12, v12, 0x10

    or-int/2addr v2, v12

    invoke-static {v13, v7, v6}, Landroidx/media3/common/util/Util;->constrainValue(III)I

    move-result v12

    shl-int/lit8 v12, v12, 0x8

    or-int/2addr v2, v12

    invoke-static {v1, v7, v6}, Landroidx/media3/common/util/Util;->constrainValue(III)I

    move-result v1

    or-int/2addr v1, v2

    aput v1, v4, v9

    add-int/lit8 v8, v8, 0x1

    move-object/from16 v7, p1

    move/from16 v6, p2

    move-object/from16 v2, v16

    const/4 v1, 0x0

    goto :goto_3

    :cond_b
    move-object/from16 p1, v7

    const/4 v1, 0x1

    iput-boolean v1, v2, LIn1;->c:Z

    :goto_4
    const/4 v7, 0x0

    const/4 v12, 0x0

    goto/16 :goto_c

    :cond_c
    move-object/from16 p1, v7

    iget v1, v2, LIn1;->d:I

    if-eqz v1, :cond_13

    iget v1, v2, LIn1;->e:I

    if-eqz v1, :cond_13

    iget v1, v2, LIn1;->h:I

    if-eqz v1, :cond_13

    iget v1, v2, LIn1;->i:I

    if-eqz v1, :cond_13

    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v1

    if-eqz v1, :cond_13

    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v6

    if-ne v1, v6, :cond_13

    iget-boolean v1, v2, LIn1;->c:Z

    if-nez v1, :cond_d

    goto/16 :goto_a

    :cond_d
    const/4 v7, 0x0

    invoke-virtual {v5, v7}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget v1, v2, LIn1;->h:I

    iget v6, v2, LIn1;->i:I

    mul-int/2addr v1, v6

    new-array v6, v1, [I

    const/4 v7, 0x0

    :cond_e
    :goto_5
    if-ge v7, v1, :cond_12

    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v8

    if-eqz v8, :cond_f

    add-int/lit8 v9, v7, 0x1

    aget v8, v4, v8

    aput v8, v6, v7

    :goto_6
    move v7, v9

    goto :goto_5

    :cond_f
    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v8

    if-eqz v8, :cond_e

    and-int/lit8 v9, v8, 0x40

    if-nez v9, :cond_10

    and-int/lit8 v9, v8, 0x3f

    goto :goto_7

    :cond_10
    and-int/lit8 v9, v8, 0x3f

    shl-int/lit8 v9, v9, 0x8

    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v10

    or-int/2addr v9, v10

    :goto_7
    and-int/lit16 v8, v8, 0x80

    if-nez v8, :cond_11

    const/16 v18, 0x0

    aget v8, v4, v18

    goto :goto_8

    :cond_11
    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v8

    aget v8, v4, v8

    :goto_8
    add-int/2addr v9, v7

    invoke-static {v6, v7, v9, v8}, Ljava/util/Arrays;->fill([IIII)V

    goto :goto_6

    :cond_12
    iget v1, v2, LIn1;->h:I

    iget v7, v2, LIn1;->i:I

    sget-object v8, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v6, v1, v7, v8}, Landroid/graphics/Bitmap;->createBitmap([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v1

    new-instance v6, Landroidx/media3/common/text/Cue$Builder;

    invoke-direct {v6}, Landroidx/media3/common/text/Cue$Builder;-><init>()V

    invoke-virtual {v6, v1}, Landroidx/media3/common/text/Cue$Builder;->setBitmap(Landroid/graphics/Bitmap;)Landroidx/media3/common/text/Cue$Builder;

    move-result-object v1

    iget v6, v2, LIn1;->f:I

    int-to-float v6, v6

    iget v7, v2, LIn1;->d:I

    int-to-float v7, v7

    div-float/2addr v6, v7

    invoke-virtual {v1, v6}, Landroidx/media3/common/text/Cue$Builder;->setPosition(F)Landroidx/media3/common/text/Cue$Builder;

    move-result-object v1

    const/4 v7, 0x0

    invoke-virtual {v1, v7}, Landroidx/media3/common/text/Cue$Builder;->setPositionAnchor(I)Landroidx/media3/common/text/Cue$Builder;

    move-result-object v1

    iget v6, v2, LIn1;->g:I

    int-to-float v6, v6

    iget v8, v2, LIn1;->e:I

    int-to-float v8, v8

    div-float/2addr v6, v8

    invoke-virtual {v1, v6, v7}, Landroidx/media3/common/text/Cue$Builder;->setLine(FI)Landroidx/media3/common/text/Cue$Builder;

    move-result-object v1

    invoke-virtual {v1, v7}, Landroidx/media3/common/text/Cue$Builder;->setLineAnchor(I)Landroidx/media3/common/text/Cue$Builder;

    move-result-object v1

    iget v6, v2, LIn1;->h:I

    int-to-float v6, v6

    iget v7, v2, LIn1;->d:I

    int-to-float v7, v7

    div-float/2addr v6, v7

    invoke-virtual {v1, v6}, Landroidx/media3/common/text/Cue$Builder;->setSize(F)Landroidx/media3/common/text/Cue$Builder;

    move-result-object v1

    iget v6, v2, LIn1;->i:I

    int-to-float v6, v6

    iget v7, v2, LIn1;->e:I

    int-to-float v7, v7

    div-float/2addr v6, v7

    invoke-virtual {v1, v6}, Landroidx/media3/common/text/Cue$Builder;->setBitmapHeight(F)Landroidx/media3/common/text/Cue$Builder;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/common/text/Cue$Builder;->build()Landroidx/media3/common/text/Cue;

    move-result-object v12

    :goto_9
    const/4 v7, 0x0

    goto :goto_b

    :cond_13
    :goto_a
    const/4 v12, 0x0

    goto :goto_9

    :goto_b
    iput v7, v2, LIn1;->d:I

    iput v7, v2, LIn1;->e:I

    iput v7, v2, LIn1;->f:I

    iput v7, v2, LIn1;->g:I

    iput v7, v2, LIn1;->h:I

    iput v7, v2, LIn1;->i:I

    invoke-virtual {v5, v7}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    iput-boolean v7, v2, LIn1;->c:Z

    :goto_c
    invoke-virtual {v3, v11}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    :goto_d
    move-object/from16 v1, p1

    if-eqz v12, :cond_14

    invoke-virtual {v1, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_14
    move/from16 v23, v7

    move-object v7, v1

    move/from16 v1, v23

    goto/16 :goto_0

    :cond_15
    move-object v1, v7

    new-instance v6, LUH;

    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct/range {v6 .. v11}, LUH;-><init>(Ljava/util/List;JJ)V

    move-object/from16 v1, p5

    invoke-interface {v1, v6}, Landroidx/media3/common/util/Consumer;->accept(Ljava/lang/Object;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x14
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public s(FF)Landroid/graphics/Shader;
    .locals 11

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LZx1;

    const/high16 v1, 0x40000000    # 2.0f

    div-float v2, p1, v1

    div-float v1, p2, v1

    iget-object v3, p0, LTs;->d:Ljava/lang/Object;

    check-cast v3, LTs;

    iget-object v4, v3, LTs;->b:Ljava/lang/Object;

    check-cast v4, LhN0;

    if-eqz v4, :cond_2

    iget-object v1, v4, LhN0;->b:LiN0;

    sget-object v5, LiN0;->b:LiN0;

    if-ne v1, v5, :cond_0

    invoke-virtual {v4, p2}, LhN0;->a(F)F

    move-result v1

    goto :goto_0

    :cond_0
    invoke-virtual {v4, p2}, LhN0;->a(F)F

    move-result v1

    invoke-static {v1}, Lth0;->X(F)F

    move-result v1

    :cond_1
    :goto_0
    move v6, v1

    goto :goto_2

    :cond_2
    iget-object v4, v3, LTs;->e:Ljava/lang/Object;

    check-cast v4, LhN0;

    if-eqz v4, :cond_1

    iget-object v1, v4, LhN0;->b:LiN0;

    sget-object v5, LiN0;->b:LiN0;

    if-ne v1, v5, :cond_3

    invoke-virtual {v4, p2}, LhN0;->a(F)F

    move-result v1

    :goto_1
    sub-float v1, p2, v1

    goto :goto_0

    :cond_3
    invoke-virtual {v4, p2}, LhN0;->a(F)F

    move-result v1

    invoke-static {v1}, Lth0;->X(F)F

    move-result v1

    goto :goto_1

    :goto_2
    iget-object v1, v3, LTs;->c:Ljava/lang/Object;

    check-cast v1, LhN0;

    if-eqz v1, :cond_6

    iget-object v2, v1, LhN0;->b:LiN0;

    sget-object v3, LiN0;->b:LiN0;

    if-ne v2, v3, :cond_4

    invoke-virtual {v1, p1}, LhN0;->a(F)F

    move-result v1

    :goto_3
    move v2, v1

    goto :goto_4

    :cond_4
    invoke-virtual {v1, p1}, LhN0;->a(F)F

    move-result v1

    invoke-static {v1}, Lth0;->X(F)F

    move-result v1

    goto :goto_3

    :cond_5
    :goto_4
    move v5, v2

    goto :goto_6

    :cond_6
    iget-object v1, v3, LTs;->d:Ljava/lang/Object;

    check-cast v1, LhN0;

    if-eqz v1, :cond_5

    iget-object v2, v1, LhN0;->b:LiN0;

    sget-object v3, LiN0;->b:LiN0;

    if-ne v2, v3, :cond_7

    invoke-virtual {v1, p1}, LhN0;->a(F)F

    move-result v1

    :goto_5
    sub-float v1, p1, v1

    goto :goto_3

    :cond_7
    invoke-virtual {v1, p1}, LhN0;->a(F)F

    move-result v1

    invoke-static {v1}, Lth0;->X(F)F

    move-result v1

    goto :goto_5

    :goto_6
    iget-object v1, p0, LTs;->c:Ljava/lang/Object;

    check-cast v1, LQF0;

    instance-of v2, v1, LXx1;

    if-eqz v2, :cond_b

    check-cast v1, LXx1;

    iget-object v9, v1, LXx1;->f:LYx1;

    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_a

    const/4 v2, 0x1

    if-eq v1, v2, :cond_a

    const/4 v2, 0x2

    if-eq v1, v2, :cond_8

    const/4 v2, 0x3

    if-ne v1, v2, :cond_9

    :cond_8
    move-object v4, p0

    move v7, p1

    move v8, p2

    goto :goto_7

    :cond_9
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :goto_7
    invoke-virtual/range {v4 .. v9}, LTs;->f0(FFFFLYx1;)Lkotlin/Pair;

    move-result-object p1

    :goto_8
    move-object p2, p0

    goto/16 :goto_b

    :cond_a
    move-object v4, p0

    move v7, p1

    move v8, p2

    invoke-virtual/range {v4 .. v9}, LTs;->g0(FFFFLYx1;)Lkotlin/Pair;

    move-result-object p1

    goto :goto_8

    :cond_b
    move v7, p1

    move v8, p2

    instance-of p1, v1, LWx1;

    if-eqz p1, :cond_f

    check-cast v1, LWx1;

    iget-object p1, v1, LWx1;->f:LhN0;

    iget-object p2, p1, LhN0;->b:LiN0;

    sget-object v2, LiN0;->b:LiN0;

    if-ne p2, v2, :cond_c

    invoke-virtual {p1, v7}, LhN0;->a(F)F

    move-result p1

    goto :goto_9

    :cond_c
    invoke-virtual {p1, v7}, LhN0;->a(F)F

    move-result p1

    invoke-static {p1}, Lth0;->X(F)F

    move-result p1

    :goto_9
    iget-object p2, v1, LWx1;->g:LhN0;

    iget-object v1, p2, LhN0;->b:LiN0;

    if-ne v1, v2, :cond_d

    invoke-virtual {p2, v8}, LhN0;->a(F)F

    move-result p2

    goto :goto_a

    :cond_d
    invoke-virtual {p2, v8}, LhN0;->a(F)F

    move-result p2

    invoke-static {p2}, Lth0;->X(F)F

    move-result p2

    :goto_a
    sget-object v1, LZx1;->b:LZx1;

    if-ne v0, v1, :cond_e

    invoke-static {p1, p2}, Ljava/lang/Math;->max(FF)F

    move-result p1

    new-instance p2, Lkotlin/Pair;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-direct {p2, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object p1, p2

    goto :goto_8

    :cond_e
    new-instance v1, Lkotlin/Pair;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    invoke-direct {v1, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object p2, p0

    move-object p1, v1

    goto :goto_b

    :cond_f
    sget-object v9, LYx1;->f:LYx1;

    move-object v4, p0

    invoke-virtual/range {v4 .. v9}, LTs;->f0(FFFFLYx1;)Lkotlin/Pair;

    move-result-object p1

    move-object p2, v4

    :goto_b
    iget-object v1, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    iget-object p1, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    iget-object v2, p2, LTs;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-static {v1, p1}, Ljava/lang/Math;->max(FF)F

    move-result v3

    invoke-static {v2, v3}, LK8;->F(Ljava/util/ArrayList;F)Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    new-array v8, v3, [I

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    new-array v9, v3, [F

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v3, 0x0

    :goto_c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_12

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v7, v3, 0x1

    if-ltz v3, :cond_11

    check-cast v4, Lps1;

    iget-object v10, v4, Lps1;->a:Ljava/lang/Integer;

    iget-object v4, v4, Lps1;->b:Ljava/lang/Float;

    if-eqz v10, :cond_10

    if-eqz v4, :cond_10

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    aput v10, v8, v3

    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    move-result v4

    aput v4, v9, v3

    :cond_10
    move v3, v7

    goto :goto_c

    :cond_11
    invoke-static {}, LUv2;->p0()V

    const/4 p1, 0x0

    throw p1

    :cond_12
    const v2, 0x3727c5ac    # 1.0E-5f

    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    move-result v7

    new-instance v4, Landroid/graphics/RadialGradient;

    sget-object v10, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    invoke-direct/range {v4 .. v10}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    sget-object v2, LZx1;->b:LZx1;

    if-ne v0, v2, :cond_13

    goto :goto_d

    :cond_13
    invoke-static {v1, p1}, LLV1;->u(FF)Z

    move-result v0

    if-nez v0, :cond_14

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    const/high16 v2, 0x3f800000    # 1.0f

    div-float/2addr p1, v1

    invoke-virtual {v0, v2, p1, v5, v6}, Landroid/graphics/Matrix;->setScale(FFFF)V

    invoke-virtual {v4, v0}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    :cond_14
    :goto_d
    return-object v4
.end method

.method public show()V
    .locals 8

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LBS;

    invoke-interface {v0}, LBS;->b()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0}, LBS;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v2

    if-eqz v2, :cond_a

    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    move-result v3

    if-eqz v3, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v0, p0, LTs;->e:Ljava/lang/Object;

    check-cast v0, LQE1;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    goto :goto_0

    :cond_1
    move-object v0, v1

    :goto_0
    if-eq v0, v2, :cond_2

    const-string v0, "RedBox"

    invoke-virtual {p0, v0}, LTs;->p(Ljava/lang/String;)V

    :cond_2
    iget-object v0, p0, LTs;->e:Ljava/lang/Object;

    check-cast v0, LQE1;

    const-string v3, "Required value was null."

    if-eqz v0, :cond_6

    iget-object v4, v0, LQE1;->a:LBS;

    invoke-interface {v4}, LBS;->b()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v4}, LBS;->r()[LoZ1;

    move-result-object v6

    if-nez v6, :cond_3

    const/4 v6, 0x0

    new-array v6, v6, [LoZ1;

    :cond_3
    invoke-interface {v4}, LBS;->k()LU10;

    move-result-object v7

    if-eqz v7, :cond_5

    invoke-static {v5, v6}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v5

    const-string v6, "create(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v4, v5}, LBS;->i(Landroid/util/Pair;)Landroid/util/Pair;

    move-result-object v4

    iget-object v5, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    const-string v6, "first"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/String;

    iget-object v4, v4, Landroid/util/Pair;->second:Ljava/lang/Object;

    const-string v6, "second"

    invoke-static {v4, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, [LoZ1;

    iget-object v0, v0, LQE1;->b:Landroid/widget/ListView;

    if-eqz v0, :cond_4

    new-instance v1, LPE1;

    invoke-direct {v1, v5, v4}, LPE1;-><init>(Ljava/lang/String;[LoZ1;)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    goto :goto_1

    :cond_4
    const-string v0, "stackView"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    :goto_1
    iget-object v0, p0, LTs;->d:Ljava/lang/Object;

    check-cast v0, LIR0;

    if-nez v0, :cond_8

    new-instance v0, LIR0;

    invoke-direct {v0, v2, p0}, LIR0;-><init>(Landroid/app/Activity;LTs;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    iget-object v1, p0, LTs;->e:Ljava/lang/Object;

    check-cast v1, LQE1;

    if-eqz v1, :cond_7

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    iput-object v0, p0, LTs;->d:Ljava/lang/Object;

    goto :goto_2

    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    :goto_2
    iget-object v0, p0, LTs;->d:Ljava/lang/Object;

    check-cast v0, LIR0;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    :cond_9
    return-void

    :cond_a
    :goto_3
    invoke-interface {v0}, LBS;->s()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    if-eqz v0, :cond_b

    new-instance v1, LeA1;

    const/4 v2, 0x7

    invoke-direct {v1, p0, v2}, LeA1;-><init>(Ljava/lang/Object;I)V

    new-instance v2, LRE1;

    invoke-direct {v2, v1, v0}, LRE1;-><init>(LeA1;Lcom/facebook/react/bridge/ReactContext;)V

    invoke-virtual {v0, v2}, Lcom/facebook/react/bridge/ReactContext;->addLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    return-void

    :cond_b
    if-nez v1, :cond_c

    const-string v1, "N/A"

    :cond_c
    const-string v0, "Unable to launch redbox because react activity and react context is not available, here is the error that redbox would\'ve displayed: "

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "ReactNative"

    invoke-static {v1, v0}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public t(Lkx;)LlI0;
    .locals 3

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LTs;->c:Ljava/lang/Object;

    check-cast v1, LXx2;

    sget-object v2, LIX1;->j9:Ltd1;

    invoke-virtual {v1, p1, v2, v0}, LXx2;->U(Lkx;LIX1;Ljava/util/List;)LOk;

    move-result-object p1

    new-instance v1, LTs;

    invoke-direct {v1, p1, p0, v0}, LTs;-><init>(LOk;LTs;Ljava/util/ArrayList;)V

    return-object v1
.end method

.method public u(Lkx;Lo41;)LlI0;
    .locals 1

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LOk;

    invoke-virtual {v0, p1, p2}, LOk;->u(Lkx;Lo41;)LlI0;

    move-result-object p1

    return-object p1
.end method

.method public v(ILrY0;LhY0;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LTs;->d0(ILrY0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LTs;->c:Ljava/lang/Object;

    check-cast p1, LwY0;

    invoke-virtual {p0, p3, p2}, LTs;->e0(LhY0;LrY0;)LhY0;

    move-result-object p2

    invoke-virtual {p1, p2}, LwY0;->a(LhY0;)V

    :cond_0
    return-void
.end method

.method public w(ILrY0;LYP0;LhY0;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LTs;->d0(ILrY0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LTs;->c:Ljava/lang/Object;

    check-cast p1, LwY0;

    invoke-virtual {p0, p4, p2}, LTs;->e0(LhY0;LrY0;)LhY0;

    move-result-object p2

    invoke-virtual {p1, p3, p2}, LwY0;->i(LYP0;LhY0;)V

    :cond_0
    return-void
.end method

.method public x()Ljava/util/Collection;
    .locals 2

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {p0}, LTs;->b0()Ljava/util/HashSet;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {p0}, LTs;->Z()Ljava/util/Map;

    move-result-object v1

    check-cast v1, Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v0, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    return-object v0
.end method

.method public y(Ljava/util/HashMap;)V
    .locals 2

    :try_start_0
    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LAZ1;

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_0
    .catch Landroid/database/SQLException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {p0, v0}, LTs;->c0(Landroid/database/sqlite/SQLiteDatabase;)V

    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LSs;

    invoke-virtual {p0, v0, v1}, LTs;->P(Landroid/database/sqlite/SQLiteDatabase;LSs;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    iget-object p1, p0, LTs;->c:Ljava/lang/Object;

    check-cast p1, Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    return-void

    :catch_0
    move-exception p1

    goto :goto_2

    :goto_1
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    throw p1
    :try_end_2
    .catch Landroid/database/SQLException; {:try_start_2 .. :try_end_2} :catch_0

    :goto_2
    new-instance v0, Landroidx/media3/database/DatabaseIOException;

    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public z(ILrY0;LYP0;LhY0;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LTs;->d0(ILrY0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LTs;->c:Ljava/lang/Object;

    check-cast p1, LwY0;

    invoke-virtual {p0, p4, p2}, LTs;->e0(LhY0;LrY0;)LhY0;

    move-result-object p2

    invoke-virtual {p1, p3, p2}, LwY0;->c(LYP0;LhY0;)V

    :cond_0
    return-void
.end method
