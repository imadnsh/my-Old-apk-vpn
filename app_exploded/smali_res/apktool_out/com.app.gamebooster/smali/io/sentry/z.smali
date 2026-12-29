.class public abstract Lio/sentry/z;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/sentry/h0;

.field public final b:Lio/sentry/ILogger;

.field public final c:J

.field public final d:Lio/sentry/m3;


# direct methods
.method public constructor <init>(Lio/sentry/h0;Lio/sentry/ILogger;JI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/z;->a:Lio/sentry/h0;

    iput-object p2, p0, Lio/sentry/z;->b:Lio/sentry/ILogger;

    iput-wide p3, p0, Lio/sentry/z;->c:J

    new-instance p1, Lio/sentry/j;

    invoke-direct {p1, p5}, Lio/sentry/j;-><init>(I)V

    new-instance p2, Lio/sentry/m3;

    invoke-direct {p2, p1}, Lio/sentry/m3;-><init>(Lio/sentry/j;)V

    iput-object p2, p0, Lio/sentry/z;->d:Lio/sentry/m3;

    return-void
.end method


# virtual methods
.method public abstract a(Ljava/lang/String;)Z
.end method

.method public abstract b(Ljava/io/File;Lio/sentry/L;)V
.end method
