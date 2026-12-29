.class public final synthetic LXz2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LXz2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LXz2;->b:Landroid/content/Context;

    iput-object p2, p0, LXz2;->c:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Landroid/content/Context;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LXz2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LXz2;->c:Ljava/lang/String;

    iput-object p2, p0, LXz2;->b:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget v0, p0, LXz2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LXz2;->b:Landroid/content/Context;

    iget-object v1, p0, LXz2;->c:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/applovin/impl/t7;->c(Landroid/content/Context;Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LXz2;->c:Ljava/lang/String;

    iget-object v1, p0, LXz2;->b:Landroid/content/Context;

    const-string v2, "counter_pm_total_active_time"

    :try_start_0
    new-instance v3, LGw2;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-object v2, v3, LGw2;->c:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iput-wide v4, v3, LGw2;->b:J

    iput-object v0, v3, LGw2;->d:Ljava/lang/String;

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->d(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Room/AppDatabase;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object v0

    invoke-virtual {v0, v2}, LXx2;->A(Ljava/lang/String;)V

    filled-new-array {v3}, [LGw2;

    move-result-object v1

    invoke-virtual {v0, v1}, LXx2;->n([LGw2;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
