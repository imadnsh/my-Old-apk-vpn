.class public final Lio/sentry/c3;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:Lio/sentry/c3;


# instance fields
.field public final a:Z

.field public final b:Lio/sentry/l3;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lio/sentry/c3;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lio/sentry/c3;-><init>(ZLio/sentry/l3;)V

    sput-object v0, Lio/sentry/c3;->c:Lio/sentry/c3;

    return-void
.end method

.method public constructor <init>(ZLio/sentry/l3;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lio/sentry/c3;->a:Z

    iput-object p2, p0, Lio/sentry/c3;->b:Lio/sentry/l3;

    return-void
.end method
