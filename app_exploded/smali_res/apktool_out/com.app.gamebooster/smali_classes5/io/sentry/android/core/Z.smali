.class public abstract Lio/sentry/android/core/Z;
.super Landroid/content/ContentProvider;
.source "SourceFile"


# instance fields
.field public final a:Lio/sentry/W1;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroid/content/ContentProvider;-><init>()V

    new-instance v0, Lio/sentry/W1;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lio/sentry/W1;-><init>(I)V

    iput-object v0, p0, Lio/sentry/android/core/Z;->a:Lio/sentry/W1;

    return-void
.end method


# virtual methods
.method public final delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0

    iget-object p1, p0, Lio/sentry/android/core/Z;->a:Lio/sentry/W1;

    invoke-virtual {p1, p0}, Lio/sentry/W1;->g(Lio/sentry/android/core/Z;)V

    const/4 p1, 0x0

    return p1
.end method

.method public final insert(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;
    .locals 0

    iget-object p1, p0, Lio/sentry/android/core/Z;->a:Lio/sentry/W1;

    invoke-virtual {p1, p0}, Lio/sentry/W1;->g(Lio/sentry/android/core/Z;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
    .locals 0

    iget-object p1, p0, Lio/sentry/android/core/Z;->a:Lio/sentry/W1;

    invoke-virtual {p1, p0}, Lio/sentry/W1;->g(Lio/sentry/android/core/Z;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0

    iget-object p1, p0, Lio/sentry/android/core/Z;->a:Lio/sentry/W1;

    invoke-virtual {p1, p0}, Lio/sentry/W1;->g(Lio/sentry/android/core/Z;)V

    const/4 p1, 0x0

    return p1
.end method
