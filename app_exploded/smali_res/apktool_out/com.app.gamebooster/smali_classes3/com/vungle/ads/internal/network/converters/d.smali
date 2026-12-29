.class public final Lcom/vungle/ads/internal/network/converters/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/vungle/ads/internal/network/converters/a;


# static fields
.field public static final b:LtB0;


# instance fields
.field public final a:LzF0;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/network/converters/c;->a:Lcom/vungle/ads/internal/network/converters/c;

    invoke-static {v0}, LpY0;->c(Lkotlin/jvm/functions/Function1;)LXB0;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/network/converters/d;->b:LtB0;

    return-void
.end method

.method public constructor <init>(LzF0;)V
    .locals 1

    const-string v0, "kType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/vungle/ads/internal/network/converters/d;->a:LzF0;

    return-void
.end method


# virtual methods
.method public final a(Lcom/vungle/ads/internal/network/j;)Ljava/lang/Object;
    .locals 7

    :try_start_0
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-nez v0, :cond_0

    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    const/4 p1, 0x0

    return-object p1

    :cond_0
    :try_start_1
    sget-object v1, Lcom/vungle/ads/internal/network/converters/d;->b:LtB0;

    sget-object v2, LtB0;->d:LsB0;

    iget-object v2, v2, LtB0;->b:Lyj1;

    iget-object v3, p0, Lcom/vungle/ads/internal/network/converters/d;->a:LzF0;

    invoke-static {v2, v3}, LpY0;->F(Lyj1;LzF0;)LyF0;

    move-result-object v2

    const-string v3, "<this>"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, LK71;

    invoke-direct {v3, v0}, LK71;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    sget-object v0, LVv;->c:LVv;

    const/16 v4, 0x4000

    invoke-virtual {v0, v4}, LXr;->b(I)[C

    move-result-object v0

    new-instance v4, LpD1;

    invoke-direct {v4, v3, v0}, LpD1;-><init>(LK71;[C)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    new-instance v0, Lj12;

    sget-object v5, LQv2;->c:LQv2;

    invoke-interface {v2}, LyF0;->getDescriptor()LAQ1;

    move-result-object v6

    invoke-direct {v0, v1, v5, v4, v6}, Lj12;-><init>(LtB0;LQv2;Lc1;LAQ1;)V

    invoke-virtual {v0, v2}, Lj12;->t(LyF0;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v4}, Lc1;->o()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    invoke-virtual {v4}, LpD1;->I()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    invoke-virtual {v3}, LK71;->w()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_6
    invoke-virtual {v4}, LpD1;->I()V

    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :catchall_1
    move-exception v0

    :try_start_7
    invoke-virtual {v3}, LK71;->w()V

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :catchall_2
    move-exception v0

    :try_start_8
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    :catchall_3
    move-exception v1

    invoke-static {p1, v0}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v1
.end method
