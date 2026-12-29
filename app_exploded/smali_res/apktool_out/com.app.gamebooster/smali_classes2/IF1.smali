.class public abstract LIF1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJF1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v0, 0x0

    :try_start_0
    const-class v1, LKF1;

    invoke-virtual {v1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJF1;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v0, v1

    :catch_0
    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, LJF1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    :goto_0
    sput-object v0, LIF1;->a:LJF1;

    return-void
.end method

.method public static a(Ljava/lang/Class;)LXD0;
    .locals 1

    sget-object v0, LIF1;->a:LJF1;

    invoke-virtual {v0, p0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p0

    return-object p0
.end method

.method public static b(Ljava/lang/Class;)LzF0;
    .locals 3

    sget-object v0, LIF1;->a:LJF1;

    invoke-virtual {v0, p0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p0

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    const/4 v2, 0x1

    invoke-virtual {v0, p0, v1, v2}, LJF1;->l(LXD0;Ljava/util/List;Z)LzF0;

    move-result-object p0

    return-object p0
.end method

.method public static c(LGF0;LGF0;)LzF0;
    .locals 2

    sget-object v0, LIF1;->a:LJF1;

    const-class v1, Ljava/util/Map;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    filled-new-array {p0, p1}, [LGF0;

    move-result-object p0

    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    const/4 p1, 0x0

    invoke-virtual {v0, v1, p0, p1}, LJF1;->l(LXD0;Ljava/util/List;Z)LzF0;

    move-result-object p0

    return-object p0
.end method

.method public static d(Ljava/lang/Class;)LzF0;
    .locals 3

    sget-object v0, LIF1;->a:LJF1;

    invoke-virtual {v0, p0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p0

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    const/4 v2, 0x0

    invoke-virtual {v0, p0, v1, v2}, LJF1;->l(LXD0;Ljava/util/List;Z)LzF0;

    move-result-object p0

    return-object p0
.end method
