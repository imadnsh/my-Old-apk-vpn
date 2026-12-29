.class public final LAl0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LV01;


# static fields
.field public static final b:Lyg1;


# instance fields
.field public final a:LT41;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/16 v0, 0x9c4

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout"

    invoke-static {v0, v1}, Lyg1;->a(Ljava/lang/Object;Ljava/lang/String;)Lyg1;

    move-result-object v0

    sput-object v0, LAl0;->b:Lyg1;

    return-void
.end method

.method public constructor <init>(LT41;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LAl0;->a:LT41;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, LCh0;

    const/4 p1, 0x1

    return p1
.end method

.method public final b(Ljava/lang/Object;IILBg1;)LU01;
    .locals 2

    check-cast p1, LCh0;

    iget-object p2, p0, LAl0;->a:LT41;

    if-eqz p2, :cond_1

    iget-object p2, p2, LT41;->b:Ljava/lang/Object;

    check-cast p2, LR01;

    invoke-static {p1}, LS01;->a(Ljava/lang/Object;)LS01;

    move-result-object p3

    invoke-virtual {p2, p3}, LXU0;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LS01;->b:Ljava/util/ArrayDeque;

    monitor-enter v1

    :try_start_0
    invoke-virtual {v1, p3}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v0, LCh0;

    if-nez v0, :cond_0

    invoke-static {p1}, LS01;->a(Ljava/lang/Object;)LS01;

    move-result-object p3

    invoke-virtual {p2, p3, p1}, LXU0;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    move-object p1, v0

    goto :goto_0

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_1
    :goto_0
    sget-object p2, LAl0;->b:Lyg1;

    invoke-virtual {p4, p2}, LBg1;->a(Lyg1;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    new-instance p3, LU01;

    new-instance p4, LFl0;

    invoke-direct {p4, p1, p2}, LFl0;-><init>(LCh0;I)V

    invoke-direct {p3, p1, p4}, LU01;-><init>(LKF0;LyJ;)V

    return-object p3
.end method
