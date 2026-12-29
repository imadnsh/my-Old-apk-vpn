.class public final Lio/sentry/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:[B

.field public final b:Lio/sentry/protocol/J;

.field public final c:Ljava/util/concurrent/Callable;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;

.field public final f:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lio/sentry/protocol/J;)V
    .locals 1

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lio/sentry/a;->a:[B

    .line 11
    iput-object p1, p0, Lio/sentry/a;->b:Lio/sentry/protocol/J;

    .line 12
    iput-object v0, p0, Lio/sentry/a;->c:Ljava/util/concurrent/Callable;

    .line 13
    const-string p1, "view-hierarchy.json"

    iput-object p1, p0, Lio/sentry/a;->d:Ljava/lang/String;

    .line 14
    const-string p1, "application/json"

    iput-object p1, p0, Lio/sentry/a;->e:Ljava/lang/String;

    .line 15
    const-string p1, "event.view_hierarchy"

    iput-object p1, p0, Lio/sentry/a;->f:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lio/sentry/a;->a:[B

    .line 18
    iput-object v0, p0, Lio/sentry/a;->b:Lio/sentry/protocol/J;

    .line 19
    iput-object p1, p0, Lio/sentry/a;->c:Ljava/util/concurrent/Callable;

    .line 20
    iput-object p2, p0, Lio/sentry/a;->d:Ljava/lang/String;

    .line 21
    iput-object p3, p0, Lio/sentry/a;->e:Ljava/lang/String;

    .line 22
    const-string p1, "event.attachment"

    iput-object p1, p0, Lio/sentry/a;->f:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>([BLjava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "event.attachment"

    invoke-direct {p0, p1, p2, p3, v0}, Lio/sentry/a;-><init>([BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>([BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lio/sentry/a;->a:[B

    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lio/sentry/a;->b:Lio/sentry/protocol/J;

    .line 5
    iput-object p1, p0, Lio/sentry/a;->c:Ljava/util/concurrent/Callable;

    .line 6
    iput-object p2, p0, Lio/sentry/a;->d:Ljava/lang/String;

    .line 7
    iput-object p3, p0, Lio/sentry/a;->e:Ljava/lang/String;

    .line 8
    iput-object p4, p0, Lio/sentry/a;->f:Ljava/lang/String;

    return-void
.end method
