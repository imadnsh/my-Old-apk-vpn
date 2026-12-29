.class public abstract Lmu2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/LinkedHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    sput-object v0, Lmu2;->a:Ljava/util/LinkedHashMap;

    return-void
.end method

.method public static final a(Landroid/content/Context;)Le02;
    .locals 14

    sget-object v1, Lmu2;->a:Ljava/util/LinkedHashMap;

    monitor-enter v1

    :try_start_0
    invoke-virtual {v1, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v3

    const-string v0, "animator_duration_scale"

    invoke-static {v0}, Landroid/provider/Settings$Global;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    const/4 v0, -0x1

    const/4 v2, 0x6

    const/4 v5, 0x0

    invoke-static {v0, v2, v5}, Luh0;->a(IILcr;)Ljr;

    move-result-object v6

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {v0}, Lpe0;->n(Landroid/os/Looper;)Landroid/os/Handler;

    move-result-object v0

    new-instance v5, LWH;

    invoke-direct {v5, v6, v0}, LWH;-><init>(Ljr;Landroid/os/Handler;)V

    new-instance v2, Llu2;

    const/4 v8, 0x0

    move-object v7, p0

    invoke-direct/range {v2 .. v8}, Llu2;-><init>(Landroid/content/ContentResolver;Landroid/net/Uri;LWH;Ljr;Landroid/content/Context;LyF;)V

    new-instance p0, LfK;

    invoke-direct {p0, v2}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    invoke-static {}, LZI;->c()LuF;

    move-result-object v0

    new-instance v9, LWZ1;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v7}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v2

    const-string v3, "animator_duration_scale"

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v2, v3, v4}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    const/4 v2, 0x1

    invoke-static {p0, v2}, LHP;->s(Ly90;I)Laa;

    move-result-object p0

    invoke-static {v12}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object v11

    iget-object v3, p0, Laa;->d:Ljava/lang/Object;

    check-cast v3, LHG;

    iget-object p0, p0, Laa;->b:Ljava/lang/Object;

    move-object v10, p0

    check-cast v10, Ly90;

    sget-object p0, LFT1;->a:LQc1;

    invoke-virtual {v9, p0}, LWZ1;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    sget-object p0, LVG;->a:LVG;

    goto :goto_0

    :cond_0
    sget-object p0, LVG;->d:LVG;

    :goto_0
    new-instance v8, Lna0;

    const/4 v13, 0x0

    invoke-direct/range {v8 .. v13}, Lna0;-><init>(LGT1;Ly90;LS31;Ljava/lang/Object;LyF;)V

    invoke-static {v0, v3}, LK8;->T(LSG;LHG;)LHG;

    move-result-object v0

    sget-object v3, LVG;->b:LVG;

    if-ne p0, v3, :cond_1

    new-instance v2, LFM0;

    invoke-direct {v2, v0, v8}, LFM0;-><init>(LHG;Lkotlin/jvm/functions/Function2;)V

    goto :goto_1

    :cond_1
    new-instance v3, LzZ1;

    invoke-direct {v3, v0, v2}, Lq0;-><init>(LHG;Z)V

    move-object v2, v3

    :goto_1
    invoke-virtual {v2, p0, v2, v8}, Lq0;->i0(LVG;Lq0;Lkotlin/jvm/functions/Function2;)V

    new-instance v0, LuD1;

    invoke-direct {v0, v11}, LuD1;-><init>(Lg02;)V

    invoke-interface {v1, v7, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :catchall_0
    move-exception v0

    move-object p0, v0

    goto :goto_3

    :cond_2
    :goto_2
    check-cast v0, Le02;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    return-object v0

    :goto_3
    monitor-exit v1

    throw p0
.end method

.method public static final b(Landroid/view/View;)LFC;
    .locals 1

    const v0, 0x7f0a0067

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, LFC;

    if-eqz v0, :cond_0

    check-cast p0, LFC;

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method
