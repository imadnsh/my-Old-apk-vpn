.class public final LUJ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LKQ1;


# static fields
.field public static final a:LUJ0;

.field public static final b:LNJ0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LUJ0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LUJ0;->a:LUJ0;

    invoke-static {}, LNJ0;->n()LNJ0;

    move-result-object v0

    const-string v1, "getDefaultInstance()"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v0, LUJ0;->b:LNJ0;

    return-void
.end method


# virtual methods
.method public final getDefaultValue()Ljava/lang/Object;
    .locals 1

    sget-object v0, LUJ0;->b:LNJ0;

    return-object v0
.end method

.method public final readFrom(Ljava/io/InputStream;LyF;)Ljava/lang/Object;
    .locals 1

    :try_start_0
    invoke-static {p1}, LNJ0;->q(Ljava/io/InputStream;)LNJ0;

    move-result-object p1
    :try_end_0
    .catch Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    new-instance p2, Landroidx/datastore/core/CorruptionException;

    const-string v0, "Cannot read proto."

    invoke-direct {p2, v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public final writeTo(Ljava/lang/Object;Ljava/io/OutputStream;LyF;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LNJ0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p3, 0x0

    invoke-virtual {p1, p3}, Landroidx/glance/appwidget/protobuf/e;->a(LnM1;)I

    move-result p3

    sget-object v0, Lgz;->p:Ljava/util/logging/Logger;

    const/16 v0, 0x1000

    if-le p3, v0, :cond_0

    move p3, v0

    :cond_0
    new-instance v0, Lgz;

    check-cast p2, LHi2;

    invoke-direct {v0, p2, p3}, Lgz;-><init>(LHi2;I)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p2, LXu1;->c:LXu1;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p3

    invoke-virtual {p2, p3}, LXu1;->a(Ljava/lang/Class;)LnM1;

    move-result-object p2

    iget-object p3, v0, Lgz;->k:LK71;

    if-eqz p3, :cond_1

    goto :goto_0

    :cond_1
    new-instance p3, LK71;

    invoke-direct {p3, v0}, LK71;-><init>(Lgz;)V

    :goto_0
    invoke-interface {p2, p1, p3}, LnM1;->h(Ljava/lang/Object;LK71;)V

    iget p1, v0, Lgz;->n:I

    if-lez p1, :cond_2

    invoke-virtual {v0}, Lgz;->o0()V

    :cond_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
