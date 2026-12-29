.class public final Lio/sentry/instrumentation/file/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/io/File;

.field public final b:Lio/sentry/p0;

.field public final c:Lio/sentry/U2;

.field public final d:Ljava/io/Closeable;


# direct methods
.method public synthetic constructor <init>(Ljava/io/File;Lio/sentry/p0;Ljava/io/Closeable;Lio/sentry/U2;)V
    .locals 0

    iput-object p1, p0, Lio/sentry/instrumentation/file/b;->a:Ljava/io/File;

    iput-object p2, p0, Lio/sentry/instrumentation/file/b;->b:Lio/sentry/p0;

    iput-object p3, p0, Lio/sentry/instrumentation/file/b;->d:Ljava/io/Closeable;

    iput-object p4, p0, Lio/sentry/instrumentation/file/b;->c:Lio/sentry/U2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
